package com.ss.android.ugc.aweme.emoji.bean;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes29.dex */
public final class BackgroundImage implements Serializable, Parcelable {
    public static final Parcelable.Creator<BackgroundImage> CREATOR = new C445510HSg(BackgroundImage.class);

    @SerializedName("animate_background")
    public AnimateBackground animateBackground;

    @SerializedName("decoration_list")
    public List<ImageStruct> decorationList;

    @SerializedName("default_text")
    public String defaultText;

    @SerializedName("font_setting")
    public FontSetting fontSetting;

    @SerializedName("id")
    public String id;

    @SerializedName("preview_image")
    public ImageStruct previewImage;

    @SerializedName("static_background")
    public StretchImage staticBackground;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.id);
        parcel.writeString(this.defaultText);
        parcel.writeParcelable(this.fontSetting, i);
        parcel.writeParcelable(this.animateBackground, i);
        parcel.writeParcelable(this.staticBackground, i);
        parcel.writeParcelable(this.previewImage, i);
        parcel.writeTypedList(this.decorationList);
    }

    public BackgroundImage() {
    }

    public final AnimateBackground getAnimateBackground() {
        return this.animateBackground;
    }

    public final List<ImageStruct> getDecorationList() {
        return this.decorationList;
    }

    public final String getDefaultText() {
        return this.defaultText;
    }

    public final FontSetting getFontSetting() {
        return this.fontSetting;
    }

    public final String getId() {
        return this.id;
    }

    public final ImageStruct getPreviewImage() {
        return this.previewImage;
    }

    public final StretchImage getStaticBackground() {
        return this.staticBackground;
    }

    public final void setAnimateBackground(AnimateBackground animateBackground) {
        this.animateBackground = animateBackground;
    }

    public final void setDecorationList(List<ImageStruct> list) {
        this.decorationList = list;
    }

    public final void setDefaultText(String str) {
        this.defaultText = str;
    }

    public final void setFontSetting(FontSetting fontSetting) {
        this.fontSetting = fontSetting;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setPreviewImage(ImageStruct imageStruct) {
        this.previewImage = imageStruct;
    }

    public final void setStaticBackground(StretchImage stretchImage) {
        this.staticBackground = stretchImage;
    }

    public BackgroundImage(Parcel parcel) {
        this.id = parcel.readString();
        this.defaultText = parcel.readString();
        this.fontSetting = (FontSetting) parcel.readParcelable(FontSetting.class.getClassLoader());
        this.animateBackground = (AnimateBackground) parcel.readParcelable(AnimateBackground.class.getClassLoader());
        this.staticBackground = (StretchImage) parcel.readParcelable(StretchImage.class.getClassLoader());
        this.previewImage = (ImageStruct) parcel.readParcelable(ImageStruct.class.getClassLoader());
        this.decorationList = parcel.createTypedArrayList(ImageStruct.CREATOR);
    }
}
