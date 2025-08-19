package com.ss.android.ugc.aweme.services.camera;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class SingleCameraDeviceInfo {
    public float maxZoomFactor;
    public boolean supportWideAngle;
    public boolean supportZoom;
    public MomentCameraFacing cameraFacing = MomentCameraFacing.BACK;
    public final List<Integer> receiveEvent = new ArrayList();

    public final MomentCameraFacing getCameraFacing() {
        return this.cameraFacing;
    }

    public final float getMaxZoomFactor() {
        return this.maxZoomFactor;
    }

    public final List<Integer> getReceiveEvent() {
        return this.receiveEvent;
    }

    public final boolean getSupportWideAngle() {
        return this.supportWideAngle;
    }

    public final boolean getSupportZoom() {
        return this.supportZoom;
    }

    public final void setMaxZoomFactor(float f) {
        this.maxZoomFactor = f;
    }

    public final void setSupportWideAngle(boolean z) {
        this.supportWideAngle = z;
    }

    public final void setSupportZoom(boolean z) {
        this.supportZoom = z;
    }

    public final void setCameraFacing(MomentCameraFacing momentCameraFacing) {
        Intrinsics.checkNotNullParameter(momentCameraFacing, "<set-?>");
        this.cameraFacing = momentCameraFacing;
    }

    public final boolean hasEvent(int i) {
        return this.receiveEvent.contains(Integer.valueOf(i));
    }
}
