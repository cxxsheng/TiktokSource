package com.bytedance.android.shopping.anchorv4.voavhs.head.base;

import X.C357840Dtj;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class GaussianBlurConfig implements Serializable {

    @SerializedName("fps")
    public final Integer fps;

    @SerializedName("mask_color")
    public final String maskColor;

    @SerializedName("gaussian_blur_radius")
    public final Integer radius;

    public final GaussianBlurConfig copy(Integer num, Integer num2, String str) {
        return new GaussianBlurConfig(num, num2, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GaussianBlurConfig)) {
            return false;
        }
        GaussianBlurConfig gaussianBlurConfig = (GaussianBlurConfig) obj;
        return Intrinsics.areEqual(this.radius, gaussianBlurConfig.radius) && Intrinsics.areEqual(this.fps, gaussianBlurConfig.fps) && Intrinsics.areEqual(this.maskColor, gaussianBlurConfig.maskColor);
    }

    public int hashCode() {
        Integer num = this.radius;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.fps;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.maskColor;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GaussianBlurConfig(radius=");
        sb.append(this.radius);
        sb.append(", fps=");
        sb.append(this.fps);
        sb.append(", maskColor=");
        sb.append(this.maskColor);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getFps() {
        return this.fps;
    }

    public final String getMaskColor() {
        return this.maskColor;
    }

    public final Integer getRadius() {
        return this.radius;
    }

    public GaussianBlurConfig() {
        this(Integer.valueOf(C357840Dtj.LIZIZ(30)), 24, "#80666666");
    }

    public GaussianBlurConfig(Integer num, Integer num2, String str) {
        this.radius = num;
        this.fps = num2;
        this.maskColor = str;
    }
}
