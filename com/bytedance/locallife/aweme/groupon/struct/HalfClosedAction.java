package com.bytedance.locallife.aweme.groupon.struct;

import X.C994310bsA;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class HalfClosedAction {
    public static final C994310bsA Companion = new Object() { // from class: X.0bsA
    };

    @SerializedName("bubble")
    public final NearbyUnderTakeBubbleStruct bubbleAction;

    @SerializedName("close_animation")
    public final CloseAnimationConfig closeAnimation;

    @SerializedName("mask_layer")
    public final NearbyMaskLayerStruct maskLayerAction;

    @SerializedName("tab_pop_guide_config")
    public final TabPopGuideConfigStruct tabPopGuideConfig;

    public final HalfClosedAction copy(NearbyUnderTakeBubbleStruct nearbyUnderTakeBubbleStruct, NearbyMaskLayerStruct nearbyMaskLayerStruct, TabPopGuideConfigStruct tabPopGuideConfigStruct, CloseAnimationConfig closeAnimationConfig) {
        return new HalfClosedAction(nearbyUnderTakeBubbleStruct, nearbyMaskLayerStruct, tabPopGuideConfigStruct, closeAnimationConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HalfClosedAction)) {
            return false;
        }
        HalfClosedAction halfClosedAction = (HalfClosedAction) obj;
        return Intrinsics.areEqual(this.bubbleAction, halfClosedAction.bubbleAction) && Intrinsics.areEqual(this.maskLayerAction, halfClosedAction.maskLayerAction) && Intrinsics.areEqual(this.tabPopGuideConfig, halfClosedAction.tabPopGuideConfig) && Intrinsics.areEqual(this.closeAnimation, halfClosedAction.closeAnimation);
    }

    public int hashCode() {
        NearbyUnderTakeBubbleStruct nearbyUnderTakeBubbleStruct = this.bubbleAction;
        int iHashCode = (nearbyUnderTakeBubbleStruct == null ? 0 : nearbyUnderTakeBubbleStruct.hashCode()) * 31;
        NearbyMaskLayerStruct nearbyMaskLayerStruct = this.maskLayerAction;
        int iHashCode2 = (iHashCode + (nearbyMaskLayerStruct == null ? 0 : nearbyMaskLayerStruct.hashCode())) * 31;
        TabPopGuideConfigStruct tabPopGuideConfigStruct = this.tabPopGuideConfig;
        int iHashCode3 = (iHashCode2 + (tabPopGuideConfigStruct == null ? 0 : tabPopGuideConfigStruct.hashCode())) * 31;
        CloseAnimationConfig closeAnimationConfig = this.closeAnimation;
        return iHashCode3 + (closeAnimationConfig != null ? closeAnimationConfig.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HalfClosedAction(bubbleAction=");
        sb.append(this.bubbleAction);
        sb.append(", maskLayerAction=");
        sb.append(this.maskLayerAction);
        sb.append(", tabPopGuideConfig=");
        sb.append(this.tabPopGuideConfig);
        sb.append(", closeAnimation=");
        sb.append(this.closeAnimation);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final NearbyUnderTakeBubbleStruct getBubbleAction() {
        return this.bubbleAction;
    }

    public final CloseAnimationConfig getCloseAnimation() {
        return this.closeAnimation;
    }

    public final NearbyMaskLayerStruct getMaskLayerAction() {
        return this.maskLayerAction;
    }

    public final TabPopGuideConfigStruct getTabPopGuideConfig() {
        return this.tabPopGuideConfig;
    }

    public HalfClosedAction() {
        this(null, null, null, null);
    }

    public HalfClosedAction(NearbyUnderTakeBubbleStruct nearbyUnderTakeBubbleStruct, NearbyMaskLayerStruct nearbyMaskLayerStruct, TabPopGuideConfigStruct tabPopGuideConfigStruct, CloseAnimationConfig closeAnimationConfig) {
        this.bubbleAction = nearbyUnderTakeBubbleStruct;
        this.maskLayerAction = nearbyMaskLayerStruct;
        this.tabPopGuideConfig = tabPopGuideConfigStruct;
        this.closeAnimation = closeAnimationConfig;
    }
}
