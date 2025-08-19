package com.ss.android.ugc.aweme.im.sdk.chat.strategy;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.service.model.IBusinessData;
import java.util.List;

/* loaded from: classes33.dex */
public class ShareListConfig extends IBusinessData {
    public static final Parcelable.Creator<ShareListConfig> CREATOR = new C445510HSg(ShareListConfig.class);

    @SerializedName("max_length")
    public Integer a;

    @SerializedName("basic_list")
    public List<ShareListInfo> b;

    @SerializedName("insert_list")
    public List<InsertListInfo> c;

    @SerializedName("resort_rule")
    public String d;

    @SerializedName("global_filter_list")
    public List<String> e;

    public ShareListConfig(Parcel parcel) {
        super(parcel);
        this.a = parcel.readByte() == 0 ? null : Integer.valueOf(parcel.readInt());
        this.b = parcel.createTypedArrayList(ShareListInfo.CREATOR);
        this.c = parcel.createTypedArrayList(InsertListInfo.CREATOR);
        this.d = parcel.readString();
        this.e = parcel.createStringArrayList();
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IBusinessData, android.os.Parcelable
    public final int describeContents() {
        return super.describeContents();
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IBusinessData, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        if (this.a == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.a.intValue());
        }
        parcel.writeTypedList(this.b);
        parcel.writeTypedList(this.c);
        parcel.writeString(this.d);
        parcel.writeStringList(this.e);
    }

    public ShareListConfig() {
    }

    public final List<ShareListInfo> LIZ() {
        return this.b;
    }

    public final List<String> LIZIZ() {
        return this.e;
    }

    public final List<InsertListInfo> LIZJ() {
        return this.c;
    }

    public final Integer LIZLLL() {
        return this.a;
    }

    public final String LJ() {
        return this.d;
    }

    public final void LJFF(List<ShareListInfo> list) {
        this.b = list;
    }

    public final void LJI(List<String> list) {
        this.e = list;
    }

    public final void LJII(List<InsertListInfo> list) {
        this.c = list;
    }

    public final void LJIIIIZZ(Integer num) {
        this.a = num;
    }

    public final void LJIIIZ(String str) {
        this.d = str;
    }
}
