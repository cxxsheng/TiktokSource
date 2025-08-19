package com.google.common.io;

import X.C1GI0;
import X.C2334081GHz;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.base.Preconditions;
import com.google.common.io.BaseEncoding;
import java.io.IOException;

/* loaded from: classes47.dex */
public abstract class BaseEncoding {
    public static final C2334081GHz LIZ;
    public static final C2334081GHz LIZIZ;

    public abstract int LIZ(byte[] bArr, CharSequence charSequence);

    public abstract void LIZIZ(byte[] bArr, Appendable appendable, int i);

    public abstract int LIZJ(int i);

    public abstract int LIZLLL(int i);

    public static BaseEncoding base64() {
        return LIZ;
    }

    public static BaseEncoding base64Url() {
        return LIZIZ;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.1GHz] */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.1GHz] */
    static {
        final char c = '=';
        final String str = "base64()";
        final String str2 = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/";
        LIZ = new C1GI0(str, str2, c) { // from class: X.1GHz
            @Override // X.C1GI0, com.google.common.io.BaseEncoding
            public final int LIZ(byte[] bArr, CharSequence charSequence) throws BaseEncoding.DecodingException {
                Preconditions.checkNotNull(bArr);
                CharSequence charSequenceLJ = LJ(charSequence);
                C1GI1 c1gi1 = this.LIZJ;
                if (c1gi1.LJII[charSequenceLJ.length() % c1gi1.LJ]) {
                    int i = 0;
                    int i2 = 0;
                    while (i < charSequenceLJ.length()) {
                        int i3 = i + 1;
                        int iLIZ = this.LIZJ.LIZ(charSequenceLJ.charAt(i)) << 18;
                        i = i3 + 1;
                        int iLIZ2 = iLIZ | (this.LIZJ.LIZ(charSequenceLJ.charAt(i3)) << 12);
                        int i4 = i2 + 1;
                        bArr[i2] = (byte) (iLIZ2 >>> 16);
                        if (i < charSequenceLJ.length()) {
                            int i5 = i + 1;
                            int iLIZ3 = iLIZ2 | (this.LIZJ.LIZ(charSequenceLJ.charAt(i)) << 6);
                            i2 = i4 + 1;
                            bArr[i4] = (byte) ((iLIZ3 >>> 8) & 255);
                            if (i5 < charSequenceLJ.length()) {
                                i = i5 + 1;
                                i4 = i2 + 1;
                                bArr[i2] = (byte) ((iLIZ3 | this.LIZJ.LIZ(charSequenceLJ.charAt(i5))) & 255);
                            } else {
                                i = i5;
                            }
                        }
                        i2 = i4;
                    }
                    return i2;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Invalid input length ");
                sb.append(charSequenceLJ.length());
                throw new BaseEncoding.DecodingException(StringBuilderCache.release(sb));
            }

            {
                boolean z;
                C1GI1 c1gi1 = new C1GI1(str, str2.toCharArray());
                super(c1gi1, c);
                if (c1gi1.LIZIZ.length == 64) {
                    z = true;
                } else {
                    z = false;
                }
                Preconditions.checkArgument(z);
            }

            @Override // X.C1GI0, com.google.common.io.BaseEncoding
            public final void LIZIZ(byte[] bArr, Appendable appendable, int i) {
                Preconditions.checkNotNull(appendable);
                int i2 = 0;
                Preconditions.checkPositionIndexes(0, i, bArr.length);
                while (i >= 3) {
                    int i3 = i2 + 1;
                    int i4 = i3 + 1;
                    int i5 = ((bArr[i2] & 255) << 16) | ((bArr[i3] & 255) << 8);
                    i2 = i4 + 1;
                    int i6 = i5 | (bArr[i4] & 255);
                    StringBuilder sb = (StringBuilder) appendable;
                    sb.append(this.LIZJ.LIZIZ[i6 >>> 18]);
                    sb.append(this.LIZJ.LIZIZ[(i6 >>> 12) & 63]);
                    sb.append(this.LIZJ.LIZIZ[(i6 >>> 6) & 63]);
                    sb.append(this.LIZJ.LIZIZ[i6 & 63]);
                    i -= 3;
                }
                if (i2 < i) {
                    LJFF(bArr, appendable, i2, i - i2);
                }
            }
        };
        final String str3 = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_";
        final String str4 = "base64Url()";
        LIZIZ = new C1GI0(str4, str3, c) { // from class: X.1GHz
            @Override // X.C1GI0, com.google.common.io.BaseEncoding
            public final int LIZ(byte[] bArr, CharSequence charSequence) throws BaseEncoding.DecodingException {
                Preconditions.checkNotNull(bArr);
                CharSequence charSequenceLJ = LJ(charSequence);
                C1GI1 c1gi1 = this.LIZJ;
                if (c1gi1.LJII[charSequenceLJ.length() % c1gi1.LJ]) {
                    int i = 0;
                    int i2 = 0;
                    while (i < charSequenceLJ.length()) {
                        int i3 = i + 1;
                        int iLIZ = this.LIZJ.LIZ(charSequenceLJ.charAt(i)) << 18;
                        i = i3 + 1;
                        int iLIZ2 = iLIZ | (this.LIZJ.LIZ(charSequenceLJ.charAt(i3)) << 12);
                        int i4 = i2 + 1;
                        bArr[i2] = (byte) (iLIZ2 >>> 16);
                        if (i < charSequenceLJ.length()) {
                            int i5 = i + 1;
                            int iLIZ3 = iLIZ2 | (this.LIZJ.LIZ(charSequenceLJ.charAt(i)) << 6);
                            i2 = i4 + 1;
                            bArr[i4] = (byte) ((iLIZ3 >>> 8) & 255);
                            if (i5 < charSequenceLJ.length()) {
                                i = i5 + 1;
                                i4 = i2 + 1;
                                bArr[i2] = (byte) ((iLIZ3 | this.LIZJ.LIZ(charSequenceLJ.charAt(i5))) & 255);
                            } else {
                                i = i5;
                            }
                        }
                        i2 = i4;
                    }
                    return i2;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Invalid input length ");
                sb.append(charSequenceLJ.length());
                throw new BaseEncoding.DecodingException(StringBuilderCache.release(sb));
            }

            {
                boolean z;
                C1GI1 c1gi1 = new C1GI1(str4, str3.toCharArray());
                super(c1gi1, c);
                if (c1gi1.LIZIZ.length == 64) {
                    z = true;
                } else {
                    z = false;
                }
                Preconditions.checkArgument(z);
            }

            @Override // X.C1GI0, com.google.common.io.BaseEncoding
            public final void LIZIZ(byte[] bArr, Appendable appendable, int i) {
                Preconditions.checkNotNull(appendable);
                int i2 = 0;
                Preconditions.checkPositionIndexes(0, i, bArr.length);
                while (i >= 3) {
                    int i3 = i2 + 1;
                    int i4 = i3 + 1;
                    int i5 = ((bArr[i2] & 255) << 16) | ((bArr[i3] & 255) << 8);
                    i2 = i4 + 1;
                    int i6 = i5 | (bArr[i4] & 255);
                    StringBuilder sb = (StringBuilder) appendable;
                    sb.append(this.LIZJ.LIZIZ[i6 >>> 18]);
                    sb.append(this.LIZJ.LIZIZ[(i6 >>> 12) & 63]);
                    sb.append(this.LIZJ.LIZIZ[(i6 >>> 6) & 63]);
                    sb.append(this.LIZJ.LIZIZ[i6 & 63]);
                    i -= 3;
                }
                if (i2 < i) {
                    LJFF(bArr, appendable, i2, i - i2);
                }
            }
        };
        new C1GI0("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567", '=');
        new C1GI0("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV", '=');
        new C1GI0() { // from class: X.1GHy
            public final char[] LJ;

            {
                boolean z;
                C1GI1 c1gi1 = new C1GI1("base16()", "0123456789ABCDEF".toCharArray());
                this.LJ = new char[512];
                int i = 0;
                if (c1gi1.LIZIZ.length == 16) {
                    z = true;
                } else {
                    z = false;
                }
                Preconditions.checkArgument(z);
                do {
                    char[] cArr = this.LJ;
                    char[] cArr2 = c1gi1.LIZIZ;
                    cArr[i] = cArr2[i >>> 4];
                    cArr[i | 256] = cArr2[i & 15];
                    i++;
                } while (i < 256);
            }

            @Override // X.C1GI0, com.google.common.io.BaseEncoding
            public final int LIZ(byte[] bArr, CharSequence charSequence) throws BaseEncoding.DecodingException {
                Preconditions.checkNotNull(bArr);
                if (charSequence.length() % 2 != 1) {
                    int i = 0;
                    int i2 = 0;
                    while (i < charSequence.length()) {
                        bArr[i2] = (byte) ((this.LIZJ.LIZ(charSequence.charAt(i)) << 4) | this.LIZJ.LIZ(charSequence.charAt(i + 1)));
                        i += 2;
                        i2++;
                    }
                    return i2;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Invalid input length ");
                sb.append(charSequence.length());
                throw new BaseEncoding.DecodingException(StringBuilderCache.release(sb));
            }

            @Override // X.C1GI0, com.google.common.io.BaseEncoding
            public final void LIZIZ(byte[] bArr, Appendable appendable, int i) {
                Preconditions.checkNotNull(appendable);
                Preconditions.checkPositionIndexes(0, i, bArr.length);
                for (int i2 = 0; i2 < i; i2++) {
                    int i3 = bArr[i2] & 255;
                    StringBuilder sb = (StringBuilder) appendable;
                    sb.append(this.LJ[i3]);
                    sb.append(this.LJ[i3 | 256]);
                }
            }
        };
    }

    public static final class DecodingException extends IOException {
        public DecodingException(String str) {
            super(str);
        }

        public DecodingException(Throwable th) {
            super(th);
        }
    }

    public CharSequence LJ(CharSequence charSequence) {
        Preconditions.checkNotNull(charSequence);
        return charSequence;
    }

    public String encode(byte[] bArr) {
        int length = bArr.length;
        Preconditions.checkPositionIndexes(0, length, bArr.length);
        StringBuilder sb = new StringBuilder(LIZLLL(length));
        try {
            LIZIZ(bArr, sb, length);
            return sb.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    public final byte[] decode(CharSequence charSequence) {
        try {
            CharSequence charSequenceLJ = LJ(charSequence);
            int iLIZJ = LIZJ(charSequenceLJ.length());
            byte[] bArr = new byte[iLIZJ];
            int iLIZ = LIZ(bArr, charSequenceLJ);
            if (iLIZ != iLIZJ) {
                byte[] bArr2 = new byte[iLIZ];
                System.arraycopy(bArr, 0, bArr2, 0, iLIZ);
                return bArr2;
            }
            return bArr;
        } catch (DecodingException e) {
            throw new IllegalArgumentException(e);
        }
    }
}
