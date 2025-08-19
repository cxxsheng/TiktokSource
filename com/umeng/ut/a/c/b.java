package com.umeng.ut.a.c;

/* loaded from: classes49.dex */
public class b {

    public static class a {
        public int[] a;
        public int b;
        public int c;

        public a() {
            this.a = new int[256];
        }
    }

    public static byte[] a(byte[] bArr) {
        a aVarA;
        if (bArr != null && (aVarA = a("QrMgt8GGYI6T52ZY5AnhtxkLzb8egpFn3j5JELI8H6wtACbUnZ5cc3aYTsTRbmkAkRJeYbtx92LPBWm7nBO9UIl7y5i5MQNmUZNf5QENurR5tGyo7yJ2G0MBjWvy6iAtlAbacKP0SwOUeUWx5dsBdyhxa7Id1APtybSdDgicBDuNjI0mlZFUzZSS9dmN8lBD0WTVOMz0pRZbR3cysomRXOO1ghqjJdTcyDIxzpNAEszN8RMGjrzyU7Hjbmwi6YNK")) != null) {
            return a(bArr, aVarA);
        }
        return null;
    }

    public static a a(String str) {
        if (str == null) {
            return null;
        }
        a aVar = new a();
        int i = 0;
        int i2 = 0;
        do {
            aVar.a[i2] = i2;
            i2++;
        } while (i2 < 256);
        aVar.b = 0;
        aVar.c = 0;
        int length = 0;
        int i3 = 0;
        do {
            try {
                char cCharAt = str.charAt(length);
                int[] iArr = aVar.a;
                int i4 = iArr[i];
                i3 = ((cCharAt + i4) + i3) % 256;
                iArr[i] = iArr[i3];
                iArr[i3] = i4;
                length = (length + 1) % str.length();
                i++;
            } catch (Exception unused) {
                return null;
            }
        } while (i < 256);
        return aVar;
    }

    public static byte[] a(byte[] bArr, a aVar) {
        if (bArr != null && aVar != null) {
            int i = aVar.b;
            int i2 = aVar.c;
            for (int i3 = 0; i3 < bArr.length; i3++) {
                i = (i + 1) % 256;
                int[] iArr = aVar.a;
                int i4 = iArr[i];
                i2 = (i2 + i4) % 256;
                iArr[i] = iArr[i2];
                iArr[i2] = i4;
                int i5 = (iArr[i] + i4) % 256;
                bArr[i3] = (byte) (iArr[i5] ^ bArr[i3]);
            }
            aVar.b = i;
            aVar.c = i2;
            return bArr;
        }
        return null;
    }
}
