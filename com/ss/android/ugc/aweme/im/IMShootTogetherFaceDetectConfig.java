package com.ss.android.ugc.aweme.im;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class IMShootTogetherFaceDetectConfig {

    @SerializedName("effect_id")
    public final String effectId;

    @SerializedName("exp")
    public final int exp;

    @SerializedName("ratio")
    public final float ratio;

    public final IMShootTogetherFaceDetectConfig copy(int i, float f, String str) {
        return new IMShootTogetherFaceDetectConfig(i, f, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IMShootTogetherFaceDetectConfig)) {
            return false;
        }
        IMShootTogetherFaceDetectConfig iMShootTogetherFaceDetectConfig = (IMShootTogetherFaceDetectConfig) obj;
        return this.exp == iMShootTogetherFaceDetectConfig.exp && Float.compare(this.ratio, iMShootTogetherFaceDetectConfig.ratio) == 0 && Intrinsics.areEqual(this.effectId, iMShootTogetherFaceDetectConfig.effectId);
    }

    public int hashCode() {
        int iFloatToIntBits = ((this.exp * 31) + Float.floatToIntBits(this.ratio)) * 31;
        String str = this.effectId;
        return iFloatToIntBits + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMShootTogetherFaceDetectConfig(exp=");
        sb.append(this.exp);
        sb.append(", ratio=");
        sb.append(this.ratio);
        sb.append(", effectId=");
        sb.append(this.effectId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEffectId() {
        return this.effectId;
    }

    public final int getExp() {
        return this.exp;
    }

    public final float getRatio() {
        return this.ratio;
    }

    public IMShootTogetherFaceDetectConfig() {
        this(0, 0.0f, "65748354");
    }

    public IMShootTogetherFaceDetectConfig(int i, float f, String str) {
        this.exp = i;
        this.ratio = f;
        this.effectId = str;
    }
}
