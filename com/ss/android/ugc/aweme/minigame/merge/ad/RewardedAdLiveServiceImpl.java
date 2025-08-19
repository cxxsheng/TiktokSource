package com.ss.android.ugc.aweme.minigame.merge.ad;

import X.C192J;
import X.C192L;
import X.C19IF;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.byted.mgl.merge.service.api.host.IMglHostAppService;
import com.bytedance.android.ad.rewarded.live.ILiveMessageManager;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.host.ILivePlayerALogger;
import com.bytedance.android.livesdkapi.host.ILivePlayerNetwork;
import com.bytedance.android.livesdkapi.model.LivePlayerHostFlavor;
import com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerApi;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClientPool;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerClientPool;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.bdpbase.ipc.BdpIPC;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfoPool;
import com.ss.android.constants.CommonConstants;
import com.ss.android.excitingvideo.model.LiveAd;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.miniapp_api.depend.IMonitorDepend;
import com.ss.android.ugc.aweme.minigame.merge.ad.AdHostIpcProvider;
import com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameDependService;
import com.ss.android.ugc.aweme.minigame_impl.merge.MiniGameDependServiceImpl;
import com.ss.android.ugc.aweme.rewarded_ad.listener.MiniAppHostIpcProvider;
import com.ss.android.ugc.aweme.rewarded_ad.listener.MiniAppIpcListener;
import com.ss.android.ugc.aweme.rewarded_ad.live.AbsMiniAppLiveServiceImpl;
import com.ss.android.ugc.aweme.rewarded_ad.model.MiniAppInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.process.manager.base.ProcessMonitor;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class RewardedAdLiveServiceImpl extends AbsMiniAppLiveServiceImpl implements C192L {
    public static final RewardedAdLiveServiceImpl LIZ = new RewardedAdLiveServiceImpl();

    @Override // com.ss.android.excitingvideo.IOpenLiveListener
    public final boolean isLivePluginEnable() {
        return isLiveAvailable();
    }

    @Override // com.ss.android.ugc.aweme.rewarded_ad.live.AbsMiniAppLiveServiceImpl, com.ss.android.excitingvideo.live.ILiveService
    public final boolean isLiveAvailable() {
        boolean zIsLiveAvailable = super.isLiveAvailable();
        if (zIsLiveAvailable) {
            C192J c192j = C192J.LIZ;
            if (!C192J.LIZIZ) {
                synchronized (c192j) {
                    if (C192J.LIZIZ) {
                        return zIsLiveAvailable;
                    }
                    ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
                    if (iLiveOuterServiceLLLLLLIL != null && iLiveOuterServiceLLLLLLIL.isLiveAvailable()) {
                        C192J.LIZIZ = true;
                        LivePlayer.playerService().inject(new DefaultPlayerBaseHostService() { // from class: X.0x3n
                            @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
                            public final ILivePlayerALogger alog() {
                                return new ILivePlayerALogger() { // from class: X.0x3o
                                    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerALogger
                                    public final void d(String tag, String str) {
                                        Intrinsics.checkNotNullParameter(tag, "tag");
                                        CrashlyticsWrapper.log(3, tag, str);
                                    }

                                    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerALogger
                                    public final void e(String tag, String str) {
                                        Intrinsics.checkNotNullParameter(tag, "tag");
                                        CrashlyticsWrapper.log(6, tag, str);
                                    }

                                    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerALogger
                                    public final void i(String tag, String str) {
                                        Intrinsics.checkNotNullParameter(tag, "tag");
                                        CrashlyticsWrapper.log(4, tag, str);
                                    }

                                    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerALogger
                                    public final void w(String tag, String str) {
                                        Intrinsics.checkNotNullParameter(tag, "tag");
                                        CrashlyticsWrapper.log(5, tag, str);
                                    }
                                };
                            }

                            @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
                            public final Context context() {
                                return HostAppInfoUtil.getHostApplication();
                            }

                            @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
                            public final ILivePlayerNetwork livePlayerNetwork() {
                                return new ILivePlayerNetwork() { // from class: X.0ZqL
                                    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerNetwork
                                    public final String apiHost() {
                                        return "aweme.snssdk.com";
                                    }

                                    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerNetwork
                                    public final ILivePlayerApi createLivePlayerAPI() {
                                        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.API_URL_PREFIX_API).create(ILivePlayerApi.class);
                                        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
                                        return (ILivePlayerApi) objCreate;
                                    }

                                    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerNetwork
                                    public final <T> T createAPIByClass(Class<T> cls) {
                                        Intrinsics.checkNotNullParameter(cls, "cls");
                                        return (T) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.API_URL_PREFIX_API).create(cls);
                                    }
                                };
                            }

                            @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
                            public final boolean isLocalTest() {
                                return Intrinsics.areEqual(channel(), "local_test");
                            }

                            @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
                            public final int appId() {
                                String appId = ((IMglHostAppService) BdpManager.getInst().getService(IMglHostAppService.class)).getHostInfo().getAppId();
                                Intrinsics.checkNotNullExpressionValue(appId, "getAppId(...)");
                                return Integer.parseInt(appId);
                            }

                            @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
                            public final String appLogServerDeviceID() {
                                String deviceId = ((IMglHostAppService) BdpManager.getInst().getService(IMglHostAppService.class)).getHostInfo().getDeviceId("");
                                Intrinsics.checkNotNullExpressionValue(deviceId, "getDeviceId(...)");
                                return deviceId;
                            }

                            @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
                            public final String channel() {
                                String channel = ((IMglHostAppService) BdpManager.getInst().getService(IMglHostAppService.class)).getHostInfo().getChannel();
                                Intrinsics.checkNotNullExpressionValue(channel, "getChannel(...)");
                                return channel;
                            }

                            @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
                            public final String currentUserId() {
                                String string;
                                Bundle bundleLJI = C485620IuL.LJI();
                                if (bundleLJI != null) {
                                    string = bundleLJI.getString("userId");
                                } else {
                                    string = null;
                                }
                                return String.valueOf(string);
                            }

                            @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
                            public final int updateVersionCode() {
                                String updateVersionCode = ((IMglHostAppService) BdpManager.getInst().getService(IMglHostAppService.class)).getHostInfo().getUpdateVersionCode();
                                Intrinsics.checkNotNullExpressionValue(updateVersionCode, "getUpdateVersionCode(...)");
                                return Integer.parseInt(updateVersionCode);
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r0v0, types: [T, com.bytedance.android.livesdkapi.model.LivePlayerHostFlavor] */
                            /* JADX WARN: Type inference failed for: r0v6, types: [T, com.bytedance.android.livesdkapi.model.LivePlayerHostFlavor] */
                            @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
                            public final LivePlayerHostFlavor hostFlavor() {
                                CallScope callScope = new CallScope();
                                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                                callScope.getCallResult().value = LivePlayerHostFlavor.DOU_YIN;
                                callScope.setHasMatched(true);
                                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                                if (!callScope.getHasMatched()) {
                                    callScope.getCallResult().value = LivePlayerHostFlavor.DEFAULT;
                                }
                                return (LivePlayerHostFlavor) callScope.getCallResult().value;
                            }

                            @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
                            public final void slardarLog(String tag, JSONObject info) {
                                IMonitorDepend monitorDepend;
                                Intrinsics.checkNotNullParameter(tag, "tag");
                                Intrinsics.checkNotNullParameter(info, "info");
                                IMergeMiniGameDependService iMergeMiniGameDependServiceCreateIMergeMiniGameDependServicebyMonsterPlugin = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false);
                                if (iMergeMiniGameDependServiceCreateIMergeMiniGameDependServicebyMonsterPlugin != null && (monitorDepend = iMergeMiniGameDependServiceCreateIMergeMiniGameDependServicebyMonsterPlugin.getMonitorDepend()) != null) {
                                    monitorDepend.monitorCommonLog(tag, info);
                                }
                            }

                            @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
                            public final void teaLog(String eventName, Map<String, String> params) {
                                Intrinsics.checkNotNullParameter(eventName, "eventName");
                                Intrinsics.checkNotNullParameter(params, "params");
                                C485620IuL.LJII(eventName, new JSONObject(params));
                            }
                        }, true);
                        ServiceManager.registerService(ILivePlayerClientPool.class, LivePlayerClientPool.INSTANCE);
                    } else {
                        return zIsLiveAvailable;
                    }
                }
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
        BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(str);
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
            BdpAppContext appContextByAppId2 = AppContextManager.getAppContextByAppId(queryParameter);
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
        openLiveInMainProcess(activity, liveAd, jSONObject, new MiniAppHostIpcProvider() { // from class: com.ss.android.ugc.aweme.minigame.merge.ad.RewardedAdLiveServiceImpl.openLive.1
            @Override // com.ss.android.ugc.aweme.rewarded_ad.listener.MiniAppHostIpcProvider
            public final void notifyLiveEvent(String appId, final String eventName, final JSONObject jSONObject2) {
                ProcessMonitor processMonitor;
                final BdpIPC bdpIpc;
                Intrinsics.checkNotNullParameter(appId, "appId");
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                LaunchInfo launchInfoLJIIIIZZ = MiniGameLaunchInfoPool.LJIIIIZZ(appId);
                if (launchInfoLJIIIIZZ != null && (processMonitor = launchInfoLJIIIIZZ.getProcessMonitor()) != null && (bdpIpc = processMonitor.getBdpIpc()) != null) {
                    BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.0wit
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ((AdHostIpcProvider) bdpIpc.create(AdHostIpcProvider.class)).notifyLiveEvent(eventName, jSONObject2);
                        }
                    });
                }
            }

            /* JADX WARN: Type inference failed for: r3v0, types: [com.ss.android.ugc.aweme.minigame.merge.ad.RewardedAdLiveServiceImpl$openLive$1$handleLiveJsBridge$1] */
            @Override // com.ss.android.ugc.aweme.rewarded_ad.listener.MiniAppHostIpcProvider
            public final void handleLiveJsBridge(String appId, final String methodName, final JSONObject jSONObject2, final MiniAppIpcListener<JSONObject> callback) {
                ProcessMonitor processMonitor;
                final BdpIPC bdpIpc;
                Intrinsics.checkNotNullParameter(appId, "appId");
                Intrinsics.checkNotNullParameter(methodName, "methodName");
                Intrinsics.checkNotNullParameter(callback, "callback");
                final ?? r3 = new IpcBaseCallback<JSONObject>() { // from class: com.ss.android.ugc.aweme.minigame.merge.ad.RewardedAdLiveServiceImpl$openLive$1$handleLiveJsBridge$1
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
                LaunchInfo launchInfoLJIIIIZZ = MiniGameLaunchInfoPool.LJIIIIZZ(appId);
                if (launchInfoLJIIIIZZ != null && (processMonitor = launchInfoLJIIIIZZ.getProcessMonitor()) != null && (bdpIpc = processMonitor.getBdpIpc()) != null) {
                    BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.0wiw
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ((AdHostIpcProvider) bdpIpc.create(AdHostIpcProvider.class)).handleLiveJsBridge(methodName, jSONObject2, r3);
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
            BdpPool.execute(BdpTask.TaskType.IO, new C19IF(liveAdJson, paramsJson, appInfo.getAppId(), appInfo.getUniqueId()));
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.ad.rew3", "dooplivinmiapppr", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // com.ss.android.ugc.aweme.rewarded_ad.live.AbsMiniAppLiveServiceImpl
    public final ILiveMessageManager createCustomSceneMessageManagerInMiniAppProcess(Context context, long j, String str, Map<String, String> map, int i) {
        return new MiniGameLiveMessageManagerTargetWrapper(i, str, j, map);
    }
}
