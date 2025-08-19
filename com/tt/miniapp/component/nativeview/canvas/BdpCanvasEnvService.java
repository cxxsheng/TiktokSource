package com.tt.miniapp.component.nativeview.canvas;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.tt.miniapp.business.ui.CanvasRenderEngineType;

/* loaded from: classes4.dex */
public interface BdpCanvasEnvService extends IBdpService {
    AbsCanvasRenderer getImpl(BdpAppContext bdpAppContext, CanvasRenderEngineType canvasRenderEngineType);
}
