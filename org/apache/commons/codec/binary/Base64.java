package org.apache.commons.codec.binary;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import org.apache.commons.codec.binary.BaseNCodec;

/* loaded from: classes49.dex */
public class Base64 extends BaseNCodec {
    public final int decodeSize;
    public final byte[] decodeTable;
    public final int encodeSize;
    public final byte[] encodeTable;
    public final byte[] lineSeparator;
    public static final byte[] CHUNK_SEPARATOR = {13, 10};
    public static final byte[] STANDARD_ENCODE_TABLE = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
    public static final byte[] URL_SAFE_ENCODE_TABLE = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};
    public static final byte[] DECODE_TABLE = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, 62, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, 63, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51};

    public Base64() {
        this(0);
    }

    public static byte[] decodeBase64(byte[] bArr) {
        return new Base64().decode(bArr);
    }

    @Override // org.apache.commons.codec.binary.BaseNCodec
    public boolean isInAlphabet(byte b) {
        if (b >= 0) {
            byte[] bArr = this.decodeTable;
            if (b < bArr.length && bArr[b] != -1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public Base64(int i) {
        this(i, CHUNK_SEPARATOR);
    }

    public static byte[] encodeBase64(byte[] bArr) {
        return encodeBase64(bArr, false);
    }

    public Base64(boolean z) {
        this(76, CHUNK_SEPARATOR, z);
    }

    public Base64(int i, byte[] bArr) {
        this(i, bArr, false);
    }

    public static byte[] encodeBase64(byte[] bArr, boolean z) {
        return encodeBase64(bArr, z, false);
    }

    public static byte[] encodeBase64(byte[] bArr, boolean z, boolean z2) {
        return encodeBase64(bArr, z, z2, UserPublishActiveness.INVALID_VALUE);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Base64(int i, byte[] bArr, boolean z) {
        int length;
        byte[] bArr2;
        if (bArr == null) {
            length = 0;
        } else {
            length = bArr.length;
        }
        super(3, 4, i, length);
        this.decodeTable = DECODE_TABLE;
        if (bArr != null) {
            if (!containsAlphabetOrPad(bArr)) {
                if (i > 0) {
                    this.encodeSize = bArr.length + 4;
                    byte[] bArr3 = new byte[bArr.length];
                    this.lineSeparator = bArr3;
                    System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
                } else {
                    this.encodeSize = 4;
                    this.lineSeparator = null;
                }
            } else {
                String strNewStringUtf8 = StringUtils.newStringUtf8(bArr);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("lineSeparator must not contain base64 characters: [");
                sb.append(strNewStringUtf8);
                sb.append("]");
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
        } else {
            this.encodeSize = 4;
            this.lineSeparator = null;
        }
        this.decodeSize = this.encodeSize - 1;
        if (z) {
            bArr2 = URL_SAFE_ENCODE_TABLE;
        } else {
            bArr2 = STANDARD_ENCODE_TABLE;
        }
        this.encodeTable = bArr2;
    }

    public static byte[] encodeBase64(byte[] bArr, boolean z, boolean z2, int i) {
        Base64 base64;
        if (bArr != null && bArr.length != 0) {
            if (z) {
                base64 = new Base64(z2);
            } else {
                base64 = new Base64(0, CHUNK_SEPARATOR, z2);
            }
            long encodedLength = base64.getEncodedLength(bArr);
            if (encodedLength <= i) {
                return base64.encode(bArr);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Input array too big, the output array would be bigger (");
            sb.append(encodedLength);
            sb.append(") than the specified maximum size of ");
            sb.append(i);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        return bArr;
    }

    @Override // org.apache.commons.codec.binary.BaseNCodec
    public void decode(byte[] bArr, int i, int i2, BaseNCodec.Context context) {
        byte b;
        if (context.eof) {
            return;
        }
        if (i2 < 0) {
            context.eof = true;
        } else {
            int i3 = 0;
            while (true) {
                if (i3 >= i2) {
                    break;
                }
                byte[] bArrEnsureBufferSize = ensureBufferSize(this.decodeSize, context);
                int i4 = i + 1;
                byte b2 = bArr[i];
                if (b2 == 61) {
                    context.eof = true;
                    break;
                }
                if (b2 >= 0) {
                    byte[] bArr2 = DECODE_TABLE;
                    if (b2 < bArr2.length && (b = bArr2[b2]) >= 0) {
                        int i5 = (context.modulus + 1) % 4;
                        context.modulus = i5;
                        int i6 = (context.ibitWorkArea << 6) + b;
                        context.ibitWorkArea = i6;
                        if (i5 == 0) {
                            int i7 = context.pos;
                            int i8 = i7 + 1;
                            bArrEnsureBufferSize[i7] = (byte) ((i6 >> 16) & 255);
                            int i9 = i8 + 1;
                            bArrEnsureBufferSize[i8] = (byte) ((i6 >> 8) & 255);
                            context.pos = i9 + 1;
                            bArrEnsureBufferSize[i9] = (byte) (i6 & 255);
                        }
                    }
                }
                i3++;
                i = i4;
            }
        }
        if (context.eof && context.modulus != 0) {
            byte[] bArrEnsureBufferSize2 = ensureBufferSize(this.decodeSize, context);
            int i10 = context.modulus;
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 == 3) {
                        int i11 = context.ibitWorkArea >> 2;
                        context.ibitWorkArea = i11;
                        int i12 = context.pos;
                        int i13 = i12 + 1;
                        bArrEnsureBufferSize2[i12] = (byte) ((i11 >> 8) & 255);
                        context.pos = i13 + 1;
                        bArrEnsureBufferSize2[i13] = (byte) (i11 & 255);
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Impossible modulus ");
                    sb.append(context.modulus);
                    throw new IllegalStateException(StringBuilderCache.release(sb));
                }
                int i14 = context.ibitWorkArea >> 4;
                context.ibitWorkArea = i14;
                int i15 = context.pos;
                context.pos = i15 + 1;
                bArrEnsureBufferSize2[i15] = (byte) (i14 & 255);
            }
        }
    }

    @Override // org.apache.commons.codec.binary.BaseNCodec
    public void encode(byte[] bArr, int i, int i2, BaseNCodec.Context context) {
        if (context.eof) {
            return;
        }
        if (i2 < 0) {
            context.eof = true;
            if (context.modulus == 0 && this.lineLength == 0) {
                return;
            }
            byte[] bArrEnsureBufferSize = ensureBufferSize(this.encodeSize, context);
            int i3 = context.pos;
            int i4 = context.modulus;
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 == 2) {
                        int i5 = i3 + 1;
                        byte[] bArr2 = this.encodeTable;
                        int i6 = context.ibitWorkArea;
                        bArrEnsureBufferSize[i3] = bArr2[(i6 >> 10) & 63];
                        int i7 = i5 + 1;
                        bArrEnsureBufferSize[i5] = bArr2[(i6 >> 4) & 63];
                        int i8 = i7 + 1;
                        context.pos = i8;
                        bArrEnsureBufferSize[i7] = bArr2[(i6 << 2) & 63];
                        if (bArr2 == STANDARD_ENCODE_TABLE) {
                            context.pos = i8 + 1;
                            bArrEnsureBufferSize[i8] = 61;
                        }
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Impossible modulus ");
                        sb.append(context.modulus);
                        throw new IllegalStateException(StringBuilderCache.release(sb));
                    }
                } else {
                    int i9 = i3 + 1;
                    byte[] bArr3 = this.encodeTable;
                    int i10 = context.ibitWorkArea;
                    bArrEnsureBufferSize[i3] = bArr3[(i10 >> 2) & 63];
                    int i11 = i9 + 1;
                    context.pos = i11;
                    bArrEnsureBufferSize[i9] = bArr3[(i10 << 4) & 63];
                    if (bArr3 == STANDARD_ENCODE_TABLE) {
                        int i12 = i11 + 1;
                        bArrEnsureBufferSize[i11] = 61;
                        context.pos = i12 + 1;
                        bArrEnsureBufferSize[i12] = 61;
                    }
                }
            }
            int i13 = context.currentLinePos;
            int i14 = context.pos;
            int i15 = i13 + (i14 - i3);
            context.currentLinePos = i15;
            if (this.lineLength > 0 && i15 > 0) {
                byte[] bArr4 = this.lineSeparator;
                System.arraycopy(bArr4, 0, bArrEnsureBufferSize, i14, bArr4.length);
                context.pos += this.lineSeparator.length;
                return;
            }
            return;
        }
        int i16 = 0;
        while (i16 < i2) {
            byte[] bArrEnsureBufferSize2 = ensureBufferSize(this.encodeSize, context);
            int i17 = (context.modulus + 1) % 3;
            context.modulus = i17;
            int i18 = i + 1;
            int i19 = bArr[i];
            if (i19 < 0) {
                i19 += 256;
            }
            int i20 = (context.ibitWorkArea << 8) + i19;
            context.ibitWorkArea = i20;
            if (i17 == 0) {
                int i21 = context.pos;
                int i22 = i21 + 1;
                byte[] bArr5 = this.encodeTable;
                bArrEnsureBufferSize2[i21] = bArr5[(i20 >> 18) & 63];
                int i23 = i22 + 1;
                bArrEnsureBufferSize2[i22] = bArr5[(i20 >> 12) & 63];
                int i24 = i23 + 1;
                bArrEnsureBufferSize2[i23] = bArr5[(i20 >> 6) & 63];
                int i25 = i24 + 1;
                context.pos = i25;
                bArrEnsureBufferSize2[i24] = bArr5[i20 & 63];
                int i26 = context.currentLinePos + 4;
                context.currentLinePos = i26;
                int i27 = this.lineLength;
                if (i27 > 0 && i27 <= i26) {
                    byte[] bArr6 = this.lineSeparator;
                    System.arraycopy(bArr6, 0, bArrEnsureBufferSize2, i25, bArr6.length);
                    context.pos += this.lineSeparator.length;
                    context.currentLinePos = 0;
                }
            }
            i16++;
            i = i18;
        }
    }
}
