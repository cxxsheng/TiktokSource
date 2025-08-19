package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes12.dex */
public final class EmotionDisplay implements Serializable, Parcelable {
    public static final Parcelable.Creator<EmotionDisplay> CREATOR = new C445510HSg(EmotionDisplay.class);

    @SerializedName("color")
    public EmotionColor color;

    @SerializedName("icon")
    public EmotionIcon icon;

    @SerializedName("text")
    public String text;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.text);
        parcel.writeParcelable(this.icon, i);
        parcel.writeParcelable(this.color, i);
    }

    public EmotionDisplay() {
    }

    public final EmotionColor getColor() {
        return this.color;
    }

    public final EmotionIcon getIcon() {
        return this.icon;
    }

    public final String getText() {
        return this.text;
    }

    public final void setColor(EmotionColor emotionColor) {
        this.color = emotionColor;
    }

    public final void setIcon(EmotionIcon emotionIcon) {
        this.icon = emotionIcon;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public EmotionDisplay(Parcel parcel) {
        this.text = parcel.readString();
        this.icon = (EmotionIcon) parcel.readParcelable(EmotionIcon.class.getClassLoader());
        this.color = (EmotionColor) parcel.readParcelable(EmotionColor.class.getClassLoader());
    }
}
