package com.ss.android.ugc.aweme.sticker.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.model.ChallengeDisclaimer;
import com.ss.android.ugc.aweme.discover.model.TaskDetailLiteStruct;
import java.io.Serializable;

/* loaded from: classes22.dex */
public class CommerceSticker implements Serializable, Parcelable {
    public static final Parcelable.Creator<CommerceSticker> CREATOR = new C445510HSg(CommerceSticker.class);

    @SerializedName("ad_owner_follow_status")
    public int adOwnerFollowStatus;

    @SerializedName("ad_owner_id")
    public String adOwnerId;

    @SerializedName("ad_owner_name")
    public String adOwnerName;

    @SerializedName("challenge_id")
    public String challengeId;

    @SerializedName("unlock_info")
    public CommerceStickerUnlockInfo commerceStickerUnlockInfo;

    @SerializedName("detail_desc")
    public String detailDesc;

    @SerializedName("detail_letters")
    public String detailLetters;

    @SerializedName("detail_open_url")
    public String detailOpenUrl;

    @SerializedName("detail_web_url")
    public String detailWebUrl;

    @SerializedName("detail_web_url_title")
    public String detailWebUrlTitle;

    @SerializedName("disclaimer")
    public ChallengeDisclaimer disclaimer;

    @SerializedName("expire_time")
    public long expireTime;

    @SerializedName("flash_id")
    public String flashId;

    @SerializedName("id")
    public String id;

    @SerializedName("music_id")
    public String musicId;

    @SerializedName("screen_desc")
    public String screenDesc;

    @SerializedName("screen_icon")
    public UrlModel screenIcon;

    @SerializedName("sec_ad_owner_id")
    public String secAdOwnerId;

    @SerializedName("task_detail_lite")
    public TaskDetailLiteStruct taskDetailLiteStruct;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.id);
        parcel.writeString(this.adOwnerId);
        parcel.writeInt(this.adOwnerFollowStatus);
        parcel.writeString(this.secAdOwnerId);
        parcel.writeString(this.adOwnerName);
        parcel.writeParcelable(this.disclaimer, i);
        parcel.writeString(this.detailDesc);
        parcel.writeString(this.detailLetters);
        parcel.writeString(this.detailOpenUrl);
        parcel.writeString(this.detailWebUrl);
        parcel.writeString(this.detailWebUrlTitle);
        parcel.writeString(this.musicId);
        parcel.writeString(this.challengeId);
        parcel.writeString(this.screenDesc);
        parcel.writeParcelable(this.screenIcon, i);
        parcel.writeLong(this.expireTime);
        parcel.writeParcelable(this.commerceStickerUnlockInfo, i);
        parcel.writeParcelable(this.taskDetailLiteStruct, i);
        parcel.writeString(this.flashId);
    }

    public CommerceSticker() {
    }

    public int getAdOwnerFollowStatus() {
        return this.adOwnerFollowStatus;
    }

    public String getAdOwnerId() {
        return this.adOwnerId;
    }

    public String getAdOwnerName() {
        return this.adOwnerName;
    }

    public String getChallengeId() {
        return this.challengeId;
    }

    public CommerceStickerUnlockInfo getCommerceStickerUnlockInfo() {
        return this.commerceStickerUnlockInfo;
    }

    public String getDetailDesc() {
        return this.detailDesc;
    }

    public String getDetailLetters() {
        return this.detailLetters;
    }

    public String getDetailOpenUrl() {
        return this.detailOpenUrl;
    }

    public String getDetailWebUrl() {
        return this.detailWebUrl;
    }

    public String getDetailWebUrlTitle() {
        return this.detailWebUrlTitle;
    }

    public ChallengeDisclaimer getDisclaimer() {
        return this.disclaimer;
    }

    public long getExpireTime() {
        return this.expireTime;
    }

    public String getFlashId() {
        return this.flashId;
    }

    public String getId() {
        return this.id;
    }

    public String getMusicId() {
        return this.musicId;
    }

    public String getScreenDesc() {
        return this.screenDesc;
    }

    public UrlModel getScreenIcon() {
        return this.screenIcon;
    }

    public String getSecAdOwnerId() {
        return this.secAdOwnerId;
    }

    public TaskDetailLiteStruct getTaskDetailLiteStruct() {
        return this.taskDetailLiteStruct;
    }

    public void setAdOwnerFollowStatus(int i) {
        this.adOwnerFollowStatus = i;
    }

    public void setAdOwnerId(String str) {
        this.adOwnerId = str;
    }

    public void setAdOwnerName(String str) {
        this.adOwnerName = str;
    }

    public void setChallengeId(String str) {
        this.challengeId = str;
    }

    public void setCommerceStickerUnlockInfo(CommerceStickerUnlockInfo commerceStickerUnlockInfo) {
        this.commerceStickerUnlockInfo = commerceStickerUnlockInfo;
    }

    public void setDetailDesc(String str) {
        this.detailDesc = str;
    }

    public void setDetailLetters(String str) {
        this.detailLetters = str;
    }

    public void setDetailOpenUrl(String str) {
        this.detailOpenUrl = str;
    }

    public void setDetailWebUrl(String str) {
        this.detailWebUrl = str;
    }

    public void setDetailWebUrlTitle(String str) {
        this.detailWebUrlTitle = str;
    }

    public void setDisclaimer(ChallengeDisclaimer challengeDisclaimer) {
        this.disclaimer = challengeDisclaimer;
    }

    public void setExpireTime(long j) {
        this.expireTime = j;
    }

    public void setId(String str) {
        this.id = str;
    }

    public void setMusicId(String str) {
        this.musicId = str;
    }

    public void setScreenDesc(String str) {
        this.screenDesc = str;
    }

    public void setScreenIcon(UrlModel urlModel) {
        this.screenIcon = urlModel;
    }

    public void setSecAdOwnerId(String str) {
        this.secAdOwnerId = str;
    }

    public void setTaskDetailLiteStruct(TaskDetailLiteStruct taskDetailLiteStruct) {
        this.taskDetailLiteStruct = taskDetailLiteStruct;
    }

    public CommerceSticker(Parcel parcel) {
        this.id = parcel.readString();
        this.adOwnerId = parcel.readString();
        this.adOwnerFollowStatus = parcel.readInt();
        this.secAdOwnerId = parcel.readString();
        this.adOwnerName = parcel.readString();
        this.disclaimer = (ChallengeDisclaimer) parcel.readParcelable(ChallengeDisclaimer.class.getClassLoader());
        this.detailDesc = parcel.readString();
        this.detailLetters = parcel.readString();
        this.detailOpenUrl = parcel.readString();
        this.detailWebUrl = parcel.readString();
        this.detailWebUrlTitle = parcel.readString();
        this.musicId = parcel.readString();
        this.challengeId = parcel.readString();
        this.screenDesc = parcel.readString();
        this.screenIcon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.expireTime = parcel.readLong();
        this.commerceStickerUnlockInfo = (CommerceStickerUnlockInfo) parcel.readParcelable(CommerceStickerUnlockInfo.class.getClassLoader());
        this.taskDetailLiteStruct = (TaskDetailLiteStruct) parcel.readParcelable(TaskDetailLiteStruct.class.getClassLoader());
        this.flashId = parcel.readString();
    }
}
