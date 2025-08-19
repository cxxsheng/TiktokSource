package com.huawei.hms.kit.awareness.barrier.internal.a.g;

import android.content.Context;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.ArraySet;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.kit.awareness.b.a.g;
import com.huawei.hms.kit.awareness.barrier.internal.a.c;
import com.huawei.hms.kit.awareness.barrier.internal.d.f;
import com.huawei.hms.kit.awareness.barrier.internal.d.h;
import com.huawei.hms.kit.awareness.barrier.internal.f.d;
import java.util.Set;

/* loaded from: classes43.dex */
public class a extends c {
    public static final Parcelable.Creator<a> CREATOR = new Parcelable.Creator<a>() { // from class: com.huawei.hms.kit.awareness.barrier.internal.a.g.a.1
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
    public Set<String> n;
    public Set<String> o;

    public a(int i, int i2, int i3) {
        this.n = new ArraySet();
        this.o = new ArraySet();
        a(new h(i, i2, i3));
    }

    public a(Parcel parcel) {
        super(parcel);
        this.n = new ArraySet();
        this.o = new ArraySet();
        a((f) parcel.readParcelable(h.class.getClassLoader()));
    }

    public static a a(int i, int i2) {
        return new a(i, i2, -1);
    }

    public static a a(int i, int i2, int i3) {
        return new a(i, i2, i3);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009f  */
    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int a() {
        /*
            r6 = this;
            com.huawei.hms.kit.awareness.barrier.internal.d.h r0 = r6.i()
            int r5 = r0.a()
            r3 = 1
            r4 = 0
            if (r5 == 0) goto L23
            r1 = 5000(0x1388, double:2.4703E-320)
            if (r5 == r3) goto L48
            r0 = 2
            if (r5 == r0) goto L14
            return r4
        L14:
            java.util.Set<java.lang.String> r5 = r6.o
            java.util.Set<java.lang.String> r0 = r6.n
            java.util.Set r0 = com.huawei.hms.kit.awareness.barrier.internal.f.d.a(r5, r0)
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L9f
            goto L56
        L23:
            java.util.Set<java.lang.String> r0 = r6.n
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L35
            com.huawei.hms.kit.awareness.barrier.internal.d.h r0 = r6.i()
            int r0 = r0.c()
            if (r0 == r3) goto L59
        L35:
            java.util.Set<java.lang.String> r0 = r6.n
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L9f
            com.huawei.hms.kit.awareness.barrier.internal.d.h r0 = r6.i()
            int r0 = r0.c()
            if (r0 != 0) goto L9f
            goto L59
        L48:
            java.util.Set<java.lang.String> r5 = r6.n
            java.util.Set<java.lang.String> r0 = r6.o
            java.util.Set r0 = com.huawei.hms.kit.awareness.barrier.internal.f.d.a(r5, r0)
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L9f
        L56:
            r6.b(r1)
        L59:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "-----BluetoothCondition check() end,barrier Tag is: "
            r1.<init>(r0)
            java.lang.String r0 = r6.l()
            r1.append(r0)
            java.lang.String r0 = ",mCurrent bluetooth is:"
            r1.append(r0)
            java.util.Set<java.lang.String> r0 = r6.n
            r1.append(r0)
            java.lang.String r0 = ", mPrevious bluetooth is:"
            r1.append(r0)
            java.util.Set<java.lang.String> r0 = r6.o
            r1.append(r0)
            java.lang.String r0 = ",barrier Type is:"
            r1.append(r0)
            com.huawei.hms.kit.awareness.barrier.internal.d.h r0 = r6.i()
            int r0 = r0.a()
            r1.append(r0)
            java.lang.String r0 = ",checkResult is:"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r2 = r1.toString()
            java.lang.Object[] r1 = new java.lang.Object[r4]
            java.lang.String r0 = "BluetoothCondition"
            com.huawei.hms.kit.awareness.b.a.c.a(r0, r2, r1)
            return r3
        L9f:
            r3 = 0
            goto L59
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.kit.awareness.barrier.internal.a.g.a.a():int");
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c
    public int a(Context context) {
        if (!a(context, "android.permission.BLUETOOTH")) {
            com.huawei.hms.kit.awareness.b.a.c.c("BluetoothCondition", "checkBluetoothPermission() ->  calling BLUETOOTH denied", new Object[0]);
            return 10104;
        }
        if (!g.a() && !b(context, "android.permission.BLUETOOTH")) {
            com.huawei.hms.kit.awareness.b.a.c.c("BluetoothCondition", "checkPermission-> BLUETOOTH denied", new Object[0]);
            return 10104;
        }
        if (g.a() && !b(context, "android.permission.BLUETOOTH_CONNECT")) {
            com.huawei.hms.kit.awareness.b.a.c.c("BluetoothCondition", "checkPermission-> BLUETOOTH_CONNECT denied", new Object[0]);
            return 10104;
        }
        if (!g.a() || a(context, "android.permission.BLUETOOTH_CONNECT")) {
            return 0;
        }
        com.huawei.hms.kit.awareness.b.a.c.c("BluetoothCondition", " checkBluetoothPermission() ->  calling BLUETOOTH_CONNECT denied", new Object[0]);
        return 10104;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.e.b
    public void a(com.huawei.hms.kit.awareness.barrier.internal.b.f fVar) {
        if (fVar instanceof com.huawei.hms.kit.awareness.barrier.internal.b.a) {
            com.huawei.hms.kit.awareness.barrier.internal.b.a aVar = (com.huawei.hms.kit.awareness.barrier.internal.b.a) fVar;
            if (aVar.b()) {
                a(d.a(aVar.a()));
            }
            int iS = s();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("rootConditionCheck check result:");
            sb.append(iS);
            com.huawei.hms.kit.awareness.b.a.c.a("BluetoothCondition", StringBuilderCache.release(sb), new Object[0]);
        }
    }

    public void a(Set<String> set) {
        this.o = this.n;
        this.n = set;
    }

    public boolean a(String str) {
        return this.n.contains(str);
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c
    public int b(Context context) {
        if (!c(context, "android.permission.BLUETOOTH")) {
            com.huawei.hms.kit.awareness.b.a.c.c("BluetoothCondition", "checkPermissionByContext() -> calling BLUETOOTH denied", new Object[0]);
            return 10104;
        }
        if (!com.huawei.hms.kit.awareness.b.a.f.a(context)) {
            return 10104;
        }
        if (!g.a() || c(context, "android.permission.BLUETOOTH_CONNECT")) {
            return 0;
        }
        com.huawei.hms.kit.awareness.b.a.c.c("BluetoothCondition", " checkPermissionByContext() -> BLUETOOTH_CONNECT denied", new Object[0]);
        return 10104;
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
        return 9;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c, com.huawei.hms.kit.awareness.barrier.AwarenessBarrier, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c
    public int o() {
        return 6;
    }

    public Set<String> w() {
        return this.n;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c, com.huawei.hms.kit.awareness.barrier.AwarenessBarrier, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(i(), i);
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.e.b
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public h i() {
        return (h) a(h.class);
    }
}
