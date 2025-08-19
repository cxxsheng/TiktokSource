package com.ss.android.ugc.aweme.miniapp.ad;

import X.C192K;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.bytedance.android.ad.rewarded.live.ILiveMessageManager;
import com.bytedance.bdp.app.miniapp.core.MiniAppContextManager;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.excitingvideo.model.LiveAd;
import com.ss.android.ugc.aweme.miniapp.ad.AdHostIpcProviderImpl;
import com.ss.android.ugc.aweme.miniapp.live.LivePlayerInitHelper;
import com.ss.android.ugc.aweme.rewarded_ad.listener.MiniAppHostIpcProvider;
import com.ss.android.ugc.aweme.rewarded_ad.listener.MiniAppIpcListener;
import com.ss.android.ugc.aweme.rewarded_ad.live.AbsMiniAppLiveServiceImpl;
import com.ss.android.ugc.aweme.rewarded_ad.model.MiniAppInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.process.manager.base.ProcessManager;
import com.tt.miniapphost.ad.ipc.AdIpcBridge;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class RewardedAdLiveServiceImpl extends AbsMiniAppLiveServiceImpl implements C192K {
    public static final RewardedAdLiveServiceImpl LIZ = new RewardedAdLiveServiceImpl();

    @Override // com.ss.android.excitingvideo.IOpenLiveListener
    public final boolean isLivePluginEnable() {
        return isLiveAvailable();
    }

    @Override // com.ss.android.ugc.aweme.rewarded_ad.live.AbsMiniAppLiveServiceImpl, com.ss.android.excitingvideo.live.ILiveService
    public final boolean isLiveAvailable() {
        boolean zIsLiveAvailable = super.isLiveAvailable();
        if (zIsLiveAvailable) {
            LivePlayerInitHelper livePlayerInitHelper = LivePlayerInitHelper.INSTANCE;
            if (!livePlayerInitHelper.isLivePlayerInitialized()) {
                livePlayerInitHelper.tryInitLivePlayer();
            }
        }
        return zIsLiveAvailable;
    }

    @Override // com.ss.android.ugc.aweme.rewarded_ad.live.AbsMiniAppLiveServiceImpl
    public final MiniAppInfo getMiniAppInfo(Activity activity, String str) {
        IAppInfo appInfo;
        String queryParameter;
        IAppInfo appInfo2;
        Uri uri;
        Intrinsics.checkNotNullParameter(activity, "activity");
        MiniAppContextManager miniAppContextManager = MiniAppContextManager.INSTANCE;
        BdpAppContext appContextByAppId = miniAppContextManager.getAppContextByAppId(str);
        if (appContextByAppId != null) {
            appInfo = appContextByAppId.getAppInfo();
        } else {
            appInfo = null;
        }
        if (appInfo != null) {
            return new MiniAppInfo(appInfo.getAppId(), appInfo.getUniqueId());
        }
        BdpAppInfoUtils$appInfoCache$1 bdpAppInfoUtils$appInfoCache$1 = BdpAppInfoUtils.LIZ;
        if (bdpAppInfoUtils$appInfoCache$1.get((Object) Integer.valueOf(activity.hashCode())) != null) {
            appInfo2 = (IAppInfo) bdpAppInfoUtils$appInfoCache$1.get((Object) Integer.valueOf(activity.hashCode()));
        } else {
            Intent intent = activity.getIntent();
            if (intent != null && (uri = (Uri) intent.getParcelableExtra("schema_entity")) != null) {
                queryParameter = uri.getQueryParameter(Constants.APP_ID);
            } else {
                queryParameter = null;
            }
            BdpAppContext appContextByAppId2 = miniAppContextManager.getAppContextByAppId(queryParameter);
            if (appContextByAppId2 == null || (appInfo2 = appContextByAppId2.getAppInfo()) == null) {
                return null;
            }
            bdpAppInfoUtils$appInfoCache$1.put(Integer.valueOf(activity.hashCode()), appInfo2);
        }
        if (appInfo2 == null) {
            return null;
        }
        return new MiniAppInfo(appInfo2.getAppId(), appInfo2.getUniqueId());
    }

    @Override // com.ss.android.excitingvideo.IOpenLiveListener
    public final void openLive(Activity activity, LiveAd liveAd, JSONObject jSONObject) {
        openLiveInMainProcess(activity, liveAd, jSONObject, new MiniAppHostIpcProvider() { // from class: com.ss.android.ugc.aweme.miniapp.ad.RewardedAdLiveServiceImpl.openLive.1
            @Override // com.ss.android.ugc.aweme.rewarded_ad.listener.MiniAppHostIpcProvider
            public final void notifyLiveEvent(String appId, final String eventName, final JSONObject jSONObject2) {
                Intrinsics.checkNotNullParameter(appId, "appId");
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                AdHostIpcProviderImpl.LIZ.getClass();
                final LaunchInfo bindLaunchInfo = ProcessManager.getBindLaunchInfo(appId);
                if (bindLaunchInfo != null) {
                    BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp.ad.AdHostIpcProviderImpl$Companion$notifyLiveEvent$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ((AdHostIpcProvider) bindLaunchInfo.getProcessMonitor().getBdpIpc().create(AdHostIpcProvider.class)).notifyLiveEvent(eventName, jSONObject2);
                        }
                    });
                }
            }

            /* JADX WARN: Type inference failed for: r3v0, types: [com.ss.android.ugc.aweme.miniapp.ad.RewardedAdLiveServiceImpl$openLive$1$handleLiveJsBridge$1] */
            @Override // com.ss.android.ugc.aweme.rewarded_ad.listener.MiniAppHostIpcProvider
            public final void handleLiveJsBridge(String appId, final String methodName, final JSONObject jSONObject2, final MiniAppIpcListener<JSONObject> callback) {
                Intrinsics.checkNotNullParameter(appId, "appId");
                Intrinsics.checkNotNullParameter(methodName, "methodName");
                Intrinsics.checkNotNullParameter(callback, "callback");
                AdHostIpcProviderImpl.Companion companion = AdHostIpcProviderImpl.LIZ;
                final ?? r3 = new IpcBaseCallback<JSONObject>() { // from class: com.ss.android.ugc.aweme.miniapp.ad.RewardedAdLiveServiceImpl$openLive$1$handleLiveJsBridge$1
                    @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                    public void onResponse(int i, String str, JSONObject jSONObject3) {
                        if (i != 100) {
                            if (i == 104) {
                                callback.onConnectError();
                                return;
                            }
                            return;
                        }
                        callback.onResponse(jSONObject3);
                    }
                };
                companion.getClass();
                final LaunchInfo bindLaunchInfo = ProcessManager.getBindLaunchInfo(appId);
                if (bindLaunchInfo != null) {
                    BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp.ad.AdHostIpcProviderImpl$Companion$handleLiveJsBridge$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ((AdHostIpcProvider) bindLaunchInfo.getProcessMonitor().getBdpIpc().create(AdHostIpcProvider.class)).handleLiveJsBridge(methodName, jSONObject2, r3);
                        }
                    });
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.rewarded_ad.live.AbsMiniAppLiveServiceImpl
    public final boolean doOpenLiveInMiniAppProcess(String liveAdJson, String paramsJson, MiniAppInfo appInfo) {
        Intrinsics.checkNotNullParameter(liveAdJson, "liveAdJson");
        Intrinsics.checkNotNullParameter(paramsJson, "paramsJson");
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        try {
            AdIpcBridge.startLive(liveAdJson, paramsJson, appInfo.getAppId());
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.ad.rew3", "dooplivinmiapppr", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // com.ss.android.ugc.aweme.rewarded_ad.live.AbsMiniAppLiveServiceImpl
    public final ILiveMessageManager createCustomSceneMessageManagerInMiniAppProcess(Context context, long j, String str, Map<String, String> map, int i) {
        return new MiniAppLiveMessageManagerTargetWrapper(i, str, j, map);
    }
}
