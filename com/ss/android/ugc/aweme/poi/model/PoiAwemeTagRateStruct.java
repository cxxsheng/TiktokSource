package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;

/* loaded from: classes33.dex */
public class PoiAwemeTagRateStruct implements Serializable, Parcelable {

    @SerializedName("create_ms_time")
    public long createMsTime;

    @SerializedName("lynx_url")
    public String lynxUrl;

    @SerializedName("rate_content")
    public String rateContent;

    @SerializedName("rate_grade")
    public PoiTagRateGradeStruct rateGrade;

    @SerializedName("rate_id")
    public String rateId;

    @SerializedName("user_info")
    public PoiSimpleUserStruct userInfo;
    public static final Parcelable.Creator<PoiAwemeTagRateStruct> CREATOR = new C445510HSg(PoiAwemeTagRateStruct.class);
    public static final ProtoAdapter<PoiAwemeTagRateStruct> ADAPTER = new ProtobufPoiAwemeTagRateInfoStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.rateId);
        parcel.writeParcelable(this.userInfo, i);
        parcel.writeString(this.rateContent);
        parcel.writeParcelable(this.rateGrade, i);
        parcel.writeLong(this.createMsTime);
        parcel.writeString(this.lynxUrl);
    }

    public PoiAwemeTagRateStruct() {
    }

    public PoiAwemeTagRateStruct(Parcel parcel) {
        this.rateId = parcel.readString();
        this.userInfo = (PoiSimpleUserStruct) parcel.readParcelable(PoiSimpleUserStruct.class.getClassLoader());
        this.rateContent = parcel.readString();
        this.rateGrade = (PoiTagRateGradeStruct) parcel.readParcelable(PoiTagRateGradeStruct.class.getClassLoader());
        this.createMsTime = parcel.readLong();
        this.lynxUrl = parcel.readString();
    }
}
