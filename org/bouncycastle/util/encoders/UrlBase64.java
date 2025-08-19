package org.bouncycastle.util.encoders;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.ByteArrayOutputStream;
import java.io.OutputStream;

/* loaded from: classes41.dex */
public class UrlBase64 {
    public static final Encoder encoder = new UrlBase64Encoder();

    public static int decode(String str, OutputStream outputStream) {
        return encoder.decode(str, outputStream);
    }

    public static int decode(byte[] bArr, OutputStream outputStream) {
        return encoder.decode(bArr, 0, bArr.length, outputStream);
    }

    public static byte[] decode(String str) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            encoder.decode(str, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("exception decoding URL safe base64 string: ");
            sb.append(e.getMessage());
            throw new DecoderException(StringBuilderCache.release(sb), e);
        }
    }

    public static byte[] decode(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            encoder.decode(bArr, 0, bArr.length, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("exception decoding URL safe base64 string: ");
            sb.append(e.getMessage());
            throw new DecoderException(StringBuilderCache.release(sb), e);
        }
    }

    public static int encode(byte[] bArr, OutputStream outputStream) {
        return encoder.encode(bArr, 0, bArr.length, outputStream);
    }

    public static byte[] encode(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            encoder.encode(bArr, 0, bArr.length, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("exception encoding URL safe base64 data: ");
            sb.append(e.getMessage());
            throw new EncoderException(StringBuilderCache.release(sb), e);
        }
    }
}
