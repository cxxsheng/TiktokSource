package com.bytedance.sonic.camera;

import android.graphics.SurfaceTexture;
import com.bytedance.sonic.base.SonicApp;
import com.bytedance.sonic.base.service.SonicService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public abstract class SonicCameraService implements SonicService {

    public interface SonicCamera {
        void focus();

        int getHeight();

        int getWidth();

        void pause();

        void play(SurfaceTexture surfaceTexture);

        void release();

        void resume(SurfaceTexture surfaceTexture);
    }

    public abstract SonicCamera requestCamera(SonicCameraConfig sonicCameraConfig);

    @Override // com.bytedance.sonic.base.service.SonicService
    public void onDestroy() {
        SonicService.DefaultImpls.onDestroy(this);
    }

    @Override // com.bytedance.sonic.base.service.SonicService
    public void onPause() {
        SonicService.DefaultImpls.onPause(this);
    }

    @Override // com.bytedance.sonic.base.service.SonicService
    public void onResume() {
        SonicService.DefaultImpls.onResume(this);
    }

    @Override // com.bytedance.sonic.base.service.SonicService
    public void onInit(SonicApp sonicApp) {
        Intrinsics.checkNotNullParameter(sonicApp, "sonicApp");
        SonicService.DefaultImpls.onInit(this, sonicApp);
        SonicCameraServiceKt.LIZ.getValue();
    }
}
