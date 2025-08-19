package com.ss.android.ugc.aweme.familiar.canvas;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class CustomLayout implements Serializable {
    public final CombinedImageSize combinedImageSize;
    public final Component component;
    public final float cornerRadiusValue;
    public final boolean enableCornerRadius;
    public final boolean enableOutline;
    public final boolean enableShadow;
    public final int index;
    public final String outlineColor;
    public final float outlineWidth;
    public final Float ratio;
    public final String stickerText;

    public final CustomLayout copy(int i, CombinedImageSize combinedImageSize, float f, boolean z, boolean z2, String str, float f2, boolean z3, Component component, String str2, Float f3) {
        Intrinsics.checkNotNullParameter(combinedImageSize, "combinedImageSize");
        Intrinsics.checkNotNullParameter(component, "component");
        return new CustomLayout(i, combinedImageSize, f, z, z2, str, f2, z3, component, str2, f3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CustomLayout)) {
            return false;
        }
        CustomLayout customLayout = (CustomLayout) obj;
        return this.index == customLayout.index && Intrinsics.areEqual(this.combinedImageSize, customLayout.combinedImageSize) && Float.compare(this.cornerRadiusValue, customLayout.cornerRadiusValue) == 0 && this.enableCornerRadius == customLayout.enableCornerRadius && this.enableOutline == customLayout.enableOutline && Intrinsics.areEqual(this.outlineColor, customLayout.outlineColor) && Float.compare(this.outlineWidth, customLayout.outlineWidth) == 0 && this.enableShadow == customLayout.enableShadow && Intrinsics.areEqual(this.component, customLayout.component) && Intrinsics.areEqual(this.stickerText, customLayout.stickerText) && Intrinsics.areEqual((Object) this.ratio, (Object) customLayout.ratio);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.index * 31) + this.combinedImageSize.hashCode()) * 31) + Float.floatToIntBits(this.cornerRadiusValue)) * 31) + (this.enableCornerRadius ? 1231 : 1237)) * 31) + (this.enableOutline ? 1231 : 1237)) * 31;
        String str = this.outlineColor;
        int iHashCode2 = (((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Float.floatToIntBits(this.outlineWidth)) * 31) + (this.enableShadow ? 1231 : 1237)) * 31) + this.component.hashCode()) * 31;
        String str2 = this.stickerText;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Float f = this.ratio;
        return iHashCode3 + (f != null ? f.hashCode() : 0);
    }

    public String toString() {
        return "CustomLayout(index=" + this.index + ", combinedImageSize=" + this.combinedImageSize + ", cornerRadiusValue=" + this.cornerRadiusValue + ", enableCornerRadius=" + this.enableCornerRadius + ", enableOutline=" + this.enableOutline + ", outlineColor=" + this.outlineColor + ", outlineWidth=" + this.outlineWidth + ", enableShadow=" + this.enableShadow + ", component=" + this.component + ", stickerText=" + this.stickerText + ", ratio=" + this.ratio + ')';
    }

    public final CombinedImageSize getCombinedImageSize() {
        return this.combinedImageSize;
    }

    public final Component getComponent() {
        return this.component;
    }

    public final float getCornerRadiusValue() {
        return this.cornerRadiusValue;
    }

    public final boolean getEnableCornerRadius() {
        return this.enableCornerRadius;
    }

    public final boolean getEnableOutline() {
        return this.enableOutline;
    }

    public final boolean getEnableShadow() {
        return this.enableShadow;
    }

    public final int getIndex() {
        return this.index;
    }

    public final String getOutlineColor() {
        return this.outlineColor;
    }

    public final float getOutlineWidth() {
        return this.outlineWidth;
    }

    public final Float getRatio() {
        return this.ratio;
    }

    public final String getStickerText() {
        return this.stickerText;
    }

    public CustomLayout(int i, CombinedImageSize combinedImageSize, float f, boolean z, boolean z2, String str, float f2, boolean z3, Component component, String str2, Float f3) {
        Intrinsics.checkNotNullParameter(combinedImageSize, "combinedImageSize");
        Intrinsics.checkNotNullParameter(component, "component");
        this.index = i;
        this.combinedImageSize = combinedImageSize;
        this.cornerRadiusValue = f;
        this.enableCornerRadius = z;
        this.enableOutline = z2;
        this.outlineColor = str;
        this.outlineWidth = f2;
        this.enableShadow = z3;
        this.component = component;
        this.stickerText = str2;
        this.ratio = f3;
    }
}
