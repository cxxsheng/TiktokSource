package com.ss.android.ugc.aweme.discover.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes22.dex */
public class LiveRecord implements Serializable, Parcelable {
    public static final Parcelable.Creator<LiveRecord> CREATOR = new C445510HSg(LiveRecord.class);

    @SerializedName("live_end_time")
    public String liveEndTime;

    @SerializedName("live_start_time")
    public String liveStartTime;

    @SerializedName("live_user_id")
    public String liveUserId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.liveUserId);
        parcel.writeString(this.liveStartTime);
        parcel.writeString(this.liveEndTime);
    }

    public LiveRecord() {
    }

    public String getLiveEndTime() {
        return this.liveEndTime;
    }

    public String getLiveStartTime() {
        return this.liveStartTime;
    }

    public String getLiveUserId() {
        return this.liveUserId;
    }

    public void setLiveEndTime(String str) {
        this.liveEndTime = str;
    }

    public void setLiveStartTime(String str) {
        this.liveStartTime = str;
    }

    public void setLiveUserId(String str) {
        this.liveUserId = str;
    }

    public LiveRecord(Parcel parcel) {
        this.liveUserId = parcel.readString();
        this.liveStartTime = parcel.readString();
        this.liveEndTime = parcel.readString();
    }
}
