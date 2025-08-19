package com.bytedance.ies.ugc.aweme.classroom.course.video.playctrl;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PlayerLayerVisibilityState implements Serializable {
    public final boolean isResolutionPanelShow;
    public final boolean isSpeedPanelShow;
    public final CompleteLayerShow showCompleteLayer;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.isSpeedPanelShow), Boolean.valueOf(this.isResolutionPanelShow), this.showCompleteLayer};
    }

    public final PlayerLayerVisibilityState copy(boolean z, boolean z2, CompleteLayerShow showCompleteLayer) {
        Intrinsics.checkNotNullParameter(showCompleteLayer, "showCompleteLayer");
        return new PlayerLayerVisibilityState(z, z2, showCompleteLayer);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PlayerLayerVisibilityState) {
            return CheckNpe.checkEqual(((PlayerLayerVisibilityState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PlayerLayerVisibilityState:%s,%s,%s", getObjects());
    }

    public final CompleteLayerShow getShowCompleteLayer() {
        return this.showCompleteLayer;
    }

    public final boolean isResolutionPanelShow() {
        return this.isResolutionPanelShow;
    }

    public final boolean isSpeedPanelShow() {
        return this.isSpeedPanelShow;
    }

    public PlayerLayerVisibilityState() {
        this(false, false, new CompleteLayerShow(false, false, null));
    }

    public PlayerLayerVisibilityState(boolean z, boolean z2, CompleteLayerShow showCompleteLayer) {
        Intrinsics.checkNotNullParameter(showCompleteLayer, "showCompleteLayer");
        this.isSpeedPanelShow = z;
        this.isResolutionPanelShow = z2;
        this.showCompleteLayer = showCompleteLayer;
    }
}
