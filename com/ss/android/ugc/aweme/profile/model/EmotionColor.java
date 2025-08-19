package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.io.Serializable;

/* loaded from: classes51.dex */
public final class EmotionColor implements Serializable, Parcelable {
    public static final Parcelable.Creator<EmotionColor> CREATOR = new C445510HSg(EmotionColor.class);

    @SerializedName("color_id")
    public String colorId;

    @SerializedName("color_str")
    public String colorStr;

    @SerializedName("dark")
    public GradientColor dark;

    @SerializedName(LiveAudienceAvatarConfig.DEFAULT)
    public GradientColor normal;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.colorId);
        parcel.writeString(this.colorStr);
        parcel.writeParcelable(this.normal, i);
        parcel.writeParcelable(this.dark, i);
    }

    public EmotionColor() {
    }

    public final String getColorId() {
        return this.colorId;
    }

    public final String getColorStr() {
        return this.colorStr;
    }

    public final GradientColor getDark() {
        return this.dark;
    }

    public final GradientColor getNormal() {
        return this.normal;
    }

    public final void setColorId(String str) {
        this.colorId = str;
    }

    public final void setColorStr(String str) {
        this.colorStr = str;
    }

    public final void setDark(GradientColor gradientColor) {
        this.dark = gradientColor;
    }

    public final void setNormal(GradientColor gradientColor) {
        this.normal = gradientColor;
    }

    public EmotionColor(Parcel parcel) {
        this.colorId = parcel.readString();
        this.colorStr = parcel.readString();
        this.normal = (GradientColor) parcel.readParcelable(GradientColor.class.getClassLoader());
        this.dark = (GradientColor) parcel.readParcelable(GradientColor.class.getClassLoader());
    }
}
