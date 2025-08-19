package com.umeng.ut.b.a.a;

import java.io.UnsupportedEncodingException;

/* loaded from: classes49.dex */
public class a {
    public static final /* synthetic */ boolean a = true;

    /* renamed from: com.umeng.ut.b.a.a.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0477a {
        public byte[] a;
        public int b;
    }

    public static byte[] b(byte[] bArr, int i) {
        return a(bArr, 0, bArr.length, i);
    }

    public static String a(byte[] bArr, int i) {
        try {
            return new String(b(bArr, i), "US-ASCII");
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }

    public static class b extends AbstractC0477a {
        public static final /* synthetic */ boolean g = true;
        public static final byte[] h = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
        public static final byte[] i = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};
        public int c;
        public final boolean d;
        public final boolean e;
        public final boolean f;
        public final byte[] j;
        public int k;
        public final byte[] l;

        public b(int i2, byte[] bArr) {
            boolean z;
            boolean z2;
            byte[] bArr2;
            int i3;
            this.a = bArr;
            if ((i2 & 1) == 0) {
                z = true;
            } else {
                z = false;
            }
            this.d = z;
            if ((i2 & 2) == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.e = z2;
            this.f = (i2 & 4) != 0;
            if ((i2 & 8) == 0) {
                bArr2 = h;
            } else {
                bArr2 = i;
            }
            this.l = bArr2;
            this.j = new byte[2];
            this.c = 0;
            if (z2) {
                i3 = 19;
            } else {
                i3 = -1;
            }
            this.k = i3;
        }

        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        /* JADX WARN: Removed duplicated region for block: B:19:0x006e  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x00e6  */
        /* JADX WARN: Removed duplicated region for block: B:93:0x00e9 A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean a(byte[] r19, int r20, int r21, boolean r22) {
            /*
                Method dump skipped, instructions count: 508
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.umeng.ut.b.a.a.a.b.a(byte[], int, int, boolean):boolean");
        }
    }

    public static byte[] a(byte[] bArr, int i, int i2, int i3) {
        b bVar = new b(i3, null);
        int i4 = (i2 / 3) * 4;
        int i5 = 2;
        if (bVar.d) {
            if (i2 % 3 > 0) {
                i4 += 4;
            }
        } else {
            int i6 = i2 % 3;
            if (i6 != 1) {
                if (i6 == 2) {
                    i4 += 3;
                }
            } else {
                i4 += 2;
            }
        }
        if (bVar.e && i2 > 0) {
            int i7 = ((i2 - 1) / 57) + 1;
            if (!bVar.f) {
                i5 = 1;
            }
            i4 += i7 * i5;
        }
        bVar.a = new byte[i4];
        bVar.a(bArr, i, i2, true);
        if (!a && bVar.b != i4) {
            throw new AssertionError();
        }
        return bVar.a;
    }
}
