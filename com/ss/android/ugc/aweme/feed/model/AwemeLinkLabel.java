package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AwemeLinkLabel implements Serializable, Parcelable {
    public static final Parcelable.Creator<AwemeLinkLabel> CREATOR = new C445510HSg(AwemeLinkLabel.class);

    @SerializedName("color")
    public final String color;

    @SerializedName("color_icon")
    public final String colorIcon;

    @SerializedName("color_text")
    public final String colorText;

    @SerializedName("icon")
    public final UrlModel icon;

    @SerializedName("show_seconds")
    public final int showSeconds;

    @SerializedName("style_type")
    public final int styleType;

    @SerializedName("text")
    public final String text;

    @SerializedName("type")
    public final int type;

    @SerializedName("white_color_icon")
    public final String whiteColorIcon;

    @SerializedName("white_color_text")
    public final String whiteColorText;

    public AwemeLinkLabel(Parcel parcel) {
        this.color = parcel.readString();
        this.text = parcel.readString();
        this.colorText = parcel.readString();
        this.whiteColorText = parcel.readString();
        this.type = parcel.readInt();
        this.colorIcon = parcel.readString();
        this.whiteColorIcon = parcel.readString();
        this.styleType = parcel.readInt();
        this.showSeconds = parcel.readInt();
        this.icon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
    }

    public final AwemeLinkLabel copy(String str, String str2, String str3, String str4, int i, String str5, String str6, int i2, int i3, UrlModel urlModel) {
        return new AwemeLinkLabel(str, str2, str3, str4, i, str5, str6, i2, i3, urlModel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AwemeLinkLabel)) {
            return false;
        }
        AwemeLinkLabel awemeLinkLabel = (AwemeLinkLabel) obj;
        return Intrinsics.areEqual(this.color, awemeLinkLabel.color) && Intrinsics.areEqual(this.text, awemeLinkLabel.text) && Intrinsics.areEqual(this.colorText, awemeLinkLabel.colorText) && Intrinsics.areEqual(this.whiteColorText, awemeLinkLabel.whiteColorText) && this.type == awemeLinkLabel.type && Intrinsics.areEqual(this.colorIcon, awemeLinkLabel.colorIcon) && Intrinsics.areEqual(this.whiteColorIcon, awemeLinkLabel.whiteColorIcon) && this.styleType == awemeLinkLabel.styleType && this.showSeconds == awemeLinkLabel.showSeconds && Intrinsics.areEqual(this.icon, awemeLinkLabel.icon);
    }

    public int hashCode() {
        String str = this.color;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.text;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.colorText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.whiteColorText;
        int iHashCode4 = (((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.type) * 31;
        String str5 = this.colorIcon;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.whiteColorIcon;
        int iHashCode6 = (((((iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.styleType) * 31) + this.showSeconds) * 31;
        UrlModel urlModel = this.icon;
        return iHashCode6 + (urlModel != null ? urlModel.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeLinkLabel(color=");
        sb.append(this.color);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", colorText=");
        sb.append(this.colorText);
        sb.append(", whiteColorText=");
        sb.append(this.whiteColorText);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", colorIcon=");
        sb.append(this.colorIcon);
        sb.append(", whiteColorIcon=");
        sb.append(this.whiteColorIcon);
        sb.append(", styleType=");
        sb.append(this.styleType);
        sb.append(", showSeconds=");
        sb.append(this.showSeconds);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.color);
        parcel.writeString(this.text);
        parcel.writeString(this.colorText);
        parcel.writeString(this.whiteColorText);
        parcel.writeInt(this.type);
        parcel.writeString(this.colorIcon);
        parcel.writeString(this.whiteColorIcon);
        parcel.writeInt(this.styleType);
        parcel.writeInt(this.showSeconds);
        parcel.writeParcelable(this.icon, i);
    }

    public final String getColor() {
        return this.color;
    }

    public final String getColorIcon() {
        return this.colorIcon;
    }

    public final String getColorText() {
        return this.colorText;
    }

    public final UrlModel getIcon() {
        return this.icon;
    }

    public final int getShowSeconds() {
        return this.showSeconds;
    }

    public final int getStyleType() {
        return this.styleType;
    }

    public final String getText() {
        return this.text;
    }

    public final int getType() {
        return this.type;
    }

    public final String getWhiteColorIcon() {
        return this.whiteColorIcon;
    }

    public final String getWhiteColorText() {
        return this.whiteColorText;
    }

    public AwemeLinkLabel(String str, String str2, String str3, String str4, int i, String str5, String str6, int i2, int i3, UrlModel urlModel) {
        this.color = str;
        this.text = str2;
        this.colorText = str3;
        this.whiteColorText = str4;
        this.type = i;
        this.colorIcon = str5;
        this.whiteColorIcon = str6;
        this.styleType = i2;
        this.showSeconds = i3;
        this.icon = urlModel;
    }
}
