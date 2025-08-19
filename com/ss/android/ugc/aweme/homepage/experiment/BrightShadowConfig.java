package com.ss.android.ugc.aweme.homepage.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class BrightShadowConfig {

    @SerializedName("left")
    public final float LIZ;

    @SerializedName("right")
    public final float LIZIZ;

    @SerializedName("layer_color")
    public final String LIZJ;
    public final transient Lazy LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BrightShadowConfig)) {
            return false;
        }
        BrightShadowConfig brightShadowConfig = (BrightShadowConfig) obj;
        return Float.compare(this.LIZ, brightShadowConfig.LIZ) == 0 && Float.compare(this.LIZIZ, brightShadowConfig.LIZIZ) == 0 && Intrinsics.areEqual(this.LIZJ, brightShadowConfig.LIZJ);
    }

    public final int hashCode() {
        int iFloatToIntBits = ((Float.floatToIntBits(this.LIZ) * 31) + Float.floatToIntBits(this.LIZIZ)) * 31;
        String str = this.LIZJ;
        return iFloatToIntBits + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BrightShadowConfig(leftBright=");
        sb.append(this.LIZ);
        sb.append(", rightBright=");
        sb.append(this.LIZIZ);
        sb.append(", layerColor=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final float LIZIZ() {
        return this.LIZ;
    }

    public final float LIZJ() {
        return this.LIZIZ;
    }

    public BrightShadowConfig() {
        this(0.0f, 0.0f, "");
    }

    public BrightShadowConfig(float f, float f2, String str) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = str;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 315));
    }
}
