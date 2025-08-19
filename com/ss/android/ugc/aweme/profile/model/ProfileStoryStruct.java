package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes12.dex */
public final class ProfileStoryStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<ProfileStoryStruct> CREATOR = new C445510HSg(ProfileStoryStruct.class);

    @SerializedName("ttl_story_status")
    public int timeToLiveStoryStatus;

    @SerializedName("unread_story_ids")
    public List<String> unreadStoryIds;

    public static /* synthetic */ void getTimeToLiveStoryStatus$annotations() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.timeToLiveStoryStatus);
        parcel.writeStringList(this.unreadStoryIds);
    }

    public ProfileStoryStruct() {
    }

    public final int getTimeToLiveStoryStatus() {
        return this.timeToLiveStoryStatus;
    }

    public final List<String> getUnreadStoryIds() {
        return this.unreadStoryIds;
    }

    public final void setTimeToLiveStoryStatus(int i) {
        this.timeToLiveStoryStatus = i;
    }

    public final void setUnreadStoryIds(List<String> list) {
        this.unreadStoryIds = list;
    }

    public ProfileStoryStruct(Parcel parcel) {
        this.timeToLiveStoryStatus = parcel.readInt();
        this.unreadStoryIds = parcel.createStringArrayList();
    }
}
