package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class InstantAddressInfo implements Serializable {

    @SerializedName("address_source")
    public String addressSource;

    @SerializedName("background_color")
    public String backgroundColor;

    @SerializedName("button_schema")
    public String buttonSchema;

    @SerializedName("button_text")
    public String buttonText;

    @SerializedName("button_text_color")
    public String buttonTextColor;

    @SerializedName("icon_url")
    public String iconUrl;

    @SerializedName("show_address")
    public Integer showAddress;

    @SerializedName("text")
    public String text;

    @SerializedName("text_color")
    public String textColor;

    public final InstantAddressInfo copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, Integer num, String str8) {
        return new InstantAddressInfo(str, str2, str3, str4, str5, str6, str7, num, str8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InstantAddressInfo)) {
            return false;
        }
        InstantAddressInfo instantAddressInfo = (InstantAddressInfo) obj;
        return Intrinsics.areEqual(this.text, instantAddressInfo.text) && Intrinsics.areEqual(this.backgroundColor, instantAddressInfo.backgroundColor) && Intrinsics.areEqual(this.textColor, instantAddressInfo.textColor) && Intrinsics.areEqual(this.buttonText, instantAddressInfo.buttonText) && Intrinsics.areEqual(this.buttonSchema, instantAddressInfo.buttonSchema) && Intrinsics.areEqual(this.buttonTextColor, instantAddressInfo.buttonTextColor) && Intrinsics.areEqual(this.iconUrl, instantAddressInfo.iconUrl) && Intrinsics.areEqual(this.showAddress, instantAddressInfo.showAddress) && Intrinsics.areEqual(this.addressSource, instantAddressInfo.addressSource);
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.backgroundColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.textColor;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.buttonText;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.buttonSchema;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.buttonTextColor;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.iconUrl;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Integer num = this.showAddress;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        String str8 = this.addressSource;
        return iHashCode8 + (str8 != null ? str8.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InstantAddressInfo(text=");
        sb.append(this.text);
        sb.append(", backgroundColor=");
        sb.append(this.backgroundColor);
        sb.append(", textColor=");
        sb.append(this.textColor);
        sb.append(", buttonText=");
        sb.append(this.buttonText);
        sb.append(", buttonSchema=");
        sb.append(this.buttonSchema);
        sb.append(", buttonTextColor=");
        sb.append(this.buttonTextColor);
        sb.append(", iconUrl=");
        sb.append(this.iconUrl);
        sb.append(", showAddress=");
        sb.append(this.showAddress);
        sb.append(", addressSource=");
        sb.append(this.addressSource);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAddressSource() {
        return this.addressSource;
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final String getButtonSchema() {
        return this.buttonSchema;
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final String getButtonTextColor() {
        return this.buttonTextColor;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final Integer getShowAddress() {
        return this.showAddress;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public InstantAddressInfo() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public final void setAddressSource(String str) {
        this.addressSource = str;
    }

    public final void setBackgroundColor(String str) {
        this.backgroundColor = str;
    }

    public final void setButtonSchema(String str) {
        this.buttonSchema = str;
    }

    public final void setButtonText(String str) {
        this.buttonText = str;
    }

    public final void setButtonTextColor(String str) {
        this.buttonTextColor = str;
    }

    public final void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public final void setShowAddress(Integer num) {
        this.showAddress = num;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setTextColor(String str) {
        this.textColor = str;
    }

    public InstantAddressInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, Integer num, String str8) {
        this.text = str;
        this.backgroundColor = str2;
        this.textColor = str3;
        this.buttonText = str4;
        this.buttonSchema = str5;
        this.buttonTextColor = str6;
        this.iconUrl = str7;
        this.showAddress = num;
        this.addressSource = str8;
    }
}
