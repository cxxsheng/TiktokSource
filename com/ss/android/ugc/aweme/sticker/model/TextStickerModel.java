package com.ss.android.ugc.aweme.sticker.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.sticker.model.TextStickerModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class TextStickerModel implements Parcelable {
    public static final Parcelable.Creator<TextStickerModel> CREATOR = new Parcelable.Creator<TextStickerModel>() { // from class: X.0FvA
        @Override // android.os.Parcelable.Creator
        public final TextStickerModel[] newArray(int i) {
            return new TextStickerModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final TextStickerModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new TextStickerModel(parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readInt(), parcel.readInt());
        }
    };

    @SerializedName("align")
    public int align;

    @SerializedName("bg_mode")
    public int bgMode;

    @SerializedName("color")
    public int color;

    @SerializedName("mEndTime")
    public int endTime;
    public int fontSize;

    @SerializedName("font_size_dp")
    public int fontSizeDp;
    public String fontType;

    @SerializedName("max_width")
    public int maxWidth;

    @SerializedName("r")
    public float rotation;

    @SerializedName("s")
    public float scale;

    @SerializedName("mStartTime")
    public int startTime;

    @SerializedName("text_str")
    public String textStr;
    public float x;
    public float y;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.textStr);
        dest.writeInt(this.color);
        dest.writeInt(this.align);
        dest.writeInt(this.startTime);
        dest.writeInt(this.endTime);
        dest.writeFloat(this.x);
        dest.writeFloat(this.y);
        dest.writeFloat(this.rotation);
        dest.writeFloat(this.scale);
        dest.writeInt(this.fontSize);
        dest.writeInt(this.fontSizeDp);
        dest.writeString(this.fontType);
        dest.writeInt(this.bgMode);
        dest.writeInt(this.maxWidth);
    }

    public final int getAlign() {
        return this.align;
    }

    public final int getBgMode() {
        return this.bgMode;
    }

    public final int getColor() {
        return this.color;
    }

    public final int getEndTime() {
        return this.endTime;
    }

    public final int getFontSize() {
        return this.fontSize;
    }

    public final int getFontSizeDp() {
        return this.fontSizeDp;
    }

    public final String getFontType() {
        return this.fontType;
    }

    public final int getMaxWidth() {
        return this.maxWidth;
    }

    public final float getRotation() {
        return this.rotation;
    }

    public final float getScale() {
        return this.scale;
    }

    public final int getStartTime() {
        return this.startTime;
    }

    public final String getTextStr() {
        return this.textStr;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }

    public TextStickerModel(String str, int i, int i2, int i3, int i4, float f) {
        this(str, i, i2, i3, i4, f, 0.0f, 0.0f, 1.0f, 28, 0, null, 0, -1);
    }

    public TextStickerModel(String str, int i, int i2, int i3, int i4, float f, float f2) {
        this(str, i, i2, i3, i4, f, f2, 0.0f, 1.0f, 28, 0, null, 0, -1);
    }

    public TextStickerModel(String str, int i, int i2, int i3, int i4, float f, float f2, float f3) {
        this(str, i, i2, i3, i4, f, f2, f3, 1.0f, 28, 0, null, 0, -1);
    }

    public TextStickerModel(String str, int i, int i2, int i3, int i4, float f, float f2, float f3, float f4) {
        this(str, i, i2, i3, i4, f, f2, f3, f4, 28, 0, null, 0, -1);
    }

    public TextStickerModel(String str, int i, int i2, int i3, int i4, float f, float f2, float f3, float f4, int i5) {
        this(str, i, i2, i3, i4, f, f2, f3, f4, i5, 0, null, 0, -1);
    }

    public TextStickerModel(String str, int i, int i2, int i3, int i4, float f, float f2, float f3, float f4, int i5, int i6) {
        this(str, i, i2, i3, i4, f, f2, f3, f4, i5, i6, null, 0, -1);
    }

    public TextStickerModel(String str, int i, int i2, int i3, int i4, float f, float f2, float f3, float f4, int i5, int i6, String str2) {
        this(str, i, i2, i3, i4, f, f2, f3, f4, i5, i6, str2, 0, -1);
    }

    public TextStickerModel(String str, int i, int i2, int i3, int i4, float f, float f2, float f3, float f4, int i5, int i6, String str2, int i7) {
        this(str, i, i2, i3, i4, f, f2, f3, f4, i5, i6, str2, i7, -1);
    }

    public TextStickerModel() {
        this(null, 0, 0, 0, 0, 0.0f, 0.0f, 0.0f, 1.0f, 28, 0, null, 0, -1);
    }

    public final void setAlign(int i) {
        this.align = i;
    }

    public final void setBgMode(int i) {
        this.bgMode = i;
    }

    public final void setColor(int i) {
        this.color = i;
    }

    public final void setEndTime(int i) {
        this.endTime = i;
    }

    public final void setFontSize(int i) {
        this.fontSize = i;
    }

    public final void setFontSizeDp(int i) {
        this.fontSizeDp = i;
    }

    public final void setFontType(String str) {
        this.fontType = str;
    }

    public final void setMaxWidth(int i) {
        this.maxWidth = i;
    }

    public final void setRotation(float f) {
        this.rotation = f;
    }

    public final void setScale(float f) {
        this.scale = f;
    }

    public final void setStartTime(int i) {
        this.startTime = i;
    }

    public final void setTextStr(String str) {
        this.textStr = str;
    }

    public final void setX(float f) {
        this.x = f;
    }

    public final void setY(float f) {
        this.y = f;
    }

    public TextStickerModel(String str) {
        this(str, 0, 0, 0, 0, 0.0f, 0.0f, 0.0f, 1.0f, 28, 0, null, 0, -1);
    }

    public TextStickerModel(String str, int i) {
        this(str, i, 0, 0, 0, 0.0f, 0.0f, 0.0f, 1.0f, 28, 0, null, 0, -1);
    }

    public TextStickerModel(String str, int i, int i2) {
        this(str, i, i2, 0, 0, 0.0f, 0.0f, 0.0f, 1.0f, 28, 0, null, 0, -1);
    }

    public TextStickerModel(String str, int i, int i2, int i3) {
        this(str, i, i2, i3, 0, 0.0f, 0.0f, 0.0f, 1.0f, 28, 0, null, 0, -1);
    }

    public TextStickerModel(String str, int i, int i2, int i3, int i4) {
        this(str, i, i2, i3, i4, 0.0f, 0.0f, 0.0f, 1.0f, 28, 0, null, 0, -1);
    }

    public TextStickerModel(String str, int i, int i2, int i3, int i4, float f, float f2, float f3, float f4, int i5, int i6, String str2, int i7, int i8) {
        this.textStr = str;
        this.color = i;
        this.align = i2;
        this.startTime = i3;
        this.endTime = i4;
        this.x = f;
        this.y = f2;
        this.rotation = f3;
        this.scale = f4;
        this.fontSize = i5;
        this.fontSizeDp = i6;
        this.fontType = str2;
        this.bgMode = i7;
        this.maxWidth = i8;
    }
}
