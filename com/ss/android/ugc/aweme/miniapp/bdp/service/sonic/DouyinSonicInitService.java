package com.ss.android.ugc.aweme.miniapp.bdp.service.sonic;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.component.nativeview.canvas.CanvasRendererService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class DouyinSonicInitService implements SonicInitService {
    public static volatile DouyinSonicInitService LIZ;

    public static DouyinSonicInitService LIZ() {
        if (LIZ == null) {
            synchronized (DouyinSonicInitService.class) {
                if (LIZ == null) {
                    LIZ = new DouyinSonicInitService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.service.sonic.SonicInitService
    public final void registerServices(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        ((CanvasRendererService) appContext.getService(CanvasRendererService.class)).getCanvasRender(null).registerDefaultService();
        ((CanvasRendererService) appContext.getService(CanvasRendererService.class)).getCanvasRender(null).registerExtraService();
    }
}
