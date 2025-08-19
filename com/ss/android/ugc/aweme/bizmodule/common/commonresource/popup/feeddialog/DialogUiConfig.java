package com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.feeddialog;

import X.C994900bt7;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class DialogUiConfig {
    public static final C994900bt7 Companion = new Object() { // from class: X.0bt7
    };

    @SerializedName("layout_gravity")
    public final GravityConfig gravityConfig;

    @SerializedName("height_config")
    public final LayoutConfig heightConfig;

    @SerializedName("margin_config")
    public final MarginConfig marginConfig;

    @SerializedName("width_config")
    public final LayoutConfig widthConfig;

    public final DialogUiConfig copy(LayoutConfig layoutConfig, LayoutConfig layoutConfig2, GravityConfig gravityConfig, MarginConfig marginConfig) {
        return new DialogUiConfig(layoutConfig, layoutConfig2, gravityConfig, marginConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DialogUiConfig)) {
            return false;
        }
        DialogUiConfig dialogUiConfig = (DialogUiConfig) obj;
        return Intrinsics.areEqual(this.widthConfig, dialogUiConfig.widthConfig) && Intrinsics.areEqual(this.heightConfig, dialogUiConfig.heightConfig) && Intrinsics.areEqual(this.gravityConfig, dialogUiConfig.gravityConfig) && Intrinsics.areEqual(this.marginConfig, dialogUiConfig.marginConfig);
    }

    public int hashCode() {
        LayoutConfig layoutConfig = this.widthConfig;
        int iHashCode = (layoutConfig == null ? 0 : layoutConfig.hashCode()) * 31;
        LayoutConfig layoutConfig2 = this.heightConfig;
        int iHashCode2 = (iHashCode + (layoutConfig2 == null ? 0 : layoutConfig2.hashCode())) * 31;
        GravityConfig gravityConfig = this.gravityConfig;
        int iHashCode3 = (iHashCode2 + (gravityConfig == null ? 0 : gravityConfig.hashCode())) * 31;
        MarginConfig marginConfig = this.marginConfig;
        return iHashCode3 + (marginConfig != null ? marginConfig.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DialogUiConfig(widthConfig=");
        sb.append(this.widthConfig);
        sb.append(", heightConfig=");
        sb.append(this.heightConfig);
        sb.append(", gravityConfig=");
        sb.append(this.gravityConfig);
        sb.append(", marginConfig=");
        sb.append(this.marginConfig);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final GravityConfig getGravityConfig() {
        return this.gravityConfig;
    }

    public final LayoutConfig getHeightConfig() {
        return this.heightConfig;
    }

    public final MarginConfig getMarginConfig() {
        return this.marginConfig;
    }

    public final LayoutConfig getWidthConfig() {
        return this.widthConfig;
    }

    public DialogUiConfig() {
        this(null, null, null, null);
    }

    public DialogUiConfig(LayoutConfig layoutConfig, LayoutConfig layoutConfig2, GravityConfig gravityConfig, MarginConfig marginConfig) {
        this.widthConfig = layoutConfig;
        this.heightConfig = layoutConfig2;
        this.gravityConfig = gravityConfig;
        this.marginConfig = marginConfig;
    }
}
