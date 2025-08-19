package okhttp3;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import okhttp3.internal.Util;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;

/* loaded from: classes21.dex */
public abstract class ResponseBody implements Closeable {
    public Reader reader;

    public abstract long contentLength();

    public abstract MediaType contentType();

    public abstract BufferedSource source();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Util.closeQuietly(source());
    }

    private Charset charset() {
        MediaType mediaTypeContentType = contentType();
        if (mediaTypeContentType != null) {
            return mediaTypeContentType.charset(Util.UTF_8);
        }
        return Util.UTF_8;
    }

    public final InputStream byteStream() {
        return source().inputStream();
    }

    public static final class BomAwareReader extends Reader {
        public final Charset charset;
        public boolean closed;
        public Reader delegate;
        public final BufferedSource source;

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.closed = true;
            Reader reader = this.delegate;
            if (reader != null) {
                reader.close();
            } else {
                this.source.close();
            }
        }

        public BomAwareReader(BufferedSource bufferedSource, Charset charset) {
            this.source = bufferedSource;
            this.charset = charset;
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i, int i2) throws IOException {
            if (!this.closed) {
                Reader inputStreamReader = this.delegate;
                if (inputStreamReader == null) {
                    inputStreamReader = new InputStreamReader(this.source.inputStream(), Util.bomAwareCharset(this.source, this.charset));
                    this.delegate = inputStreamReader;
                }
                return inputStreamReader.read(cArr, i, i2);
            }
            throw new IOException("Stream closed");
        }
    }

    public final Reader charStream() {
        Reader reader = this.reader;
        if (reader == null) {
            BomAwareReader bomAwareReader = new BomAwareReader(source(), charset());
            this.reader = bomAwareReader;
            return bomAwareReader;
        }
        return reader;
    }

    public final String string() {
        BufferedSource bufferedSourceSource = source();
        try {
            return bufferedSourceSource.readString(Util.bomAwareCharset(bufferedSourceSource, charset()));
        } finally {
            Util.closeQuietly(bufferedSourceSource);
        }
    }

    public final byte[] bytes() throws IOException {
        long jContentLength = contentLength();
        if (jContentLength <= 2147483647L) {
            BufferedSource bufferedSourceSource = source();
            try {
                byte[] byteArray = bufferedSourceSource.readByteArray();
                Util.closeQuietly(bufferedSourceSource);
                if (jContentLength != -1 && jContentLength != byteArray.length) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Content-Length (");
                    sb.append(jContentLength);
                    sb.append(") and stream length (");
                    sb.append(byteArray.length);
                    sb.append(") disagree");
                    throw new IOException(StringBuilderCache.release(sb));
                }
                return byteArray;
            } catch (Throwable th) {
                Util.closeQuietly(bufferedSourceSource);
                throw th;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Cannot buffer entire body for content length: ");
        sb2.append(jContentLength);
        throw new IOException(StringBuilderCache.release(sb2));
    }

    public static ResponseBody create(MediaType mediaType, byte[] bArr) {
        Buffer buffer = new Buffer();
        buffer.write(bArr);
        return create(mediaType, bArr.length, buffer);
    }

    public static ResponseBody create(MediaType mediaType, ByteString byteString) {
        Buffer buffer = new Buffer();
        buffer.write(byteString);
        return create(mediaType, byteString.size(), buffer);
    }

    public static ResponseBody create(MediaType mediaType, String str) {
        Charset charset = Util.UTF_8;
        if (mediaType != null) {
            Charset charset2 = mediaType.charset();
            if (charset2 == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(mediaType);
                sb.append("; charset=utf-8");
                mediaType = MediaType.parse(StringBuilderCache.release(sb));
            } else {
                charset = charset2;
            }
        }
        Buffer buffer = new Buffer();
        buffer.writeString(str, charset);
        return create(mediaType, buffer.size(), buffer);
    }

    public static ResponseBody create(final MediaType mediaType, final long j, final BufferedSource bufferedSource) {
        if (bufferedSource != null) {
            return new ResponseBody() { // from class: okhttp3.ResponseBody.1
                @Override // okhttp3.ResponseBody
                public long contentLength() {
                    return j;
                }

                @Override // okhttp3.ResponseBody
                public MediaType contentType() {
                    return mediaType;
                }

                @Override // okhttp3.ResponseBody
                public BufferedSource source() {
                    return bufferedSource;
                }
            };
        }
        throw new NullPointerException("source == null");
    }
}
