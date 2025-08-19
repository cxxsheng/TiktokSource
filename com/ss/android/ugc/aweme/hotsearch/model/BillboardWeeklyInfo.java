package com.ss.android.ugc.aweme.hotsearch.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;

/* loaded from: classes33.dex */
public class BillboardWeeklyInfo implements Serializable, Parcelable {

    @SerializedName("edition_no")
    public int editionNo;

    @SerializedName("end_time")
    public long endTime;

    @SerializedName("start_time")
    public long startTime;

    @SerializedName("uid")
    public String uid;
    public static final Parcelable.Creator<BillboardWeeklyInfo> CREATOR = new C445510HSg(BillboardWeeklyInfo.class);
    public static final ProtoAdapter<BillboardWeeklyInfo> ADAPTER = new ProtobufBranchBillboardWeeklyStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.uid);
        parcel.writeInt(this.editionNo);
        parcel.writeLong(this.startTime);
        parcel.writeLong(this.endTime);
    }

    public BillboardWeeklyInfo() {
    }

    public int getEditionNo() {
        return this.editionNo;
    }

    public long getEndTime() {
        return this.endTime;
    }

    public long getStartTime() {
        return this.startTime;
    }

    public String getUid() {
        return this.uid;
    }

    public void setEditionNo(int i) {
        this.editionNo = i;
    }

    public void setEndTime(long j) {
        this.endTime = j;
    }

    public void setStartTime(long j) {
        this.startTime = j;
    }

    public void setUid(String str) {
        this.uid = str;
    }

    public BillboardWeeklyInfo(Parcel parcel) {
        this.uid = parcel.readString();
        this.editionNo = parcel.readInt();
        this.startTime = parcel.readLong();
        this.endTime = parcel.readLong();
    }
}
