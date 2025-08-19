package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class GradientConfig implements Serializable {

    @SerializedName("dark")
    public final BackGroundGradient dark;

    @SerializedName("light")
    public final BackGroundGradient light;

    public final GradientConfig copy(BackGroundGradient backGroundGradient, BackGroundGradient backGroundGradient2) {
        return new GradientConfig(backGroundGradient, backGroundGradient2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GradientConfig)) {
            return false;
        }
        GradientConfig gradientConfig = (GradientConfig) obj;
        return Intrinsics.areEqual(this.light, gradientConfig.light) && Intrinsics.areEqual(this.dark, gradientConfig.dark);
    }

    public int hashCode() {
        BackGroundGradient backGroundGradient = this.light;
        int iHashCode = (backGroundGradient == null ? 0 : backGroundGradient.hashCode()) * 31;
        BackGroundGradient backGroundGradient2 = this.dark;
        return iHashCode + (backGroundGradient2 != null ? backGroundGradient2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GradientConfig(light=");
        sb.append(this.light);
        sb.append(", dark=");
        sb.append(this.dark);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final BackGroundGradient getDark() {
        return this.dark;
    }

    public final BackGroundGradient getLight() {
        return this.light;
    }

    public GradientConfig() {
        this(null, null);
    }

    public GradientConfig(BackGroundGradient backGroundGradient, BackGroundGradient backGroundGradient2) {
        this.light = backGroundGradient;
        this.dark = backGroundGradient2;
    }
}
