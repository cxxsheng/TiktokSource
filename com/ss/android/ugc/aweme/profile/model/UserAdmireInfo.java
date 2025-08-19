package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes54.dex */
public final class UserAdmireInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<UserAdmireInfo> CREATOR = new C445510HSg(UserAdmireInfo.class);

    @SerializedName("author_can_admire")
    public int authorCanReward;

    @SerializedName("author_admire_type")
    public int rewardNoticeType;

    public static final class RewardStyle {
        public static final RewardStyle INSTANCE = new RewardStyle();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.rewardNoticeType);
        parcel.writeInt(this.authorCanReward);
    }

    public UserAdmireInfo() {
    }

    public final int getAuthorCanReward() {
        return this.authorCanReward;
    }

    public final int getRewardNoticeType() {
        return this.rewardNoticeType;
    }

    public final void setAuthorCanReward(int i) {
        this.authorCanReward = i;
    }

    public final void setRewardNoticeType(int i) {
        this.rewardNoticeType = i;
    }

    public UserAdmireInfo(Parcel parcel) {
        this.rewardNoticeType = parcel.readInt();
        this.authorCanReward = parcel.readInt();
    }
}
