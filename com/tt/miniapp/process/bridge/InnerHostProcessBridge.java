package com.tt.miniapp.process.bridge;

import android.app.ActivityManager;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.ipc.BdpIPC;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.ipc.IpcException;
import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.audio.background.BgAudioCommand;
import com.tt.miniapp.event.origin.OriginHelper;
import com.tt.miniapp.launch.MiniAppLaunchConfig;
import com.tt.miniapp.offlinezip.OnOfflineZipCheckUpdateResultListener;
import com.tt.miniapp.process.bdpipc.host.MainInnerIpcProvider;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class InnerHostProcessBridge {
    public static final Map<Class<? extends IpcInterface>, WeakReference<? extends IpcInterface>> mInnerReferenceMap = new ConcurrentHashMap();

    /* renamed from: com_tt_miniapp_process_bridge_InnerHostProcessBridge_-1544952541_android_app_ActivityManager$RunningAppProcessInfo_importance, reason: not valid java name */
    public static int m1063x137edd3(ActivityManager.RunningAppProcessInfo runningAppProcessInfo) {
        if (HeliosOptimize.shouldSkip(10000003, runningAppProcessInfo)) {
            return runningAppProcessInfo.importance;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(10000003, runningAppProcessInfo, objArr)) {
            return runningAppProcessInfo.importance;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "I");
        extraInfo.setHashTokenValue(-1544952541);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(10000003, "android/app/ActivityManager$RunningAppProcessInfo", "importance", runningAppProcessInfo, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(10000003, "android/app/ActivityManager$RunningAppProcessInfo", "importance", runningAppProcessInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int i = runningAppProcessInfo.importance;
        heliosApiHook.postInvoke(10000003, "android/app/ActivityManager$RunningAppProcessInfo", "importance", runningAppProcessInfo, objArr, Integer.valueOf(i), extraInfo, true);
        return i;
    }

    /* renamed from: com_tt_miniapp_process_bridge_InnerHostProcessBridge_-1544952541_android_app_ActivityManager_getRunningAppProcesses, reason: not valid java name */
    public static List m1064xd682f91b(ActivityManager activityManager) {
        if (HeliosOptimize.shouldSkip(101303, activityManager)) {
            return activityManager.getRunningAppProcesses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101303, activityManager, objArr)) {
            return activityManager.getRunningAppProcesses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/List;");
        extraInfo.setHashTokenValue(-1544952541);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101303, "android/app/ActivityManager", "getRunningAppProcesses", activityManager, objArr, "java.util.List", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101303, "android/app/ActivityManager", "getRunningAppProcesses", activityManager, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (List) resultPreInvoke.getReturnValue();
        }
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
        heliosApiHook.postInvoke(101303, "android/app/ActivityManager", "getRunningAppProcesses", activityManager, objArr, runningAppProcesses, extraInfo, true);
        return runningAppProcesses;
    }

    public static MainInnerIpcProvider getMainIpcProvider() {
        return (MainInnerIpcProvider) getProvider(MainInnerIpcProvider.class);
    }

    public static BdpIPC getMainIpc() {
        return ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC();
    }

    public static LinkedHashSet<String> getFavoriteSet() {
        List<String> favoriteSetList;
        try {
            favoriteSetList = getMainIpcProvider().getFavoriteSetList();
        } catch (IpcException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.pro3.br.inn2", "gfavse", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
            BdpLogger.e("InnerHostProcessBridge", "getFavoriteSetList ipc fail", e);
            favoriteSetList = null;
        }
        if (favoriteSetList != null && !favoriteSetList.isEmpty()) {
            return new LinkedHashSet<>(favoriteSetList);
        }
        return new LinkedHashSet<>();
    }

    public static void addToFavoriteSet(String str) {
        getMainIpcProvider().addToFavoriteSet(str);
    }

    public static void notifyMiniAppProcessUsed(String str) {
        getMainIpcProvider().initMiniProcessMonitor(str);
    }

    public static void removeFromFavoriteSet(String str) {
        getMainIpcProvider().removeFromFavoriteSet(str);
    }

    public static void notifyWarmUpWebView(final int i) {
        BdpPool.execute(BdpTask.TaskType.CPU, new Runnable() { // from class: com.tt.miniapp.process.bridge.InnerHostProcessBridge.19
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                InnerHostProcessBridge.getMainIpcProvider().notifyWarmUpWebView(i);
            }
        });
    }

    public static void requestPrefetchInfo(final String str) {
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.tt.miniapp.process.bridge.InnerHostProcessBridge.7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                InnerHostProcessBridge.getMainIpcProvider().requestPrefetchInfo(str);
            }
        });
    }

    public static void updateFavoriteSet(final List<String> list) {
        BdpPool.runOnAsyncIfMain(new Runnable() { // from class: com.tt.miniapp.process.bridge.InnerHostProcessBridge.8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                InnerHostProcessBridge.getMainIpcProvider().updateFavoriteSet(list);
            }
        });
    }

    public static boolean bgAudioNeedKeepAliveCommand(int i) {
        try {
            Boolean boolBgAudioNeedKeepAliveCommand = getMainIpcProvider().bgAudioNeedKeepAliveCommand(i);
            if (boolBgAudioNeedKeepAliveCommand != null) {
                return boolBgAudioNeedKeepAliveCommand.booleanValue();
            }
        } catch (IpcException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.pro3.br.inn2", "bgauneekeealicom5", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
            BdpLogger.e("InnerHostProcessBridge", "bgAudioNeedKeepAliveCommand ipc fail", e);
        }
        return false;
    }

    public static String getAudioStateCommand(int i) {
        try {
            return getMainIpcProvider().getAudioStateCommand(i);
        } catch (IpcException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.pro3.br.inn2", "getAudioStateCommand", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
            BdpLogger.e("InnerHostProcessBridge", "getAudioStateCommand ipc fail", e);
            return null;
        }
    }

    public static String getPlatformSession(String str) {
        String platformSession = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            platformSession = getMainIpcProvider().getPlatformSession(str);
            return platformSession;
        } catch (IpcException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.pro3.br.inn2", "gpla1ses", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
            BdpLogger.e("InnerHostProcessBridge", "getPlatformSession ipc fail", e);
            return platformSession;
        }
    }

    public static Long getPlatformSessionExpiredTime(String str) {
        try {
            return getMainIpcProvider().getPlatformSessionExpiredTime(str);
        } catch (IpcException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.pro3.br.inn2", "gpla1sesexp1ti", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
            BdpLogger.e("InnerHostProcessBridge", "getPlatformSessionExpiredTime ipc fail", e);
            return null;
        }
    }

    public static <T extends IpcInterface> T getProvider(Class<T> cls) {
        Map<Class<? extends IpcInterface>, WeakReference<? extends IpcInterface>> map = mInnerReferenceMap;
        synchronized (map) {
            WeakReference<? extends IpcInterface> weakReference = map.get(cls);
            if (weakReference != null && weakReference.get() != null) {
                return (T) weakReference.get();
            }
            T t2 = (T) getMainIpc().create(cls);
            map.put(cls, new WeakReference<>(t2));
            return t2;
        }
    }

    public static String getSidJson(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return getMainIpcProvider().getSidJson(str);
            } catch (IpcException e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.pro3.br.inn2", "gsid1j", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
                BdpLogger.e("InnerHostProcessBridge", e);
                return "{}";
            }
        }
        return "{}";
    }

    public static boolean isHostAppForeground(Context context) {
        List<ActivityManager.RunningAppProcessInfo> listM1064xd682f91b = m1064xd682f91b((ActivityManager) context.getSystemService("activity"));
        if (listM1064xd682f91b == null) {
            return false;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : listM1064xd682f91b) {
            if (runningAppProcessInfo.processName.equals(context.getPackageName()) && m1063x137edd3(runningAppProcessInfo) == 100) {
                return true;
            }
        }
        return false;
    }

    public static boolean isInJumpList(String str) {
        try {
            Boolean boolIsInJumpList = getMainIpcProvider().isInJumpList(str);
            if (boolIsInJumpList != null) {
                return boolIsInJumpList.booleanValue();
            }
        } catch (IpcException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.pro3.br.inn2", "isinjuli", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
            BdpLogger.e("InnerHostProcessBridge", "isInJumpList ipc fail", e);
        }
        return false;
    }

    public static void notifyMiniAppProcessCrash(String str, String str2) {
        getMainIpcProvider().notifyMiniAppProcessCrash(str, str2);
    }

    public static void addHostListener(final String str, final String str2) {
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.tt.miniapp.process.bridge.InnerHostProcessBridge.11
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                InnerHostProcessBridge.getMainIpcProvider().addHostEventListener(str, str2);
            }
        });
    }

    public static void registerBgAudioPlayState(final int i, final IpcBaseCallback<String> ipcBaseCallback) {
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.tt.miniapp.process.bridge.InnerHostProcessBridge.17
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                InnerHostProcessBridge.getMainIpcProvider().registerBgAudioPlayState(i, ipcBaseCallback);
            }
        });
    }

    public static void removeHostListener(final String str, final String str2) {
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.tt.miniapp.process.bridge.InnerHostProcessBridge.12
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                InnerHostProcessBridge.getMainIpcProvider().removeHostEventListener(str, str2);
            }
        });
    }

    public static void removeSpData(final String str, final String str2) {
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.tt.miniapp.process.bridge.InnerHostProcessBridge.10
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                InnerHostProcessBridge.getMainIpcProvider().removeSpData(str, str2);
            }
        });
    }

    public static void sendToRemoteDevTool(final String str, final String str2) {
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.tt.miniapp.process.bridge.InnerHostProcessBridge.15
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws IOException {
                MainInnerIpcProvider mainIpcProvider = InnerHostProcessBridge.getMainIpcProvider();
                if (str2.length() < 16384) {
                    mainIpcProvider.sendToRemoteDevTool(str, str2, null);
                    return;
                }
                try {
                    File fileCreateTempFile = File.createTempFile("remote_dev_tool", String.valueOf(System.currentTimeMillis()));
                    IOUtils.writeStringToFile(fileCreateTempFile.getAbsolutePath(), str2, "utf-8");
                    mainIpcProvider.sendToRemoteDevTool(str, null, fileCreateTempFile.getAbsolutePath());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.pro3.br.InnerHostProcessBridge$15", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e("InnerHostProcessBridge", e);
                }
            }
        });
    }

    public static void checkUpdateOfflineZip(final List<String> list, final OnOfflineZipCheckUpdateResultListener onOfflineZipCheckUpdateResultListener) {
        final MainInnerIpcProvider mainIpcProvider = getMainIpcProvider();
        final IpcBaseCallback<Boolean> ipcBaseCallback = new IpcBaseCallback<Boolean>() { // from class: com.tt.miniapp.process.bridge.InnerHostProcessBridge.13
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public void onResponse(int i, String str, Boolean bool) {
                OnOfflineZipCheckUpdateResultListener onOfflineZipCheckUpdateResultListener2;
                if (i == 100 && (onOfflineZipCheckUpdateResultListener2 = onOfflineZipCheckUpdateResultListener) != null && bool != null) {
                    onOfflineZipCheckUpdateResultListener2.onComplete(bool.booleanValue());
                    return;
                }
                OnOfflineZipCheckUpdateResultListener onOfflineZipCheckUpdateResultListener3 = onOfflineZipCheckUpdateResultListener;
                if (onOfflineZipCheckUpdateResultListener3 == null) {
                    return;
                }
                onOfflineZipCheckUpdateResultListener3.onComplete(false);
            }
        };
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.tt.miniapp.process.bridge.InnerHostProcessBridge.14
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                mainIpcProvider.checkUpdateOfflineZip(list, ipcBaseCallback);
            }
        });
    }

    public static void saveSidJson(final String str, final String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.tt.miniapp.process.bridge.InnerHostProcessBridge.20
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                InnerHostProcessBridge.getMainIpcProvider().saveSidJson(str, str2);
            }
        });
    }

    public static int obtainManagerCommand(int i, String str) {
        try {
            Integer numObtainManagerCommand = getMainIpcProvider().obtainManagerCommand(i, str);
            if (numObtainManagerCommand != null) {
                return numObtainManagerCommand.intValue();
            }
            return -1;
        } catch (IpcException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.pro3.br.inn2", "obtainManagerCommand", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
            BdpLogger.e("InnerHostProcessBridge", "obtainManagerCommand ipc fail", e);
            return -1;
        }
    }

    public static void saveSpData(final String str, final String str2, final String str3) {
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.tt.miniapp.process.bridge.InnerHostProcessBridge.9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                InnerHostProcessBridge.getMainIpcProvider().saveSpData(str, str2, str3);
            }
        });
    }

    public static void senBgCommand(final int i, final BgAudioCommand bgAudioCommand, final String str) {
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.tt.miniapp.process.bridge.InnerHostProcessBridge.16
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                InnerHostProcessBridge.getMainIpcProvider().senBgCommand(i, bgAudioCommand.getCommand(), str);
            }
        });
    }

    public static void savePlatformSession(final String str, final String str2, final Long l) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.tt.miniapp.process.bridge.InnerHostProcessBridge.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    InnerHostProcessBridge.getMainIpcProvider().savePlatformSession(str2, str, l);
                }
            });
        }
    }

    public static String getSpData(String str, String str2, String str3) {
        try {
            return getMainIpcProvider().getSpData(str, str2, str3);
        } catch (IpcException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.pro3.br.inn2", "gspd", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
            BdpLogger.e("InnerHostProcessBridge", "getSpData ipc fail", e);
            return null;
        }
    }

    public static void jumpToAppFromSchema(String str, final boolean z, BdpAppContext bdpAppContext) {
        final String strAddOriginIfNeeded;
        final String appId = null;
        if (bdpAppContext == null) {
            strAddOriginIfNeeded = null;
        } else {
            strAddOriginIfNeeded = ((OriginHelper) bdpAppContext.getService(OriginHelper.class)).addOriginIfNeeded(str);
            appId = bdpAppContext.getAppInfo().getAppId();
        }
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.tt.miniapp.process.bridge.InnerHostProcessBridge.5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                InnerHostProcessBridge.getMainIpcProvider().jumpToAppFromOpenSchema(strAddOriginIfNeeded, appId, z);
            }
        });
    }

    public static void reLaunchApp(final Context context, final String str, final String str2) {
        if (BdpPool.isOnMain()) {
            BdpTask.Builder builder = new BdpTask.Builder();
            builder.head();
            builder.runnable(new Runnable() { // from class: com.tt.miniapp.process.bridge.InnerHostProcessBridge.3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    InnerHostProcessBridge.reLaunchApp(context, str, str2);
                }
            });
            builder.onOWN();
            builder.start();
            return;
        }
        getMainIpcProvider().reLaunchApp(str, str2);
    }

    public static void openFloatMiniProgram(SchemaInfo schemaInfo, final String str, final Boolean bool, MiniAppLaunchConfig miniAppLaunchConfig) throws JSONException {
        final String jsonString;
        final String schema = schemaInfo.toSchema();
        if (miniAppLaunchConfig == null) {
            jsonString = null;
        } else {
            jsonString = miniAppLaunchConfig.toJsonString();
        }
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.tt.miniapp.process.bridge.InnerHostProcessBridge.18
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                InnerHostProcessBridge.getMainIpcProvider().openFloatMiniProgram(schema, str, bool, jsonString);
            }
        });
    }

    public static void restartApp(final Context context, final String str, final String str2, final String str3) {
        if (BdpPool.isOnMain()) {
            BdpTask.Builder builder = new BdpTask.Builder();
            builder.head();
            builder.runnable(new Runnable() { // from class: com.tt.miniapp.process.bridge.InnerHostProcessBridge.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    InnerHostProcessBridge.restartApp(context, str, str2, str3);
                }
            });
            builder.onOWN();
            builder.start();
            return;
        }
        Context applicationContext = context.getApplicationContext();
        SchemaInfo.Builder builder2 = new SchemaInfo.Builder(str2);
        builder2.customField("bdp_launch_type", "restart");
        SchemaInfo schemaInfoBuild = builder2.build();
        MainInnerIpcProvider mainIpcProvider = getMainIpcProvider();
        if (!isHostAppForeground(applicationContext)) {
            mainIpcProvider.startKeepLiveActivity();
        }
        if (schemaInfoBuild != null) {
            str2 = schemaInfoBuild.toSchema();
        }
        mainIpcProvider.restartApp(str, str2, str3);
    }

    public static void updateJumpList(final String str, final String str2, final boolean z, final boolean z2, final boolean z3) {
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.tt.miniapp.process.bridge.InnerHostProcessBridge.6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                InnerHostProcessBridge.getMainIpcProvider().updateJumpList(str, str2, z, z2, z3);
            }
        });
    }

    public static void backApp(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, IpcBaseCallback<Boolean> ipcBaseCallback) {
        getMainIpcProvider().backAppAsync(z, str2, z2, z3, str, z4, ipcBaseCallback);
    }

    public static void jumpToApp(final String str, final BdpAppContext bdpAppContext, final String str2, final String str3, final String str4, final String str5, final String str6, final boolean z, final boolean z2) {
        JSONObject jSONObjectBuildOriginJsonForJump;
        if (BdpPool.isOnMain()) {
            BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.tt.miniapp.process.bridge.InnerHostProcessBridge.4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    InnerHostProcessBridge.jumpToApp(str, bdpAppContext, str2, str3, str4, str5, str6, z, z2);
                }
            });
            return;
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        if (bdpAppContext != null && (jSONObjectBuildOriginJsonForJump = ((OriginHelper) bdpAppContext.getService(OriginHelper.class)).buildOriginJsonForJump()) != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectBuildOriginJsonForJump);
        }
        getMainIpcProvider().jumpTpApp(str, str2, str3, str4, str5, str6, z ? 1 : 0, z2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }
}
