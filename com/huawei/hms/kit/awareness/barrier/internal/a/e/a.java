package com.huawei.hms.kit.awareness.barrier.internal.a.e;

import android.content.Context;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.kit.awareness.barrier.internal.a.c;
import com.huawei.hms.kit.awareness.barrier.internal.b.g;
import com.huawei.hms.kit.awareness.barrier.internal.d.e;
import com.huawei.hms.kit.awareness.barrier.internal.d.f;

/* loaded from: classes43.dex */
public class a extends c {
    public static final Parcelable.Creator<a> CREATOR = new Parcelable.Creator<a>() { // from class: com.huawei.hms.kit.awareness.barrier.internal.a.e.a.1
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
    public g f8191m;

    /* renamed from: com.huawei.hms.kit.awareness.barrier.internal.a.e.a$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[com.huawei.hms.kit.awareness.barrier.internal.type.g.values().length];
            a = iArr;
            try {
                iArr[com.huawei.hms.kit.awareness.barrier.internal.type.g.ENTERING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[com.huawei.hms.kit.awareness.barrier.internal.type.g.EXITING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public a(double d, double d2, double d3, com.huawei.hms.kit.awareness.barrier.internal.type.g gVar, long j) {
        a(e.a(d2, d, d3, j, gVar));
    }

    public a(Parcel parcel) {
        super(parcel);
        a((f) parcel.readParcelable(e.class.getClassLoader()));
    }

    public static a a(double d, double d2, double d3, com.huawei.hms.kit.awareness.barrier.internal.type.g gVar, long j) {
        return new a(d, d2, d3, gVar, j);
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c
    public int a() {
        if (this.f8191m.a() == 2) {
            return 2;
        }
        int iA = this.f8191m.a();
        int i = AnonymousClass2.a[i().e().ordinal()];
        if ((i != 1 && i != 2) || iA != 1) {
            return iA;
        }
        b(5000L);
        return iA;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c
    public int a(Context context) {
        if (!a(context, "android.permission.ACCESS_FINE_LOCATION")) {
            return 10101;
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 29 && !a(context, "android.permission.ACCESS_BACKGROUND_LOCATION")) {
            return 10101;
        }
        if (b(context, "android.permission.ACCESS_FINE_LOCATION")) {
            return (i < 29 || b(context, "android.permission.ACCESS_BACKGROUND_LOCATION")) ? 0 : 10102;
        }
        return 10102;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.e.b
    public void a(com.huawei.hms.kit.awareness.barrier.internal.b.f fVar) {
        if (fVar instanceof g) {
            this.f8191m = (g) fVar;
            int iS = s();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("rootConditionCheck check result:");
            sb.append(iS);
            com.huawei.hms.kit.awareness.b.a.c.a("LocationCondition", StringBuilderCache.release(sb), new Object[0]);
        }
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c
    public int b(Context context) {
        if (!c(context, "android.permission.ACCESS_FINE_LOCATION")) {
            return 10101;
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 29 && !c(context, "android.permission.ACCESS_BACKGROUND_LOCATION")) {
            return 10101;
        }
        if (d(context, "android.permission.ACCESS_FINE_LOCATION")) {
            return (i < 29 || d(context, "android.permission.ACCESS_BACKGROUND_LOCATION")) ? 0 : 10102;
        }
        return 10102;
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
        return 1;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c, com.huawei.hms.kit.awareness.barrier.AwarenessBarrier, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c
    public int o() {
        return 8;
    }

    public g w() {
        return this.f8191m;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c, com.huawei.hms.kit.awareness.barrier.AwarenessBarrier, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(i(), i);
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.e.b
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public final e i() {
        return (e) a(e.class);
    }
}
