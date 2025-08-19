package com.ss.android.ugc.aweme.discover.absettings;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes20.dex */
public final class SearchAmbientOptimizeSettingsModal {

    @SerializedName("enableFixDeleteItemPositionError")
    public final boolean enableFixDeleteItemPositionError;

    @SerializedName("enableFixDoubleCardInImmersiveHelper")
    public final boolean enableFixDoubleCardInImmersiveHelper;

    @SerializedName("enableFixFlashAmbient")
    public final boolean enableFixFlashAmbient;

    @SerializedName("enableFixGSBackground")
    public final boolean enableFixGSBackground;

    @SerializedName("enableFixImmersiveFlash")
    public final boolean enableFixImmersiveFlash;

    @SerializedName("enableFixTabBarHeight")
    public final boolean enableFixTabBarHeight;

    @SerializedName("enableOptimizeGradientContainer")
    public final boolean enableOptimizeGradientContainer;

    @SerializedName("enableRemoveDividerHeight")
    public final boolean enableRemoveDividerHeight;

    @SerializedName("enableResultMask")
    public final boolean enableResultMask;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enableResultMask), Boolean.valueOf(this.enableRemoveDividerHeight), Boolean.valueOf(this.enableFixFlashAmbient), Boolean.valueOf(this.enableFixGSBackground), Boolean.valueOf(this.enableFixImmersiveFlash), Boolean.valueOf(this.enableFixDoubleCardInImmersiveHelper), Boolean.valueOf(this.enableFixDeleteItemPositionError), Boolean.valueOf(this.enableOptimizeGradientContainer), Boolean.valueOf(this.enableFixTabBarHeight)};
    }

    public final SearchAmbientOptimizeSettingsModal copy(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
        return new SearchAmbientOptimizeSettingsModal(z, z2, z3, z4, z5, z6, z7, z8, z9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SearchAmbientOptimizeSettingsModal) {
            return CheckNpe.checkEqual(((SearchAmbientOptimizeSettingsModal) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SearchAmbientOptimizeSettingsModal:%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final boolean getEnableFixDeleteItemPositionError() {
        return this.enableFixDeleteItemPositionError;
    }

    public final boolean getEnableFixDoubleCardInImmersiveHelper() {
        return this.enableFixDoubleCardInImmersiveHelper;
    }

    public final boolean getEnableFixFlashAmbient() {
        return this.enableFixFlashAmbient;
    }

    public final boolean getEnableFixGSBackground() {
        return this.enableFixGSBackground;
    }

    public final boolean getEnableFixImmersiveFlash() {
        return this.enableFixImmersiveFlash;
    }

    public final boolean getEnableFixTabBarHeight() {
        return this.enableFixTabBarHeight;
    }

    public final boolean getEnableOptimizeGradientContainer() {
        return this.enableOptimizeGradientContainer;
    }

    public final boolean getEnableRemoveDividerHeight() {
        return this.enableRemoveDividerHeight;
    }

    public final boolean getEnableResultMask() {
        return this.enableResultMask;
    }

    public SearchAmbientOptimizeSettingsModal() {
        this(false, true, true, true, true, true, true, true, true);
    }

    public SearchAmbientOptimizeSettingsModal(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
        this.enableResultMask = z;
        this.enableRemoveDividerHeight = z2;
        this.enableFixFlashAmbient = z3;
        this.enableFixGSBackground = z4;
        this.enableFixImmersiveFlash = z5;
        this.enableFixDoubleCardInImmersiveHelper = z6;
        this.enableFixDeleteItemPositionError = z7;
        this.enableOptimizeGradientContainer = z8;
        this.enableFixTabBarHeight = z9;
    }
}
