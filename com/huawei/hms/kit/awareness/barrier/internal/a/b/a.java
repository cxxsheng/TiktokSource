package com.huawei.hms.kit.awareness.barrier.internal.a.b;

import android.content.Context;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.kit.awareness.barrier.internal.a.c;
import com.huawei.hms.kit.awareness.barrier.internal.b.d;
import com.huawei.hms.kit.awareness.barrier.internal.d.f;

/* loaded from: classes43.dex */
public class a extends c {
    public static final Parcelable.Creator<a> CREATOR = new Parcelable.Creator<a>() { // from class: com.huawei.hms.kit.awareness.barrier.internal.a.b.a.1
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
    public final int n;
    public int o;
    public int p;

    public a(int i, int[] iArr) {
        a(new com.huawei.hms.kit.awareness.barrier.internal.d.c(iArr));
        this.n = i;
        this.o = 2;
        this.p = 2;
    }

    public a(Parcel parcel) {
        super(parcel);
        a((f) parcel.readParcelable(com.huawei.hms.kit.awareness.barrier.internal.d.c.class.getClassLoader()));
        this.n = parcel.readInt();
        this.o = 2;
        this.p = 2;
    }

    public static a a(int i, int... iArr) {
        if (com.huawei.hms.kit.awareness.barrier.internal.d.c.a(iArr) && com.huawei.hms.kit.awareness.barrier.internal.type.c.a(i)) {
            return new a(i, iArr);
        }
        com.huawei.hms.kit.awareness.b.a.c.d("BehaviorCondition", "Invalid parameter.", new Object[0]);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean x() {
        /*
            r2 = this;
            int r1 = r2.o
            int r0 = r2.p
            if (r1 == r0) goto Lc
            r0 = 1
            if (r1 != r0) goto Lc
        L9:
            r2.p = r1
            return r0
        Lc:
            r0 = 0
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.kit.awareness.barrier.internal.a.b.a.x():boolean");
    }

    private boolean y() {
        int i = this.o;
        boolean z = i != this.p && i == 0;
        this.p = i;
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004f  */
    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int a() {
        /*
            r8 = this;
            int r0 = r8.n
            r2 = 5000(0x1388, double:2.4703E-320)
            r7 = 4
            r4 = 3
            r6 = 1
            r5 = 0
            r1 = 2
            if (r0 == r1) goto L44
            if (r0 == r4) goto L3d
            if (r0 == r7) goto L3a
            r3 = 2
        L10:
            java.lang.Object[] r2 = new java.lang.Object[r7]
            int r0 = r8.n
            java.lang.String r0 = com.huawei.hms.kit.awareness.barrier.internal.type.c.b(r0)
            r2[r5] = r0
            com.huawei.hms.kit.awareness.barrier.internal.d.c r0 = r8.i()
            java.lang.String r0 = r0.toString()
            r2[r6] = r0
            int r0 = r8.o
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2[r1] = r0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r2[r4] = r0
            java.lang.String r1 = "BehaviorCondition"
            java.lang.String r0 = "TransitionType:{0}; {1}; mState:{2}; check result:{3}"
            com.huawei.hms.kit.awareness.b.a.c.a(r1, r0, r2)
            return r3
        L3a:
            int r3 = r8.o
            goto L10
        L3d:
            boolean r0 = r8.y()
            if (r0 == 0) goto L4f
            goto L4a
        L44:
            boolean r0 = r8.x()
            if (r0 == 0) goto L4f
        L4a:
            r8.b(r2)
            r3 = 1
            goto L10
        L4f:
            r3 = 0
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.kit.awareness.barrier.internal.a.b.a.a():int");
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c
    public int a(Context context) {
        return Build.VERSION.SDK_INT <= 28 ? a(context, "com.huawei.hms.permission.ACTIVITY_RECOGNITION") ? 0 : 10103 : a(context, "android.permission.ACTIVITY_RECOGNITION") ? 0 : 10103;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.e.b
    public void a(com.huawei.hms.kit.awareness.barrier.internal.b.f fVar) {
        if (fVar instanceof d) {
            this.o = ((d) fVar).a();
            s();
        }
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c
    public int b(Context context) {
        return Build.VERSION.SDK_INT <= 28 ? c(context, "com.huawei.hms.permission.ACTIVITY_RECOGNITION") ? 0 : 10103 : c(context, "android.permission.ACTIVITY_RECOGNITION") ? 0 : 10103;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.e.b
    public void b() {
        t();
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c, com.huawei.hms.kit.awareness.barrier.internal.e.b
    public void b(com.huawei.hms.kit.awareness.barrier.internal.b.f fVar) {
        if (fVar instanceof d) {
            int iA = ((d) fVar).a();
            this.o = iA;
            this.p = iA;
        }
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c
    public boolean c() {
        return Build.VERSION.SDK_INT >= 28;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c
    public int d() {
        return 3;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c, com.huawei.hms.kit.awareness.barrier.AwarenessBarrier, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c
    public boolean j() {
        return i().g() && com.huawei.hms.kit.awareness.barrier.internal.type.c.a(this.n);
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c
    public int o() {
        return 9;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.e.b
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public final com.huawei.hms.kit.awareness.barrier.internal.d.c i() {
        return (com.huawei.hms.kit.awareness.barrier.internal.d.c) a(com.huawei.hms.kit.awareness.barrier.internal.d.c.class);
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c, com.huawei.hms.kit.awareness.barrier.AwarenessBarrier, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(i(), i);
        parcel.writeInt(this.n);
    }
}
