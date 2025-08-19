package com.bytedance.creativex.camerakit.camera.lifecycle;

import X.C696210RCm;
import com.bytedance.creativex.camerakit.camera.recorder.lifecycle.IPlatformLifecycleObserver;
import com.bytedance.creativex.camerakit.camera.session.recorder.IRecorder;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class BizApiCameraControllerLifecycleObserver implements IPlatformLifecycleObserver {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final IRecorder LIZJ;

    @Override // com.bytedance.creativex.camerakit.camera.recorder.lifecycle.IPlatformLifecycleObserver
    public final void onCreate() {
    }

    @Override // com.bytedance.creativex.camerakit.camera.recorder.lifecycle.IPlatformLifecycleObserver
    public final void onPause() {
    }

    @Override // com.bytedance.creativex.camerakit.camera.recorder.lifecycle.IPlatformLifecycleObserver
    public final void onResume() {
    }

    @Override // com.bytedance.creativex.camerakit.camera.recorder.lifecycle.IPlatformLifecycleObserver
    public final void onStart() {
    }

    @Override // com.bytedance.creativex.camerakit.camera.recorder.lifecycle.IPlatformLifecycleObserver
    public final void onStop() {
    }

    @Override // com.bytedance.creativex.camerakit.camera.recorder.lifecycle.IPlatformLifecycleObserver
    public final void onDestroy() {
        if (this.LIZJ.getCameraController().LIZLLL() || this.LIZIZ) {
            this.LIZJ.getCameraController().LIZJ(C696210RCm.LJI, this.LIZ);
        }
    }

    public BizApiCameraControllerLifecycleObserver(boolean z, boolean z2, IRecorder recorder) {
        Intrinsics.checkNotNullParameter(recorder, "recorder");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = recorder;
    }
}
