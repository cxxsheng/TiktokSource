package com.bytedance.pangle.f.a;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes3.dex */
public final class a {
    public int a;
    public b b;
    public int[] c;
    public boolean i;
    public boolean j;
    public f k;
    public final c l = new c();
    public int d = 0;
    public int e = 1;
    public int f = 2;
    public int g = 3;
    public int h = 4;

    private void c() {
        this.c = null;
        this.a = -1;
    }

    public a() {
        c();
    }

    public final void a() throws IOException {
        if (this.j) {
            this.j = false;
            b bVar = this.b;
            InputStream inputStream = bVar.a;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused) {
                }
                bVar.a((InputStream) null);
            }
            this.k = null;
            this.b = null;
            c cVar = this.l;
            cVar.b = 0;
            cVar.c = 0;
            c();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00b4, code lost:
    
        r11.a = r11.e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0200, code lost:
    
        throw new java.io.IOException("Invalid resource ids size (" + r3 + ").");
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0217, code lost:
    
        throw new java.io.IOException("Invalid chunk type (" + r3 + ").");
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x00ec A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x00d4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00bb A[Catch: IOException -> 0x0226, TryCatch #0 {IOException -> 0x0226, blocks: (B:2:0x0000, B:4:0x0004, B:6:0x0009, B:8:0x0040, B:12:0x0048, B:14:0x004d, B:19:0x005e, B:21:0x0063, B:91:0x0218, B:92:0x021d, B:22:0x0068, B:17:0x0058, B:18:0x005d, B:23:0x0071, B:25:0x0077, B:26:0x007a, B:28:0x007f, B:30:0x0087, B:32:0x0094, B:33:0x009e, B:35:0x00a2, B:37:0x00a8, B:39:0x00ac, B:41:0x00b4, B:44:0x00bb, B:51:0x00d4, B:53:0x00de, B:55:0x00e2, B:87:0x01ea, B:88:0x0200, B:63:0x00fb, B:64:0x0100, B:68:0x0116, B:70:0x0126, B:72:0x012e, B:74:0x0143, B:75:0x016c, B:77:0x0171, B:78:0x017a, B:81:0x018a, B:82:0x019c, B:83:0x01b1, B:85:0x01c3, B:86:0x01c6, B:89:0x0201, B:90:0x0217, B:47:0x00c3, B:42:0x00b8, B:93:0x021e, B:94:0x0225), top: B:98:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c3 A[Catch: IOException -> 0x0226, TryCatch #0 {IOException -> 0x0226, blocks: (B:2:0x0000, B:4:0x0004, B:6:0x0009, B:8:0x0040, B:12:0x0048, B:14:0x004d, B:19:0x005e, B:21:0x0063, B:91:0x0218, B:92:0x021d, B:22:0x0068, B:17:0x0058, B:18:0x005d, B:23:0x0071, B:25:0x0077, B:26:0x007a, B:28:0x007f, B:30:0x0087, B:32:0x0094, B:33:0x009e, B:35:0x00a2, B:37:0x00a8, B:39:0x00ac, B:41:0x00b4, B:44:0x00bb, B:51:0x00d4, B:53:0x00de, B:55:0x00e2, B:87:0x01ea, B:88:0x0200, B:63:0x00fb, B:64:0x0100, B:68:0x0116, B:70:0x0126, B:72:0x012e, B:74:0x0143, B:75:0x016c, B:77:0x0171, B:78:0x017a, B:81:0x018a, B:82:0x019c, B:83:0x01b1, B:85:0x01c3, B:86:0x01c6, B:89:0x0201, B:90:0x0217, B:47:0x00c3, B:42:0x00b8, B:93:0x021e, B:94:0x0225), top: B:98:0x0000 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int b() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 566
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.pangle.f.a.a.b():int");
    }

    public final int b(int i) {
        return this.c[e(i) + 3];
    }

    public final int c(int i) {
        return this.c[e(i) + 4];
    }

    public final String a(int i) {
        int i2 = this.c[e(i) + 1];
        if (i2 == -1) {
            return "";
        }
        return this.k.a(i2);
    }

    public final String d(int i) {
        int iE = e(i);
        int[] iArr = this.c;
        if (iArr[iE + 3] == 3) {
            return this.k.a(iArr[iE + 2]);
        }
        return "";
    }

    private int e(int i) {
        if (this.a == 2) {
            int i2 = i * 5;
            if (i2 < this.c.length) {
                return i2;
            }
            throw new IndexOutOfBoundsException("Invalid attribute index (" + i + ").");
        }
        throw new IndexOutOfBoundsException("Current event is not START_TAG.");
    }
}
