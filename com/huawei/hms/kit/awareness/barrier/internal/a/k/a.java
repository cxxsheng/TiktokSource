package com.huawei.hms.kit.awareness.barrier.internal.a.k;

import android.content.Context;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.kit.awareness.b.a.d;
import com.huawei.hms.kit.awareness.barrier.BarrierStatus;
import com.huawei.hms.kit.awareness.barrier.internal.a.c;
import com.huawei.hms.kit.awareness.barrier.internal.b.f;
import com.huawei.hms.kit.awareness.barrier.internal.b.o;
import com.huawei.hms.kit.awareness.barrier.internal.d.l;

/* loaded from: classes43.dex */
public class a extends c {
    public static final Parcelable.Creator<a> CREATOR = new Parcelable.Creator<a>() { // from class: com.huawei.hms.kit.awareness.barrier.internal.a.k.a.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public a createFromParcel(Parcel parcel) {
            return new a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public a[] newArray(int i) {
            return new a[i];
        }
    };

    /* renamed from: m, reason: collision with root package name */
    public o f8194m;
    public o n;
    public l o;

    public a(int i, int i2, String str, String str2) {
        this.f8194m = new o(-1, -1, null, null);
        this.n = new o(-1, -1, null, null);
        this.o = new l(i, i2, str, str2);
    }

    public a(Parcel parcel) {
        super(parcel);
        this.f8194m = new o(-1, -1, null, null);
        this.n = new o(-1, -1, null, null);
        this.o = (l) parcel.readParcelable(l.class.getClassLoader());
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int C() {
        /*
            r8 = this;
            com.huawei.hms.kit.awareness.barrier.internal.d.l r0 = r8.o
            java.lang.String r0 = r0.b()
            boolean r7 = com.huawei.hms.kit.awareness.barrier.internal.f.c.a(r0)
            r1 = 0
            r6 = 1
            if (r7 != 0) goto La7
            com.huawei.hms.kit.awareness.barrier.internal.d.l r0 = r8.o
            java.lang.String r2 = r0.b()
            com.huawei.hms.kit.awareness.barrier.internal.b.o r0 = r8.f8194m
            java.lang.String r0 = r0.e
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto La7
            r5 = 1
        L1f:
            com.huawei.hms.kit.awareness.barrier.internal.d.l r0 = r8.o
            java.lang.String r0 = r0.a()
            boolean r4 = com.huawei.hms.kit.awareness.barrier.internal.f.c.a(r0)
            if (r4 != 0) goto La5
            com.huawei.hms.kit.awareness.barrier.internal.d.l r0 = r8.o
            java.lang.String r2 = r0.a()
            com.huawei.hms.kit.awareness.barrier.internal.b.o r0 = r8.f8194m
            java.lang.String r0 = r0.d
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto La5
            r3 = 1
        L3c:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "barrier tag: "
            r2.append(r0)
            java.lang.String r0 = r8.l()
            r2.append(r0)
            java.lang.String r0 = ", info's ssid: "
            r2.append(r0)
            com.huawei.hms.kit.awareness.barrier.internal.b.o r0 = r8.f8194m
            java.lang.String r0 = r0.e
            r2.append(r0)
            java.lang.String r0 = ", param's ssid: "
            r2.append(r0)
            com.huawei.hms.kit.awareness.barrier.internal.d.l r0 = r8.o
            java.lang.String r0 = r0.b()
            r2.append(r0)
            java.lang.String r0 = ", info's bssid: "
            r2.append(r0)
            com.huawei.hms.kit.awareness.barrier.internal.b.o r0 = r8.f8194m
            java.lang.String r0 = r0.d
            r2.append(r0)
            java.lang.String r0 = ", param's bssid: "
            r2.append(r0)
            com.huawei.hms.kit.awareness.barrier.internal.d.l r0 = r8.o
            java.lang.String r0 = r0.a()
            r2.append(r0)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r0 = "WifiCondition"
            com.huawei.hms.kit.awareness.b.a.c.a(r0, r2, r1)
            r1 = 2
            if (r4 == 0) goto Lab
            if (r7 == 0) goto Lad
            com.huawei.hms.kit.awareness.barrier.internal.b.o r0 = r8.f8194m
            java.lang.String r0 = r0.d
            boolean r0 = com.huawei.hms.kit.awareness.barrier.internal.f.c.a(r0)
            if (r0 == 0) goto Laa
            com.huawei.hms.kit.awareness.barrier.internal.b.o r0 = r8.f8194m
            java.lang.String r0 = r0.e
            boolean r0 = com.huawei.hms.kit.awareness.barrier.internal.f.c.a(r0)
            if (r0 == 0) goto Laa
            return r1
        La5:
            r3 = 0
            goto L3c
        La7:
            r5 = 0
            goto L1f
        Laa:
            return r6
        Lab:
            if (r7 != 0) goto Laf
        Lad:
            if (r5 == 0) goto Lb3
        Laf:
            if (r4 != 0) goto Lb4
            if (r3 != 0) goto Lb4
        Lb3:
            return r1
        Lb4:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.kit.awareness.barrier.internal.a.k.a.C():int");
    }

    private int D() {
        int i = this.f8194m.b;
        if (i == 3 || i == 4) {
            return i;
        }
        return -1;
    }

    private int a(boolean z) {
        if (!z) {
            return 0;
        }
        b(5000L);
        return 1;
    }

    public static a a(int i, int i2, String str, String str2) {
        return new a(i, i2, str, str2);
    }

    private int x() {
        int i = this.o.a;
        if (i == 1 || i == 2) {
            return C() == this.o.a ? 1 : 0;
        }
        if (i == 3 || i == 4) {
            return D() == this.o.a ? 1 : 0;
        }
        return 2;
    }

    private boolean y() {
        int i;
        int i2;
        l lVar = this.o;
        int i3 = lVar.a;
        if ((i3 == 3 || i3 == 4 || (i2 = lVar.b) == 1 || i2 == 2) && this.f8194m.b == this.n.b) {
            return true;
        }
        if (i3 == 1 || i3 == 2 || (i = lVar.b) == 3 || i == 4) {
            o oVar = this.f8194m;
            int i4 = oVar.c;
            o oVar2 = this.n;
            if (i4 == oVar2.c) {
                return d.a(oVar.d, oVar2.d) && d.a(this.f8194m.e, this.n.e);
            }
        }
        if (lVar.b != 4 || m().getPresentStatus() != 1) {
            return false;
        }
        if (this.o.b() == null && this.o.a() == null) {
            return false;
        }
        if (this.o.b() == null || !this.o.b().equals(this.f8194m.e)) {
            return this.o.a() == null || !this.o.a().equals(this.f8194m.d);
        }
        return false;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c
    public int a() {
        o oVar = this.f8194m;
        if (oVar.c == -1 && oVar.b == -1) {
            return 2;
        }
        int i = this.o.b;
        if (i == 0) {
            return x();
        }
        boolean z = false;
        if (i == 1) {
            if (oVar.a() && this.n.b()) {
                z = true;
            }
            return a(z);
        }
        if (i == 2) {
            if (oVar.b() && this.n.a()) {
                z = true;
            }
            return a(z);
        }
        if (i == 3) {
            if (oVar.e() && this.n.f() && C() == 1) {
                z = true;
            }
            return a(z);
        }
        if (i != 4) {
            return 2;
        }
        if (oVar.f() && this.n.e() && C() == 2 && ((com.huawei.hms.kit.awareness.barrier.internal.f.c.a(this.o.b()) || d.a(this.o.b(), this.n.e)) && (com.huawei.hms.kit.awareness.barrier.internal.f.c.a(this.o.a()) || d.a(this.o.a(), this.n.d)))) {
            z = true;
        }
        return a(z);
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c
    public int a(Context context) {
        if (a(context, "android.permission.ACCESS_WIFI_STATE") && a(context, "android.permission.ACCESS_NETWORK_STATE")) {
            return (b(context, "android.permission.ACCESS_WIFI_STATE") && b(context, "android.permission.ACCESS_NETWORK_STATE")) ? 0 : 10106;
        }
        return 10105;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.e.b
    public void a(f fVar) {
        if (fVar instanceof o) {
            this.f8194m = (o) fVar;
            if (!y()) {
                int iS = s();
                this.n = this.f8194m;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("rootConditionCheck check result:");
                sb.append(iS);
                com.huawei.hms.kit.awareness.b.a.c.a("WifiCondition", StringBuilderCache.release(sb), new Object[0]);
                return;
            }
            com.huawei.hms.kit.awareness.b.a.c.b("WifiCondition", "is same status", new Object[0]);
            BarrierStatus barrierStatusM = m();
            if (barrierStatusM instanceof com.huawei.hms.kit.awareness.barrier.internal.d) {
                com.huawei.hms.kit.awareness.barrier.internal.d dVar = (com.huawei.hms.kit.awareness.barrier.internal.d) barrierStatusM;
                dVar.a(dVar.getPresentStatus());
                dVar.a(System.currentTimeMillis());
            }
        }
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c
    public int b(Context context) {
        if (c(context, "android.permission.ACCESS_WIFI_STATE") && c(context, "android.permission.ACCESS_NETWORK_STATE")) {
            return (d(context, "android.permission.ACCESS_WIFI_STATE") && d(context, "android.permission.ACCESS_NETWORK_STATE")) ? 0 : 10106;
        }
        return 10105;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.e.b
    public void b() {
        t();
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c
    public boolean c() {
        return Build.VERSION.SDK_INT >= 24;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c
    public int d() {
        return 12;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c
    public int o() {
        return 10;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.e.b
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public l i() {
        return this.o;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c, com.huawei.hms.kit.awareness.barrier.AwarenessBarrier, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(i(), i);
    }
}
