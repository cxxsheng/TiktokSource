package com.bytedance.locallife.groupon.api.toptools.model;

import com.bytedance.locallife.dito.common.data.UrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class EntranceConfig {

    @SerializedName("image")
    public final UrlModel image;

    @SerializedName("image_dark")
    public final UrlModel imageDark;

    @SerializedName("image_mode")
    public final String imageMode;

    @SerializedName("text_color")
    public final String textColor;

    @SerializedName("text_color_dark")
    public final String textColorDark;

    public final EntranceConfig copy(UrlModel urlModel, String str, UrlModel urlModel2, String str2, String imageMode) {
        Intrinsics.checkNotNullParameter(imageMode, "imageMode");
        return new EntranceConfig(urlModel, str, urlModel2, str2, imageMode);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EntranceConfig)) {
            return false;
        }
        EntranceConfig entranceConfig = (EntranceConfig) obj;
        return Intrinsics.areEqual(this.image, entranceConfig.image) && Intrinsics.areEqual(this.textColor, entranceConfig.textColor) && Intrinsics.areEqual(this.imageDark, entranceConfig.imageDark) && Intrinsics.areEqual(this.textColorDark, entranceConfig.textColorDark) && Intrinsics.areEqual(this.imageMode, entranceConfig.imageMode);
    }

    public int hashCode() {
        UrlModel urlModel = this.image;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        String str = this.textColor;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        UrlModel urlModel2 = this.imageDark;
        int iHashCode3 = (iHashCode2 + (urlModel2 == null ? 0 : urlModel2.hashCode())) * 31;
        String str2 = this.textColorDark;
        return ((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.imageMode.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EntranceConfig(image=");
        sb.append(this.image);
        sb.append(", textColor=");
        sb.append(this.textColor);
        sb.append(", imageDark=");
        sb.append(this.imageDark);
        sb.append(", textColorDark=");
        sb.append(this.textColorDark);
        sb.append(", imageMode=");
        sb.append(this.imageMode);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel getImage() {
        return this.image;
    }

    public final UrlModel getImageDark() {
        return this.imageDark;
    }

    public final String getImageMode() {
        return this.imageMode;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public final String getTextColorDark() {
        return this.textColorDark;
    }

    public EntranceConfig() {
        this(null, "", null, "", "black");
    }

    public EntranceConfig(UrlModel urlModel, String str, UrlModel urlModel2, String str2, String imageMode) {
        Intrinsics.checkNotNullParameter(imageMode, "imageMode");
        this.image = urlModel;
        this.textColor = str;
        this.imageDark = urlModel2;
        this.textColorDark = str2;
        this.imageMode = imageMode;
    }
}
