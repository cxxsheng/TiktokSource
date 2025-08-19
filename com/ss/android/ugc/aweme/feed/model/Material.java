package com.ss.android.ugc.aweme.feed.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class Material {

    @SerializedName("light_image")
    public final UrlModel blur;

    @SerializedName("interaction_image")
    public final UrlModel content;

    @SerializedName("height")
    public final double height;

    @SerializedName("mask_image")
    public final UrlModel mask;

    @SerializedName("width")
    public final double width;

    @SerializedName("position_x")
    public final double x;

    @SerializedName("position_y")
    public final double y;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Material)) {
            return false;
        }
        Material material = (Material) obj;
        return Intrinsics.areEqual(this.content, material.content) && Intrinsics.areEqual(this.blur, material.blur) && Intrinsics.areEqual(this.mask, material.mask) && Double.compare(this.x, material.x) == 0 && Double.compare(this.y, material.y) == 0 && Double.compare(this.width, material.width) == 0 && Double.compare(this.height, material.height) == 0;
    }

    public final int hashCode() {
        UrlModel urlModel = this.content;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        UrlModel urlModel2 = this.blur;
        int iHashCode2 = (iHashCode + (urlModel2 == null ? 0 : urlModel2.hashCode())) * 31;
        UrlModel urlModel3 = this.mask;
        int iHashCode3 = (iHashCode2 + (urlModel3 != null ? urlModel3.hashCode() : 0)) * 31;
        long jDoubleToLongBits = Double.doubleToLongBits(this.x);
        int i = (iHashCode3 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31;
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.y);
        int i2 = (i + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)))) * 31;
        long jDoubleToLongBits3 = Double.doubleToLongBits(this.width);
        int i3 = (i2 + ((int) (jDoubleToLongBits3 ^ (jDoubleToLongBits3 >>> 32)))) * 31;
        long jDoubleToLongBits4 = Double.doubleToLongBits(this.height);
        return i3 + ((int) (jDoubleToLongBits4 ^ (jDoubleToLongBits4 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Material(content=");
        sb.append(this.content);
        sb.append(", blur=");
        sb.append(this.blur);
        sb.append(", mask=");
        sb.append(this.mask);
        sb.append(", x=");
        sb.append(this.x);
        sb.append(", y=");
        sb.append(this.y);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public Material() {
        this(null, null, null, 0.0d, 0.0d, 0.0d, 0.0d);
    }

    public Material(UrlModel urlModel, UrlModel urlModel2, UrlModel urlModel3, double d, double d2, double d3, double d4) {
        this.content = urlModel;
        this.blur = urlModel2;
        this.mask = urlModel3;
        this.x = d;
        this.y = d2;
        this.width = d3;
        this.height = d4;
    }
}
