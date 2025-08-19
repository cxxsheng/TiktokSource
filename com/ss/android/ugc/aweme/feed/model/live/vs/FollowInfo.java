package com.ss.android.ugc.aweme.feed.model.live.vs;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes51.dex */
public class FollowInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<FollowInfo> CREATOR = new C445510HSg(FollowInfo.class);

    @SerializedName("follow_status")
    public long followStatus;

    @SerializedName("follower_count")
    public long followerCount;

    @SerializedName("following_count")
    public long followingCount;

    @SerializedName("push_status")
    public long pushStatus;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.followingCount);
        parcel.writeLong(this.followerCount);
        parcel.writeLong(this.followStatus);
        parcel.writeLong(this.pushStatus);
    }

    public FollowInfo() {
    }

    public FollowInfo(Parcel parcel) {
        this.followingCount = parcel.readLong();
        this.followerCount = parcel.readLong();
        this.followStatus = parcel.readLong();
        this.pushStatus = parcel.readLong();
    }
}
