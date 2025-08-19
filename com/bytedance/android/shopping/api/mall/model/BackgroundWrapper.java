package com.bytedance.android.shopping.api.mall.model;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class BackgroundWrapper {

    @SerializedName("dark")
    public final BackgroundInfo dark;

    @SerializedName("disable_darkmode_gradient_switch")
    public final Boolean disableDarkModeGradientSwitch;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String extra;

    @SerializedName("is_dark_mode")
    public final Boolean isDarkMode;

    @SerializedName("light")
    public final BackgroundInfo light;

    public final BackgroundWrapper copy(BackgroundInfo backgroundInfo, BackgroundInfo backgroundInfo2, String str, Boolean bool, Boolean bool2) {
        return new BackgroundWrapper(backgroundInfo, backgroundInfo2, str, bool, bool2);
    }

    public int hashCode() {
        BackgroundInfo backgroundInfo = this.light;
        int iHashCode = (backgroundInfo == null ? 0 : backgroundInfo.hashCode()) * 31;
        BackgroundInfo backgroundInfo2 = this.dark;
        int iHashCode2 = (iHashCode + (backgroundInfo2 == null ? 0 : backgroundInfo2.hashCode())) * 31;
        String str = this.extra;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.disableDarkModeGradientSwitch;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isDarkMode;
        return iHashCode4 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BackgroundWrapper(light=");
        sb.append(this.light);
        sb.append(", dark=");
        sb.append(this.dark);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(", disableDarkModeGradientSwitch=");
        sb.append(this.disableDarkModeGradientSwitch);
        sb.append(", isDarkMode=");
        sb.append(this.isDarkMode);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final BackgroundInfo getDark() {
        return this.dark;
    }

    public final Boolean getDisableDarkModeGradientSwitch() {
        return this.disableDarkModeGradientSwitch;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final BackgroundInfo getLight() {
        return this.light;
    }

    public final Boolean isDarkMode() {
        return this.isDarkMode;
    }

    public BackgroundWrapper() {
        this(null, null, null, null, null);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BackgroundWrapper)) {
            return false;
        }
        BackgroundWrapper backgroundWrapper = (BackgroundWrapper) obj;
        if (!Intrinsics.areEqual(this.light, backgroundWrapper.light) || !Intrinsics.areEqual(this.dark, backgroundWrapper.dark) || !TextUtils.equals(this.extra, backgroundWrapper.extra) || !Intrinsics.areEqual(this.disableDarkModeGradientSwitch, backgroundWrapper.disableDarkModeGradientSwitch) || !Intrinsics.areEqual(this.isDarkMode, backgroundWrapper.isDarkMode)) {
            return false;
        }
        return true;
    }

    public BackgroundWrapper(BackgroundInfo backgroundInfo, BackgroundInfo backgroundInfo2, String str, Boolean bool, Boolean bool2) {
        this.light = backgroundInfo;
        this.dark = backgroundInfo2;
        this.extra = str;
        this.disableDarkModeGradientSwitch = bool;
        this.isDarkMode = bool2;
    }
}
