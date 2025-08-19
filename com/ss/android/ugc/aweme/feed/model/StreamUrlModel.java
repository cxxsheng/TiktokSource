package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes51.dex */
public class StreamUrlModel implements Serializable, Parcelable {
    public static final Parcelable.Creator<StreamUrlModel> CREATOR = new C445510HSg(StreamUrlModel.class);

    @SerializedName("id")
    public String id;

    @SerializedName("rtmp_pull_url")
    public String rtmpPullUrl;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.rtmpPullUrl);
        parcel.writeString(this.id);
    }

    public StreamUrlModel() {
    }

    public String getId() {
        return this.id;
    }

    public String getRtmpPullUrl() {
        return this.rtmpPullUrl;
    }

    public void setId(String str) {
        this.id = str;
    }

    public void setRtmpPullUrl(String str) {
        this.rtmpPullUrl = str;
    }

    public StreamUrlModel(Parcel parcel) {
        this.rtmpPullUrl = parcel.readString();
        this.id = parcel.readString();
    }
}
