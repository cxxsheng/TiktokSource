package com.tt.miniapp.component.nativeview.canvas;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.business.ui.CanvasRenderEngineType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class BdpCanvasEnvServiceImpl implements BdpCanvasEnvService {
    @Override // com.tt.miniapp.component.nativeview.canvas.BdpCanvasEnvService
    public AbsCanvasRenderer getImpl(BdpAppContext appContext, CanvasRenderEngineType canvasRenderEngineType) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        return new SonicCanvasRenderer(appContext);
    }
}
