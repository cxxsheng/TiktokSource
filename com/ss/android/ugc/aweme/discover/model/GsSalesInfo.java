package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class GsSalesInfo implements Serializable {

    @SerializedName("amount")
    public final Long amount;

    @SerializedName("avatar_images")
    public final ArrayList<String> avatarImages;

    @SerializedName("background_gradient_color")
    public final GradientStruct backgroundGradientColor;

    @SerializedName("border_color")
    public final String borderColor;

    @SerializedName("suffix_text")
    public final String suffixText;

    @SerializedName("text_color")
    public final String textColor;

    public final GsSalesInfo copy(ArrayList<String> arrayList, Long l, String str, GradientStruct gradientStruct, String str2, String str3) {
        return new GsSalesInfo(arrayList, l, str, gradientStruct, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GsSalesInfo)) {
            return false;
        }
        GsSalesInfo gsSalesInfo = (GsSalesInfo) obj;
        return Intrinsics.areEqual(this.avatarImages, gsSalesInfo.avatarImages) && Intrinsics.areEqual(this.amount, gsSalesInfo.amount) && Intrinsics.areEqual(this.suffixText, gsSalesInfo.suffixText) && Intrinsics.areEqual(this.backgroundGradientColor, gsSalesInfo.backgroundGradientColor) && Intrinsics.areEqual(this.textColor, gsSalesInfo.textColor) && Intrinsics.areEqual(this.borderColor, gsSalesInfo.borderColor);
    }

    public int hashCode() {
        ArrayList<String> arrayList = this.avatarImages;
        int iHashCode = (arrayList == null ? 0 : arrayList.hashCode()) * 31;
        Long l = this.amount;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.suffixText;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        GradientStruct gradientStruct = this.backgroundGradientColor;
        int iHashCode4 = (iHashCode3 + (gradientStruct == null ? 0 : gradientStruct.hashCode())) * 31;
        String str2 = this.textColor;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.borderColor;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GsSalesInfo(avatarImages=");
        sb.append(this.avatarImages);
        sb.append(", amount=");
        sb.append(this.amount);
        sb.append(", suffixText=");
        sb.append(this.suffixText);
        sb.append(", backgroundGradientColor=");
        sb.append(this.backgroundGradientColor);
        sb.append(", textColor=");
        sb.append(this.textColor);
        sb.append(", borderColor=");
        sb.append(this.borderColor);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getAmount() {
        return this.amount;
    }

    public final ArrayList<String> getAvatarImages() {
        return this.avatarImages;
    }

    public final GradientStruct getBackgroundGradientColor() {
        return this.backgroundGradientColor;
    }

    public final String getBorderColor() {
        return this.borderColor;
    }

    public final String getSuffixText() {
        return this.suffixText;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public GsSalesInfo() {
        this(null, null, null, null, null, null);
    }

    public GsSalesInfo(ArrayList<String> arrayList, Long l, String str, GradientStruct gradientStruct, String str2, String str3) {
        this.avatarImages = arrayList;
        this.amount = l;
        this.suffixText = str;
        this.backgroundGradientColor = gradientStruct;
        this.textColor = str2;
        this.borderColor = str3;
    }
}
