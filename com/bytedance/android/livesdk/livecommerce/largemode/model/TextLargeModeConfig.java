package com.bytedance.android.livesdk.livecommerce.largemode.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class TextLargeModeConfig {

    @SerializedName("font_size")
    public final Integer LIZ;

    @SerializedName("font_weight")
    public final Integer LIZIZ;

    @SerializedName("line_spacing_extra")
    public final Float LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextLargeModeConfig)) {
            return false;
        }
        TextLargeModeConfig textLargeModeConfig = (TextLargeModeConfig) obj;
        return Intrinsics.areEqual(this.LIZ, textLargeModeConfig.LIZ) && Intrinsics.areEqual(this.LIZIZ, textLargeModeConfig.LIZIZ) && Intrinsics.areEqual((Object) this.LIZJ, (Object) textLargeModeConfig.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Float f = this.LIZJ;
        return iHashCode2 + (f != null ? f.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextLargeModeConfig(fontSize=");
        sb.append(this.LIZ);
        sb.append(", fontWeight=");
        sb.append(this.LIZIZ);
        sb.append(", lineSpacingExtra=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getFontSize() {
        return this.LIZ;
    }

    public final Integer getFontWeight() {
        return this.LIZIZ;
    }

    public final Float getLineSpacingExtra() {
        return this.LIZJ;
    }

    public TextLargeModeConfig() {
        this(null, null, null);
    }

    public TextLargeModeConfig(Integer num, Integer num2, Float f) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = f;
    }
}
