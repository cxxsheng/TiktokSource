package com.ss.android.ugc.aweme.emoji.bean;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.service.model.IBusinessData;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes29.dex */
public final class DanmuEmoji extends IBusinessData implements Serializable {
    public static final Parcelable.Creator<DanmuEmoji> CREATOR = new C445510HSg(DanmuEmoji.class);

    @SerializedName("activity_scene")
    public String activityScene;

    @SerializedName("background_image")
    public StretchImage backgroundImage;

    @SerializedName("background_image_list")
    public List<BackgroundImage> backgroundImageList;

    @SerializedName("button_text")
    public String buttonText;

    @SerializedName("commerce_image_list")
    public List<CommerceSetting> commerceImageList;

    @SerializedName("end_time")
    public long endTime;

    @SerializedName("favorite_icon")
    public String favoriteIcon;

    @SerializedName("placeholder_text")
    public String placeholderText;

    @SerializedName("random_text_list")
    public List<String> randomTextList;

    @SerializedName("start_time")
    public long startTime;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public DanmuEmoji(Parcel parcel) {
        super(parcel);
        this.title = parcel.readString();
        this.backgroundImage = (StretchImage) parcel.readParcelable(StretchImage.class.getClassLoader());
        this.placeholderText = parcel.readString();
        this.randomTextList = parcel.createStringArrayList();
        this.startTime = parcel.readLong();
        this.endTime = parcel.readLong();
        this.favoriteIcon = parcel.readString();
        this.buttonText = parcel.readString();
        this.backgroundImageList = parcel.createTypedArrayList(BackgroundImage.CREATOR);
        this.activityScene = parcel.readString();
        this.commerceImageList = parcel.createTypedArrayList(CommerceSetting.CREATOR);
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IBusinessData, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IBusinessData, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.title);
        parcel.writeParcelable(this.backgroundImage, i);
        parcel.writeString(this.placeholderText);
        parcel.writeStringList(this.randomTextList);
        parcel.writeLong(this.startTime);
        parcel.writeLong(this.endTime);
        parcel.writeString(this.favoriteIcon);
        parcel.writeString(this.buttonText);
        parcel.writeTypedList(this.backgroundImageList);
        parcel.writeString(this.activityScene);
        parcel.writeTypedList(this.commerceImageList);
    }

    public DanmuEmoji() {
    }

    public final String getActivityScene() {
        return this.activityScene;
    }

    public final StretchImage getBackgroundImage() {
        return this.backgroundImage;
    }

    public final List<BackgroundImage> getBackgroundImageList() {
        return this.backgroundImageList;
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final List<CommerceSetting> getCommerceImageList() {
        return this.commerceImageList;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final String getFavoriteIcon() {
        return this.favoriteIcon;
    }

    public final String getPlaceholderText() {
        return this.placeholderText;
    }

    public final List<String> getRandomTextList() {
        return this.randomTextList;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setActivityScene(String str) {
        this.activityScene = str;
    }

    public final void setBackgroundImage(StretchImage stretchImage) {
        this.backgroundImage = stretchImage;
    }

    public final void setBackgroundImageList(List<BackgroundImage> list) {
        this.backgroundImageList = list;
    }

    public final void setButtonText(String str) {
        this.buttonText = str;
    }

    public final void setCommerceImageList(List<CommerceSetting> list) {
        this.commerceImageList = list;
    }

    public final void setEndTime(long j) {
        this.endTime = j;
    }

    public final void setFavoriteIcon(String str) {
        this.favoriteIcon = str;
    }

    public final void setPlaceholderText(String str) {
        this.placeholderText = str;
    }

    public final void setRandomTextList(List<String> list) {
        this.randomTextList = list;
    }

    public final void setStartTime(long j) {
        this.startTime = j;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}
