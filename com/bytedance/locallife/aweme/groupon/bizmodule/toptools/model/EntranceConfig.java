package com.bytedance.locallife.aweme.groupon.bizmodule.toptools.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class EntranceConfig {

    @SerializedName("image")
    public final UrlModel image;

    @SerializedName("image_mode")
    public final String imageMode;

    @SerializedName("text_color")
    public final String textColor;

    public final EntranceConfig copy(UrlModel urlModel, String str, String imageMode) {
        Intrinsics.checkNotNullParameter(imageMode, "imageMode");
        return new EntranceConfig(urlModel, str, imageMode);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EntranceConfig)) {
            return false;
        }
        EntranceConfig entranceConfig = (EntranceConfig) obj;
        return Intrinsics.areEqual(this.image, entranceConfig.image) && Intrinsics.areEqual(this.textColor, entranceConfig.textColor) && Intrinsics.areEqual(this.imageMode, entranceConfig.imageMode);
    }

    public int hashCode() {
        UrlModel urlModel = this.image;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        String str = this.textColor;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.imageMode.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EntranceConfig(image=");
        sb.append(this.image);
        sb.append(", textColor=");
        sb.append(this.textColor);
        sb.append(", imageMode=");
        sb.append(this.imageMode);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel getImage() {
        return this.image;
    }

    public final String getImageMode() {
        return this.imageMode;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public EntranceConfig() {
        this(null, "", "black");
    }

    public EntranceConfig(UrlModel urlModel, String str, String imageMode) {
        Intrinsics.checkNotNullParameter(imageMode, "imageMode");
        this.image = urlModel;
        this.textColor = str;
        this.imageMode = imageMode;
    }
}
