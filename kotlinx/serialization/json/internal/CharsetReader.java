package kotlinx.serialization.json.internal;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class CharsetReader {
    public final ByteBuffer byteBuffer;
    public final Charset charset;
    public final CharsetDecoder decoder;
    public boolean hasLeftoverPotentiallySurrogateChar;
    public final InputStream inputStream;
    public char leftoverChar;

    public final void release() {
        ByteArrayPool8k byteArrayPool8k = ByteArrayPool8k.INSTANCE;
        byte[] bArrArray = this.byteBuffer.array();
        Intrinsics.checkNotNullExpressionValue(bArrArray, "array(...)");
        byteArrayPool8k.release(bArrArray);
    }

    private final int oneShotReadSlowPath() {
        if (this.hasLeftoverPotentiallySurrogateChar) {
            this.hasLeftoverPotentiallySurrogateChar = false;
            return this.leftoverChar;
        }
        char[] cArr = new char[2];
        int i = read(cArr, 0, 2);
        if (i == -1) {
            return -1;
        }
        if (i != 1) {
            if (i == 2) {
                this.leftoverChar = cArr[1];
                this.hasLeftoverPotentiallySurrogateChar = true;
                return cArr[0];
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unreachable state: ");
            sb.append(i);
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalStateException(strRelease);
        }
        return cArr[0];
    }

    private final int fillByteBuffer() {
        int i;
        this.byteBuffer.compact();
        try {
            int iLimit = this.byteBuffer.limit();
            int iPosition = this.byteBuffer.position();
            if (iPosition <= iLimit) {
                i = iLimit - iPosition;
            } else {
                i = 0;
            }
            int i2 = this.inputStream.read(this.byteBuffer.array(), this.byteBuffer.arrayOffset() + iPosition, i);
            if (i2 < 0) {
                return i2;
            }
            ByteBuffer byteBuffer = this.byteBuffer;
            Intrinsics.checkNotNull(byteBuffer, "null cannot be cast to non-null type java.nio.Buffer");
            byteBuffer.position(iPosition + i2);
            this.byteBuffer.flip();
            return this.byteBuffer.remaining();
        } finally {
            this.byteBuffer.flip();
        }
    }

    public CharsetReader(InputStream inputStream, Charset charset) {
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        Intrinsics.checkNotNullParameter(charset, "charset");
        this.inputStream = inputStream;
        this.charset = charset;
        this.decoder = charset.newDecoder().onMalformedInput(CodingErrorAction.REPLACE).onUnmappableCharacter(CodingErrorAction.REPLACE);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(ByteArrayPool8k.INSTANCE.take());
        this.byteBuffer = byteBufferWrap;
        byteBufferWrap.flip();
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x004b, code lost:
    
        r4.decoder.reset();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final int doRead(char[] r5, int r6, int r7) throws java.nio.charset.CharacterCodingException {
        /*
            r4 = this;
            java.nio.CharBuffer r3 = java.nio.CharBuffer.wrap(r5, r6, r7)
            int r0 = r3.position()
            if (r0 == 0) goto Le
            java.nio.CharBuffer r3 = r3.slice()
        Le:
            r2 = 0
        Lf:
            java.nio.charset.CharsetDecoder r1 = r4.decoder
            java.nio.ByteBuffer r0 = r4.byteBuffer
            java.nio.charset.CoderResult r1 = r1.decode(r0, r3, r2)
            boolean r0 = r1.isUnderflow()
            if (r0 == 0) goto L40
            if (r2 != 0) goto L4b
            boolean r0 = r3.hasRemaining()
            if (r0 == 0) goto L50
            int r0 = r4.fillByteBuffer()
            if (r0 >= 0) goto Lf
            int r0 = r3.position()
            if (r0 != 0) goto L39
            java.nio.ByteBuffer r0 = r4.byteBuffer
            boolean r0 = r0.hasRemaining()
            if (r0 == 0) goto L4b
        L39:
            java.nio.charset.CharsetDecoder r0 = r4.decoder
            r0.reset()
            r2 = 1
            goto Lf
        L40:
            boolean r0 = r1.isOverflow()
            if (r0 == 0) goto L58
            r3.position()
            if (r2 == 0) goto L50
        L4b:
            java.nio.charset.CharsetDecoder r0 = r4.decoder
            r0.reset()
        L50:
            int r0 = r3.position()
            if (r0 != 0) goto L5c
            r0 = -1
            return r0
        L58:
            r1.throwException()
            goto Lf
        L5c:
            int r0 = r3.position()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.serialization.json.internal.CharsetReader.doRead(char[], int, int):int");
    }

    public final int read(char[] array, int i, int i2) {
        Intrinsics.checkNotNullParameter(array, "array");
        int i3 = 0;
        if (i2 == 0) {
            return 0;
        }
        if (i >= 0 && i < array.length && i2 >= 0 && i + i2 <= array.length) {
            if (this.hasLeftoverPotentiallySurrogateChar) {
                array[i] = this.leftoverChar;
                i++;
                i2--;
                this.hasLeftoverPotentiallySurrogateChar = false;
                if (i2 == 0) {
                    return 1;
                }
                i3 = 1;
            }
            if (i2 == 1) {
                int iOneShotReadSlowPath = oneShotReadSlowPath();
                if (iOneShotReadSlowPath == -1) {
                    if (i3 == 0) {
                        return -1;
                    }
                    return i3;
                }
                array[i] = (char) iOneShotReadSlowPath;
                return i3 + 1;
            }
            return doRead(array, i, i2) + i3;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unexpected arguments: ");
        sb.append(i);
        sb.append(", ");
        sb.append(i2);
        sb.append(", ");
        sb.append(array.length);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }
}
