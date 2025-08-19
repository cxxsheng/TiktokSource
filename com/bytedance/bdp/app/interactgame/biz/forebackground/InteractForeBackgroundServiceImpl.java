package com.bytedance.bdp.app.interactgame.biz.forebackground;

import com.bytedance.bdp.app.interactgame.biz.launch.InteractLaunchSchedulerService;
import com.bytedance.bdp.app.interactgame.biz.render.InteractViewService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.tt.miniapp.manager.ForeBackgroundManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class InteractForeBackgroundServiceImpl extends ForeBackgroundService {
    public final ForeBackgroundManager a;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        unregisterAllForeBackgroundListener();
    }

    public final void disableBackgroundOverLimitTimeStrategy() {
        this.a.mEnableBackgroundOverLimitTimeStrategy = false;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService
    public void enterForeground() {
        this.a.onForeground();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService
    public void pauseBackgroundOverLimitTimeStrategy() {
        this.a.pauseBackgroundOverLimitTimeStrategy();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService
    public void resumeBackgroundOverLimitTimeStrategy() {
        this.a.resumeBackgroundOverLimitTimeStrategy();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService
    public void unregisterAllForeBackgroundListener() {
        this.a.clear();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService
    public int[] enterBackground() {
        int[] iArrOnBackground = this.a.onBackground();
        Intrinsics.checkNotNullExpressionValue(iArrOnBackground, "mForeBackgroundManager.onBackground()");
        return iArrOnBackground;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService
    public boolean isBackground() {
        if (LIZ()) {
            return this.a.isBackground();
        }
        return false;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService
    public boolean isBackgroundOrGoingBackground() {
        if (LIZ()) {
            return this.a.isBackgroundOrGoingBackground();
        }
        return false;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService
    public boolean isStayBackgroundOverLimitTime() {
        if (LIZ()) {
            return this.a.isStayBackgroundOverLimitTime();
        }
        return false;
    }

    public final boolean LIZ() {
        return Intrinsics.areEqual(((InteractLaunchSchedulerService) getAppContext().getService(InteractLaunchSchedulerService.class)).getLaunchType(), "independent");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService
    public void triggerActivityOnStop() {
        if (LIZ()) {
            ((InteractViewService) getAppContext().getService(InteractViewService.class)).getInnerInteractAppView().LIZJ();
        }
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService
    public void registerForeBackgroundListener(ForeBackgroundService.ForeBackgroundListener foreBackgroundListener) {
        Intrinsics.checkNotNullParameter(foreBackgroundListener, "foreBackgroundListener");
        this.a.registerForeBackgroundListener(foreBackgroundListener);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService
    public void setGoingBackground(boolean z) {
        if (LIZ()) {
            this.a.setGoingBackground(z);
        }
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService
    public void unregisterForeBackgroundListener(ForeBackgroundService.ForeBackgroundListener foreBackgroundListener) {
        Intrinsics.checkNotNullParameter(foreBackgroundListener, "foreBackgroundListener");
        this.a.unregisterForeBackgroundListener(foreBackgroundListener);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractForeBackgroundServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        ForeBackgroundManager foreBackgroundManager = new ForeBackgroundManager(context);
        foreBackgroundManager.setBackgroundOverKillTimeCallback(new ForeBackgroundManager.BackgroundOverKillTimeCallback() { // from class: X.0Iw9
            @Override // com.tt.miniapp.manager.ForeBackgroundManager.BackgroundOverKillTimeCallback
            public final boolean shouldKillApp() {
                return true;
            }
        });
        this.a = foreBackgroundManager;
    }
}
