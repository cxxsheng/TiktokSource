package org.bouncycastle.est;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Set;
import org.bouncycastle.est.HttpUtil;
import org.bouncycastle.util.Properties;
import org.bouncycastle.util.Strings;

/* loaded from: classes41.dex */
public class ESTResponse {
    public static final Long ZERO = 0L;
    public String HttpVersion;
    public Long absoluteReadLimit;
    public Long contentLength;
    public final HttpUtil.Headers headers;
    public InputStream inputStream;
    public final byte[] lineBuffer;
    public final ESTRequest originalRequest;
    public long read;
    public final Source source;
    public int statusCode;
    public String statusMessage;

    public class PrintingInputStream extends InputStream {
        public final InputStream src;

        public PrintingInputStream(InputStream inputStream) {
            this.src = inputStream;
        }

        @Override // java.io.InputStream
        public int available() {
            return this.src.available();
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.src.close();
        }

        @Override // java.io.InputStream
        public int read() {
            return this.src.read();
        }
    }

    public ESTResponse(ESTRequest eSTRequest, Source source) throws IOException {
        this.originalRequest = eSTRequest;
        this.source = source;
        if (source instanceof LimitedSource) {
            this.absoluteReadLimit = ((LimitedSource) source).getAbsoluteReadLimit();
        }
        Set<String> setAsKeySet = Properties.asKeySet("org.bouncycastle.debug.est");
        this.inputStream = (setAsKeySet.contains("input") || setAsKeySet.contains("all")) ? new PrintingInputStream(source.getInputStream()) : source.getInputStream();
        this.headers = new HttpUtil.Headers();
        this.lineBuffer = new byte[1024];
        process();
    }

    private void process() throws IOException {
        this.HttpVersion = readStringIncluding(' ');
        this.statusCode = Integer.parseInt(readStringIncluding(' '));
        this.statusMessage = readStringIncluding('\n');
        while (true) {
            String stringIncluding = readStringIncluding('\n');
            if (stringIncluding.length() <= 0) {
                break;
            }
            int iIndexOf = stringIncluding.indexOf(58);
            if (iIndexOf > -1) {
                this.headers.add(Strings.toLowerCase(stringIncluding.substring(0, iIndexOf).trim()), stringIncluding.substring(iIndexOf + 1).trim());
            }
        }
        Long contentLength = getContentLength();
        this.contentLength = contentLength;
        int i = this.statusCode;
        if (i == 204 || i == 202) {
            if (contentLength == null) {
                this.contentLength = 0L;
            } else if (i == 204 && contentLength.longValue() > 0) {
                throw new IOException("Got HTTP status 204 but Content-length > 0.");
            }
        }
        Long l = this.contentLength;
        if (l == null) {
            throw new IOException("No Content-length header.");
        }
        if (l.equals(ZERO)) {
            this.inputStream = new InputStream() { // from class: org.bouncycastle.est.ESTResponse.1
                @Override // java.io.InputStream
                public int read() {
                    return -1;
                }
            };
        }
        if (this.contentLength.longValue() < 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Server returned negative content length: ");
            sb.append(this.absoluteReadLimit);
            throw new IOException(StringBuilderCache.release(sb));
        }
        if (this.absoluteReadLimit == null || this.contentLength.longValue() < this.absoluteReadLimit.longValue()) {
            this.inputStream = wrapWithCounter(this.inputStream, this.absoluteReadLimit);
            if ("base64".equalsIgnoreCase(getHeader("content-transfer-encoding"))) {
                this.inputStream = new CTEBase64InputStream(this.inputStream, getContentLength());
                return;
            }
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Content length longer than absolute read limit: ");
        sb2.append(this.absoluteReadLimit);
        sb2.append(" Content-Length: ");
        sb2.append(this.contentLength);
        throw new IOException(StringBuilderCache.release(sb2));
    }

    public void close() throws IOException {
        InputStream inputStream = this.inputStream;
        if (inputStream != null) {
            inputStream.close();
        }
        this.source.close();
    }

    public Long getContentLength() {
        String firstValue = this.headers.getFirstValue("Content-Length");
        if (firstValue == null) {
            return null;
        }
        try {
            return Long.valueOf(Long.parseLong(firstValue));
        } catch (RuntimeException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Content Length: '");
            sb.append(firstValue);
            sb.append("' invalid. ");
            sb.append(e.getMessage());
            throw new RuntimeException(StringBuilderCache.release(sb));
        }
    }

    public String getHeader(String str) {
        return this.headers.getFirstValue(str);
    }

    public HttpUtil.Headers getHeaders() {
        return this.headers;
    }

    public String getHttpVersion() {
        return this.HttpVersion;
    }

    public InputStream getInputStream() {
        return this.inputStream;
    }

    public ESTRequest getOriginalRequest() {
        return this.originalRequest;
    }

    public Source getSource() {
        return this.source;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public String getStatusMessage() {
        return this.statusMessage;
    }

    public String readStringIncluding(char c) throws IOException {
        int i;
        byte[] bArr;
        int i2;
        int i3 = 0;
        while (true) {
            i = this.inputStream.read();
            bArr = this.lineBuffer;
            i2 = i3 + 1;
            bArr[i3] = (byte) i;
            if (i2 >= bArr.length) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Server sent line > ");
                sb.append(this.lineBuffer.length);
                throw new IOException(StringBuilderCache.release(sb));
            }
            if (i == c || i <= -1) {
                break;
            }
            i3 = i2;
        }
        if (i != -1) {
            return new String(bArr, 0, i2).trim();
        }
        throw new EOFException();
    }

    public InputStream wrapWithCounter(final InputStream inputStream, final Long l) {
        return new InputStream() { // from class: org.bouncycastle.est.ESTResponse.2
            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                Long l2 = ESTResponse.this.contentLength;
                if (l2 == null || l2.longValue() - 1 <= ESTResponse.this.read) {
                    if (inputStream.available() > 0) {
                        throw new IOException("Stream closed with extra content in pipe that exceeds content length.");
                    }
                    inputStream.close();
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Stream closed before limit fully read, Read: ");
                    sb.append(ESTResponse.this.read);
                    sb.append(" ContentLength: ");
                    sb.append(ESTResponse.this.contentLength);
                    throw new IOException(StringBuilderCache.release(sb));
                }
            }

            @Override // java.io.InputStream
            public int read() throws IOException {
                int i = inputStream.read();
                if (i > -1) {
                    ESTResponse eSTResponse = ESTResponse.this;
                    long j = eSTResponse.read + 1;
                    eSTResponse.read = j;
                    Long l2 = l;
                    if (l2 != null && j >= l2.longValue()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Absolute Read Limit exceeded: ");
                        sb.append(l);
                        throw new IOException(StringBuilderCache.release(sb));
                    }
                }
                return i;
            }
        };
    }
}
