package com.bytedance.pangle.res.a;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import java.util.HashMap;

/* loaded from: classes41.dex */
public final class b {
    public g c;
    public final h i;
    public final byte[] j;
    public int[] l;
    public boolean n;
    public int o;
    public int[] p;
    public int q;
    public HashMap<Integer, Integer> a = new HashMap<>();
    public boolean b = false;
    public boolean k = false;

    /* renamed from: m, reason: collision with root package name */
    public final a f8097m = new a();
    public int d = 0;
    public int e = 1;
    public int f = 2;
    public int g = 3;
    public int h = 4;

    private void c() {
        this.o = -1;
        this.p = null;
        this.q = -1;
    }

    public static final class a {
        public int[] a = new int[32];
        public int b;
        public int c;

        public final void a() {
            b();
            int i = this.b;
            int[] iArr = this.a;
            iArr[i] = 0;
            iArr[i + 1] = 0;
            this.b = i + 2;
            this.c++;
        }

        public final void b() {
            int[] iArr = this.a;
            int length = iArr.length;
            int i = this.b;
            int i2 = length - i;
            if (i2 > 2) {
                return;
            }
            int[] iArr2 = new int[(iArr.length + i2) * 2];
            System.arraycopy(iArr, 0, iArr2, 0, i);
            this.a = iArr2;
        }
    }

    public final void a() {
        if (!this.k) {
            return;
        }
        this.k = false;
        this.c = null;
        this.l = null;
        a aVar = this.f8097m;
        aVar.b = 0;
        aVar.c = 0;
        c();
    }

    public final int b() throws IOException {
        if (this.c != null) {
            try {
                d();
                return this.o;
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.pan24.res28.a.b", "b", "java/io/IOException", ProfileManager.VERSION);
                a();
                throw e;
            }
        }
        throw new RuntimeException("Parser is not opened.");
    }

    /* JADX WARN: Code restructure failed: missing block: B:108:0x028f, code lost:
    
        throw new java.io.IOException("Invalid chunk type (" + r5 + ").");
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008c, code lost:
    
        r15.o = r15.e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0090, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01b6, code lost:
    
        throw new java.io.IOException("Invalid resource ids size (" + r5 + ").");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void d() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 656
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.pangle.res.a.b.d():void");
    }

    public b(byte[] bArr, h hVar) {
        this.i = hVar;
        this.j = bArr;
        c();
    }
}
