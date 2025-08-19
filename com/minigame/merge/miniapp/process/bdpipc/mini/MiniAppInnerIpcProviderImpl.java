package com.minigame.merge.miniapp.process.bdpipc.mini;

import X.C0J9U;
import X.C482810Ipo;
import X.C483860IrV;
import X.C488370Iym;
import X.InterfaceC483850IrU;
import X.InterfaceC483870IrW;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.byted.mgl.minigame.merge.art.host.event.HostEventGameProcMgr;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpAppContextLogger;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICertainCall;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.bdpbase.core.IBdpPluginInstallListener;
import com.bytedance.bdp.bdpbase.core.preload.ExtraParams;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.minigame.merge.app.miniapp.core.MiniGameContextCreator;
import com.bytedance.minigame.merge.app.miniapp.core.launch.MiniGamePluginInner;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.base.language.LocaleManager;
import com.bytedance.minigame.merge.appbase.base.language.LocaleUtils;
import com.bytedance.minigame.merge.appbase.interaction.util.InteractionSdkKt;
import com.bytedance.minigame.merge.appbase.service.protocol.subscribe.feed.SubscribeFeedModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.game.directplay.FeedDirectPlayCardService;
import com.minigame.merge.miniapp.game.directplay.FeedDirectPlayController;
import com.minigame.merge.miniapp.jsbridge.GameRuntimeCache;
import com.minigame.merge.miniapp.jsbridge.NormalGameRuntimeCache;
import com.minigame.merge.miniapp.livecast.MiniGameLiveCastController;
import com.minigame.merge.miniapp.livecast.MiniGameLiveCastService;
import com.minigame.merge.miniapp.livecast.core.caster.MiniGameLiveCastWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.SafeBundle;
import com.tt.miniapp.container.LaunchData;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.util.ProcessUtils;
import com.tt.miniapphost.AppBrandLogger;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class MiniAppInnerIpcProviderImpl implements MiniAppInnerIpcProvider {
    public static final Object mLock = new Object();

    @Override // com.minigame.merge.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider
    public boolean checkIsProcessAlive() {
        return true;
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider
    public void syncTTRequestPrefetchInfo(String str, String str2) {
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider
    public void transferPrefetchInfo(Bundle bundle) {
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider
    public void notifyUpdateSnapshot() {
        BdpLogger.d("MiniAppIpcProviderImpl", "notifyUpdateSnapshot");
        BdpPool.execute(new Runnable() { // from class: X.0IYL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                for (BdpAppContext bdpAppContext : AppContextManager.getAllAppContext()) {
                    if (bdpAppContext instanceof C484670Iso) {
                        ((LaunchScheduler) bdpAppContext.getService(LaunchScheduler.class)).notifyUpdateSnapShot();
                    }
                }
            }
        });
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider
    public void exitMiniGame(String str) {
        BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(str);
        if (appContextByAppId == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("exitMiniGame appContext is null, appid: ");
            sb.append(str);
            BdpLogger.e("MiniAppIpcProviderImpl", StringBuilderCache.release(sb));
            return;
        }
        ((LaunchScheduler) appContextByAppId.getService(LaunchScheduler.class)).tryFinishApp(100, ExitReason.LIVE_ANCHOR_PANEL_SWITCH_GAME, null);
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider
    public Bundle getDebugInfo(String str) {
        IAppInfo appInfo;
        BdpAppContext appContextByUniqueId = AppContextManager.getAppContextByUniqueId(str);
        if (appContextByUniqueId == null || (appInfo = appContextByUniqueId.getAppInfo()) == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString(MiPushMessage.KEY_TITLE, appInfo.getAppName());
        bundle.putString("icon", appInfo.getIcon());
        return bundle;
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider
    public void notifyLangChangeEvent(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeLanguageTo ");
        sb.append(str);
        AppBrandLogger.d("MiniAppIpcProviderImpl", StringBuilderCache.release(sb));
        final Locale localeString2Locale = LocaleUtils.string2Locale(str);
        C0J9U.LIZLLL(new Runnable() { // from class: X.0Iot
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LocaleManager.getInst().notifyLangChange(BdpBaseApp.getApplication(), localeString2Locale);
            }
        }, true);
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider
    public void sendToV8DebuggerMessage(String str, final String str2) {
        BdpAppContext appContextByUniqueId;
        if (str != null && (appContextByUniqueId = AppContextManager.getAppContextByUniqueId(str)) != null) {
            Chain<JsRuntime> chainLoadJsRuntime = ((JsRuntimeService) appContextByUniqueId.getService(JsRuntimeService.class)).loadJsRuntime();
            chainLoadJsRuntime.postOnCPU();
            chainLoadJsRuntime.certain((ICertainCall<JsRuntime, N>) new ICertainCall<JsRuntime, Object>() { // from class: X.0IYc
                @Override // com.bytedance.bdp.appbase.chain.ICertainCall
                public final Object call(JsRuntime jsRuntime, Throwable th, Flow flow) {
                    JsRuntime jsRuntime2 = jsRuntime;
                    if (jsRuntime2 != null && jsRuntime2.getDebugger() != null) {
                        jsRuntime2.getDebugger().sendMessageToV8(JsonUtils.safeToJsonObj(str2));
                        return null;
                    }
                    return null;
                }
            }).start();
        }
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider
    public String prepareLaunch(final SchemaInfo schemaInfo, final SafeBundle safeBundle) {
        if (schemaInfo == null) {
            BdpLogger.e("MiniAppIpcProviderImpl", "#game prepareLaunch (failed: SchemaInfo is null)");
            return "SchemaInfo is null";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prepareLaunch_");
        sb.append(schemaInfo.getAppId());
        String strRelease = StringBuilderCache.release(sb);
        AbsentValue absentValue = new AbsentValue();
        if (C482810Ipo.LJI()) {
            absentValue.setValueIfAbsent(prepareLaunchPlugin(schemaInfo, safeBundle, "prepareLaunch"));
        } else {
            absentValue.setValueIfAbsent("succeed");
        }
        BdpLogger.i("MiniAppIpcProviderImpl", "start prepareLaunch");
        Chain<Object> chainCreate = Chain.create();
        chainCreate.lock(strRelease);
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onOWN();
        builder.nonCancel();
        builder.priority(BdpTask.Priority.V_HIGH);
        builder.trace("MiniAppIpcProviderImpl.prepareLaunch");
        chainCreate.postOnTask(builder);
        Chain map = chainCreate.waitIfAbsent(absentValue).map((ICnCall<N, N>) new ICnCall<String, Object>() { // from class: X.0Iq5
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(String str, Flow flow) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (AppContextManager.checkStartupValid(schemaInfo, safeBundle)) {
                    BdpAppContext bdpAppContextBindAppContext = AppContextManager.bindAppContext(schemaInfo, MiniGameContextCreator.getInstance(), null);
                    if (bdpAppContextBindAppContext == null) {
                        BdpLogger.e("MiniAppIpcProviderImpl", "#prepareLaunch bindAppContext failed");
                    } else {
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        LaunchData launchDataCreateLaunchData = LaunchData.createLaunchData(false, safeBundle);
                        BdpAppContextLogger log = bdpAppContextBindAppContext.getLog();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("#prepareLaunch dur=");
                        sb2.append(jCurrentTimeMillis2);
                        sb2.append(" routeId=");
                        sb2.append(launchDataCreateLaunchData.routeId);
                        sb2.append(" appContext_uniqueId=");
                        sb2.append(bdpAppContextBindAppContext.getUniqueId());
                        sb2.append(" appId=");
                        sb2.append(schemaInfo.getAppId());
                        log.i("MiniAppIpcProviderImpl", StringBuilderCache.release(sb2));
                        ((LaunchScheduler) bdpAppContextBindAppContext.getService(LaunchScheduler.class)).startLaunch(schemaInfo, launchDataCreateLaunchData, "binder");
                        if (launchDataCreateLaunchData.getLaunchFromFeedDirectPlay()) {
                            ((FeedDirectPlayCardService) bdpAppContextBindAppContext.getService(FeedDirectPlayCardService.class)).startLaunch(schemaInfo, launchDataCreateLaunchData);
                            return null;
                        }
                    }
                }
                return null;
            }
        });
        map.unlock(strRelease);
        map.start();
        return "suc";
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider
    public void preloadPackage(SchemaInfo schemaInfo, SafeBundle safeBundle) {
        String strPrepareLaunchPlugin;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#preloadPackage (entry) schema=");
        sb.append(schemaInfo);
        BdpLogger.i("MiniAppIpcProviderImpl", StringBuilderCache.release(sb));
        if (schemaInfo == null) {
            return;
        }
        if (InteractionSdkKt.openGameUseInteractionSdk(schemaInfo)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#preloadPackage (abort) schema=");
            sb2.append(schemaInfo);
            BdpLogger.i("MiniAppIpcProviderImpl", StringBuilderCache.release(sb2));
            return;
        }
        if (C482810Ipo.LJI()) {
            strPrepareLaunchPlugin = prepareLaunchPlugin(schemaInfo, safeBundle, "preloadPackage");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("#preloadPackage (pluginResult) schema=");
            sb3.append(schemaInfo);
            sb3.append(" prepareLaunchPlugin");
            BdpLogger.i("MiniAppIpcProviderImpl", StringBuilderCache.release(sb3));
        } else {
            strPrepareLaunchPlugin = "succeed";
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("#preloadPackage (pluginResult) schema=");
        sb4.append(schemaInfo);
        sb4.append(" pluginResult=");
        sb4.append(strPrepareLaunchPlugin);
        BdpLogger.i("MiniAppIpcProviderImpl", StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("#preloadPackage (start) schema=");
        sb5.append(schemaInfo);
        BdpLogger.i("MiniAppIpcProviderImpl", StringBuilderCache.release(sb5));
        NormalGameRuntimeCache normalGameRuntimeCache = GameRuntimeCache.LIZ;
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("predefine jsc count limit: ");
        sb6.append(GameRuntimeCache.LIZ());
        BdpLogger.i("GameRuntimeCache", StringBuilderCache.release(sb6));
        if (schemaInfo.isNormalGame()) {
            GameRuntimeCache.LIZ.LJI(schemaInfo);
        } else {
            GameRuntimeCache.LIZIZ.LJII(schemaInfo);
        }
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider
    public void getSnapShot(final String str, final String str2, final IpcBaseCallback<String> ipcBaseCallback) {
        BdpPool.execute(new Runnable() { // from class: X.0IqF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BdpAppContext appContextByAppId;
                Activity currentActivity;
                String absolutePath;
                File fileLJIIIZ;
                long jCurrentTimeMillis = System.currentTimeMillis();
                String str3 = str2;
                if ((str3 == null || (appContextByAppId = AppContextManager.getAppContextByUniqueId(str3)) == null) && (appContextByAppId = AppContextManager.getAppContextByAppId(str)) == null) {
                    currentActivity = null;
                } else {
                    currentActivity = appContextByAppId.getCurrentActivity();
                }
                try {
                    fileLJIIIZ = C491500J9d.LJIIIZ(currentActivity, C491500J9d.LIZIZ(C491500J9d.LJ(currentActivity)));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.pro3.bdp7.mini.MiniAppInnerIpcProviderImpl$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getSnapShot = ");
                    sb.append(e.getMessage());
                    BdpLogger.e("MiniAppIpcProviderImpl", StringBuilderCache.release(sb));
                }
                if (fileLJIIIZ != null) {
                    absolutePath = fileLJIIIZ.getAbsolutePath();
                } else {
                    absolutePath = null;
                }
                BdpLogger.d("MiniAppIpcProviderImpl", "getSnapShot duration:", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                IpcBaseCallback ipcBaseCallback2 = ipcBaseCallback;
                if (ipcBaseCallback2 != null) {
                    ipcBaseCallback2.onResponse(100, null, absolutePath);
                }
            }
        });
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider
    public void preloadContext(final String str, final String str2, final Bundle bundle) {
        BdpPool.execute(new Runnable() { // from class: X.0IrM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strPrepareLaunchPlugin;
                BdpLogger.i("MiniAppIpcProviderImpl", "#preloadContext");
                ExtraParams extraParamsCreate = null;
                if (C482810Ipo.LJI()) {
                    strPrepareLaunchPlugin = this.d.prepareLaunchPlugin(null, new SafeBundle(bundle), "preloadContext");
                } else {
                    strPrepareLaunchPlugin = "succeed";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("#preloadContext pluginResult = ");
                sb.append(strPrepareLaunchPlugin);
                BdpLogger.i("MiniAppIpcProviderImpl", StringBuilderCache.release(sb));
                MiniGameContextCreator miniGameContextCreator = MiniGameContextCreator.getInstance();
                String str3 = str;
                String str4 = str2;
                Bundle bundle2 = bundle;
                if (bundle2 != null) {
                    extraParamsCreate = ExtraParams.create(bundle2);
                }
                AppContextManager.preloadContext(miniGameContextCreator, str3, str4, extraParamsCreate);
            }
        });
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider
    public void dispatchHostEventToMiniApp(final String str, final String str2, final String str3) {
        BdpLogger.d("MiniAppIpcProviderImpl", "in child process dispatchHostEventToMiniApp from main process");
        BdpPool.execute(new Runnable() { // from class: X.03NI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                JSONObject jSONObject;
                try {
                    if (TextUtils.isEmpty(str3)) {
                        jSONObject = new JSONObject();
                    } else {
                        jSONObject = new JSONObject(str3);
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.pro3.bdp7.mini.MiniAppInnerIpcProviderImpl$5", "ru", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    jSONObject = new JSONObject();
                }
                HostEventGameProcMgr.INSTANCE.onReceiveMiniAppHostEvent(str2, str, jSONObject);
            }
        });
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider
    public void subscribeFeedGame(String str, Bundle bundle, IpcBaseCallback<String> ipcBaseCallback) {
        SubscribeFeedModel subscribeFeedModel = new SubscribeFeedModel(bundle.getStringArrayList("content_ids"), Integer.valueOf(bundle.getInt("game_scene")), null, null);
        ConcurrentHashMap<String, Bundle> concurrentHashMap = FeedDirectPlayController.LIZ;
        FeedDirectPlayController.LIZ(str, bundle.getBoolean("subscribe"), subscribeFeedModel, ipcBaseCallback);
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider
    public String prepareLaunchPlugin(SchemaInfo schemaInfo, SafeBundle safeBundle, String str) {
        String appId;
        if (schemaInfo != null) {
            appId = schemaInfo.getAppId();
        } else {
            appId = "unknown";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prepareLaunchPlugin appid: ");
        sb.append(appId);
        BdpLogger.i("MiniAppIpcProviderImpl", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("_prepareLaunchPlugin_");
        sb2.append(appId);
        String strRelease = StringBuilderCache.release(sb2);
        final AbsentValue absentValue = new AbsentValue();
        MiniGamePluginInner.loadPluginAsync(HostAppInfoUtil.getHostApplication(), strRelease, safeBundle, new IBdpPluginInstallListener() { // from class: X.0IrN
            @Override // com.bytedance.bdp.bdpbase.core.IBdpPluginInstallListener
            public final void onDownloadProgressUpdate(long j, long j2) {
            }

            @Override // com.bytedance.bdp.bdpbase.core.IBdpPluginInstallListener
            public final /* synthetic */ void onFailedWithMessage(String str2, boolean z, int i, Throwable th) {
                IBdpPluginInstallListener.CC.$default$onFailedWithMessage(this, str2, z, i, th);
            }

            @Override // com.bytedance.bdp.bdpbase.core.IBdpPluginInstallListener
            public final void onSuccess(String str2, boolean z) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("plugin: ");
                sb3.append(str2);
                sb3.append(" load succeed!!!");
                BdpLogger.i("MiniAppIpcProviderImpl", StringBuilderCache.release(sb3));
                absentValue.setValueIfAbsent("succeed");
            }

            @Override // com.bytedance.bdp.bdpbase.core.IBdpPluginInstallListener
            public final void onFailed(String str2, boolean z, int i) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("plugin: ");
                sb3.append(str2);
                sb3.append(" load failed!!!");
                BdpLogger.i("MiniAppIpcProviderImpl", StringBuilderCache.release(sb3));
                absentValue.setValueIfAbsent("failed");
            }
        });
        return (String) Chain.create().waitIfAbsent(absentValue).getOrNull();
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider
    public boolean notifyDirectPlayCommand(String appId, String command, Bundle bundle) {
        Surface surface;
        ConcurrentHashMap<String, Bundle> concurrentHashMap = FeedDirectPlayController.LIZ;
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(command, "command");
        BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(appId);
        if (appContextByAppId != null) {
            switch (command.hashCode()) {
                case -1642080324:
                    if (!command.equals("command_upload_feed_game_screenshot")) {
                        return true;
                    }
                    ((FeedDirectPlayCardService) appContextByAppId.getService(FeedDirectPlayCardService.class)).generateAndUploadScreenShot();
                    return true;
                case -940344120:
                    if (!command.equals("command_feed_direct_play_lifecycle")) {
                        return true;
                    }
                    break;
                case 373965123:
                    if (!command.equals("command_unbind_direct_play_surface")) {
                        return true;
                    }
                    ((FeedDirectPlayCardService) appContextByAppId.getService(FeedDirectPlayCardService.class)).unbindSurface();
                    return true;
                case 759364444:
                    if (!command.equals("command_mute_mode_status")) {
                        return true;
                    }
                    break;
                case 1115671322:
                    if (!command.equals("command_card_select_status")) {
                        return true;
                    }
                    break;
                case 1144519338:
                    if (!command.equals("command_bind_direct_play_surface") || bundle == null || (surface = (Surface) bundle.getParcelable("feed_surface")) == null) {
                        return true;
                    }
                    ((FeedDirectPlayCardService) appContextByAppId.getService(FeedDirectPlayCardService.class)).bindSurface(surface, Integer.valueOf(bundle.getInt("feed_surface_width")), Integer.valueOf(bundle.getInt("feed_surface_height")), Integer.valueOf(bundle.getInt("feed_surface_x")), Integer.valueOf(bundle.getInt("feed_surface_y")));
                    FeedDirectPlayController.LIZ.put(appId, bundle);
                    return true;
                default:
                    return true;
            }
            ((FeedDirectPlayCardService) appContextByAppId.getService(FeedDirectPlayCardService.class)).operateHostCommand(command, bundle);
            return true;
        }
        return false;
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider
    public void notifyLiveCastCommand(String appId, String command, Bundle bundle) {
        ConcurrentHashMap<String, MiniGameLiveCastWrapper> concurrentHashMap;
        MiniGameLiveCastWrapper miniGameLiveCastWrapper;
        MiniGameLiveCastWrapper miniGameLiveCastWrapper2;
        String string;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        String strOptString;
        MiniGameLiveCastController miniGameLiveCastController = MiniGameLiveCastController.LIZ;
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(command, "command");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("executeCommand appId:");
        sb.append(appId);
        sb.append(" command:");
        sb.append(command);
        sb.append(" process:");
        sb.append(ProcessUtils.getProcessIdentify());
        BdpLogger.i("live_cast_importance_key", StringBuilderCache.release(sb));
        if (MiniGameLiveCastController.LJ.contains(command) && (miniGameLiveCastWrapper = (concurrentHashMap = MiniGameLiveCastController.LIZIZ).get(appId)) != null && Intrinsics.areEqual(miniGameLiveCastWrapper.LIZ, appId) && (miniGameLiveCastWrapper2 = concurrentHashMap.get(appId)) != null) {
            JSONObject jSONObject3 = null;
            InterfaceC483870IrW interfaceC483870IrW = null;
            switch (command.hashCode()) {
                case -1754425117:
                    if (!command.equals("command_live_cast_stop") || bundle == null) {
                        return;
                    }
                    boolean z = bundle.getBoolean("key_is_success");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("executeCommand delegate onReceivedLiveBizCastStop appId:");
                    sb2.append(appId);
                    sb2.append(" success:");
                    sb2.append(z);
                    BdpLogger.i("live_cast_importance_key", StringBuilderCache.release(sb2));
                    String string2 = bundle.getString("key_extra");
                    C483860IrV c483860IrV = miniGameLiveCastWrapper2.LIZJ;
                    if (string2 != null) {
                        jSONObject2 = new JSONObject(string2);
                    } else {
                        jSONObject2 = null;
                    }
                    c483860IrV.getClass();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("LiveCasterDelegate onReceivedLiveBizCastStop success:");
                    sb3.append(z);
                    sb3.append("  extraParam");
                    sb3.append(jSONObject2);
                    BdpLogger.i("live_cast_importance_key", StringBuilderCache.release(sb3));
                    synchronized (c483860IrV) {
                        InterfaceC483850IrU<Object> interfaceC483850IrU = c483860IrV.LIZLLL;
                        if (interfaceC483850IrU != null) {
                            if (!z) {
                                if (jSONObject2 == null || (strOptString = jSONObject2.optString("ERROR_MSG")) == null) {
                                    strOptString = "empty msg";
                                }
                                InterfaceC483850IrU<Object> interfaceC483850IrU2 = c483860IrV.LIZLLL;
                                if (interfaceC483850IrU2 != null) {
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("request stop live cast error:");
                                    sb4.append(strOptString);
                                    interfaceC483850IrU2.onError(new Throwable(StringBuilderCache.release(sb4)));
                                }
                            } else {
                                interfaceC483850IrU.onSucceed(jSONObject2);
                            }
                            c483860IrV.LIZLLL = null;
                            return;
                        }
                        InterfaceC483870IrW interfaceC483870IrW2 = c483860IrV.LJ;
                        if (interfaceC483870IrW2 != null) {
                            interfaceC483870IrW = interfaceC483870IrW2;
                        } else {
                            Intrinsics.throwUninitializedPropertyAccessException("listener");
                        }
                        interfaceC483870IrW.onCastStopReceived(z, jSONObject2);
                        return;
                    }
                case -1249725902:
                    if (!command.equals("command_live_cast_update_message") || bundle == null) {
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    ArrayList<String> stringArrayList = bundle.getStringArrayList("key_live_messages");
                    if (stringArrayList != null) {
                        Iterator<String> it = stringArrayList.iterator();
                        while (it.hasNext()) {
                            String next = it.next();
                            try {
                                jSONObject = new JSONObject(next);
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.mi.me.m.liv7.MiniGameLiveCastController", "executeCommandInternal", "org/json/JSONException", ProfileManager.VERSION);
                                jSONObject = new JSONObject();
                            }
                            arrayList.add(new C488370Iym(jSONObject.optString("message_content"), jSONObject.optInt("type"), jSONObject.optInt("user_level"), jSONObject.optString("badge_url")));
                            BdpLogger.i("live_cast_importance_key", "message content: " + next);
                        }
                    }
                    C483860IrV c483860IrV2 = miniGameLiveCastWrapper2.LIZJ;
                    c483860IrV2.getClass();
                    ((MiniGameLiveCastService) c483860IrV2.LIZIZ.getService(MiniGameLiveCastService.class)).updateLiveMessages(arrayList);
                    return;
                case -770974746:
                    if (!command.equals("command_live_cast_camera_capture_switch") || bundle == null) {
                        return;
                    }
                    ((MiniGameLiveCastService) miniGameLiveCastWrapper2.LIZJ.LIZIZ.getService(MiniGameLiveCastService.class)).updateCameraCaptureStatus(bundle.getBoolean("camera_capture_status", true));
                    return;
                case 699503661:
                    if (!command.equals("command_live_cast_audience_message") || bundle == null || (string = bundle.getString("key_live_audience_message")) == null) {
                        return;
                    }
                    C483860IrV c483860IrV3 = miniGameLiveCastWrapper2.LIZJ;
                    c483860IrV3.getClass();
                    ((MiniGameLiveCastService) c483860IrV3.LIZIZ.getService(MiniGameLiveCastService.class)).updateLiveAudienceMessage(string);
                    return;
                case 1447382945:
                    if (!command.equals("command_live_cast_start") || bundle == null) {
                        return;
                    }
                    boolean z2 = bundle.getBoolean("key_is_success");
                    Surface surface = (Surface) bundle.getParcelable("key_surface");
                    String string3 = bundle.getString("key_extra");
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("executeCommand delegate onReceivedLiveBizCastStart appId:");
                    sb5.append(appId);
                    sb5.append("  surface:");
                    sb5.append(surface);
                    BdpLogger.i("live_cast_importance_key", StringBuilderCache.release(sb5));
                    C483860IrV c483860IrV4 = miniGameLiveCastWrapper2.LIZJ;
                    if (string3 != null) {
                        jSONObject3 = new JSONObject(string3);
                    }
                    c483860IrV4.LIZ(z2, surface, jSONObject3);
                    return;
                default:
                    return;
            }
        }
    }
}
