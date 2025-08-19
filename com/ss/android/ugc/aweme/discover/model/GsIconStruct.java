package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class GsIconStruct implements Serializable {

    @SerializedName("background_color")
    public final String backgroundColor;

    @SerializedName("background_gradient_color")
    public final GradientStruct backgroundGradientColor;

    @SerializedName("icon_img")
    public final UrlModel iconImg;

    @SerializedName("text")
    public final String text;

    @SerializedName("text_color")
    public final String textColor;

    public final GsIconStruct copy(String str, String str2, String str3, GradientStruct gradientStruct, UrlModel urlModel) {
        return new GsIconStruct(str, str2, str3, gradientStruct, urlModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GsIconStruct)) {
            return false;
        }
        GsIconStruct gsIconStruct = (GsIconStruct) obj;
        return Intrinsics.areEqual(this.text, gsIconStruct.text) && Intrinsics.areEqual(this.textColor, gsIconStruct.textColor) && Intrinsics.areEqual(this.backgroundColor, gsIconStruct.backgroundColor) && Intrinsics.areEqual(this.backgroundGradientColor, gsIconStruct.backgroundGradientColor) && Intrinsics.areEqual(this.iconImg, gsIconStruct.iconImg);
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.textColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.backgroundColor;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        GradientStruct gradientStruct = this.backgroundGradientColor;
        int iHashCode4 = (iHashCode3 + (gradientStruct == null ? 0 : gradientStruct.hashCode())) * 31;
        UrlModel urlModel = this.iconImg;
        return iHashCode4 + (urlModel != null ? urlModel.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GsIconStruct(text=");
        sb.append(this.text);
        sb.append(", textColor=");
        sb.append(this.textColor);
        sb.append(", backgroundColor=");
        sb.append(this.backgroundColor);
        sb.append(", backgroundGradientColor=");
        sb.append(this.backgroundGradientColor);
        sb.append(", iconImg=");
        sb.append(this.iconImg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final GradientStruct getBackgroundGradientColor() {
        return this.backgroundGradientColor;
    }

    public final UrlModel getIconImg() {
        return this.iconImg;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public GsIconStruct() {
        this(null, null, null, null, null);
    }

    public GsIconStruct(String str, String str2, String str3, GradientStruct gradientStruct, UrlModel urlModel) {
        this.text = str;
        this.textColor = str2;
        this.backgroundColor = str3;
        this.backgroundGradientColor = gradientStruct;
        this.iconImg = urlModel;
    }
}
