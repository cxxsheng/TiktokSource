package com.bytedance.android.shopping.api.mall.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class SkinConfig {

    @SerializedName("dark")
    public final SkinConfigStyle dark;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String extra;

    @SerializedName("light")
    public final SkinConfigStyle light;

    public final SkinConfig copy(SkinConfigStyle skinConfigStyle, SkinConfigStyle skinConfigStyle2, String str) {
        return new SkinConfig(skinConfigStyle, skinConfigStyle2, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SkinConfig)) {
            return false;
        }
        SkinConfig skinConfig = (SkinConfig) obj;
        return Intrinsics.areEqual(this.light, skinConfig.light) && Intrinsics.areEqual(this.dark, skinConfig.dark) && Intrinsics.areEqual(this.extra, skinConfig.extra);
    }

    public int hashCode() {
        SkinConfigStyle skinConfigStyle = this.light;
        int iHashCode = (skinConfigStyle == null ? 0 : skinConfigStyle.hashCode()) * 31;
        SkinConfigStyle skinConfigStyle2 = this.dark;
        int iHashCode2 = (iHashCode + (skinConfigStyle2 == null ? 0 : skinConfigStyle2.hashCode())) * 31;
        String str = this.extra;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkinConfig(light=");
        sb.append(this.light);
        sb.append(", dark=");
        sb.append(this.dark);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final SkinConfigStyle getDark() {
        return this.dark;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final SkinConfigStyle getLight() {
        return this.light;
    }

    public SkinConfig() {
        this(null, null, null);
    }

    public SkinConfig(SkinConfigStyle skinConfigStyle, SkinConfigStyle skinConfigStyle2, String str) {
        this.light = skinConfigStyle;
        this.dark = skinConfigStyle2;
        this.extra = str;
    }
}
