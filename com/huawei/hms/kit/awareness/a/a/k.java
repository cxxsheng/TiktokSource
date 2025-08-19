package com.huawei.hms.kit.awareness.a.a;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.kit.awareness.capture.WeatherPosition;

/* loaded from: classes43.dex */
public class k implements com.huawei.hms.kit.awareness.barrier.internal.g {
    public static final Parcelable.Creator<k> CREATOR = new Parcelable.Creator<k>() { // from class: com.huawei.hms.kit.awareness.a.a.k.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public k createFromParcel(Parcel parcel) {
            return new k(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public k[] newArray(int i) {
            return new k[i];
        }
    };
    public double h;
    public double i;
    public String j;
    public final int k;
    public WeatherPosition n;
    public String o;

    public k(int i) {
        this.k = i;
    }

    public k(Parcel parcel) {
        this.h = parcel.readDouble();
        this.i = parcel.readDouble();
        this.j = parcel.readString();
        int i = parcel.readInt();
        this.k = i;
        if (i == 3) {
            this.n = (WeatherPosition) parcel.readParcelable(WeatherPosition.class.getClassLoader());
        }
    }

    public k(WeatherPosition weatherPosition, int i) {
        this.k = i;
        this.n = weatherPosition;
    }

    public k(String str, int i) {
        this.h = -180.0d;
        this.i = -360.0d;
        this.j = str;
        this.k = i;
    }

    public static boolean a(double d, double d2) {
        if (-180.0d >= d2 && Math.abs(d2 - (-180.0d)) >= 1.0E-7d) {
            return false;
        }
        if (d2 >= 180.0d && Math.abs(180.0d - d2) >= 1.0E-7d) {
            return false;
        }
        if (-90.0d < d || Math.abs(d - (-90.0d)) < 1.0E-7d) {
            return d < 90.0d || Math.abs(90.0d - d) < 1.0E-7d;
        }
        return false;
    }

    private boolean g() {
        if (this.n.getCountry() != null && !this.n.getCountry().matches("^[^%'<>()\"]{0,32}$")) {
            return false;
        }
        if ((this.n.getProvince() != null && !this.n.getProvince().matches("^[^%'<>()\"]{0,32}$")) || com.huawei.hms.kit.awareness.barrier.internal.f.c.a(this.n.getCity()) || !this.n.getCity().matches("^[^%'<>()\"]{0,32}$")) {
            return false;
        }
        if (this.n.getDistrict() == null || this.n.getDistrict().matches("^[^%'<>()\"]{0,32}$")) {
            return (this.n.getCounty() == null || this.n.getCounty().matches("^[^%'<>()\"]{0,32}$")) && this.n.getLocale() != null && this.n.getLocale().matches("^[a-z]{2,5}_[a-zA-Z_]{2,10}$");
        }
        return false;
    }

    public double a() {
        return this.h;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.g
    public int a(Context context) {
        int i = this.k;
        if (i == 0) {
            return com.huawei.hms.kit.awareness.b.a.f.a(context, this.o);
        }
        if (i == 2) {
            return com.huawei.hms.kit.awareness.b.a.f.b(context, this.o);
        }
        return 0;
    }

    public void a(String str) {
        this.o = str;
    }

    public double b() {
        return this.i;
    }

    public String c() {
        return this.j;
    }

    public int d() {
        return this.k;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean e() {
        int i = this.k;
        if (i == 1) {
            return a(this.h, this.i);
        }
        if (i != 3) {
            return true;
        }
        return !com.huawei.hms.kit.awareness.barrier.internal.f.c.a(this.n) && g();
    }

    public WeatherPosition f() {
        return this.n;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeDouble(this.h);
        parcel.writeDouble(this.i);
        parcel.writeString(this.j);
        parcel.writeInt(this.k);
        if (this.k == 3) {
            parcel.writeParcelable(this.n, i);
        }
    }
}
