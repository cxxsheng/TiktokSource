package com.bytedance.minigame.bdp.unitycontainer.launch;

import X.C0J32;
import X.C0JFO;
import X.C0JNH;
import X.C0JNI;
import X.C0JNK;
import X.C1CDR;
import X.C2228681C4p;
import X.C2230931CDg;
import X.C2230941CDh;
import X.C484670Iso;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.bdp.unitycontainer.bridge.share.UcBridgeShareContextServiceImpl;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.intercept.BridgeShareContextService;
import com.bytedance.minigame.merge.appbase.service.protocol.preference.PreferenceService;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unbridge.UNBridge;
import com.minigame.merge.miniapp.ad.GameAdManagerService;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.SystemModule;
import com.minigame.merge.miniapphost.ubasicbase.ucbase.service.activity.ActivityResultService;
import com.minigame.merge.miniapphost.ubasicbase.ucbase.service.activity.UcActivityResultServiceImpl;
import com.minigame.merge.miniapphost.ubasicbase.ucbase.service.favorite.FavoriteProxyService;
import com.minigame.merge.miniapphost.ubasicbase.ucbase.service.favorite.FavoriteProxyServiceImpl;
import com.minigame.merge.miniapphost.ubasicbase.ucbase.service.settings.UcPreferenceServiceImpl;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class LaunchTask {
    public static final LaunchTask INSTANCE = new LaunchTask();

    public interface UnityRegServiceAndPreloadOnlyNativeListener {
        void adStateChange(int i);

        ViewGroup getBannerAdContainer();
    }

    public final void launchRegisterService(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        appContext.registerService(BridgeShareContextService.class, new UcBridgeShareContextServiceImpl((C484670Iso) appContext));
    }

    public final void initServiceMap(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        appContext.registerService(FavoriteProxyService.class, new FavoriteProxyServiceImpl(appContext));
        appContext.registerService(PreferenceService.class, new UcPreferenceServiceImpl(appContext));
        appContext.registerService(ActivityResultService.class, new UcActivityResultServiceImpl(appContext));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreateTimeline(com.bytedance.bdp.appbase.context.BdpAppContext r7) {
        /*
            r6 = this;
            java.lang.String r0 = "appContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            X.0Iag r0 = X.C473420Iaf.LJIIIZ
            X.0Iaf r5 = r0.LIZ()
            if (r5 != 0) goto Le
            return
        Le:
            java.lang.String r0 = "start_load"
            r5.LJFF(r0)
            java.lang.Class<com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler> r0 = com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r7.getService(r0)
            com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler r0 = (com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler) r0
            android.util.ArrayMap r2 = r0.getDurationForOpen()
            java.lang.String r1 = "st_init"
            boolean r0 = r2.containsKey(r1)
            if (r0 == 0) goto L3e
            java.lang.Object r0 = r2.get(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Number r0 = (java.lang.Number) r0
            long r3 = r0.longValue()
            r1 = -1
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto L3e
            r0 = 1
        L3b:
            r5.LIZIZ = r0
            return
        L3e:
            r0 = 0
            goto L3b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.bdp.unitycontainer.launch.LaunchTask.onCreateTimeline(com.bytedance.bdp.appbase.context.BdpAppContext):void");
    }

    @JvmStatic
    public static final void reportDuration(final BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add("tt_report_duration");
            JSONObject jSONObject = new JSONObject(C0JFO.LJI(appContext).getAppbrandSettingsSync(arrayList, "sdk"));
            if (Intrinsics.areEqual(JSONObjectProtectorUtils.getString(jSONObject, "result"), "success")) {
                JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "data");
                if (jSONObject2.optBoolean("switch", false)) {
                    final int iOptInt = jSONObject2.optInt("interval", 30);
                    long j = 1000 * iOptInt;
                    new PthreadTimer("ch/LaunchTask").schedule(new TransmitTimerTask() { // from class: com.bytedance.minigame.bdp.unitycontainer.launch.LaunchTask$reportDuration$task$1
                        public CallbackRunnable _d_p;

                        @Override // java.util.TimerTask, java.lang.Runnable
                        public void run() {
                            try {
                                StackCarrier.replay(this);
                                com_bytedance_minigame_bdp_unitycontainer_launch_LaunchTask$reportDuration$task$1_fork_by_async_run();
                            } finally {
                                StackCarrier.restore(this);
                            }
                        }

                        public void com_bytedance_minigame_bdp_unitycontainer_launch_LaunchTask$reportDuration$task$1_fork_by_async_run() throws JSONException {
                            LaunchTask.INSTANCE.timerForReportDuration(iOptInt, appContext);
                        }
                    }, j, j);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.bd.uni8.lau.lau12", "rdu", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("LaunchTask", e.getMessage());
        }
    }

    @JvmStatic
    public static final void unityRegServiceAndPreloadOnlyNative(final BdpAppContext appContext, final UnityRegServiceAndPreloadOnlyNativeListener listener) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((GameAdManagerService) appContext.getService(GameAdManagerService.class)).bindManager(new C1CDR() { // from class: com.bytedance.minigame.bdp.unitycontainer.launch.LaunchTask.unityRegServiceAndPreloadOnlyNative.1
            @Override // X.C1CDR
            public ViewGroup getVideoAdContainer() {
                return null;
            }

            @Override // X.InterfaceC2230901CDd
            public BdpAppContext getAppContext() {
                return appContext;
            }

            @Override // X.C1CDR
            public ViewGroup getBannerAdContainer() {
                return listener.getBannerAdContainer();
            }

            @Override // X.C1CDR
            public void onCloseVideoAd() {
                listener.adStateChange(1);
            }

            @Override // X.C1CDR
            public void onShowVideoAd() {
                BdpLogger.d("UCUnityLifecycle", "onShowVideoAd");
                HashMap map = new HashMap();
                map.put("event", "onVideoAdStateChange");
                map.put("state", "show");
                map.put("errCode", 0);
                map.put("time", Long.valueOf(System.currentTimeMillis()));
                UNBridge.call("onAdStateChanged", map);
                listener.adStateChange(0);
            }
        });
        ((GameAdManagerService) appContext.getService(GameAdManagerService.class)).onCreateActivity();
        if (C0J32.LIZ()) {
            ((GameAdManagerService) appContext.getService(GameAdManagerService.class)).registerInterceptor(new C2230931CDg(appContext));
        }
        if (C0J32.LIZIZ()) {
            ((GameAdManagerService) appContext.getService(GameAdManagerService.class)).registerInterceptor(new C2230941CDh(appContext));
        }
    }

    public final void timerForReportDuration(int i, BdpAppContext bdpAppContext) throws JSONException {
        try {
            C0JNK c0jnk = new C0JNK();
            c0jnk.LIZ = "https://minigame.zijieapi.com/mgplatform/api/apps/report_duration";
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("content-type", "application/json; charset=UTF-8");
            c0jnk.LIZJ = jSONObject;
            c0jnk.LIZIZ = "POST";
            JSONObject jSONObject2 = new JSONObject();
            String appId = bdpAppContext.getAppInfo().getAppId();
            if (appId == null) {
                appId = "unknown";
            }
            jSONObject2.put(Constants.APP_ID, appId);
            if (C0JFO.LJIILLIIL == null) {
                C0JFO.LJIILLIIL = new SystemModule(bdpAppContext);
            }
            JSONObject hostInfo = C0JFO.LJIILLIIL.getHostInfo();
            if (hostInfo.has("uid")) {
                jSONObject2.put("uid", JSONObjectProtectorUtils.getString(hostInfo, "uid"));
            } else {
                jSONObject2.put("uid", "no uid");
            }
            String did = JSONObjectProtectorUtils.getString(hostInfo, "did");
            if (Intrinsics.areEqual(did, "")) {
                jSONObject2.put("did", 0);
            } else {
                Intrinsics.checkNotNullExpressionValue(did, "did");
                jSONObject2.put("did", Long.parseLong(did));
            }
            String aid = JSONObjectProtectorUtils.getString(hostInfo, "aid");
            if (Intrinsics.areEqual(aid, "")) {
                jSONObject2.put("aid", 0);
            } else {
                Intrinsics.checkNotNullExpressionValue(aid, "aid");
                jSONObject2.put("aid", Integer.parseInt(aid));
            }
            jSONObject2.put("os_version", JSONObjectProtectorUtils.getString(hostInfo, "osVersion"));
            jSONObject2.put("device_platform", JSONObjectProtectorUtils.getString(hostInfo, "devicePlatform"));
            jSONObject2.put("app_type", 2);
            jSONObject2.put("duration", i);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "data.toString()");
            c0jnk.LIZLLL = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            c0jnk.LJFF = true;
            c0jnk.LJ = true;
            C2228681C4p.LIZIZ(bdpAppContext, c0jnk, new C0JNH() { // from class: com.bytedance.minigame.bdp.unitycontainer.launch.LaunchTask.timerForReportDuration.1
                @Override // X.C0JNH
                public void onResult(C0JNI requestResult) {
                    Intrinsics.checkNotNullParameter(requestResult, "requestResult");
                    Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(requestResult.LIZ), "requestResult.build().toString()");
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.bd.uni8.lau.lau12", "tim4fordu", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
