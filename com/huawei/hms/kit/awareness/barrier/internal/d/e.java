package com.huawei.hms.kit.awareness.barrier.internal.d;

import android.location.Location;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import java.nio.charset.StandardCharsets;
import java.text.DecimalFormat;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes43.dex */
public class e extends f {
    public static final Parcelable.Creator<e> CREATOR = new Parcelable.Creator<e>() { // from class: com.huawei.hms.kit.awareness.barrier.internal.d.e.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public e createFromParcel(Parcel parcel) {
            return e.b(new e(parcel));
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public e[] newArray(int i) {
            return new e[i];
        }
    };
    public static final DecimalFormat n = new DecimalFormat("#.#######");
    public static final DecimalFormat o = new DecimalFormat("##");
    public static final ConcurrentHashMap<String, e> p = new ConcurrentHashMap<>();
    public final double g;
    public final double h;
    public final double i;
    public final long j;
    public final com.huawei.hms.kit.awareness.barrier.internal.type.g k;
    public double q;
    public int r;

    /* renamed from: com.huawei.hms.kit.awareness.barrier.internal.d.e$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[com.huawei.hms.kit.awareness.barrier.internal.type.g.values().length];
            a = iArr;
            try {
                iArr[com.huawei.hms.kit.awareness.barrier.internal.type.g.IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[com.huawei.hms.kit.awareness.barrier.internal.type.g.EXITING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[com.huawei.hms.kit.awareness.barrier.internal.type.g.ENTERING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public e(double d, double d2, double d3, long j, com.huawei.hms.kit.awareness.barrier.internal.type.g gVar) {
        this.g = d;
        this.h = d2;
        this.i = d3;
        this.j = j;
        this.k = gVar;
    }

    public e(Parcel parcel) {
        this.g = parcel.readDouble();
        this.h = parcel.readDouble();
        this.i = parcel.readDouble();
        this.j = parcel.readLong();
        this.k = com.huawei.hms.kit.awareness.barrier.internal.type.g.valueOf(parcel.readString());
    }

    public static e a(double d, double d2, double d3, long j, com.huawei.hms.kit.awareness.barrier.internal.type.g gVar) {
        return b(new e(d, d2, d3, j, gVar));
    }

    public static e a(String str) {
        return p.get(str);
    }

    public static e b(e eVar) {
        e eVarPutIfAbsent = p.putIfAbsent(eVar.toString(), eVar);
        return eVarPutIfAbsent != null ? eVarPutIfAbsent : eVar;
    }

    public double a() {
        return this.g;
    }

    public void a(double d) {
        this.q = d;
    }

    public void a(int i) {
        this.r = i;
    }

    public void a(Location location) {
        if (location == null) {
            return;
        }
        double dA = com.huawei.hms.kit.awareness.b.a.e.a(a(), b(), location.getLongitude(), location.getLatitude()) * 1000.0d;
        com.huawei.hms.kit.awareness.barrier.internal.type.g gVarE = e();
        com.huawei.hms.kit.awareness.barrier.internal.type.g gVar = com.huawei.hms.kit.awareness.barrier.internal.type.g.EXITING;
        int i = 0;
        double dC = c();
        if (gVarE != gVar ? dA < dC : dA >= dC) {
            i = 1;
        }
        a(i);
    }

    public double b() {
        return this.h;
    }

    public double c() {
        return this.i;
    }

    public long d() {
        return this.j;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public com.huawei.hms.kit.awareness.barrier.internal.type.g e() {
        return this.k;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (eVar.e() != e()) {
            return false;
        }
        double dA = com.huawei.hms.kit.awareness.b.a.e.a(eVar.a(), eVar.b(), this.g, this.h) * 1000.0d;
        int i = AnonymousClass2.a[eVar.e().ordinal()];
        return i != 1 ? (i == 2 || i == 3) && Math.abs(eVar.c() - this.i) < 50.0d && dA < 50.0d : Math.abs(eVar.c() - this.i) < 50.0d && dA < 50.0d && eVar.d() == this.j;
    }

    public final void f() {
        p.remove(toString());
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.d.f
    public boolean g() {
        double d = this.g;
        if (d > 180.0d || d < -180.0d) {
            return false;
        }
        double d2 = this.h;
        return d2 <= 90.0d && d2 >= -90.0d && this.i > 0.0d && this.j >= 0;
    }

    public double h() {
        return this.q;
    }

    public int hashCode() {
        return (int) (Math.round(this.g * 1000.0d) + Math.round(this.h * 1000.0d));
    }

    public int i() {
        return this.r;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        DecimalFormat decimalFormat = n;
        sb.append(decimalFormat.format(this.g));
        sb.append("#");
        sb.append(decimalFormat.format(this.h));
        sb.append("#");
        sb.append(o.format(this.i));
        sb.append("#");
        sb.append(this.j);
        sb.append("#");
        sb.append(this.k);
        return new String(com.huawei.hms.kit.awareness.barrier.internal.f.a.a(StringBuilderCache.release(sb).getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeDouble(this.g);
        parcel.writeDouble(this.h);
        parcel.writeDouble(this.i);
        parcel.writeLong(this.j);
        parcel.writeString(this.k.toString());
    }
}
