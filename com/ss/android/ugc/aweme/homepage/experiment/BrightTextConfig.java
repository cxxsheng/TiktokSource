package com.ss.android.ugc.aweme.homepage.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class BrightTextConfig {

    @SerializedName("left")
    public final float LIZ;

    @SerializedName("right")
    public final float LIZIZ;

    @SerializedName("label_shadow_color")
    public final String LIZJ;

    @SerializedName("unselected_text_color")
    public final String LIZLLL;
    public final transient Lazy LJ;
    public final transient Lazy LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BrightTextConfig)) {
            return false;
        }
        BrightTextConfig brightTextConfig = (BrightTextConfig) obj;
        return Float.compare(this.LIZ, brightTextConfig.LIZ) == 0 && Float.compare(this.LIZIZ, brightTextConfig.LIZIZ) == 0 && Intrinsics.areEqual(this.LIZJ, brightTextConfig.LIZJ) && Intrinsics.areEqual(this.LIZLLL, brightTextConfig.LIZLLL);
    }

    public final int hashCode() {
        int iFloatToIntBits = ((Float.floatToIntBits(this.LIZ) * 31) + Float.floatToIntBits(this.LIZIZ)) * 31;
        String str = this.LIZJ;
        int iHashCode = (iFloatToIntBits + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BrightTextConfig(leftBright=");
        sb.append(this.LIZ);
        sb.append(", rightBright=");
        sb.append(this.LIZIZ);
        sb.append(", textShadowColor=");
        sb.append(this.LIZJ);
        sb.append(", unselectedTextColor=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final float LIZ() {
        return this.LIZ;
    }

    public final float LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public BrightTextConfig() {
        this(0.0f, 0.0f, "", "");
    }

    public BrightTextConfig(float f, float f2, String str, String str2) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 95));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 94));
    }
}
