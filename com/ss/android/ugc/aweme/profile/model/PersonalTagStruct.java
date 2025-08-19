package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes33.dex */
public class PersonalTagStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<PersonalTagStruct> CREATOR = new C445510HSg(PersonalTagStruct.class);

    @SerializedName("action")
    public String action;

    @SerializedName("background_color_dark")
    public String backgroundColorDark;

    @SerializedName("background_color_light")
    public String backgroundColorLight;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("light_tag_image_url")
    public String lightImageUrl;

    @SerializedName("link_type")
    public String linkype;

    @SerializedName("mob_params")
    public String mobParams;

    @SerializedName("tag_image_url")
    public String tagImageUrl;

    @SerializedName("personal_tag_type")
    public int tagType;

    @SerializedName("text")
    public String text;

    @SerializedName("text_color_dark")
    public String textColorDark;

    @SerializedName("text_color_light")
    public String textColorLight;

    public interface TagType {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.text);
        parcel.writeString(this.action);
        parcel.writeString(this.linkype);
        parcel.writeString(this.content);
        parcel.writeString(this.tagImageUrl);
        parcel.writeInt(this.tagType);
        parcel.writeString(this.lightImageUrl);
        parcel.writeString(this.textColorLight);
        parcel.writeString(this.textColorDark);
        parcel.writeString(this.backgroundColorLight);
        parcel.writeString(this.backgroundColorDark);
        parcel.writeString(this.mobParams);
    }

    public PersonalTagStruct() {
    }

    public String getAction() {
        return this.action;
    }

    public String getBackgroundColorDark() {
        return this.backgroundColorDark;
    }

    public String getBackgroundColorLight() {
        return this.backgroundColorLight;
    }

    public String getContent() {
        return this.content;
    }

    public String getLightImageUrl() {
        return this.lightImageUrl;
    }

    public String getLinkype() {
        return this.linkype;
    }

    public String getMobParams() {
        return this.mobParams;
    }

    public String getTagImageUrl() {
        return this.tagImageUrl;
    }

    public int getTagType() {
        return this.tagType;
    }

    public String getText() {
        return this.text;
    }

    public String getTextColorDark() {
        return this.textColorDark;
    }

    public String getTextColorLight() {
        return this.textColorLight;
    }

    public int hashCode() {
        return Objects.hash(this.text, this.action, this.linkype, this.content, this.tagImageUrl, Integer.valueOf(this.tagType), this.lightImageUrl, this.textColorLight, this.textColorDark, this.backgroundColorLight, this.backgroundColorDark, this.mobParams);
    }

    public void setAction(String str) {
        this.action = str;
    }

    public void setBackgroundColorDark(String str) {
        this.backgroundColorDark = str;
    }

    public void setBackgroundColorLight(String str) {
        this.backgroundColorLight = str;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setLightImageUrl(String str) {
        this.lightImageUrl = str;
    }

    public void setLinkype(String str) {
        this.linkype = str;
    }

    public void setMobParams(String str) {
        this.mobParams = str;
    }

    public void setTagImageUrl(String str) {
        this.tagImageUrl = str;
    }

    public void setTagType(int i) {
        this.tagType = i;
    }

    public void setText(String str) {
        this.text = str;
    }

    public void setTextColorDark(String str) {
        this.textColorDark = str;
    }

    public void setTextColorLight(String str) {
        this.textColorLight = str;
    }

    public PersonalTagStruct(Parcel parcel) {
        this.text = parcel.readString();
        this.action = parcel.readString();
        this.linkype = parcel.readString();
        this.content = parcel.readString();
        this.tagImageUrl = parcel.readString();
        this.tagType = parcel.readInt();
        this.lightImageUrl = parcel.readString();
        this.textColorLight = parcel.readString();
        this.textColorDark = parcel.readString();
        this.backgroundColorLight = parcel.readString();
        this.backgroundColorDark = parcel.readString();
        this.mobParams = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PersonalTagStruct)) {
            return false;
        }
        PersonalTagStruct personalTagStruct = (PersonalTagStruct) obj;
        if (this.tagType == personalTagStruct.tagType && Objects.equals(this.text, personalTagStruct.text) && Objects.equals(this.action, personalTagStruct.action) && Objects.equals(this.linkype, personalTagStruct.linkype) && Objects.equals(this.content, personalTagStruct.content) && Objects.equals(this.tagImageUrl, personalTagStruct.tagImageUrl) && Objects.equals(this.lightImageUrl, personalTagStruct.lightImageUrl) && Objects.equals(this.textColorLight, personalTagStruct.textColorLight) && Objects.equals(this.textColorDark, personalTagStruct.textColorDark) && Objects.equals(this.backgroundColorLight, personalTagStruct.backgroundColorLight) && Objects.equals(this.backgroundColorDark, personalTagStruct.backgroundColorDark) && Objects.equals(this.mobParams, personalTagStruct.mobParams)) {
            return true;
        }
        return false;
    }
}
