package com.ss.android.ugc.aweme.feed.model.live.vs;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes51.dex */
public class WatchInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<WatchInfo> CREATOR = new C445510HSg(WatchInfo.class);

    @SerializedName("count")
    public String count;

    @SerializedName("desc")
    public String desc;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.desc);
        parcel.writeString(this.count);
    }

    public WatchInfo() {
    }

    public WatchInfo(Parcel parcel) {
        this.desc = parcel.readString();
        this.count = parcel.readString();
    }
}
