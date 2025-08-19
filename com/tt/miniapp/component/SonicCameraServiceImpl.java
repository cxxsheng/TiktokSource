package com.tt.miniapp.component;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.sonic.camera.SonicCameraConfig;
import com.bytedance.sonic.camera.SonicCameraService;
import com.tt.miniapp.component.nativeview.canvas.SonicCameraImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class SonicCameraServiceImpl extends SonicCameraService {
    public final BdpAppContext appContext;

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    public SonicCameraServiceImpl(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
    }

    @Override // com.bytedance.sonic.camera.SonicCameraService
    public SonicCameraService.SonicCamera requestCamera(SonicCameraConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return new SonicCameraImpl(this.appContext, config);
    }
}
