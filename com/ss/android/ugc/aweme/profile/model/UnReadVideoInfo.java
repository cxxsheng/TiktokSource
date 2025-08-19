package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes33.dex */
public class UnReadVideoInfo implements Serializable, Parcelable {

    @SerializedName("aweme_ids")
    public List<String> awemeIds;

    @SerializedName("latest_unread_video_created_time")
    public long latestUnreadVideoCreatedTime;

    @SerializedName("unread_count")
    public int unReadCount;
    public static final Parcelable.Creator<UnReadVideoInfo> CREATOR = new C445510HSg(UnReadVideoInfo.class);
    public static final ProtoAdapter<UnReadVideoInfo> ADAPTER = new ProtobufVideoUnreadStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.unReadCount);
        parcel.writeLong(this.latestUnreadVideoCreatedTime);
        parcel.writeStringList(this.awemeIds);
    }

    public UnReadVideoInfo() {
    }

    public List<String> getAwemeIds() {
        return this.awemeIds;
    }

    public long getLatestUnreadVideoCreatedTime() {
        return this.latestUnreadVideoCreatedTime;
    }

    public int getUnReadCount() {
        return this.unReadCount;
    }

    public void setAwemeIds(List<String> list) {
        this.awemeIds = list;
    }

    public void setLatestUnreadVideoCreatedTime(long j) {
        this.latestUnreadVideoCreatedTime = j;
    }

    public void setUnReadCount(int i) {
        this.unReadCount = i;
    }

    public UnReadVideoInfo(Parcel parcel) {
        this.unReadCount = parcel.readInt();
        this.latestUnreadVideoCreatedTime = parcel.readLong();
        this.awemeIds = parcel.createStringArrayList();
    }

    public UnReadVideoInfo(int i, long j) {
        this.unReadCount = i;
        this.latestUnreadVideoCreatedTime = j;
    }
}
