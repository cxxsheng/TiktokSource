package com.ss.android.ugc.asve.recorder.camera;

import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.vesdk.VERecorder;
import java.util.List;
import kotlin.jvm.internal.ALambdaS0S0111001_35;
import kotlin.jvm.internal.ALambdaS0S0221001_35;

/* loaded from: classes30.dex */
public final class VECameraController$generateCameraZoomListener$1 implements VERecorder.VECameraZoomListener {
    public final /* synthetic */ VECameraController LIZ;

    @Override // com.ss.android.vesdk.VERecorder.VECameraZoomListener
    public final boolean enableSmooth() {
        this.LIZ.getClass();
        return false;
    }

    public VECameraController$generateCameraZoomListener$1(VECameraController vECameraController) {
        this.LIZ = vECameraController;
    }

    @Override // com.ss.android.vesdk.VERecorder.VECameraZoomListener
    public final void onChange(int i, float f, boolean z) {
        boolean z2;
        if (this.LIZ.g.invoke().booleanValue()) {
            return;
        }
        VECameraController vECameraController = this.LIZ;
        if (f > 1.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        vECameraController.f8353O = z2;
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS0S0111001_35(vECameraController, f, i, z, 2));
    }

    @Override // com.ss.android.vesdk.VERecorder.VECameraZoomListener
    public final void onZoomSupport(int i, boolean z, boolean z2, float f, List<Integer> list) {
        if (this.LIZ.g.invoke().booleanValue()) {
            return;
        }
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS0S0221001_35(this.LIZ, (VECameraController) f, (float) list, (List<Integer>) i, (int) z, z2, true));
    }
}
