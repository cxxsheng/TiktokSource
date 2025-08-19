package com.xiaomi.push;

/* loaded from: classes3.dex */
public class ax {

    /* renamed from: a, reason: collision with other field name */
    public static byte[] f237a;
    public static final String a = System.getProperty("line.separator");

    /* renamed from: a, reason: collision with other field name */
    public static char[] f238a = new char[64];

    static {
        int i = 0;
        char c = 'A';
        int i2 = 0;
        do {
            f238a[i2] = c;
            c = (char) (c + 1);
            i2++;
        } while (c <= 'Z');
        char c2 = 'a';
        do {
            f238a[i2] = c2;
            c2 = (char) (c2 + 1);
            i2++;
        } while (c2 <= 'z');
        char c3 = '0';
        do {
            f238a[i2] = c3;
            c3 = (char) (c3 + 1);
            i2++;
        } while (c3 <= '9');
        char[] cArr = f238a;
        cArr[i2] = '+';
        cArr[i2 + 1] = '/';
        f237a = new byte[128];
        int i3 = 0;
        while (true) {
            byte[] bArr = f237a;
            if (i3 >= bArr.length) {
                break;
            }
            bArr[i3] = -1;
            i3++;
        }
        do {
            f237a[f238a[i]] = (byte) i;
            i++;
        } while (i < 64);
    }

    public static byte[] a(char[] cArr) {
        return a(cArr, 0, cArr.length);
    }

    public static char[] a(byte[] bArr) {
        return a(bArr, 0, bArr.length);
    }

    public static String b(String str) {
        return new String(m1235a(str));
    }

    /* renamed from: a, reason: collision with other method in class */
    public static byte[] m1235a(String str) {
        return a(str.toCharArray());
    }

    public static String a(String str) {
        return new String(a(str.getBytes()));
    }

    public static char[] a(byte[] bArr, int i, int i2) {
        int i3;
        int i4;
        char c;
        int i5 = ((i2 * 4) + 2) / 3;
        char[] cArr = new char[((i2 + 2) / 3) * 4];
        int i6 = i2 + i;
        int i7 = 0;
        while (i < i6) {
            int i8 = i + 1;
            int i9 = bArr[i] & 255;
            if (i8 < i6) {
                i = i8 + 1;
                i3 = bArr[i8] & 255;
            } else {
                i = i8;
                i3 = 0;
            }
            if (i < i6) {
                i4 = bArr[i] & 255;
                i++;
            } else {
                i4 = 0;
            }
            int i10 = i9 >>> 2;
            int i11 = ((i9 & 3) << 4) | (i3 >>> 4);
            int i12 = ((i3 & 15) << 2) | (i4 >>> 6);
            int i13 = i4 & 63;
            int i14 = i7 + 1;
            char[] cArr2 = f238a;
            cArr[i7] = cArr2[i10];
            int i15 = i14 + 1;
            cArr[i14] = cArr2[i11];
            char c2 = '=';
            if (i15 < i5) {
                c = cArr2[i12];
            } else {
                c = '=';
            }
            cArr[i15] = c;
            int i16 = i15 + 1;
            if (i16 < i5) {
                c2 = cArr2[i13];
            }
            cArr[i16] = c2;
            i7 = i16 + 1;
        }
        return cArr;
    }

    public static byte[] a(char[] cArr, int i, int i2) {
        int i3;
        char c;
        char c2;
        if (i2 % 4 != 0) {
            throw new IllegalArgumentException("Length of Base64 encoded input string is not a multiple of 4.");
        }
        while (i2 > 0 && cArr[(i + i2) - 1] == '=') {
            i2--;
        }
        int i4 = (i2 * 3) / 4;
        byte[] bArr = new byte[i4];
        int i5 = i2 + i;
        int i6 = 0;
        while (i < i5) {
            int i7 = i + 1;
            char c3 = cArr[i];
            int i8 = i7 + 1;
            char c4 = cArr[i7];
            if (i8 < i5) {
                i3 = i8 + 1;
                c = cArr[i8];
            } else {
                i3 = i8;
                c = 'A';
            }
            if (i3 < i5) {
                i = i3 + 1;
                c2 = cArr[i3];
            } else {
                c2 = 'A';
                i = i3;
            }
            if (c3 <= 127 && c4 <= 127 && c <= 127 && c2 <= 127) {
                byte[] bArr2 = f237a;
                byte b = bArr2[c3];
                byte b2 = bArr2[c4];
                byte b3 = bArr2[c];
                byte b4 = bArr2[c2];
                if (b >= 0 && b2 >= 0 && b3 >= 0 && b4 >= 0) {
                    int i9 = (b << 2) | (b2 >>> 4);
                    int i10 = ((b2 & 15) << 4) | (b3 >>> 2);
                    int i11 = ((b3 & 3) << 6) | b4;
                    int i12 = i6 + 1;
                    bArr[i6] = (byte) i9;
                    if (i12 < i4) {
                        bArr[i12] = (byte) i10;
                        i12++;
                    }
                    if (i12 < i4) {
                        i6 = i12 + 1;
                        bArr[i12] = (byte) i11;
                    } else {
                        i6 = i12;
                    }
                } else {
                    throw new IllegalArgumentException("Illegal character in Base64 encoded data.");
                }
            } else {
                throw new IllegalArgumentException("Illegal character in Base64 encoded data.");
            }
        }
        return bArr;
    }
}
