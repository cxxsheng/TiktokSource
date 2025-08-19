package com.ss.android.ugc.aweme.im.sdk.chat.strategy;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes33.dex */
public final class ShareListInfo implements Parcelable {
    public static final Parcelable.Creator<ShareListInfo> CREATOR = new C445510HSg(ShareListInfo.class);

    @SerializedName("order")
    public Integer a;

    @SerializedName("source")
    public String b;

    @SerializedName("count")
    public Integer c;

    @SerializedName("filter_list")
    public List<String> d;

    @SerializedName("nested_source")
    public ShareListConfig e;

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
        parcel.writeStringList(this.d);
        parcel.writeParcelable(this.e, i);
    }

    public ShareListInfo() {
    }

    public final Integer LIZ() {
        return this.c;
    }

    public final List<String> LIZIZ() {
        return this.d;
    }

    public final ShareListConfig LIZJ() {
        return this.e;
    }

    public final Integer LIZLLL() {
        return this.a;
    }

    public final String LJ() {
        return this.b;
    }

    public final void LJFF(Integer num) {
        this.c = num;
    }

    public final void LJI(List<String> list) {
        this.d = list;
    }

    public final void LJII(ShareListConfig shareListConfig) {
        this.e = shareListConfig;
    }

    public final void LJIIIIZZ(Integer num) {
        this.a = num;
    }

    public final void LJIIIZ(String str) {
        this.b = str;
    }

    public ShareListInfo(Parcel parcel) {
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
        this.d = parcel.createStringArrayList();
        this.e = (ShareListConfig) parcel.readParcelable(ShareListConfig.class.getClassLoader());
    }
}
