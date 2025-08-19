package com.huawei.hms.kit.awareness.barrier.internal.a.j;

import android.content.Context;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.kit.awareness.barrier.internal.a.c;
import com.huawei.hms.kit.awareness.barrier.internal.b.n;
import com.huawei.hms.kit.awareness.barrier.internal.d.f;
import com.huawei.hms.kit.awareness.barrier.internal.d.k;

/* loaded from: classes43.dex */
public class a extends c {
    public static final Parcelable.Creator<a> CREATOR = new Parcelable.Creator<a>() { // from class: com.huawei.hms.kit.awareness.barrier.internal.a.j.a.1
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
    public n f8193m;
    public n n;

    public a(int i, int i2) {
        this.f8193m = new n(-1);
        this.n = new n(-1);
        a(new k(i, i2));
    }

    public a(Parcel parcel) {
        super(parcel);
        a((f) parcel.readParcelable(k.class.getClassLoader()));
        this.f8193m = new n(-1);
        this.n = new n(-1);
    }

    private int C() {
        int i;
        if (this.f8193m.f() && (this.n.b() || this.n.e())) {
            b(5000L);
            i = 1;
        } else {
            i = 0;
        }
        this.n = this.f8193m;
        return i;
    }

    public static a a(int i) {
        return new a(-1, i);
    }

    public static a a(int i, int i2) {
        return new a(i, i2);
    }

    private int x() {
        int i;
        if (this.f8193m.e() && (this.n.b() || this.n.f())) {
            b(5000L);
            i = 1;
        } else {
            i = 0;
        }
        this.n = this.f8193m;
        return i;
    }

    private int y() {
        int i;
        if (this.f8193m.b() && this.n.f()) {
            b(5000L);
            i = 1;
        } else {
            i = 0;
        }
        this.n = this.f8193m;
        return i;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c
    public int a() {
        if (this.f8193m.a() == -1) {
            return 2;
        }
        int iB = i().b();
        if (iB == 0) {
            return this.f8193m.a() != i().a() ? 0 : 1;
        }
        if (iB == 1) {
            return y();
        }
        if (iB == 2) {
            return C();
        }
        if (iB != 3) {
            return 2;
        }
        return x();
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c
    public int a(Context context) {
        return 0;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.e.b
    public void a(com.huawei.hms.kit.awareness.barrier.internal.b.f fVar) {
        if (fVar instanceof n) {
            this.f8193m = (n) fVar;
            int iS = s();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("rootConditionCheck check result: ");
            sb.append(iS);
            com.huawei.hms.kit.awareness.b.a.c.a("ScreenCondition", StringBuilderCache.release(sb), new Object[0]);
        }
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c
    public int b(Context context) {
        return 0;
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
        return 11;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c, com.huawei.hms.kit.awareness.barrier.AwarenessBarrier, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c
    public int o() {
        return 10;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.e.b
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public final k i() {
        return (k) a(k.class);
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c, com.huawei.hms.kit.awareness.barrier.AwarenessBarrier, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(i(), i);
    }
}
