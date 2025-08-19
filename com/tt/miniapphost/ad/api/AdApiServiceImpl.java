package com.tt.miniapphost.ad.api;

import android.os.SystemClock;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.ad.AdApiService;
import com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback;
import com.bytedance.bdp.appbase.service.protocol.ad.model.MiniAppAdModel;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.ad.MiniAppAdManagerService;
import com.tt.miniapp.ad.manager.IMiniAppAdManager;
import com.tt.miniapp.ad.model.AdType;
import com.tt.miniapp.ad.service.BdpAdDependService;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEInterstitialADOperatorStart;
import com.tt.miniapphost.ad.util.event.AdEventServiceImpl;

/* loaded from: classes43.dex */
public class AdApiServiceImpl extends AdApiService {
    public MiniAppAdModel createdAdModel;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public boolean isSupportInterstitialAd() {
        return isSupportAd(AdType.APP_INTERSTITIAL);
    }

    public IMiniAppAdManager getMiniAppAdManager() {
        return (IMiniAppAdManager) getAppContext().getService(MiniAppAdManagerService.class);
    }

    public boolean isSupportExcitingVideoAd() {
        if (!(getAppContext().getCurrentActivity() instanceof FragmentActivity)) {
            return false;
        }
        return isSupportAd(AdType.APP_EXCITING_VIDEO);
    }

    public AdApiServiceImpl(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }

    private boolean isSupportAd(AdType adType) {
        return ((BdpAdDependService) BdpManager.getInst().getService(BdpAdDependService.class)).isSupportAd(getAppContext(), adType);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.ad.AdApiService
    public void operateInterstitialAd(final MiniAppAdModel miniAppAdModel, final AdCallback adCallback) {
        PageTimeline pageTimeline = (PageTimeline) getAppContext().getService(PageTimeline.class);
        String curRouteId = ((PageTimeline) getAppContext().getService(PageTimeline.class)).getCurRouteId();
        String str = miniAppAdModel.adUnitId;
        if (str == null) {
            str = "";
        }
        pageTimeline.collectCompInfo(new TEInterstitialADOperatorStart(curRouteId, str, miniAppAdModel.type), false);
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final AdCallback adCallback2 = new AdCallback() { // from class: com.tt.miniapphost.ad.api.AdApiServiceImpl.5
            @Override // com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback
            public void onContextException() {
                adCallback.onContextException();
                BdpAppContext appContext = AdApiServiceImpl.this.getAppContext();
                MiniAppAdModel miniAppAdModel2 = miniAppAdModel;
                AdEventServiceImpl.appInterstitialAdOperateFail(appContext, miniAppAdModel2.adUnitId, miniAppAdModel2.type, 91, "context exception", "F", jElapsedRealtime);
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback
            public void onNotSupported() {
                adCallback.onNotSupported();
                BdpAppContext appContext = AdApiServiceImpl.this.getAppContext();
                MiniAppAdModel miniAppAdModel2 = miniAppAdModel;
                AdEventServiceImpl.appInterstitialAdOperateFail(appContext, miniAppAdModel2.adUnitId, miniAppAdModel2.type, 87, "feature is not supported in app", "F", jElapsedRealtime);
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback
            public void onSuccess(String str2) {
                adCallback.onSuccess();
                BdpAppContext appContext = AdApiServiceImpl.this.getAppContext();
                MiniAppAdModel miniAppAdModel2 = miniAppAdModel;
                AdEventServiceImpl.appInterstitialAdOperateSuccess(appContext, miniAppAdModel2.adUnitId, miniAppAdModel2.type, jElapsedRealtime);
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback
            public void onFailure(int i, String str2, Throwable th, int i2, String str3) {
                adCallback.onFailure(i, str2, th, i2, str3);
                BdpAppContext appContext = AdApiServiceImpl.this.getAppContext();
                MiniAppAdModel miniAppAdModel2 = miniAppAdModel;
                AdEventServiceImpl.appInterstitialAdOperateFail(appContext, miniAppAdModel2.adUnitId, miniAppAdModel2.type, i2, str2, str3, jElapsedRealtime);
            }
        };
        if (!isSupportInterstitialAd()) {
            adCallback2.onNotSupported();
            return;
        }
        final IMiniAppAdManager miniAppAdManager = getMiniAppAdManager();
        if (miniAppAdManager != null) {
            BdpThreadUtil.runOnUIThread(new Runnable() { // from class: com.tt.miniapphost.ad.api.AdApiServiceImpl.6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    miniAppAdManager.operateInterstitialAd(miniAppAdModel, adCallback2);
                }
            });
        } else {
            adCallback2.onContextException();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0074  */
    @Override // com.bytedance.bdp.appbase.service.protocol.ad.AdApiService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void createVideoAd(final com.bytedance.bdp.appbase.service.protocol.ad.model.MiniAppAdModel r6, final com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback r7) {
        /*
            r5 = this;
            com.tt.miniapphost.ad.video.VideoAdEarnCoinsBusiness$Companion r2 = com.tt.miniapphost.ad.video.VideoAdEarnCoinsBusiness.Companion
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r5.getAppContext()
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r0.getAppInfo()
            java.lang.String r1 = r0.getLaunchFrom()
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r5.getAppContext()
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r0.getAppInfo()
            java.lang.String r0 = r0.getAppId()
            java.lang.String r2 = r2.getCSJAdUnitId(r1, r0)
            boolean r1 = android.text.TextUtils.isEmpty(r2)
            r4 = 1
            r0 = 0
            if (r1 != 0) goto L3b
            r6.csjadUnitId = r2
            r6.csjadUnitIdFrom = r0
        L2a:
            r5.createdAdModel = r6
            com.tt.miniapphost.ad.api.AdApiServiceImpl$1 r2 = new com.tt.miniapphost.ad.api.AdApiServiceImpl$1
            r2.<init>()
            boolean r0 = r5.isSupportExcitingVideoAd()
            if (r0 != 0) goto L76
            r2.onNotSupported()
            return
        L3b:
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r5.getAppContext()
            java.lang.Class<com.tt.miniapp.ad.context.AdContextService> r0 = com.tt.miniapp.ad.context.AdContextService.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
            com.tt.miniapp.ad.context.AdContextService r0 = (com.tt.miniapp.ad.context.AdContextService) r0
            int r3 = r0.getAdTag()
            r0 = 2
            if (r3 == r0) goto L51
            r0 = 3
            if (r3 != r0) goto L74
        L51:
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r5.getAppContext()
            java.lang.Class<com.tt.miniapp.ad.context.AdContextService> r0 = com.tt.miniapp.ad.context.AdContextService.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
            com.tt.miniapp.ad.context.AdContextService r0 = (com.tt.miniapp.ad.context.AdContextService) r0
            org.json.JSONObject r2 = r0.getRitRelationMap()
            java.lang.String r1 = r6.adUnitId
            java.lang.String r0 = ""
            java.lang.String r1 = r2.optString(r1, r0)
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L74
            r6.csjadUnitId = r1
            r6.csjadUnitIdFrom = r3
            goto L2a
        L74:
            r4 = 0
            goto L2a
        L76:
            com.tt.miniapphost.ad.api.PangolinAdManager r1 = new com.tt.miniapphost.ad.api.PangolinAdManager
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r5.getAppContext()
            r1.<init>(r0)
            com.tt.miniapphost.ad.api.AdApiServiceImpl$2 r0 = new com.tt.miniapphost.ad.api.AdApiServiceImpl$2
            r0.<init>()
            r1.isEnabled(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapphost.ad.api.AdApiServiceImpl.createVideoAd(com.bytedance.bdp.appbase.service.protocol.ad.model.MiniAppAdModel, com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0032  */
    @Override // com.bytedance.bdp.appbase.service.protocol.ad.AdApiService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void operateVideoAd(final com.bytedance.bdp.appbase.service.protocol.ad.model.MiniAppAdModel r14, final com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback r15) {
        /*
            r13 = this;
            com.tt.miniapphost.ad.video.VideoAdEarnCoinsBusiness$Companion r2 = com.tt.miniapphost.ad.video.VideoAdEarnCoinsBusiness.Companion
            r7 = r13
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r7.getAppContext()
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r0.getAppInfo()
            java.lang.String r1 = r0.getLaunchFrom()
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r7.getAppContext()
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r0.getAppInfo()
            java.lang.String r0 = r0.getAppId()
            java.lang.String r1 = r2.getCSJAdUnitId(r1, r0)
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            java.lang.String r4 = ""
            r3 = 0
            r9 = r14
            if (r0 != 0) goto L8b
            r9.csjadUnitId = r1
            r9.csjadUnitIdFrom = r3
        L2d:
            r8 = 1
        L2e:
            com.bytedance.bdp.appbase.service.protocol.ad.model.MiniAppAdModel r1 = r7.createdAdModel
            if (r1 == 0) goto L46
            boolean r0 = r1.multiMode
            r9.multiMode = r0
            java.util.List<java.lang.String> r0 = r1.multitonRewardMsg
            r9.multitonRewardMsg = r0
            int r0 = r1.multitonRewardTimes
            r9.multitonRewardTimes = r0
            boolean r0 = r1.progressTip
            r9.progressTip = r0
            int r0 = r1.minDuration
            r9.minDuration = r0
        L46:
            java.lang.String r6 = r9.adUnitId
            if (r8 == 0) goto L4c
            java.lang.String r6 = r9.csjadUnitId
        L4c:
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r7.getAppContext()
            java.lang.Class<com.tt.miniapp.report.pagetimeline.PageTimeline> r0 = com.tt.miniapp.report.pagetimeline.PageTimeline.class
            com.bytedance.bdp.appbase.context.service.ContextService r5 = r1.getService(r0)
            com.tt.miniapp.report.pagetimeline.PageTimeline r5 = (com.tt.miniapp.report.pagetimeline.PageTimeline) r5
            com.tt.miniapp.report.pagetimeline.compoment.events.TERewardVideoADOperatorStart r2 = new com.tt.miniapp.report.pagetimeline.compoment.events.TERewardVideoADOperatorStart
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r7.getAppContext()
            java.lang.Class<com.tt.miniapp.report.pagetimeline.PageTimeline> r0 = com.tt.miniapp.report.pagetimeline.PageTimeline.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
            com.tt.miniapp.report.pagetimeline.PageTimeline r0 = (com.tt.miniapp.report.pagetimeline.PageTimeline) r0
            java.lang.String r1 = r0.getCurRouteId()
            if (r6 == 0) goto L6d
            r4 = r6
        L6d:
            java.lang.String r0 = r9.type
            r2.<init>(r1, r4, r0)
            r5.collectCompInfo(r2, r3)
            long r10 = android.os.SystemClock.elapsedRealtime()
            com.tt.miniapphost.ad.api.AdApiServiceImpl$3 r6 = new com.tt.miniapphost.ad.api.AdApiServiceImpl$3
            r12 = r15
            r6.<init>()
            boolean r0 = r7.isSupportExcitingVideoAd()
            if (r0 != 0) goto Lc6
            java.lang.String r0 = "isSupportExcitingVideoAd"
            r6.onNotSupported(r0)
            return
        L8b:
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r7.getAppContext()
            java.lang.Class<com.tt.miniapp.ad.context.AdContextService> r0 = com.tt.miniapp.ad.context.AdContextService.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
            com.tt.miniapp.ad.context.AdContextService r0 = (com.tt.miniapp.ad.context.AdContextService) r0
            int r2 = r0.getAdTag()
            r0 = 2
            if (r2 == r0) goto La1
            r0 = 3
            if (r2 != r0) goto Lc3
        La1:
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r7.getAppContext()
            java.lang.Class<com.tt.miniapp.ad.context.AdContextService> r0 = com.tt.miniapp.ad.context.AdContextService.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
            com.tt.miniapp.ad.context.AdContextService r0 = (com.tt.miniapp.ad.context.AdContextService) r0
            org.json.JSONObject r1 = r0.getRitRelationMap()
            java.lang.String r0 = r9.adUnitId
            java.lang.String r1 = r1.optString(r0, r4)
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto Lc3
            r9.csjadUnitId = r1
            r9.csjadUnitIdFrom = r2
            goto L2d
        Lc3:
            r8 = 0
            goto L2e
        Lc6:
            com.tt.miniapphost.ad.api.PangolinAdManager r1 = new com.tt.miniapphost.ad.api.PangolinAdManager
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r7.getAppContext()
            r1.<init>(r0)
            com.tt.miniapphost.ad.api.AdApiServiceImpl$4 r0 = new com.tt.miniapphost.ad.api.AdApiServiceImpl$4
            r0.<init>()
            r1.isEnabled(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapphost.ad.api.AdApiServiceImpl.operateVideoAd(com.bytedance.bdp.appbase.service.protocol.ad.model.MiniAppAdModel, com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback):void");
    }
}
