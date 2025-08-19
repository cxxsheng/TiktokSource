package com.ss.android.ugc.aweme.discover.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes54.dex */
public final class TaskInfoCardStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<TaskInfoCardStruct> CREATOR = new C445510HSg(TaskInfoCardStruct.class);

    @SerializedName("highest_profit")
    public String highestProfit;

    @SerializedName("icon_url")
    public String iconUrl;

    @SerializedName("reward_tips")
    public String rewardTips;

    @SerializedName("sub_title")
    public String subTitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.title);
        parcel.writeString(this.subTitle);
        parcel.writeString(this.rewardTips);
        parcel.writeString(this.iconUrl);
        parcel.writeString(this.highestProfit);
    }

    public final String getHighestProfit() {
        return this.highestProfit;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final String getRewardTips() {
        return this.rewardTips;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public TaskInfoCardStruct() {
        this.title = "";
        this.subTitle = "";
        this.rewardTips = "";
        this.iconUrl = "";
        this.highestProfit = "";
    }

    public final void setHighestProfit(String str) {
        this.highestProfit = str;
    }

    public final void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public final void setRewardTips(String str) {
        this.rewardTips = str;
    }

    public final void setSubTitle(String str) {
        this.subTitle = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public TaskInfoCardStruct(Parcel parcel) {
        this.title = "";
        this.subTitle = "";
        this.rewardTips = "";
        this.iconUrl = "";
        this.highestProfit = "";
        this.title = parcel.readString();
        this.subTitle = parcel.readString();
        this.rewardTips = parcel.readString();
        this.iconUrl = parcel.readString();
        this.highestProfit = parcel.readString();
    }
}
