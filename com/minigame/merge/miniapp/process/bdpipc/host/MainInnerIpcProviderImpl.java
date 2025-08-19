package com.minigame.merge.miniapp.process.bdpipc.host;

import X.AbstractC486350IvW;
import X.C0J9U;
import X.C0JRY;
import X.C0JTV;
import X.C1803860wvt;
import X.C21572419Nv;
import X.C2229181C6n;
import X.C483480Iqt;
import X.C486170IvE;
import X.C486180IvF;
import X.C486200IvH;
import X.C486250IvM;
import X.C486280IvP;
import X.C486300IvR;
import X.C486310IvS;
import X.C491450J8y;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.platform.IHostPreloadMiniAppService;
import com.byted.mgl.minigame.merge.art.host.event.HostEventMainProcMgr;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.ipc.annotation.Callback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaChecker;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.defaults.event.BdpEventService;
import com.bytedance.bdp.serviceapi.defaults.platform.BdpPlatformService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.base.thread.LaunchThreadPool;
import com.bytedance.minigame.merge.appbase.helper.SettingsHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.activity.KeepActivity;
import com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfo;
import com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfoPool;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.AppbrandConstant;
import com.tt.miniapp.debug.devtool.BdpDevToolDebugServer;
import com.tt.miniapp.launch.MiniAppLaunchConfig;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.process.manager.base.ProcessManager;
import com.tt.miniapphost.AppBrandLogger;
import com.tt.miniapphost.AppbrandSupport;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class MainInnerIpcProviderImpl implements MainInnerIpcProvider {
    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void notifyPreloadEmptyProcess() {
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void requestPrefetchInfo(String str) {
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public Boolean hostOnForeground() {
        return Boolean.valueOf(TextUtils.isEmpty(C486170IvE.LIZIZ));
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public List<String> getFavoriteSetList() {
        if (((CopyOnWriteArrayList) C486250IvM.LIZ().LIZ).isEmpty()) {
            return new ArrayList();
        }
        return Collections.unmodifiableList(C486250IvM.LIZ().LIZ);
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void startKeepLiveActivity() {
        Application application = BdpBaseApp.getApplication();
        Intent intent = new Intent(application, (Class<?>) KeepActivity.class);
        intent.addFlags(268435456);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(application, intent);
        C0J9U.LIZJ(new Runnable() { // from class: X.0D8Q
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0D8R c0d8r = C0D8S.LIZ;
                WeakReference<KeepActivity> weakReference = c0d8r.LIZ;
                if (weakReference != null && weakReference.get() != null) {
                    c0d8r.LIZ.get().finish();
                }
            }
        }, PageSessionHandleDelay.DEFAULT);
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void logEventFlush() {
        BdpEventService bdpEventService = (BdpEventService) BdpManager.getInst().getService(BdpEventService.class);
        if (bdpEventService == null) {
            if (C0JTV.LIZIZ()) {
                BdpLogger.d("MainIpcProvider", "logEventV3 failure eventService is null");
                return;
            }
            return;
        }
        bdpEventService.flush();
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void initMiniProcessMonitor(String str) {
        MiniGameLaunchInfo miniGameLaunchInfoLJIIJJI = MiniGameLaunchInfoPool.LJIIJJI(str);
        if (miniGameLaunchInfoLJIIJJI != null) {
            miniGameLaunchInfoLJIIJJI.LIZ().startMonitor();
        }
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void removeFromFavoriteSet(String str) {
        if (!TextUtils.isEmpty(str)) {
            ((CopyOnWriteArrayList) C486250IvM.LIZ().LIZ).remove(str);
        }
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void addToFavoriteSet(String str) {
        AppBrandLogger.d("MainIpcProvider", "addToFavoriteSet");
        if (TextUtils.isEmpty(str)) {
            AppBrandLogger.e("MainIpcProvider", "addToFavoriteSet error miniAppId is Empty");
            return;
        }
        C486250IvM c486250IvMLIZ = C486250IvM.LIZ();
        c486250IvMLIZ.getClass();
        if (!TextUtils.isEmpty(str) && !((CopyOnWriteArrayList) c486250IvMLIZ.LIZ).contains(str)) {
            ((CopyOnWriteArrayList) c486250IvMLIZ.LIZ).add(str);
        }
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void updateFavoriteSet(List<String> list) {
        if (list == null) {
            ((CopyOnWriteArrayList) C486250IvM.LIZ().LIZ).clear();
            return;
        }
        C486250IvM c486250IvMLIZ = C486250IvM.LIZ();
        ((CopyOnWriteArrayList) c486250IvMLIZ.LIZ).clear();
        ((CopyOnWriteArrayList) c486250IvMLIZ.LIZ).addAll(list);
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public Boolean isInJumpList(String str) {
        boolean z;
        synchronized (C486170IvE.class) {
            LinkedHashMap<String, C486180IvF> linkedHashMap = C486170IvE.LIZ;
            C486180IvF c486180IvF = linkedHashMap.get(str);
            z = false;
            if (c486180IvF != null) {
                if (TextUtils.isEmpty(c486180IvF.LJ)) {
                    for (C486180IvF c486180IvF2 : linkedHashMap.values()) {
                        if (c486180IvF2 == null || !TextUtils.equals(c486180IvF2.LJ, str)) {
                        }
                    }
                }
                z = true;
                break;
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public String getPlatformSession(String str) {
        Application application = BdpBaseApp.getApplication();
        if (application == null) {
            AppBrandLogger.e("MainIpcProvider", "getPlatformSession context == null");
            return null;
        }
        if (TextUtils.isEmpty(str)) {
            AppBrandLogger.e("MainIpcProvider", "getPlatformSession appId is empty");
            return null;
        }
        AppBrandLogger.i("StorageUtil", "getSessionByAppid appId:", str);
        String string = C0JRY.LIZIZ(application, "TmaExpansionSession").getString(str, "");
        if (!TextUtils.isEmpty(string)) {
            AppBrandLogger.i("StorageUtil", "getSessionByAppid finish Session");
            try {
                return new JSONObject(string).optString("session");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.min1.uti.StorageUtil", "getSessionByAppid", "org/json/JSONException", ProfileManager.VERSION);
                AppBrandLogger.e("StorageUtil", e);
            }
        }
        AppBrandLogger.i("StorageUtil", "getSessionByAppid getDataFrom Sessions");
        String string2 = C0JRY.LIZIZ(application, "TmaSession").getString(str, "");
        if (!TextUtils.isEmpty(string2)) {
            AppBrandLogger.i("StorageUtil", "getSessionByAppid saveSession begin");
            C483480Iqt.LIZ(application, str, string2, -1L);
            AppBrandLogger.i("StorageUtil", "getSessionByAppid saveSession end");
            return string2;
        }
        AppBrandLogger.i("StorageUtil", "getSessionByAppid finish session:", string2);
        return string2;
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public Long getPlatformSessionExpiredTime(String str) {
        long jOptLong;
        Application application = BdpBaseApp.getApplication();
        if (application == null) {
            AppBrandLogger.e("MainIpcProvider", "getPlatformSessionExpiredTime context == null");
            return null;
        }
        if (TextUtils.isEmpty(str)) {
            AppBrandLogger.e("MainIpcProvider", "getPlatformSessionExpiredTime appId is empty");
            return null;
        }
        AppBrandLogger.i("StorageUtil", "getSessionExpiredTimeByAppid appId: ", str);
        String string = C0JRY.LIZIZ(application, "TmaExpansionSession").getString(str, "");
        if (!TextUtils.isEmpty(string)) {
            AppBrandLogger.i("StorageUtil", "getSessionExpiredTimeByAppid finish Session");
            try {
                jOptLong = new JSONObject(string).optLong("expiredTime");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.min1.uti.StorageUtil", "getSessionExpiredTimeByAppid", "org/json/JSONException", ProfileManager.VERSION);
                AppBrandLogger.e("StorageUtil", e);
            }
        } else {
            jOptLong = -1;
        }
        AppBrandLogger.i("StorageUtil", "getSessionExpiredTime expiredTime: ", Long.valueOf(jOptLong));
        return Long.valueOf(jOptLong);
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void logEventV3(String str, String str2) {
        LIZ(str, str2);
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void logEventV3Async(String str, String str2) {
        LIZ(str, str2);
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void notifyMiniAppProcessCrash(String str, String str2) {
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void removeHostEventListener(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        HostEventMainProcMgr.INSTANCE.hostProcessRemoveHostEventListener(str, str2);
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void addHostEventListener(String str, String str2) {
        BdpLogger.d("MainIpcProvider", "in main process addHostListener from child process");
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            HostEventMainProcMgr.INSTANCE.hostProcessAddHostEventListener(str, str2);
        }
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void openMiniGame(String str, @Callback IpcBaseCallback<Boolean> ipcBaseCallback) {
        ((BdpPlatformService) BdpManager.getInst().getService(BdpPlatformService.class)).open(str, null, null);
        ipcBaseCallback.onResponse(100, null, Boolean.TRUE);
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void removeSpData(String str, String str2) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            C0JRY.LIZIZ(HostAppInfoUtil.getHostApplication(), str).edit().remove(str2).apply();
        }
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void getSnapshot(final String str, final IpcBaseCallback<String> ipcBaseCallback) {
        final boolean z;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (Binder.getCallingPid() == Process.myPid()) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Process.myPid() =");
        sb.append(Process.myPid());
        AppBrandLogger.i("MainIpcProvider", "getSnapshot getCallingPid =", Integer.valueOf(Binder.getCallingPid()), StringBuilderCache.release(sb));
        BdpThreadUtil.runOnWorkThread(new Runnable() { // from class: com.minigame.merge.miniapp.process.bdpipc.host.MainInnerIpcProviderImpl.2
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:29:0x00bd  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 228
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.process.bdpipc.host.MainInnerIpcProviderImpl.AnonymousClass2.run():void");
            }
        });
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void restartApp(final String str, final String str2) {
        AppBrandLogger.d("MainIpcProvider", "restartApp");
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("appId = ");
            sb.append(str);
            C0JTV.LIZLLL("MainIpcProvider", "restartApp callData == null", StringBuilderCache.release(sb));
            return;
        }
        C1803860wvt c1803860wvt = new C1803860wvt(new Runnable() { // from class: X.0Iu7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws InterruptedException {
                LaunchInfo launchInfoLJIIIIZZ;
                if (!TextUtils.isEmpty(str) && (launchInfoLJIIIIZZ = MiniGameLaunchInfoPool.LJIIIIZZ(str)) != null) {
                    launchInfoLJIIIIZZ.forceRelease();
                }
                try {
                    Thread.sleep(500L);
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.pro3.bdp7.hos.MainInnerIpcProviderImpl$1", "ru", "java/lang/InterruptedException", ProfileManager.VERSION);
                    AppBrandLogger.stacktrace(6, "MainIpcProvider", e.getStackTrace());
                }
                if (!TextUtils.isEmpty(str2)) {
                    AppbrandSupport.inst().openAppbrand(str2);
                }
                C0D8R c0d8r = C0D8S.LIZ;
                WeakReference<KeepActivity> weakReference = c0d8r.LIZ;
                if (weakReference != null && weakReference.get() != null) {
                    c0d8r.LIZ.get().finish();
                }
            }
        });
        c1803860wvt.LIZ = LaunchThreadPool.getInst();
        c1803860wvt.LIZ(null);
    }

    public static void LIZ(String str, String str2) {
        JSONObject jSONObject;
        boolean zOptBoolean;
        if (!TextUtils.isEmpty(str2)) {
            try {
                jSONObject = new JSONObject(str2);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.pro3.bdp7.hos.mai19", "dolev3", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } else {
            jSONObject = null;
        }
        Map<String, C486310IvS> map = C486200IvH.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("innerHandleEventLog: ");
        sb.append(str);
        sb.append(", ");
        sb.append(jSONObject);
        AppBrandLogger.d("tmg_InnerMiniProcessLogHelper", StringBuilderCache.release(sb));
        if (jSONObject != null) {
            if (!TextUtils.isEmpty(str)) {
                String strOptString = jSONObject.optString("mp_id");
                if (TextUtils.isEmpty(strOptString)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("49411_innerHandleEventLog: empty appId: ");
                    sb2.append(strOptString);
                    AppBrandLogger.d("tmg_InnerMiniProcessLogHelper", StringBuilderCache.release(sb2));
                    zOptBoolean = jSONObject.optBoolean("__inner_handled", false);
                } else {
                    Map<String, C486310IvS> map2 = C486200IvH.LIZ;
                    if (((ConcurrentHashMap) map2).get(strOptString) == null) {
                        synchronized (map2) {
                            if (((ConcurrentHashMap) map2).get(strOptString) == null) {
                                C486310IvS c486310IvS = new C486310IvS(strOptString);
                                ((ConcurrentHashMap) map2).put(strOptString, c486310IvS);
                                LaunchInfo bindLaunchInfo = ProcessManager.getBindLaunchInfo(strOptString);
                                if (bindLaunchInfo != null) {
                                    bindLaunchInfo.getProcessMonitor();
                                    if (bindLaunchInfo.getProcessMonitor().getBdpIpc().isConnected()) {
                                        Iterator it = ((ArrayList) c486310IvS.LIZIZ).iterator();
                                        while (it.hasNext()) {
                                            ((AbstractC486350IvW) it.next()).getClass();
                                        }
                                    }
                                }
                            }
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("49411_mem_event_handler_add: ");
                        sb3.append(strOptString);
                        sb3.append(" : ");
                        sb3.append(((ConcurrentHashMap) C486200IvH.LIZ).size());
                        AppBrandLogger.d("tmg_InnerMiniProcessLogHelper", StringBuilderCache.release(sb3));
                    }
                    C486310IvS c486310IvS2 = (C486310IvS) ((ConcurrentHashMap) C486200IvH.LIZ).get(strOptString);
                    zOptBoolean = jSONObject.optBoolean("__inner_handled", false);
                    if (c486310IvS2 != null) {
                        C486300IvR c486300IvR = new C486300IvR(str, jSONObject, zOptBoolean);
                        zOptBoolean = c486300IvR.LIZJ;
                        Iterator it2 = ((ArrayList) c486310IvS2.LIZIZ).iterator();
                        while (it2.hasNext()) {
                            boolean zLIZIZ = ((AbstractC486350IvW) it2.next()).LIZIZ(c486300IvR);
                            if (!zOptBoolean && !zLIZIZ) {
                                zOptBoolean = false;
                            } else {
                                zOptBoolean = true;
                            }
                        }
                    }
                }
                if (zOptBoolean || jSONObject == null) {
                    return;
                }
            }
            BdpEventService bdpEventService = (BdpEventService) BdpManager.getInst().getService(BdpEventService.class);
            if (bdpEventService == null) {
                AppBrandLogger.d("MainIpcProvider", "logEventV3 failure eventService is null");
            } else {
                bdpEventService.sendEventV3(str, jSONObject);
            }
        }
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void jumpToAppFromOpenSchema(String str, String str2, boolean z) {
        C486170IvE.LJ(str, str2, z, null);
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void sendToRemoteDevTool(String str, String str2, String str3) {
        BdpDevToolDebugServer.INSTANCE.sendToRemoteDevTool(str, str2, str3);
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void hostPreloadBoxMiniApp(String str, String str2, int i) {
        ((IHostPreloadMiniAppService) BdpManager.getInst().getService(IHostPreloadMiniAppService.class)).hostPreloadBoxMiniApp(str, str2, i);
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void hostPreloadMiniApp(String str, String str2, int i) {
        ((IHostPreloadMiniAppService) BdpManager.getInst().getService(IHostPreloadMiniAppService.class)).hostPreloadMiniApp(str, str2, i);
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void saveSpData(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str2) && str != null) {
            C0JRY.LIZIZ(BdpBaseApp.getApplication(), str).edit().putString(str2, str3).apply();
        }
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public String getSpData(String str, String str2, String str3) {
        String string;
        if (!TextUtils.isEmpty(str2) && str != null) {
            string = C0JRY.LIZIZ(BdpBaseApp.getApplication(), str).getString(str2, str3);
        } else {
            string = null;
        }
        if (TextUtils.isEmpty(string)) {
            if (str3 == null) {
                return "";
            }
            return str3;
        }
        return string;
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void savePlatformSession(String str, String str2, Long l) {
        Application application = BdpBaseApp.getApplication();
        if (application == null) {
            AppBrandLogger.e("MainIpcProvider", "savePlatformSessionExpiredTime context = null");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("appId");
        sb.append(str);
        sb.append("platformSession");
        sb.append(str2);
        sb.append("expiredTime");
        sb.append(str);
        AppBrandLogger.d("MainIpcProvider", StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            C483480Iqt.LIZ(application, str, str2, l.longValue());
        }
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void openFloatMiniProgram(String str, String str2, Boolean bool, String str3) {
        Bundle bundle = new Bundle();
        if (!TextUtils.isEmpty(str3)) {
            bundle.putString("launchConfig", str3);
        }
        C486170IvE.LJ(str, str2, bool.booleanValue(), bundle);
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void openMiniGameView(String str, String str2, String str3, final IpcBaseCallback<Bundle> ipcBaseCallback) throws JSONException {
        BdpStartUpParam bdpStartUpParam = new BdpStartUpParam();
        Bundle bundle = new Bundle();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("from", str2);
            jSONObject.put("from_appId", str3);
            int techTypeFromAppId = SchemaChecker.getTechTypeFromAppId(str3);
            if (techTypeFromAppId != 2 && techTypeFromAppId != 7) {
                jSONObject.put("start_process", "miniappX");
            } else {
                jSONObject.put("start_process", "minigame");
            }
            bundle.putString("mini_game_view_config", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            bdpStartUpParam.setExtras(bundle);
            ((BdpPlatformService) BdpManager.getInst().getService(BdpPlatformService.class)).open(str, bdpStartUpParam, new AbsBdpAppStatusListener() { // from class: X.0IvL
                @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
                public final void onLaunchFinish(int i, String str4, Bundle bundle2) {
                    super.onLaunchFinish(i, str4, bundle2);
                    if (i == 0 && bundle2 != null) {
                        i = 100;
                    }
                    ipcBaseCallback.onResponse(i, null, bundle2);
                }
            });
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.pro3.bdp7.hos.mai19", "openMiniGameView", "org/json/JSONException", ProfileManager.VERSION);
            ipcBaseCallback.onResponse(103, e.getMessage(), null);
        }
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void updateJumpList(String str, String str2, boolean z, boolean z2, boolean z3) {
        synchronized (C486170IvE.class) {
            AppBrandLogger.d("AppJumpListManager", "updateJumpList() called with: appId:", str, "onForeground:", Boolean.valueOf(z), "isGame:", Boolean.valueOf(z2), "isSpecial:", Boolean.valueOf(z3));
            LinkedHashMap<String, C486180IvF> linkedHashMap = C486170IvE.LIZ;
            if (!linkedHashMap.containsKey(str)) {
                AppBrandLogger.d("AppJumpListManager", "!applist.containsKey(appId) appId:", str, "currentForegroundAppId:", C486170IvE.LIZIZ, "applist:", linkedHashMap);
                String str3 = C486170IvE.LIZIZ;
                C486170IvE.LIZIZ(str, C486170IvE.LIZIZ, z2);
                if (!TextUtils.isEmpty(str3)) {
                    AppBrandLogger.e("AppJumpListManager", "applist invalid", linkedHashMap);
                    C486170IvE.LJFF(str);
                }
            }
            C486180IvF c486180IvF = linkedHashMap.get(str);
            if (c486180IvF != null) {
                c486180IvF.LIZIZ = str2;
            }
            if (z) {
                C486170IvE.LIZIZ = str;
            }
            for (String str4 : linkedHashMap.keySet()) {
                if (TextUtils.equals(str, str4)) {
                    LinkedHashMap<String, C486180IvF> linkedHashMap2 = C486170IvE.LIZ;
                    if (linkedHashMap2.get(str4) != null) {
                        linkedHashMap2.get(str4).LIZLLL = z3;
                    }
                }
            }
        }
        if (!TextUtils.isEmpty(C486170IvE.LIZJ)) {
            BdpLogger.w("AppJumpListManager", "exitPreAppIfNeed ", C486170IvE.LIZJ);
            LaunchInfo launchInfoLJIIIIZZ = MiniGameLaunchInfoPool.LJIIIIZZ(C486170IvE.LIZJ);
            if (launchInfoLJIIIIZZ != null) {
                launchInfoLJIIIIZZ.forceRelease();
            }
            C486170IvE.LIZJ = null;
        }
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void logEventV1(String str, String str2, String str3, long j, long j2, String str4) {
        JSONObject jSONObject;
        BdpEventService bdpEventService = (BdpEventService) BdpManager.getInst().getService(BdpEventService.class);
        if (bdpEventService == null) {
            AppBrandLogger.d("MainIpcProvider", "logEventV1 failure eventService is null");
            return;
        }
        if (!TextUtils.isEmpty(str4)) {
            try {
                jSONObject = new JSONObject(str4);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.pro3.bdp7.hos.mai19", "lev1", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } else {
            jSONObject = null;
        }
        bdpEventService.sendEventV1(str, str2, str3, j, j2, jSONObject);
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void openUiAutoTestDebug(String str, String str2, String str3, String str4, SchemaInfo schemaInfo, String str5, String str6) {
        C21572419Nv c21572419NvLJFF = C21572419Nv.LJFF();
        c21572419NvLJFF.getClass();
        if (!C0JTV.LIZIZ()) {
            BdpLogger.i("DebugServer", "no ui test");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openUiAutoTestDebug schemaInfo = ");
        sb.append(schemaInfo.toSchema());
        BdpLogger.i("DebugServer", StringBuilderCache.release(sb));
        C2229181C6n c2229181C6n = new C2229181C6n(str, str2, str3, str4, schemaInfo, str5, str6);
        ((ConcurrentHashMap) c21572419NvLJFF.x).put(str, c2229181C6n);
        BdpLogger.d("DebugServer", Integer.valueOf(Process.myPid()), c2229181C6n);
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void backApp(boolean z, String str, boolean z2, boolean z3, String str2, boolean z4, IpcBaseCallback<Boolean> ipcBaseCallback) {
        boolean z5;
        C486180IvF c486180IvF;
        LaunchInfo launchInfoLJIIIIZZ;
        MiniAppLaunchConfig bindLaunchConfig;
        SchemaInfo.Host host;
        SchemaInfo bindSchema;
        final String str3 = str2;
        synchronized (C486170IvE.class) {
            String str4 = C486170IvE.LIZIZ;
            z5 = false;
            AppBrandLogger.d("AppJumpListManager", "backToApp backAppId:", str3, "refererInfo:", str, "isApiCall:", Boolean.valueOf(z), "isAbnormalExit:", Boolean.valueOf(z4));
            if (TextUtils.isEmpty(str3)) {
                AppBrandLogger.d("AppJumpListManager", "TextUtils.isEmpty(backAppId)");
                str3 = str4;
            }
            if (TextUtils.isEmpty(str3)) {
                BdpLogger.logOrToast("AppJumpListManager", "no valid backAppId");
            } else {
                BdpPool.postMain(new Runnable() { // from class: X.0IvN
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C486280IvP.LIZ(str3);
                    }
                });
                C486180IvF c486180IvFLJI = C486170IvE.LJI(str3);
                AppBrandLogger.d("AppJumpListManager", "backToApp backAppEntity:", c486180IvFLJI);
                if (c486180IvFLJI == null) {
                    if (z) {
                        BdpLogger.logOrToast("AppJumpListManager", "backAppEntity == null");
                    }
                } else {
                    if (!TextUtils.isEmpty(str4) && !TextUtils.equals(str3, str4)) {
                        BdpLogger.logOrToast("AppJumpListManager", "backToApp !TextUtils.equals(backAppId, currentForegroundAppId) backAppId:", str3, "currentForegroundAppId:", str4);
                    }
                    String str5 = c486180IvFLJI.LJ;
                    C486170IvE.LIZIZ = str5;
                    if (!TextUtils.isEmpty(str5)) {
                        c486180IvF = C486170IvE.LIZ.get(str5);
                    } else {
                        c486180IvF = null;
                    }
                    if (z) {
                        if (c486180IvF == null) {
                            BdpLogger.logOrToast("AppJumpListManager", "newTopEntity == null");
                        } else {
                            SchemaInfo.Builder builder = new SchemaInfo.Builder();
                            builder.appId(str5);
                            SettingsHelper settingsHelper = SettingsHelper.INSTANCE;
                            builder.scene(settingsHelper.getSdkSettingsScene("back_mp"));
                            if (c486180IvF.LIZJ) {
                                host = SchemaInfo.Host.MICROGAME;
                            } else {
                                host = SchemaInfo.Host.MICROAPP;
                            }
                            builder.host(host);
                            LaunchInfo launchInfoLJIIIIZZ2 = MiniGameLaunchInfoPool.LJIIIIZZ(str5);
                            if (launchInfoLJIIIIZZ2 != null && (bindSchema = launchInfoLJIIIIZZ2.getBindSchema()) != null) {
                                builder.versionType(bindSchema.getVersionType());
                            }
                            String sdkSettingsScene = settingsHelper.getSdkSettingsScene("back_mp");
                            if (!TextUtils.isEmpty(str)) {
                                try {
                                    builder.refererInfo(new JSONObject(str));
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.mi.me.m.ent1.app19", "bactapp", "java/lang/Exception", ProfileManager.VERSION);
                                    AppBrandLogger.e("AppJumpListManager", e);
                                }
                                JSONObject jSONObject = new JSONObject();
                                try {
                                    jSONObject.put("launch_from", "back_mp");
                                } catch (Exception e2) {
                                    CatcherTrace.reportThrowable(e2, "c.mi.me.m.ent1.app19", "bactapp", "java/lang/Exception", ProfileManager.VERSION);
                                    AppBrandLogger.e("AppJumpListManager", e2);
                                }
                                builder.scene(sdkSettingsScene);
                                builder.bdpLog(jSONObject);
                                builder.customField(AppbrandConstant.OpenSchemaExtra.FORCE_HOT_BOOT, true);
                                AppbrandSupport.inst().openAppbrand(builder.build().toSchema());
                            } else {
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("launch_from", "back_mp");
                                builder.scene(sdkSettingsScene);
                                builder.bdpLog(jSONObject2);
                                builder.customField(AppbrandConstant.OpenSchemaExtra.FORCE_HOT_BOOT, true);
                                AppbrandSupport.inst().openAppbrand(builder.build().toSchema());
                            }
                        }
                    } else {
                        AppBrandLogger.d("AppJumpListManager", "backToApp newTopAppId:", str5);
                        if (!z4 && ((launchInfoLJIIIIZZ = MiniGameLaunchInfoPool.LJIIIIZZ(str3)) == null || (bindLaunchConfig = launchInfoLJIIIIZZ.getBindLaunchConfig()) == null || !bindLaunchConfig.isLaunchWithFloatStyle())) {
                            if (!TextUtils.isEmpty(str5)) {
                                AppBrandLogger.d("AppJumpListManager", "backToApp tryMoveMiniAppActivityTaskToFront newTopAppId:", str5);
                                C486280IvP.LJFF(str5);
                            } else {
                                C486170IvE.LIZJ();
                                AppBrandLogger.d("AppJumpListManager", "backToApp moveHostActivityTaskToFront");
                                C491450J8y.LJFF(C486280IvP.LIZIZ());
                            }
                        }
                    }
                    z5 = true;
                }
            }
        }
        if (ipcBaseCallback != null) {
            ipcBaseCallback.onResponse(100, null, Boolean.valueOf(z5));
        }
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainInnerIpcProvider
    public void jumpTpApp(String str, String str2, String str3, String str4, String str5, String str6, int i, boolean z, String str7, String str8, boolean z2) throws JSONException {
        SchemaInfo.Host host;
        AppBrandLogger.d("AppJumpListManager", "jumpToApp() called with: appId = [", str, "], startPage = [", str3, "], query = [", str4, "], refererInfo = [", str5, "], isGame = [", Boolean.valueOf(z), "], versionType = [", str6, "], preAppId = [", str2, "], isGameCenter = [", Boolean.valueOf(z2), " ]");
        C486170IvE.LIZIZ(str, str2, z);
        String sdkSettingsScene = SettingsHelper.INSTANCE.getSdkSettingsScene("in_mp");
        SchemaInfo.Builder builder = new SchemaInfo.Builder();
        builder.appId(str);
        builder.versionType(SchemaInfo.VersionType.Companion.from(str6, SchemaInfo.VersionType.current));
        builder.scene(sdkSettingsScene);
        if (z) {
            host = SchemaInfo.Host.MICROGAME;
        } else {
            host = SchemaInfo.Host.MICROAPP;
        }
        builder.host(host);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("launch_from", "in_mp");
            jSONObject.put("entrance_form", "in_mp");
            if (z2) {
                jSONObject.put("biz_location", str2);
            }
            if (!TextUtils.isEmpty(str8)) {
                jSONObject.put("location", str8);
            }
            builder.bdpLog(jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.ent1.app19", "jutapp", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("AppJumpListManager", e);
        }
        if (!TextUtils.isEmpty(str5)) {
            try {
                builder.refererInfo(new JSONObject(str5));
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.mi.me.m.ent1.app19", "jutapp", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("AppJumpListManager", e2);
            }
        }
        if (z) {
            if (!TextUtils.isEmpty(str4)) {
                try {
                    builder.query(new JSONObject(Uri.decode(str4)));
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.mi.me.m.ent1.app19", "jutapp", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e("AppJumpListManager", e3);
                }
            }
        } else if (!TextUtils.isEmpty(str3)) {
            builder.startPage(str3);
        }
        if (!TextUtils.isEmpty(str7)) {
            builder.customField("origin_entrance", str7);
        }
        SchemaInfo schemaInfoBuild = builder.build();
        if (schemaInfoBuild == null) {
            BdpLogger.e("AppJumpListManager", "SchemaInfo.Builder.build is null:");
            return;
        }
        String schema = schemaInfoBuild.toSchema();
        BdpLogger.i("AppJumpListManager", "jumpToApp schema:", schema);
        AppbrandSupport.inst().openAppbrand(schema);
    }
}
