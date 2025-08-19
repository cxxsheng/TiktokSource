package com.squareup.okhttp;

import X.C1250300iX3;
import X.C1292090jcS;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import okio.Buffer;
import okio.BufferedSource;

/* loaded from: classes21.dex */
public abstract class ResponseBody implements Closeable {
    public Reader reader;

    public abstract long contentLength();

    public abstract C1250300iX3 contentType();

    public abstract BufferedSource source();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        source().close();
    }

    public final InputStream byteStream() {
        return source().inputStream();
    }

    private Charset charset() {
        String str;
        C1250300iX3 c1250300iX3ContentType = contentType();
        Charset charset = C1292090jcS.LIZJ;
        if (c1250300iX3ContentType != null && (str = c1250300iX3ContentType.LIZIZ) != null) {
            return Charset.forName(str);
        }
        return charset;
    }

    public final Reader charStream() {
        Reader reader = this.reader;
        if (reader == null) {
            InputStreamReader inputStreamReader = new InputStreamReader(byteStream(), charset());
            this.reader = inputStreamReader;
            return inputStreamReader;
        }
        return reader;
    }

    public final String string() {
        return new String(bytes(), charset().name());
    }

    public final byte[] bytes() throws IOException {
        long jContentLength = contentLength();
        if (jContentLength <= 2147483647L) {
            BufferedSource bufferedSourceSource = source();
            try {
                byte[] byteArray = bufferedSourceSource.readByteArray();
                C1292090jcS.LIZJ(bufferedSourceSource);
                if (jContentLength != -1 && jContentLength != byteArray.length) {
                    throw new IOException("Content-Length and stream length disagree");
                }
                return byteArray;
            } catch (Throwable th) {
                C1292090jcS.LIZJ(bufferedSourceSource);
                throw th;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Cannot buffer entire body for content length: ");
        sb.append(jContentLength);
        throw new IOException(StringBuilderCache.release(sb));
    }

    public static ResponseBody create(C1250300iX3 c1250300iX3, byte[] bArr) {
        Buffer buffer = new Buffer();
        buffer.write(bArr);
        return create(c1250300iX3, bArr.length, buffer);
    }

    public static ResponseBody create(C1250300iX3 c1250300iX3, String str) {
        Charset charsetForName;
        Charset charset = C1292090jcS.LIZJ;
        if (c1250300iX3 != null) {
            String str2 = c1250300iX3.LIZIZ;
            if (str2 != null && (charsetForName = Charset.forName(str2)) != null) {
                charset = charsetForName;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c1250300iX3);
                sb.append("; charset=utf-8");
                c1250300iX3 = C1250300iX3.LIZ(StringBuilderCache.release(sb));
            }
        }
        Buffer buffer = new Buffer();
        buffer.writeString(str, charset);
        return create(c1250300iX3, buffer.size(), buffer);
    }

    public static ResponseBody create(final C1250300iX3 c1250300iX3, final long j, final BufferedSource bufferedSource) {
        if (bufferedSource != null) {
            return new ResponseBody() { // from class: X.0jc0
                @Override // com.squareup.okhttp.ResponseBody
                public final long contentLength() {
                    return j;
                }

                @Override // com.squareup.okhttp.ResponseBody
                public final C1250300iX3 contentType() {
                    return c1250300iX3;
                }

                @Override // com.squareup.okhttp.ResponseBody
                public final BufferedSource source() {
                    return bufferedSource;
                }
            };
        }
        throw new NullPointerException("source == null");
    }
}
