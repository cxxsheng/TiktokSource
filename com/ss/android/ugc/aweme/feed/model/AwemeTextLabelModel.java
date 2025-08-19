package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;

/* loaded from: classes40.dex */
public class AwemeTextLabelModel implements Serializable, Parcelable {

    @SerializedName("color")
    public String bgColor;

    @SerializedName("text")
    public String labelName;

    @SerializedName("type")
    public int labelType;

    @SerializedName("position")
    public int position;

    @SerializedName("show_seconds")
    public float showSeconds;

    @SerializedName("style_type")
    public int styleType;

    @SerializedName("color_text")
    public String textColor;

    @SerializedName("web_url")
    public String webUrl;

    @SerializedName("white_color")
    public String whiteBgColor;

    @SerializedName("white_color_text")
    public String whiteTextColor;
    public static final Parcelable.Creator<AwemeTextLabelModel> CREATOR = new C445510HSg(AwemeTextLabelModel.class);
    public static final ProtoAdapter<AwemeTextLabelModel> ADAPTER = new ProtobufVideoTextStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.labelName);
        parcel.writeString(this.bgColor);
        parcel.writeString(this.whiteBgColor);
        parcel.writeString(this.textColor);
        parcel.writeString(this.whiteTextColor);
        parcel.writeInt(this.labelType);
        parcel.writeFloat(this.showSeconds);
        parcel.writeInt(this.styleType);
        parcel.writeInt(this.position);
        parcel.writeString(this.webUrl);
    }

    public AwemeTextLabelModel() {
    }

    public String getBgColor() {
        return this.bgColor;
    }

    public String getLabelName() {
        return this.labelName;
    }

    public int getLabelType() {
        return this.labelType;
    }

    public int getPosition() {
        return this.position;
    }

    public float getShowSeconds() {
        return this.showSeconds;
    }

    public int getStyleType() {
        return this.styleType;
    }

    public String getTextColor() {
        return this.textColor;
    }

    public String getWebUrl() {
        return this.webUrl;
    }

    public String getWhiteBgColor() {
        return this.whiteBgColor;
    }

    public String getWhiteTextColor() {
        return this.whiteTextColor;
    }

    public boolean isAdHollowText() {
        if (!TextUtils.isEmpty(this.textColor) && this.textColor.endsWith("00000000")) {
            return true;
        }
        return false;
    }

    public void setBgColor(String str) {
        this.bgColor = str;
    }

    public void setLabelName(String str) {
        this.labelName = str;
    }

    public void setLabelType(int i) {
        this.labelType = i;
    }

    public void setPosition(int i) {
        this.position = i;
    }

    public void setShowSeconds(float f) {
        this.showSeconds = f;
    }

    public void setStyleType(int i) {
        this.styleType = i;
    }

    public void setTextColor(String str) {
        this.textColor = str;
    }

    public void setWebUrl(String str) {
        this.webUrl = str;
    }

    public void setWhiteBgColor(String str) {
        this.whiteBgColor = str;
    }

    public void setWhiteTextColor(String str) {
        this.whiteTextColor = str;
    }

    public AwemeTextLabelModel(Parcel parcel) {
        this.labelName = parcel.readString();
        this.bgColor = parcel.readString();
        this.whiteBgColor = parcel.readString();
        this.textColor = parcel.readString();
        this.whiteTextColor = parcel.readString();
        this.labelType = parcel.readInt();
        this.showSeconds = parcel.readFloat();
        this.styleType = parcel.readInt();
        this.position = parcel.readInt();
        this.webUrl = parcel.readString();
    }
}
