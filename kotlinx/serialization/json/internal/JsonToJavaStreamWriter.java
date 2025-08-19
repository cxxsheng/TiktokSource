package kotlinx.serialization.json.internal;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes17.dex */
public final class JsonToJavaStreamWriter implements InternalJsonWriter {
    public final byte[] buffer;
    public char[] charArray;
    public int indexInBuffer;
    public final OutputStream stream;

    private final int rest() {
        return this.buffer.length - this.indexInBuffer;
    }

    private final void flush() throws IOException {
        this.stream.write(this.buffer, 0, this.indexInBuffer);
        this.indexInBuffer = 0;
    }

    @Override // kotlinx.serialization.json.internal.InternalJsonWriter
    public void release() throws IOException {
        flush();
        CharArrayPool.INSTANCE.release(this.charArray);
        ByteArrayPool.INSTANCE.release(this.buffer);
    }

    @Override // kotlinx.serialization.json.internal.InternalJsonWriter
    public void writeChar(char c) throws IOException {
        writeUtf8CodePoint(c);
    }

    @Override // kotlinx.serialization.json.internal.InternalJsonWriter
    public void writeLong(long j) throws IOException {
        write(String.valueOf(j));
    }

    private final void ensure(int i) throws IOException {
        if (this.buffer.length - this.indexInBuffer < i) {
            flush();
        }
    }

    private final void write(int i) {
        byte[] bArr = this.buffer;
        int i2 = this.indexInBuffer;
        this.indexInBuffer = i2 + 1;
        bArr[i2] = (byte) i;
    }

    public JsonToJavaStreamWriter(OutputStream stream) {
        Intrinsics.checkNotNullParameter(stream, "stream");
        this.stream = stream;
        this.buffer = ByteArrayPool.INSTANCE.take();
        this.charArray = CharArrayPool.INSTANCE.take();
    }

    @Override // kotlinx.serialization.json.internal.InternalJsonWriter
    public void write(String text) throws IOException {
        Intrinsics.checkNotNullParameter(text, "text");
        int length = text.length();
        ensureTotalCapacity(0, length);
        text.getChars(0, length, this.charArray, 0);
        writeUtf8(this.charArray, length);
    }

    @Override // kotlinx.serialization.json.internal.InternalJsonWriter
    public void writeQuoted(String text) throws IOException {
        Intrinsics.checkNotNullParameter(text, "text");
        ensureTotalCapacity(0, text.length() + 2);
        char[] cArr = this.charArray;
        cArr[0] = '\"';
        int length = text.length();
        text.getChars(0, length, cArr, 1);
        int i = length + 1;
        for (int i2 = 1; i2 < i; i2++) {
            char c = cArr[i2];
            if (c < StringOpsKt.getESCAPE_MARKERS().length && StringOpsKt.getESCAPE_MARKERS()[c] != 0) {
                appendStringSlowPath(i2, text);
                return;
            }
        }
        cArr[i] = '\"';
        writeUtf8(cArr, length + 2);
        flush();
    }

    private final void writeUtf8CodePoint(int i) throws IOException {
        if (i < 128) {
            if (this.buffer.length - this.indexInBuffer < 1) {
                flush();
            }
            byte[] bArr = this.buffer;
            int i2 = this.indexInBuffer;
            this.indexInBuffer = i2 + 1;
            bArr[i2] = (byte) i;
            return;
        }
        if (i < 2048) {
            if (this.buffer.length - this.indexInBuffer < 2) {
                flush();
            }
            byte[] bArr2 = this.buffer;
            int i3 = this.indexInBuffer;
            int i4 = i3 + 1;
            bArr2[i3] = (byte) ((i >> 6) | 192);
            this.indexInBuffer = i4 + 1;
            bArr2[i4] = (byte) ((i & 63) | 128);
            return;
        }
        if (55296 <= i) {
            if (i < 57344) {
                if (this.buffer.length - this.indexInBuffer < 1) {
                    flush();
                }
                byte[] bArr3 = this.buffer;
                int i5 = this.indexInBuffer;
                this.indexInBuffer = i5 + 1;
                bArr3[i5] = (byte) 63;
                return;
            }
            if (i >= 65536) {
                if (i <= 1114111) {
                    if (this.buffer.length - this.indexInBuffer < 4) {
                        flush();
                    }
                    int i6 = (i >> 18) | ReportExperiment.MASK_REPORT;
                    byte[] bArr4 = this.buffer;
                    int i7 = this.indexInBuffer;
                    int i8 = i7 + 1;
                    bArr4[i7] = (byte) i6;
                    int i9 = i8 + 1;
                    bArr4[i8] = (byte) (((i >> 12) & 63) | 128);
                    int i10 = i9 + 1;
                    bArr4[i9] = (byte) (((i >> 6) & 63) | 128);
                    this.indexInBuffer = i10 + 1;
                    bArr4[i10] = (byte) ((i & 63) | 128);
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Unexpected code point: ");
                sb.append(i);
                throw new JsonEncodingException(StringBuilderCache.release(sb));
            }
        }
        if (this.buffer.length - this.indexInBuffer < 3) {
            flush();
        }
        byte[] bArr5 = this.buffer;
        int i11 = this.indexInBuffer;
        int i12 = i11 + 1;
        bArr5[i11] = (byte) ((i >> 12) | 224);
        int i13 = i12 + 1;
        bArr5[i12] = (byte) (((i >> 6) & 63) | 128);
        this.indexInBuffer = i13 + 1;
        bArr5[i13] = (byte) ((i & 63) | 128);
    }

    private final int ensureTotalCapacity(int i, int i2) {
        int i3 = i2 + i;
        char[] cArr = this.charArray;
        if (cArr.length <= i3) {
            char[] cArrCopyOf = Arrays.copyOf(cArr, RangesKt___RangesKt.coerceAtLeast(i3, i * 2));
            Intrinsics.checkNotNullExpressionValue(cArrCopyOf, "copyOf(...)");
            this.charArray = cArrCopyOf;
        }
        return i;
    }

    private final void appendStringSlowPath(int i, String str) throws IOException {
        byte b;
        int length = str.length();
        for (int i2 = i - 1; i2 < length; i2++) {
            ensureTotalCapacity(i, 2);
            char cCharAt = str.charAt(i2);
            if (cCharAt >= StringOpsKt.getESCAPE_MARKERS().length || (b = StringOpsKt.getESCAPE_MARKERS()[cCharAt]) == 0) {
                int i3 = i + 1;
                this.charArray[i] = cCharAt;
                i = i3;
            } else {
                if (b == 1) {
                    String str2 = StringOpsKt.getESCAPE_STRINGS()[cCharAt];
                    Intrinsics.checkNotNull(str2);
                    ensureTotalCapacity(i, str2.length());
                    str2.getChars(0, str2.length(), this.charArray, i);
                    i += str2.length();
                } else {
                    char[] cArr = this.charArray;
                    cArr[i] = '\\';
                    cArr[i + 1] = (char) b;
                    i += 2;
                }
            }
        }
        ensureTotalCapacity(i, 1);
        char[] cArr2 = this.charArray;
        cArr2[i] = '\"';
        writeUtf8(cArr2, i + 1);
        flush();
    }

    private final void writeUtf8(char[] cArr, int i) throws IOException {
        char c;
        if (i >= 0) {
            if (i <= cArr.length) {
                int i2 = 0;
                while (i2 < i) {
                    char c2 = cArr[i2];
                    if (c2 < 128) {
                        if (this.buffer.length - this.indexInBuffer < 1) {
                            flush();
                        }
                        byte[] bArr = this.buffer;
                        int i3 = this.indexInBuffer;
                        int i4 = i3 + 1;
                        this.indexInBuffer = i4;
                        bArr[i3] = (byte) c2;
                        i2++;
                        int iMin = Math.min(i, (bArr.length - i4) + i2);
                        while (i2 < iMin) {
                            char c3 = cArr[i2];
                            if (c3 < 128) {
                                byte[] bArr2 = this.buffer;
                                int i5 = this.indexInBuffer;
                                this.indexInBuffer = i5 + 1;
                                bArr2[i5] = (byte) c3;
                                i2++;
                            }
                        }
                    } else {
                        if (c2 < 2048) {
                            if (this.buffer.length - this.indexInBuffer < 2) {
                                flush();
                            }
                            byte[] bArr3 = this.buffer;
                            int i6 = this.indexInBuffer;
                            int i7 = i6 + 1;
                            bArr3[i6] = (byte) ((c2 >> 6) | 192);
                            this.indexInBuffer = i7 + 1;
                            bArr3[i7] = (byte) ((c2 & '?') | 128);
                        } else if (c2 >= 55296 && c2 <= 57343) {
                            int i8 = i2 + 1;
                            if (i8 < i) {
                                c = cArr[i8];
                            } else {
                                c = 0;
                            }
                            if (c2 <= 56319 && 56320 <= c && c < 57344) {
                                int i9 = (((c2 & 1023) << 10) | (c & 1023)) + LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP;
                                if (this.buffer.length - this.indexInBuffer < 4) {
                                    flush();
                                }
                                int i10 = (i9 >> 18) | ReportExperiment.MASK_REPORT;
                                byte[] bArr4 = this.buffer;
                                int i11 = this.indexInBuffer;
                                int i12 = i11 + 1;
                                bArr4[i11] = (byte) i10;
                                int i13 = i12 + 1;
                                bArr4[i12] = (byte) (((i9 >> 12) & 63) | 128);
                                int i14 = i13 + 1;
                                bArr4[i13] = (byte) (((i9 >> 6) & 63) | 128);
                                this.indexInBuffer = i14 + 1;
                                bArr4[i14] = (byte) ((i9 & 63) | 128);
                                i2 += 2;
                            } else {
                                if (this.buffer.length - this.indexInBuffer < 1) {
                                    flush();
                                }
                                byte[] bArr5 = this.buffer;
                                int i15 = this.indexInBuffer;
                                this.indexInBuffer = i15 + 1;
                                bArr5[i15] = (byte) 63;
                                i2 = i8;
                            }
                        } else {
                            if (this.buffer.length - this.indexInBuffer < 3) {
                                flush();
                            }
                            byte[] bArr6 = this.buffer;
                            int i16 = this.indexInBuffer;
                            int i17 = i16 + 1;
                            bArr6[i16] = (byte) ((c2 >> '\f') | 224);
                            int i18 = i17 + 1;
                            bArr6[i17] = (byte) (((c2 >> 6) & 63) | 128);
                            this.indexInBuffer = i18 + 1;
                            bArr6[i18] = (byte) ((c2 & '?') | 128);
                        }
                        i2++;
                    }
                }
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("count > string.length: ");
            sb.append(i);
            sb.append(" > ");
            sb.append(cArr.length);
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalArgumentException(strRelease);
        }
        "count < 0".toString();
        throw new IllegalArgumentException("count < 0");
    }
}
