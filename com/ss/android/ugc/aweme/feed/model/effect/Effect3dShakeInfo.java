package com.ss.android.ugc.aweme.feed.model.effect;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class Effect3dShakeInfo implements Serializable {

    @SerializedName("coupon_info")
    public final CouponInfo couponInfo;

    @SerializedName("effect_id")
    public final String effectId;

    @SerializedName("shake_style_info")
    public final EffectShakeStyle shakeStyle;

    @SerializedName("shake_to_convert_disabled")
    public final boolean shake_to_convert_disabled;

    public final Effect3dShakeInfo copy(String str, boolean z, EffectShakeStyle effectShakeStyle, CouponInfo couponInfo) {
        return new Effect3dShakeInfo(str, z, effectShakeStyle, couponInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Effect3dShakeInfo)) {
            return false;
        }
        Effect3dShakeInfo effect3dShakeInfo = (Effect3dShakeInfo) obj;
        return Intrinsics.areEqual(this.effectId, effect3dShakeInfo.effectId) && this.shake_to_convert_disabled == effect3dShakeInfo.shake_to_convert_disabled && Intrinsics.areEqual(this.shakeStyle, effect3dShakeInfo.shakeStyle) && Intrinsics.areEqual(this.couponInfo, effect3dShakeInfo.couponInfo);
    }

    public int hashCode() {
        String str = this.effectId;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + (this.shake_to_convert_disabled ? 1231 : 1237)) * 31;
        EffectShakeStyle effectShakeStyle = this.shakeStyle;
        int iHashCode2 = (iHashCode + (effectShakeStyle == null ? 0 : effectShakeStyle.hashCode())) * 31;
        CouponInfo couponInfo = this.couponInfo;
        return iHashCode2 + (couponInfo != null ? couponInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Effect3dShakeInfo(effectId=");
        sb.append(this.effectId);
        sb.append(", shake_to_convert_disabled=");
        sb.append(this.shake_to_convert_disabled);
        sb.append(", shakeStyle=");
        sb.append(this.shakeStyle);
        sb.append(", couponInfo=");
        sb.append(this.couponInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final CouponInfo getCouponInfo() {
        return this.couponInfo;
    }

    public final String getEffectId() {
        return this.effectId;
    }

    public final EffectShakeStyle getShakeStyle() {
        return this.shakeStyle;
    }

    public final boolean getShake_to_convert_disabled() {
        return this.shake_to_convert_disabled;
    }

    public Effect3dShakeInfo() {
        this(null, false, null, null);
    }

    public Effect3dShakeInfo(String str, boolean z, EffectShakeStyle effectShakeStyle, CouponInfo couponInfo) {
        this.effectId = str;
        this.shake_to_convert_disabled = z;
        this.shakeStyle = effectShakeStyle;
        this.couponInfo = couponInfo;
    }
}
