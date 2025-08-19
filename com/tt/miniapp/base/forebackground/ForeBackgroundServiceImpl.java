package com.tt.miniapp.base.forebackground;

import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.card.MiniAppCardService;
import com.tt.miniapp.component.nativeview.bgplay.BackgroundPlayService;
import com.tt.miniapp.component.nativeview.bgplay.SystemEventCapture;
import com.tt.miniapp.manager.ForeBackgroundManager;
import com.tt.miniapp.process.bridge.InnerHostProcessBridge;
import com.tt.miniapp.rtc.MiniAppRtcService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ForeBackgroundServiceImpl extends ForeBackgroundService {
    public final ForeBackgroundManager mForeBackgroundManager;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService
    public void enterForeground() {
        this.mForeBackgroundManager.onForeground();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService
    public boolean isBackground() {
        return this.mForeBackgroundManager.isBackground();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService
    public boolean isBackgroundOrGoingBackground() {
        return this.mForeBackgroundManager.isBackgroundOrGoingBackground();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService
    public boolean isStayBackgroundOverLimitTime() {
        return this.mForeBackgroundManager.isStayBackgroundOverLimitTime();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService
    public void pauseBackgroundOverLimitTimeStrategy() {
        this.mForeBackgroundManager.pauseBackgroundOverLimitTimeStrategy();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService
    public void resumeBackgroundOverLimitTimeStrategy() {
        this.mForeBackgroundManager.resumeBackgroundOverLimitTimeStrategy();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService
    public void unregisterAllForeBackgroundListener() {
        this.mForeBackgroundManager.clear();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService
    public int[] enterBackground() {
        int[] iArrOnBackground = this.mForeBackgroundManager.onBackground();
        Intrinsics.checkNotNullExpressionValue(iArrOnBackground, "mForeBackgroundManager.onBackground()");
        return iArrOnBackground;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService
    public void setGoingBackground(boolean z) {
        this.mForeBackgroundManager.setGoingBackground(z);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService
    public void registerForeBackgroundListener(ForeBackgroundService.ForeBackgroundListener foreBackgroundListener) {
        Intrinsics.checkNotNullParameter(foreBackgroundListener, "foreBackgroundListener");
        this.mForeBackgroundManager.registerForeBackgroundListener(foreBackgroundListener);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService
    public void unregisterForeBackgroundListener(ForeBackgroundService.ForeBackgroundListener foreBackgroundListener) {
        Intrinsics.checkNotNullParameter(foreBackgroundListener, "foreBackgroundListener");
        this.mForeBackgroundManager.unregisterForeBackgroundListener(foreBackgroundListener);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForeBackgroundServiceImpl(final MiniAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        ForeBackgroundManager foreBackgroundManager = new ForeBackgroundManager(context);
        foreBackgroundManager.setBackgroundOverKillTimeCallback(new ForeBackgroundManager.BackgroundOverKillTimeCallback() { // from class: com.tt.miniapp.base.forebackground.ForeBackgroundServiceImpl$mForeBackgroundManager$1$1
            @Override // com.tt.miniapp.manager.ForeBackgroundManager.BackgroundOverKillTimeCallback
            public boolean shouldKillApp() {
                if (((MiniAppStatusService) context.getService(MiniAppStatusService.class)).isOpenedSchema()) {
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d("ForeBackgroundServiceImpl", "The littleapp has entered the background for more than a limited time.，But he was kept alive for openSchema.，Will not be killed.");
                    }
                    return false;
                }
                if (InnerHostProcessBridge.isInJumpList(context.getAppInfo().getAppId())) {
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d("ForeBackgroundServiceImpl", "The littleapp has entered the background for more than a limited time.，But he was kept alive for jumplist.，Will not be killed.");
                    }
                    return false;
                }
                if (((BackgroundPlayService) context.getService(BackgroundPlayService.class)).isBackgroundPlayShowing()) {
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d("ForeBackgroundServiceImpl", "The littleapp has entered the background for more than a limited time., But he was kept alive for backgrond playing.,Will not be killed");
                    }
                    return false;
                }
                if (((MiniAppRtcService) context.getService(MiniAppRtcService.class)).isInRtcRoom()) {
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d("ForeBackgroundServiceImpl", "The littleapp has entered the background for more than a limited time., But he was kept alive for rtc chatting.,Will not be killed");
                    }
                    return false;
                }
                if (this.getAppContext().getAppInfo().isLiveInteractTool() && !((MiniAppCardService) this.getAppContext().getService(MiniAppCardService.class)).noCardExist()) {
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d("ForeBackgroundServiceImpl", "The littleapp has entered the background for more than a limited time., But he was kept alive for live interact tool with card exist, Will not be killed");
                    }
                    return false;
                }
                boolean zCheckIsScreenOff = SystemEventCapture.INSTANCE.checkIsScreenOff();
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("ForeBackgroundServiceImpl", "checkIsScreenOff", Boolean.valueOf(zCheckIsScreenOff));
                }
                if (!zCheckIsScreenOff) {
                    return true;
                }
                return false;
            }
        });
        this.mForeBackgroundManager = foreBackgroundManager;
    }
}
