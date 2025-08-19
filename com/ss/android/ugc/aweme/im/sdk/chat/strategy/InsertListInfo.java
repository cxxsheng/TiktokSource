package com.ss.android.ugc.aweme.im.sdk.chat.strategy;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes33.dex */
public final class InsertListInfo implements Parcelable {
    public static final Parcelable.Creator<InsertListInfo> CREATOR = new C445510HSg(InsertListInfo.class);

    @SerializedName("pos")
    public Integer a;

    @SerializedName("source")
    public String b;

    @SerializedName("order")
    public Integer c;

    @SerializedName("count")
    public Integer d;

    @SerializedName("filter_list")
    public List<String> e;

    @SerializedName("nested_source")
    public ShareListConfig f;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        if (this.a == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.a.intValue());
        }
        parcel.writeString(this.b);
        if (this.c == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.c.intValue());
        }
        if (this.d == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.d.intValue());
        }
        parcel.writeStringList(this.e);
        parcel.writeParcelable(this.f, i);
    }

    public InsertListInfo() {
    }

    public final Integer LIZ() {
        return this.d;
    }

    public final List<String> LIZIZ() {
        return this.e;
    }

    public final ShareListConfig LIZJ() {
        return this.f;
    }

    public final Integer LIZLLL() {
        return this.c;
    }

    public final Integer LJ() {
        return this.a;
    }

    public final String LJFF() {
        return this.b;
    }

    public InsertListInfo(Parcel parcel) {
        if (parcel.readByte() == 0) {
            this.a = null;
        } else {
            this.a = Integer.valueOf(parcel.readInt());
        }
        this.b = parcel.readString();
        if (parcel.readByte() == 0) {
            this.c = null;
        } else {
            this.c = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.d = null;
        } else {
            this.d = Integer.valueOf(parcel.readInt());
        }
        this.e = parcel.createStringArrayList();
        this.f = (ShareListConfig) parcel.readParcelable(ShareListConfig.class.getClassLoader());
    }
}
