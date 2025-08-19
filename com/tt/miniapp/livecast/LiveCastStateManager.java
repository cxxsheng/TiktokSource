package com.tt.miniapp.livecast;

import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.ad.context.AdContextService;
import com.tt.miniapp.livecast.core.ILiveCastStateListener;
import com.tt.miniapp.page.MiniAppViewService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class LiveCastStateManager {
    public static String audienceEnterPage;
    public static long castingBackgroundDuration;
    public static long castingForegroundDuration;
    public static BdpAppContext currentCastingAppContext;
    public static long lastCastPauseTime;
    public static long lastCastResumeTime;
    public static final LiveCastStateManager INSTANCE = new LiveCastStateManager();
    public static final String TAG = "LiveCast_StateManager";
    public static long castStartTime = System.currentTimeMillis();

    public final String getAudienceEnterPage() {
        return audienceEnterPage;
    }

    private final void resetLiveCastRecord() {
        castStartTime = 0L;
        castingForegroundDuration = 0L;
        castingBackgroundDuration = 0L;
        lastCastPauseTime = 0L;
        lastCastResumeTime = 0L;
    }

    private final void recordLiveCastNewStart() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        castStartTime = jCurrentTimeMillis;
        castingForegroundDuration = 0L;
        castingBackgroundDuration = 0L;
        lastCastPauseTime = 0L;
        lastCastResumeTime = jCurrentTimeMillis;
    }

    public final void setAudienceEnterPage(String str) {
        audienceEnterPage = str;
    }

    public final void tryListenLiveCastState(BdpAppContext bdpAppContext) {
        IAppInfo appInfo;
        final String appId;
        if (bdpAppContext != null && (appInfo = bdpAppContext.getAppInfo()) != null && (appId = appInfo.getAppId()) != null) {
            currentCastingAppContext = bdpAppContext;
            BdpLogger.i(TAG, "try listen live cast state");
            LiveCastController.INSTANCE.addStateChangedListener(appId, new ILiveCastStateListener() { // from class: com.tt.miniapp.livecast.LiveCastStateManager.tryListenLiveCastState.1
                @Override // com.tt.miniapp.livecast.core.ILiveCastStateListener
                public void onLiveCastPause() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("appId = ");
                    sb.append(appId);
                    sb.append(", onLiveCastPause");
                    BdpLogger.d("LiveCast_Service", StringBuilderCache.release(sb));
                    LiveCastStateManager.lastCastPauseTime = System.currentTimeMillis();
                    LiveCastStateManager.castingForegroundDuration += System.currentTimeMillis() - LiveCastStateManager.lastCastResumeTime;
                    LiveCastStateManager.currentCastingAppContext = null;
                }

                @Override // com.tt.miniapp.livecast.core.ILiveCastStateListener
                public void onLiveCastStart() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("appId = ");
                    sb.append(appId);
                    sb.append(", onLiveCastStart");
                    BdpLogger.d("LiveCast_Service", StringBuilderCache.release(sb));
                }

                @Override // com.tt.miniapp.livecast.core.ILiveCastStateListener
                public void onLiveCastResume() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("appId = ");
                    sb.append(appId);
                    sb.append(", onLiveCastResume");
                    BdpLogger.d("LiveCast_Service", StringBuilderCache.release(sb));
                    final String str = appId;
                    BdpPool.postMain(50L, new Runnable() { // from class: com.tt.miniapp.livecast.LiveCastStateManager$tryListenLiveCastState$1$onLiveCastResume$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            BdpAppContext curCastAppContext = LiveCastController.INSTANCE.getCurCastAppContext(str);
                            LiveCastStateManager.currentCastingAppContext = curCastAppContext;
                            LiveCastStateManager.INSTANCE.dealWithCastStartBusiness(curCastAppContext, false);
                        }
                    });
                    LiveCastStateManager.lastCastResumeTime = System.currentTimeMillis();
                    if (LiveCastStateManager.lastCastPauseTime > 0) {
                        LiveCastStateManager.castingBackgroundDuration += System.currentTimeMillis() - LiveCastStateManager.lastCastPauseTime;
                    }
                }

                @Override // com.tt.miniapp.livecast.core.ILiveCastStateListener
                public void onLiveCastException(String errMsg) {
                    Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("appId = ");
                    sb.append(appId);
                    sb.append(", onLiveCastException, errMsg = ");
                    sb.append(errMsg);
                    BdpLogger.d("LiveCast_Service", StringBuilderCache.release(sb));
                }

                @Override // com.tt.miniapp.livecast.core.ILiveCastStateListener
                public void onLiveCastStop(String str) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("appId = ");
                    sb.append(appId);
                    sb.append(", onLiveCastStop, stopReason = ");
                    sb.append(str);
                    BdpLogger.d("LiveCast_Service", StringBuilderCache.release(sb));
                    LiveCastStateManager.INSTANCE.dealWithCastStopBusiness(LiveCastStateManager.currentCastingAppContext, str);
                    LiveCastStateManager.currentCastingAppContext = null;
                    LiveCastController.INSTANCE.removeStateChangedListener(appId, this);
                }
            });
        }
    }

    public final void dealWithCastStartBusiness(final BdpAppContext bdpAppContext, boolean z) {
        if (bdpAppContext == null) {
            return;
        }
        if (z) {
            recordLiveCastNewStart();
        }
        ((AdContextService) bdpAppContext.getService(AdContextService.class)).setAdTypeAvailable(null, false);
        BdpPool.postMain(500L, new Runnable() { // from class: com.tt.miniapp.livecast.LiveCastStateManager.dealWithCastStartBusiness.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ((MiniAppViewService) bdpAppContext.getService(MiniAppViewService.class)).getMiniAppView().getAnchorView().update();
            }
        });
    }

    public final void dealWithCastStopBusiness(BdpAppContext bdpAppContext, String str) {
        if (bdpAppContext == null) {
            return;
        }
        ((AdContextService) bdpAppContext.getService(AdContextService.class)).setAdTypeAvailable(null, true);
        LaunchScheduler launchScheduler = (LaunchScheduler) bdpAppContext.getService(LaunchScheduler.class);
        if (launchScheduler != null) {
            launchScheduler.tryFinishApp(CameraPositionSearchWaitTime.DEFAULT);
        }
        castingForegroundDuration += System.currentTimeMillis() - lastCastResumeTime;
        LiveCastEventHelper.INSTANCE.mpLiveProjectionEnd(bdpAppContext, ((MiniAppLiveCastService) bdpAppContext.getService(MiniAppLiveCastService.class)).getLiveCategory(), str, System.currentTimeMillis() - castStartTime, castingForegroundDuration, castingBackgroundDuration);
    }
}
