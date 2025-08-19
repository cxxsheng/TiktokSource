package com.minigame.merge.miniapp.base.forebackground;

import X.C486620Ivx;
import X.InterfaceC486690Iw4;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.tt.miniapphost.AppBrandLogger;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ForeBackgroundServiceImpl extends ForeBackgroundService {
    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService
    public boolean isBackground() {
        return !((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).getForeBackgroundManager().LIZIZ;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService
    public boolean isStayBackgroundOverLimitTime() {
        boolean z;
        C486620Ivx foreBackgroundManager = ((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).getForeBackgroundManager();
        if (foreBackgroundManager.LIZLLL) {
            AppBrandLogger.i("ForeBackgroundManager", "isStayBackgroundOverLimitTime mPauseBackgroundOverLimitTimeStrategy");
            return false;
        }
        if (foreBackgroundManager.LJ != -1 && System.currentTimeMillis() - foreBackgroundManager.LJ > 5000) {
            z = true;
        } else {
            z = false;
        }
        AppBrandLogger.i("ForeBackgroundManager", "isStayBackgroundOverLimitTime:", Boolean.valueOf(z));
        return z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForeBackgroundServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService
    public void registerForeBackgroundListener(final ForeBackgroundService.ForeBackgroundListener foreBackgroundListener) {
        Intrinsics.checkNotNullParameter(foreBackgroundListener, "foreBackgroundListener");
        ((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).getForeBackgroundManager().LIZIZ(new InterfaceC486690Iw4() { // from class: X.0Iw7
            @Override // X.InterfaceC486690Iw4
            public final void onBackground() {
                foreBackgroundListener.onBackground();
            }

            @Override // X.InterfaceC486690Iw4
            public final void onBackgroundOverLimitTime() {
                foreBackgroundListener.onBackgroundOverLimitTime();
            }

            @Override // X.InterfaceC486690Iw4
            public final void onForeground() {
                foreBackgroundListener.onForeground();
            }
        });
    }
}
