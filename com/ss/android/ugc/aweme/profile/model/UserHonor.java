package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes33.dex */
public class UserHonor implements Serializable, Parcelable {
    public static final Parcelable.Creator<UserHonor> CREATOR = new C445510HSg(UserHonor.class);

    @SerializedName("now_diamond")
    public long currentDiamond;

    @SerializedName("icon")
    public UrlModel currentHonorIcon;

    @SerializedName("name")
    public String currentHonorName;

    @SerializedName("diamond_icon")
    public UrlModel diamondIcon;

    @SerializedName("im_icon")
    public UrlModel imIcon;

    @SerializedName("level")
    public int level;

    @SerializedName("live_icon")
    public UrlModel liveIcon;

    @SerializedName("next_diamond")
    public long nextDiamond;

    @SerializedName("next_icon")
    public UrlModel nextHonorIcon;

    @SerializedName("next_name")
    public String nextHonorName;

    @SerializedName("total_diamond_count")
    public long totalDiamond;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.diamondIcon, i);
        parcel.writeParcelable(this.currentHonorIcon, i);
        parcel.writeParcelable(this.nextHonorIcon, i);
        parcel.writeString(this.nextHonorName);
        parcel.writeString(this.currentHonorName);
        parcel.writeLong(this.totalDiamond);
        parcel.writeLong(this.currentDiamond);
        parcel.writeLong(this.nextDiamond);
        parcel.writeParcelable(this.imIcon, i);
        parcel.writeParcelable(this.liveIcon, i);
        parcel.writeInt(this.level);
    }

    public UserHonor() {
    }

    public long getCurrentDiamond() {
        return this.currentDiamond;
    }

    public UrlModel getCurrentHonorIcon() {
        return this.currentHonorIcon;
    }

    public String getCurrentHonorName() {
        return this.currentHonorName;
    }

    public UrlModel getDiamondIcon() {
        return this.diamondIcon;
    }

    public UrlModel getImIcon() {
        return this.imIcon;
    }

    public int getLevel() {
        return this.level;
    }

    public UrlModel getLiveIcon() {
        return this.liveIcon;
    }

    public long getNextDiamond() {
        return this.nextDiamond;
    }

    public UrlModel getNextHonorIcon() {
        return this.nextHonorIcon;
    }

    public String getNextHonorName() {
        return this.nextHonorName;
    }

    public long getTotalDiamond() {
        return this.totalDiamond;
    }

    public void setCurrentDiamond(long j) {
        this.currentDiamond = j;
    }

    public void setCurrentHonorIcon(UrlModel urlModel) {
        this.currentHonorIcon = urlModel;
    }

    public void setCurrentHonorName(String str) {
        this.currentHonorName = str;
    }

    public void setDiamondIcon(UrlModel urlModel) {
        this.diamondIcon = urlModel;
    }

    public void setImIcon(UrlModel urlModel) {
        this.imIcon = urlModel;
    }

    public void setLevel(int i) {
        this.level = i;
    }

    public void setLiveIcon(UrlModel urlModel) {
        this.liveIcon = urlModel;
    }

    public void setNextDiamond(long j) {
        this.nextDiamond = j;
    }

    public void setNextHonorIcon(UrlModel urlModel) {
        this.nextHonorIcon = urlModel;
    }

    public void setNextHonorName(String str) {
        this.nextHonorName = str;
    }

    public void setTotalDiamond(long j) {
        this.totalDiamond = j;
    }

    public UserHonor(Parcel parcel) {
        this.diamondIcon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.currentHonorIcon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.nextHonorIcon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.nextHonorName = parcel.readString();
        this.currentHonorName = parcel.readString();
        this.totalDiamond = parcel.readLong();
        this.currentDiamond = parcel.readLong();
        this.nextDiamond = parcel.readLong();
        this.imIcon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.liveIcon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.level = parcel.readInt();
    }
}
