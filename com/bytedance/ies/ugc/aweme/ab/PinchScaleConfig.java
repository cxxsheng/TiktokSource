package com.bytedance.ies.ugc.aweme.ab;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class PinchScaleConfig {

    @SerializedName("bottom_bar_style")
    public final int bottomBarStyle;

    @SerializedName("enable")
    public final boolean enable;

    @SerializedName("enter_one_step")
    public final boolean enterOneStep;

    @SerializedName("pinch_guide_enable")
    public final boolean pinchGuideEnable;

    @SerializedName("quit_one_step")
    public final boolean quitOneStep;

    @SerializedName("scene_black_list")
    public final List<PinchScaleScene> sceneBlackList;

    @SerializedName("scene_white_list")
    public final List<PinchScaleScene> sceneWhitelist;

    public final PinchScaleConfig copy(boolean z, int i, boolean z2, boolean z3, boolean z4, List<PinchScaleScene> list, List<PinchScaleScene> list2) {
        return new PinchScaleConfig(z, i, z2, z3, z4, list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PinchScaleConfig)) {
            return false;
        }
        PinchScaleConfig pinchScaleConfig = (PinchScaleConfig) obj;
        return this.enable == pinchScaleConfig.enable && this.bottomBarStyle == pinchScaleConfig.bottomBarStyle && this.pinchGuideEnable == pinchScaleConfig.pinchGuideEnable && this.enterOneStep == pinchScaleConfig.enterOneStep && this.quitOneStep == pinchScaleConfig.quitOneStep && Intrinsics.areEqual(this.sceneWhitelist, pinchScaleConfig.sceneWhitelist) && Intrinsics.areEqual(this.sceneBlackList, pinchScaleConfig.sceneBlackList);
    }

    public int hashCode() {
        int i = (((((((((this.enable ? 1231 : 1237) * 31) + this.bottomBarStyle) * 31) + (this.pinchGuideEnable ? 1231 : 1237)) * 31) + (this.enterOneStep ? 1231 : 1237)) * 31) + (this.quitOneStep ? 1231 : 1237)) * 31;
        List<PinchScaleScene> list = this.sceneWhitelist;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<PinchScaleScene> list2 = this.sceneBlackList;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PinchScaleConfig(enable=");
        sb.append(this.enable);
        sb.append(", bottomBarStyle=");
        sb.append(this.bottomBarStyle);
        sb.append(", pinchGuideEnable=");
        sb.append(this.pinchGuideEnable);
        sb.append(", enterOneStep=");
        sb.append(this.enterOneStep);
        sb.append(", quitOneStep=");
        sb.append(this.quitOneStep);
        sb.append(", sceneWhitelist=");
        sb.append(this.sceneWhitelist);
        sb.append(", sceneBlackList=");
        sb.append(this.sceneBlackList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getBottomBarStyle() {
        return this.bottomBarStyle;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final boolean getEnterOneStep() {
        return this.enterOneStep;
    }

    public final boolean getPinchGuideEnable() {
        return this.pinchGuideEnable;
    }

    public final boolean getQuitOneStep() {
        return this.quitOneStep;
    }

    public final List<PinchScaleScene> getSceneBlackList() {
        return this.sceneBlackList;
    }

    public final List<PinchScaleScene> getSceneWhitelist() {
        return this.sceneWhitelist;
    }

    public PinchScaleConfig() {
        this(false, -1, true, false, false, null, null);
    }

    public PinchScaleConfig(boolean z, int i, boolean z2, boolean z3, boolean z4, List<PinchScaleScene> list, List<PinchScaleScene> list2) {
        this.enable = z;
        this.bottomBarStyle = i;
        this.pinchGuideEnable = z2;
        this.enterOneStep = z3;
        this.quitOneStep = z4;
        this.sceneWhitelist = list;
        this.sceneBlackList = list2;
    }
}
