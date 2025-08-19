package com.ss.android.ugc.aweme.im.sdk.resource;

import X.C445510HSg;
import X.InterfaceC1720860um1;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes24.dex */
public class DropDownAnimate implements InterfaceC1720860um1, Parcelable {
    public static final Parcelable.Creator<DropDownAnimate> CREATOR = new C445510HSg(DropDownAnimate.class);

    @SerializedName("resource_id")
    public String a;

    @SerializedName("resource_url")
    public List<String> b;

    @SerializedName("particle_num")
    public Integer c;

    @SerializedName("particle_size")
    public List<Integer> d;

    @SerializedName("particle_pro_delay")
    public Long e;

    @SerializedName("particle_fall_x")
    public List<Integer> f;

    @SerializedName("particle_fall_y")
    public List<Float> g;

    @SerializedName("particle_fall_curve")
    public List<Float> h;

    @SerializedName("particle_fall_speed")
    public List<Integer> i;

    @SerializedName("particle_alpha")
    public List<Float> j;

    @SerializedName("particle_alpha_start")
    public Float k;
    public boolean l;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeStringList(this.b);
        if (this.c == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.c.intValue());
        }
        parcel.writeList(this.d);
        if (this.e == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.e.longValue());
        }
        parcel.writeList(this.f);
        parcel.writeList(this.g);
        parcel.writeList(this.h);
        parcel.writeList(this.i);
        parcel.writeList(this.j);
        if (this.k == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeFloat(this.k.floatValue());
        }
        parcel.writeByte(this.l ? (byte) 1 : (byte) 0);
    }

    public DropDownAnimate() {
    }

    @Override // X.InterfaceC1720860um1
    public final String LIZ() {
        return this.a;
    }

    public final List<Float> LIZJ() {
        return this.h;
    }

    public final List<Integer> LIZLLL() {
        return this.i;
    }

    public final List<Integer> LJ() {
        return this.f;
    }

    public final List<Float> LJFF() {
        return this.g;
    }

    public final Integer LJI() {
        return this.c;
    }

    public final Float LJII() {
        return this.k;
    }

    public final List<Float> LJIIIIZZ() {
        return this.j;
    }

    public final Long LJIIIZ() {
        return this.e;
    }

    public final List<Integer> LJIIJ() {
        return this.d;
    }

    public final String LJIIJJI() {
        return this.a;
    }

    public final List<String> LJIIL() {
        return this.b;
    }

    public final boolean LIZIZ() {
        List<String> list;
        List<Integer> list2;
        List<Integer> list3;
        List<Float> list4;
        List<Float> list5;
        if (TextUtils.isEmpty(this.a) || (list = this.b) == null || list.size() <= 0 || this.c == null || (list2 = this.d) == null || list2.size() != 2 || this.e == null || (list3 = this.f) == null || list3.size() != 2 || (list4 = this.g) == null || list4.size() != 2 || (list5 = this.h) == null || list5.size() != 4 || this.i == null) {
            return false;
        }
        return true;
    }

    public DropDownAnimate(Parcel parcel) {
        boolean z;
        this.a = parcel.readString();
        this.b = parcel.createStringArrayList();
        if (parcel.readByte() == 0) {
            this.c = null;
        } else {
            this.c = Integer.valueOf(parcel.readInt());
        }
        this.d = parcel.readArrayList(DropDownAnimate.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.e = null;
        } else {
            this.e = Long.valueOf(parcel.readLong());
        }
        this.f = parcel.readArrayList(DropDownAnimate.class.getClassLoader());
        this.g = parcel.readArrayList(DropDownAnimate.class.getClassLoader());
        this.h = parcel.readArrayList(DropDownAnimate.class.getClassLoader());
        this.i = parcel.readArrayList(DropDownAnimate.class.getClassLoader());
        this.j = parcel.readArrayList(DropDownAnimate.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.k = null;
        } else {
            this.k = Float.valueOf(parcel.readFloat());
        }
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.l = z;
    }
}
