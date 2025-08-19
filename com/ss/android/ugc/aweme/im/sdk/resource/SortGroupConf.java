package com.ss.android.ugc.aweme.im.sdk.resource;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class SortGroupConf implements Parcelable {
    public static final Parcelable.Creator<SortGroupConf> CREATOR = new C445510HSg(SortGroupConf.class);

    @SerializedName("id")
    public String a;

    @SerializedName("priority")
    public Float b;

    @SerializedName("operation")
    public Integer c;

    @SerializedName("sort_placeholder")
    public List<SortPlaceHolder> d;

    @SerializedName("order_priorities")
    public Map<String, QueueConfig> e;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        if (this.b == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeFloat(this.b.floatValue());
        }
        if (this.c == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.c.intValue());
        }
        parcel.writeTypedList(this.d);
        parcel.writeMap(this.e);
    }

    public SortGroupConf() {
    }

    public final Integer LIZIZ() {
        return this.c;
    }

    public final List<SortPlaceHolder> LIZJ() {
        return this.d;
    }

    public final Float LIZLLL() {
        return this.b;
    }

    public final Map<String, QueueConfig> LJ() {
        return this.e;
    }

    public final String getId() {
        return this.a;
    }

    public final void LIZ(SortGroupConf sortGroupConf) {
        Intrinsics.checkNotNullParameter(sortGroupConf, "sortGroupConf");
        Float f = sortGroupConf.b;
        if (f != null) {
            this.b = Float.valueOf(f.floatValue());
        }
        List<SortPlaceHolder> list = sortGroupConf.d;
        if (list != null) {
            this.d = list;
        }
        Map<String, QueueConfig> map = sortGroupConf.e;
        if (map != null) {
            this.e = map;
        }
    }

    public SortGroupConf(Parcel parcel) {
        this.a = parcel.readString();
        if (parcel.readByte() == 0) {
            this.b = null;
        } else {
            this.b = Float.valueOf(parcel.readFloat());
        }
        if (parcel.readByte() == 0) {
            this.c = null;
        } else {
            this.c = Integer.valueOf(parcel.readInt());
        }
        this.d = parcel.createTypedArrayList(SortPlaceHolder.CREATOR);
        this.e = parcel.readHashMap(SortGroupConf.class.getClassLoader());
    }
}
