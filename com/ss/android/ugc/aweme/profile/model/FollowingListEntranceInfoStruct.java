package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes17.dex */
public final class FollowingListEntranceInfoStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<FollowingListEntranceInfoStruct> CREATOR = new C445510HSg(FollowingListEntranceInfoStruct.class);

    @SerializedName("entrance_url_v2")
    public final String entranceCommonUrl;

    @SerializedName("entrance_text")
    public final String entranceText;

    @SerializedName("entrance_track_info")
    public final String entranceTrackInfo;

    @SerializedName("entrance_type")
    public final String entranceType;

    @SerializedName("entrance_url")
    public final String entranceUrl;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.entranceText);
        parcel.writeString(this.entranceUrl);
        parcel.writeString(this.entranceCommonUrl);
        parcel.writeString(this.entranceType);
        parcel.writeString(this.entranceTrackInfo);
    }

    public FollowingListEntranceInfoStruct() {
    }

    public final String getEntranceCommonUrl() {
        return this.entranceCommonUrl;
    }

    public final String getEntranceText() {
        return this.entranceText;
    }

    public final String getEntranceTrackInfo() {
        return this.entranceTrackInfo;
    }

    public final String getEntranceType() {
        return this.entranceType;
    }

    public final String getEntranceUrl() {
        return this.entranceUrl;
    }

    public FollowingListEntranceInfoStruct(Parcel parcel) {
        this.entranceText = parcel.readString();
        this.entranceUrl = parcel.readString();
        this.entranceCommonUrl = parcel.readString();
        this.entranceType = parcel.readString();
        this.entranceTrackInfo = parcel.readString();
    }
}
