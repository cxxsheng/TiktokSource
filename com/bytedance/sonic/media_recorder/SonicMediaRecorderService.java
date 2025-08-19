package com.bytedance.sonic.media_recorder;

import com.bytedance.sonic.base.SonicApp;
import com.bytedance.sonic.base.service.SonicService;
import com.bytedance.sonic.base.service.ui.SonicFrameService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public abstract class SonicMediaRecorderService implements SonicService, SonicFrameService.FrameCallback {
    public SonicFrameService mFrameService;
    public long mJSEnv;

    private final native void nativeRecordFrame(long j);

    public abstract RecordingVideoPath getVideoPath();

    @Override // com.bytedance.sonic.base.service.SonicService
    public void onPause() {
        SonicService.DefaultImpls.onPause(this);
    }

    @Override // com.bytedance.sonic.base.service.SonicService
    public void onResume() {
        SonicService.DefaultImpls.onResume(this);
    }

    @Override // com.bytedance.sonic.base.service.SonicService
    public void onDestroy() {
        SonicService.DefaultImpls.onDestroy(this);
        SonicFrameService sonicFrameService = this.mFrameService;
        if (sonicFrameService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFrameService");
        }
        sonicFrameService.LIZIZ(this);
    }

    @Override // com.bytedance.sonic.base.service.ui.SonicFrameService.FrameCallback
    public void doFrame(long j) {
        nativeRecordFrame(this.mJSEnv);
    }

    @Override // com.bytedance.sonic.base.service.SonicService
    public void onInit(SonicApp sonicApp) {
        Intrinsics.checkNotNullParameter(sonicApp, "sonicApp");
        SonicService.DefaultImpls.onInit(this, sonicApp);
        this.mJSEnv = sonicApp.LIZ;
        SonicMediaRecorderServiceKt.LIZ.getValue();
        SonicFrameService sonicFrameService = (SonicFrameService) sonicApp.getService(SonicFrameService.class);
        this.mFrameService = sonicFrameService;
        if (sonicFrameService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFrameService");
        }
        sonicFrameService.addFrameCallback(this);
    }
}
