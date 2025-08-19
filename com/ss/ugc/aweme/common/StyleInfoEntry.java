package com.ss.ugc.aweme.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.common.StyleInfoEntry;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class StyleInfoEntry implements Parcelable, Serializable {
    public static final Parcelable.Creator<StyleInfoEntry> CREATOR = new Parcelable.Creator<StyleInfoEntry>() { // from class: X.0TQy
        @Override // android.os.Parcelable.Creator
        public final StyleInfoEntry[] newArray(int i) {
            return new StyleInfoEntry[i];
        }

        @Override // android.os.Parcelable.Creator
        public final StyleInfoEntry createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new StyleInfoEntry(parcel.readLong(), parcel.readLong(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt());
        }
    };

    @SerializedName("align_type")
    public int alignType;

    @SerializedName("bg_style")
    public int bgStyle;

    @SerializedName("font_id")
    public String fontId;

    @SerializedName("font_size")
    public int fontSize;

    @SerializedName("text_border_color")
    public long textBorderColor;

    @SerializedName("text_color")
    public long textColor;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.textColor);
        dest.writeLong(this.textBorderColor);
        dest.writeString(this.fontId);
        dest.writeInt(this.fontSize);
        dest.writeInt(this.bgStyle);
        dest.writeInt(this.alignType);
    }

    public final int getAlignType() {
        return this.alignType;
    }

    public final int getBgStyle() {
        return this.bgStyle;
    }

    public final String getFontId() {
        return this.fontId;
    }

    public final int getFontSize() {
        return this.fontSize;
    }

    public final long getTextBorderColor() {
        return this.textBorderColor;
    }

    public final long getTextColor() {
        return this.textColor;
    }

    public StyleInfoEntry() {
        this(0L, 0L, null, 28, 0, 1);
    }

    public final void setAlignType(int i) {
        this.alignType = i;
    }

    public final void setBgStyle(int i) {
        this.bgStyle = i;
    }

    public final void setFontId(String str) {
        this.fontId = str;
    }

    public final void setFontSize(int i) {
        this.fontSize = i;
    }

    public final void setTextBorderColor(long j) {
        this.textBorderColor = j;
    }

    public final void setTextColor(long j) {
        this.textColor = j;
    }

    public StyleInfoEntry(long j, long j2, String str, int i, int i2, int i3) {
        this.textColor = j;
        this.textBorderColor = j2;
        this.fontId = str;
        this.fontSize = i;
        this.bgStyle = i2;
        this.alignType = i3;
    }
}
