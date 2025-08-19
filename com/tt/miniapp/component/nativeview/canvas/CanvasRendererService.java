package com.tt.miniapp.component.nativeview.canvas;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.tt.miniapp.business.ui.CanvasRenderEngineType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class CanvasRendererService extends ContextService<BdpAppContext> {
    public AbsCanvasRenderer mRender;

    public final void destroy() {
        AbsCanvasRenderer absCanvasRenderer = this.mRender;
        if (absCanvasRenderer != null) {
            absCanvasRenderer.destroy();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CanvasRendererService(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    public final AbsCanvasRenderer getCanvasRender(CanvasRenderEngineType canvasRenderEngineType) {
        AbsCanvasRenderer impl = this.mRender;
        if (impl == null) {
            synchronized (this) {
                impl = this.mRender;
                if (impl == null) {
                    impl = ((BdpCanvasEnvService) BdpManager.getInst().getService(BdpCanvasEnvService.class)).getImpl(getAppContext(), canvasRenderEngineType);
                    this.mRender = impl;
                }
            }
        }
        return impl;
    }
}
