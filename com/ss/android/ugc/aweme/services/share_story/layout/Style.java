package com.ss.android.ugc.aweme.services.share_story.layout;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class Style implements Parcelable, Serializable {
    public static final Parcelable.Creator<Style> CREATOR = new Creator();

    @SerializedName("color")
    public String color;

    @SerializedName("cornerRadiusValue")
    public Float cornerRadiusValue;

    @SerializedName("enableCornerRadius")
    public Boolean enableCornerRadius;

    @SerializedName("enableShadow")
    public Boolean enableShadow;

    @SerializedName("fontSize")
    public Float fontSize;

    @SerializedName("maxLines")
    public Integer maxLines;

    @SerializedName("originalHeight")
    public Float originalHeight;

    @SerializedName("originalWidth")
    public Float originalWidth;

    @SerializedName("shadowColor")
    public String shadowColor;

    @SerializedName("textColor")
    public String textColor;

    public static final class Creator implements Parcelable.Creator<Style> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Style createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new Style();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Style[] newArray(int i) {
            return new Style[i];
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final String getColor() {
        return this.color;
    }

    public final Float getCornerRadiusValue() {
        return this.cornerRadiusValue;
    }

    public final Boolean getEnableCornerRadius() {
        return this.enableCornerRadius;
    }

    public final Boolean getEnableShadow() {
        return this.enableShadow;
    }

    public final Float getFontSize() {
        return this.fontSize;
    }

    public final Integer getMaxLines() {
        return this.maxLines;
    }

    public final Float getOriginalHeight() {
        return this.originalHeight;
    }

    public final Float getOriginalWidth() {
        return this.originalWidth;
    }

    public final String getShadowColor() {
        return this.shadowColor;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public final void setColor(String str) {
        this.color = str;
    }

    public final void setCornerRadiusValue(Float f) {
        this.cornerRadiusValue = f;
    }

    public final void setEnableCornerRadius(Boolean bool) {
        this.enableCornerRadius = bool;
    }

    public final void setEnableShadow(Boolean bool) {
        this.enableShadow = bool;
    }

    public final void setFontSize(Float f) {
        this.fontSize = f;
    }

    public final void setMaxLines(Integer num) {
        this.maxLines = num;
    }

    public final void setOriginalHeight(Float f) {
        this.originalHeight = f;
    }

    public final void setOriginalWidth(Float f) {
        this.originalWidth = f;
    }

    public final void setShadowColor(String str) {
        this.shadowColor = str;
    }

    public final void setTextColor(String str) {
        this.textColor = str;
    }
}
