package kotlin.io;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class LineReader {
    public static final LineReader INSTANCE = new LineReader();
    public static final ByteBuffer byteBuf;
    public static final byte[] bytes;
    public static final CharBuffer charBuf;
    public static final char[] chars;
    public static CharsetDecoder decoder;
    public static boolean directEOL;
    public static final StringBuilder sb;

    private final int compactBytes() {
        ByteBuffer byteBuffer = byteBuf;
        byteBuffer.compact();
        int iPosition = byteBuffer.position();
        byteBuffer.position(0);
        return iPosition;
    }

    private final void trimStringBuilder() {
        StringBuilder sb2 = sb;
        sb2.setLength(32);
        sb2.trimToSize();
    }

    private final void resetAll() {
        CharsetDecoder charsetDecoder = decoder;
        if (charsetDecoder == null) {
            Intrinsics.throwUninitializedPropertyAccessException("decoder");
            charsetDecoder = null;
        }
        charsetDecoder.reset();
        byteBuf.position(0);
        sb.setLength(0);
    }

    static {
        byte[] bArr = new byte[32];
        bytes = bArr;
        char[] cArr = new char[32];
        chars = cArr;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        Intrinsics.checkNotNullExpressionValue(byteBufferWrap, "wrap(...)");
        byteBuf = byteBufferWrap;
        CharBuffer charBufferWrap = CharBuffer.wrap(cArr);
        Intrinsics.checkNotNullExpressionValue(charBufferWrap, "wrap(...)");
        charBuf = charBufferWrap;
        sb = new StringBuilder();
    }

    private final void updateCharset(Charset charset) {
        CharsetDecoder charsetDecoderNewDecoder = charset.newDecoder();
        Intrinsics.checkNotNullExpressionValue(charsetDecoderNewDecoder, "newDecoder(...)");
        decoder = charsetDecoderNewDecoder;
        ByteBuffer byteBuffer = byteBuf;
        byteBuffer.clear();
        CharBuffer charBuffer = charBuf;
        charBuffer.clear();
        byteBuffer.put((byte) 10);
        byteBuffer.flip();
        CharsetDecoder charsetDecoder = decoder;
        if (charsetDecoder == null) {
            Intrinsics.throwUninitializedPropertyAccessException("decoder");
            charsetDecoder = null;
        }
        boolean z = false;
        charsetDecoder.decode(byteBuffer, charBuffer, false);
        if (charBuffer.position() == 1 && charBuffer.get(0) == '\n') {
            z = true;
        }
        directEOL = z;
        resetAll();
    }

    private final int decode(boolean z) throws CharacterCodingException {
        while (true) {
            CharsetDecoder charsetDecoder = decoder;
            if (charsetDecoder == null) {
                Intrinsics.throwUninitializedPropertyAccessException("decoder");
                charsetDecoder = null;
            }
            ByteBuffer byteBuffer = byteBuf;
            CharBuffer charBuffer = charBuf;
            CoderResult coderResultDecode = charsetDecoder.decode(byteBuffer, charBuffer, z);
            Intrinsics.checkNotNullExpressionValue(coderResultDecode, "decode(...)");
            if (coderResultDecode.isError()) {
                resetAll();
                coderResultDecode.throwException();
            }
            int iPosition = charBuffer.position();
            if (!coderResultDecode.isOverflow()) {
                return iPosition;
            }
            StringBuilder sb2 = sb;
            char[] cArr = chars;
            int i = iPosition - 1;
            sb2.append(cArr, 0, i);
            charBuffer.position(0);
            charBuffer.limit(32);
            charBuffer.put(cArr[i]);
        }
    }

    private final int decodeEndOfInput(int i, int i2) throws CharacterCodingException {
        ByteBuffer byteBuffer = byteBuf;
        byteBuffer.limit(i);
        charBuf.position(i2);
        int iDecode = decode(true);
        CharsetDecoder charsetDecoder = decoder;
        if (charsetDecoder == null) {
            Intrinsics.throwUninitializedPropertyAccessException("decoder");
            charsetDecoder = null;
        }
        charsetDecoder.reset();
        byteBuffer.position(0);
        return iDecode;
    }

    public final synchronized String readLine(InputStream inputStream, Charset charset) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        Intrinsics.checkNotNullParameter(charset, "charset");
        CharsetDecoder charsetDecoder = decoder;
        if (charsetDecoder == null || !Intrinsics.areEqual(charsetDecoder.charset(), charset)) {
            updateCharset(charset);
        }
        int iCompactBytes = 0;
        int iDecodeEndOfInput = 0;
        while (true) {
            int i = inputStream.read();
            z = true;
            if (i != -1) {
                int i2 = iCompactBytes + 1;
                bytes[iCompactBytes] = (byte) i;
                if (i != 10 && i2 != 32 && directEOL) {
                    iCompactBytes = i2;
                } else {
                    ByteBuffer byteBuffer = byteBuf;
                    byteBuffer.limit(i2);
                    charBuf.position(iDecodeEndOfInput);
                    iDecodeEndOfInput = decode(false);
                    if (iDecodeEndOfInput > 0 && chars[iDecodeEndOfInput - 1] == '\n') {
                        byteBuffer.position(0);
                        break;
                    }
                    iCompactBytes = compactBytes();
                }
            } else {
                if (sb.length() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2 && iCompactBytes == 0 && iDecodeEndOfInput == 0) {
                    return null;
                }
                iDecodeEndOfInput = decodeEndOfInput(iCompactBytes, iDecodeEndOfInput);
            }
        }
        if (iDecodeEndOfInput > 0) {
            char[] cArr = chars;
            if (cArr[iDecodeEndOfInput - 1] == '\n' && iDecodeEndOfInput - 1 > 0 && cArr[iDecodeEndOfInput - 1] == '\r') {
                iDecodeEndOfInput--;
            }
        }
        StringBuilder sb2 = sb;
        if (sb2.length() != 0) {
            z = false;
        }
        if (z) {
            return new String(chars, 0, iDecodeEndOfInput);
        }
        sb2.append(chars, 0, iDecodeEndOfInput);
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (sb2.length() > 32) {
            trimStringBuilder();
        }
        sb2.setLength(0);
        return string;
    }
}
