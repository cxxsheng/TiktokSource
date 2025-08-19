package com.bytedance.android.shopping.anchorv4.dto.base;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class Background implements Serializable {

    @SerializedName("background_color")
    public final String backgroundColor;

    @SerializedName("background_image")
    public final ImageModel backgroundImageModel;

    @SerializedName("border")
    public final Border border;

    @SerializedName("gradient")
    public final Gradient gradient;

    @SerializedName("mask_color")
    public final String maskColor;

    @SerializedName("padding")
    public final Padding padding;

    @SerializedName("radius")
    public final Radius radius;

    public final Background copy(Gradient gradient, Radius radius, Padding padding, Border border, ImageModel imageModel, String str, String str2) {
        return new Background(gradient, radius, padding, border, imageModel, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Background)) {
            return false;
        }
        Background background = (Background) obj;
        return Intrinsics.areEqual(this.gradient, background.gradient) && Intrinsics.areEqual(this.radius, background.radius) && Intrinsics.areEqual(this.padding, background.padding) && Intrinsics.areEqual(this.border, background.border) && Intrinsics.areEqual(this.backgroundImageModel, background.backgroundImageModel) && Intrinsics.areEqual(this.maskColor, background.maskColor) && Intrinsics.areEqual(this.backgroundColor, background.backgroundColor);
    }

    public int hashCode() {
        Gradient gradient = this.gradient;
        int iHashCode = (gradient == null ? 0 : gradient.hashCode()) * 31;
        Radius radius = this.radius;
        int iHashCode2 = (iHashCode + (radius == null ? 0 : radius.hashCode())) * 31;
        Padding padding = this.padding;
        int iHashCode3 = (iHashCode2 + (padding == null ? 0 : padding.hashCode())) * 31;
        Border border = this.border;
        int iHashCode4 = (iHashCode3 + (border == null ? 0 : border.hashCode())) * 31;
        ImageModel imageModel = this.backgroundImageModel;
        int iHashCode5 = (iHashCode4 + (imageModel == null ? 0 : imageModel.hashCode())) * 31;
        String str = this.maskColor;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.backgroundColor;
        return iHashCode6 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Background(gradient=");
        sb.append(this.gradient);
        sb.append(", radius=");
        sb.append(this.radius);
        sb.append(", padding=");
        sb.append(this.padding);
        sb.append(", border=");
        sb.append(this.border);
        sb.append(", backgroundImageModel=");
        sb.append(this.backgroundImageModel);
        sb.append(", maskColor=");
        sb.append(this.maskColor);
        sb.append(", backgroundColor=");
        sb.append(this.backgroundColor);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final ImageModel getBackgroundImageModel() {
        return this.backgroundImageModel;
    }

    public final Border getBorder() {
        return this.border;
    }

    public final Gradient getGradient() {
        return this.gradient;
    }

    public final String getMaskColor() {
        return this.maskColor;
    }

    public final Padding getPadding() {
        return this.padding;
    }

    public final Radius getRadius() {
        return this.radius;
    }

    public Background() {
        this(null, null, null, null, null, null, null);
    }

    public Background(Gradient gradient, Radius radius, Padding padding, Border border, ImageModel imageModel, String str, String str2) {
        this.gradient = gradient;
        this.radius = radius;
        this.padding = padding;
        this.border = border;
        this.backgroundImageModel = imageModel;
        this.maskColor = str;
        this.backgroundColor = str2;
    }
}
