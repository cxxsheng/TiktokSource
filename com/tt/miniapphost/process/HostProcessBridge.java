package com.tt.miniapphost.process;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpPoolUtils;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.log.BlockALog;
import com.bytedance.bdp.appbase.core.AppInfo;
import com.bytedance.bdp.bdpbase.ipc.BdpIPC;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.ipc.IpcException;
import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.container.BaseContainerActivity;
import com.tt.miniapp.livecast.core.ipc.InnerLiveCastIpcProvider;
import com.tt.miniapp.process.bdpipc.BdpHostSupportService;
import com.tt.miniapp.process.bdpipc.host.MainCustomIpcProvider;
import com.tt.miniapp.process.bdpipc.host.MainInnerIpcProvider;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class HostProcessBridge {
    public static final Map<Class<? extends IpcInterface>, WeakReference<? extends IpcInterface>> mInnerReferenceMap = new ConcurrentHashMap();
    public static Bundle mCacheUserInfo = null;
    public static List<String> mVidList = null;

    public static void closeAnchorBaseActivity() {
        BdpPool.runOnAsyncIfMain(new Runnable() { // from class: com.tt.miniapphost.process.HostProcessBridge.10
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                HostProcessBridge.getMainCustomIpcProvider().closeAnchorBaseActivity();
            }
        });
    }

    public static List<String> getCacheExposeVidListByIpc() {
        List<String> list = mVidList;
        if (list != null) {
            return list;
        }
        return getExposeVidListByIpc();
    }

    public static InnerLiveCastIpcProvider getLiveCastIpcProvider() {
        return (InnerLiveCastIpcProvider) getProvider(InnerLiveCastIpcProvider.class);
    }

    public static MainCustomIpcProvider getMainCustomIpcProvider() {
        return (MainCustomIpcProvider) getProvider(MainCustomIpcProvider.class);
    }

    public static MainInnerIpcProvider getMainIpcProvider() {
        return (MainInnerIpcProvider) getProvider(MainInnerIpcProvider.class);
    }

    public static boolean enableAnchorHandleRequire() {
        return ((BdpHostSupportService) BdpManager.getInst().getService(BdpHostSupportService.class)).enableAnchorHandleRequire();
    }

    public static boolean enableGetUserInfo() {
        return ((BdpHostSupportService) BdpManager.getInst().getService(BdpHostSupportService.class)).enableGetUserInfo();
    }

    public static boolean enableHandleUserRelation() {
        return ((BdpHostSupportService) BdpManager.getInst().getService(BdpHostSupportService.class)).enableHandleUserRelation();
    }

    public static boolean enableUploadFeedback() {
        return ((BdpHostSupportService) BdpManager.getInst().getService(BdpHostSupportService.class)).enableUploadFeedback();
    }

    public static BdpIPC getMainIpc() {
        return ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC();
    }

    public static void preloadGameEnv() {
        Runnable runnable = new Runnable() { // from class: com.tt.miniapphost.process.HostProcessBridge.12
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                HostProcessBridge.getMainCustomIpcProvider().preloadGameEnv();
            }
        };
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onCPU();
        builder.nonCancel();
        builder.runnable(runnable);
        builder.start();
    }

    public static List<String> getExposeVidListByIpc() {
        List<String> listEmptyList;
        List<String> exposeVidList = null;
        try {
            exposeVidList = getMainCustomIpcProvider().getExposeVidList();
            if (exposeVidList == null) {
                listEmptyList = Collections.emptyList();
            } else {
                listEmptyList = exposeVidList;
            }
            mVidList = listEmptyList;
            return exposeVidList;
        } catch (IpcException e) {
            CatcherTrace.reportThrowable(e, "c.tt.min1.pro3.hos6", "gexp3vid2libipc", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
            BdpLogger.e("HostProcessBridge", "getExposeVidListByIpc ipc fail", e);
            return exposeVidList;
        }
    }

    public static String getHostTopActivityName() {
        try {
            return getMainCustomIpcProvider().getHostTopActivityName();
        } catch (IpcException e) {
            CatcherTrace.reportThrowable(e, "c.tt.min1.pro3.hos6", "getHostTopActivityName", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
            BdpLogger.e("HostProcessBridge", "getHostTopActivityName ipc fail", e);
            return null;
        }
    }

    public static String getLoginCookie() {
        try {
            return getMainCustomIpcProvider().getLoginCookie();
        } catch (IpcException e) {
            CatcherTrace.reportThrowable(e, "c.tt.min1.pro3.hos6", "glogcoo", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
            BdpLogger.e("HostProcessBridge", "getLoginCookie ipc error", e);
            return null;
        }
    }

    public static JSONObject getNetCommonParams() {
        try {
            String netCommonParams = getMainCustomIpcProvider().getNetCommonParams();
            if (TextUtils.isEmpty(netCommonParams)) {
                return null;
            }
            try {
                return new JSONObject(netCommonParams);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.tt.min1.pro3.hos6", "gnet1comp", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        } catch (IpcException e2) {
            CatcherTrace.reportThrowable(e2, "c.tt.min1.pro3.hos6", "gnet1comp", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
            BdpLogger.e("HostProcessBridge", "getNetCommonParams ipc fail", e2);
            return null;
        }
    }

    public static Bundle getCacheUserInfo(String str) {
        Bundle bundle = mCacheUserInfo;
        if (bundle != null) {
            return bundle;
        }
        return getUserInfo(str);
    }

    public static void updateRecentlyUsedRecord(final String str) {
        BdpPool.runOnAsyncIfMain(new Runnable() { // from class: com.tt.miniapphost.process.HostProcessBridge.20
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                HostProcessBridge.getMainCustomIpcProvider().updateRecentlyUsedRecord(str);
            }
        });
    }

    public static void addMiniAppToFavoriteMiniAppList(final String str) {
        Runnable runnable = new Runnable() { // from class: com.tt.miniapphost.process.HostProcessBridge.14
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                HostProcessBridge.getMainCustomIpcProvider().handleMiniAppToFavoriteMiniAppList(str, 0);
            }
        };
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onCPU();
        builder.nonCancel();
        builder.runnable(runnable);
        builder.start();
    }

    public static void removeMiniAppFromFavoriteMiniAppList(final String str) {
        Runnable runnable = new Runnable() { // from class: com.tt.miniapphost.process.HostProcessBridge.15
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                HostProcessBridge.getMainCustomIpcProvider().handleMiniAppToFavoriteMiniAppList(str, 1);
            }
        };
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onCPU();
        builder.nonCancel();
        builder.runnable(runnable);
        builder.start();
    }

    public static void uploadFeedbackAlog(final String str) {
        Runnable runnable = new Runnable() { // from class: com.tt.miniapphost.process.HostProcessBridge.5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                HostProcessBridge.getMainCustomIpcProvider().uploadAlog(str);
            }
        };
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onCPU();
        builder.nonCancel();
        builder.runnable(runnable);
        builder.start();
    }

    public static String getDomainCookie(String str) {
        try {
            return getMainCustomIpcProvider().getDomainCookie(str);
        } catch (IpcException e) {
            CatcherTrace.reportThrowable(e, "c.tt.min1.pro3.hos6", "gdomcoo", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
            BdpLogger.e("getDomainCookie ipc fail", e);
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

    public static Bundle getUserInfo(String str) {
        Bundle userInfo = null;
        try {
            userInfo = getMainCustomIpcProvider().getUserInfo(str);
            mCacheUserInfo = userInfo;
            return userInfo;
        } catch (IpcException e) {
            CatcherTrace.reportThrowable(e, "c.tt.min1.pro3.hos6", "gusi", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
            BdpLogger.e("HostProcessBridge", "getUserInfo ipc fail", e);
            return userInfo;
        }
    }

    public static void updateDomainCookie(String str, List<String> list) {
        getMainCustomIpcProvider().updateDomainCookie(str, list);
    }

    public static void getSnapshot(final String str, final IpcBaseCallback<String> ipcBaseCallback) {
        BdpPool.runOnAsyncIfMain(new Runnable() { // from class: com.tt.miniapphost.process.HostProcessBridge.11
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                HostProcessBridge.getMainIpcProvider().getSnapshot(str, ipcBaseCallback);
            }
        });
    }

    public static void getLocalPhoneNumber(final String str, final IpcBaseCallback<String> ipcBaseCallback) {
        Runnable runnable = new Runnable() { // from class: com.tt.miniapphost.process.HostProcessBridge.16
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                HostProcessBridge.getMainCustomIpcProvider().getLocalPhoneNumber(str, ipcBaseCallback);
            }
        };
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onCPU();
        builder.nonCancel();
        builder.runnable(runnable);
        builder.start();
    }

    public static void getLocalPhoneNumberToken(final String str, final IpcBaseCallback<String> ipcBaseCallback) {
        Runnable runnable = new Runnable() { // from class: com.tt.miniapphost.process.HostProcessBridge.17
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                HostProcessBridge.getMainCustomIpcProvider().getLocalPhoneNumberToken(str, ipcBaseCallback);
            }
        };
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onCPU();
        builder.nonCancel();
        builder.runnable(runnable);
        builder.start();
    }

    public static void logEvent(final String str, JSONObject jSONObject) {
        final String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        if (jSONObject == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        }
        BdpPoolUtils.postEventTask(new Runnable() { // from class: com.tt.miniapphost.process.HostProcessBridge.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (((Boolean) BlockALog.LJ.getValue()).booleanValue()) {
                    HostProcessBridge.getMainIpcProvider().logEventV3Sync(str, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                } else {
                    HostProcessBridge.getMainIpcProvider().logEventV3Async(str, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                }
            }
        });
    }

    public static void logMisc(final String str, JSONObject jSONObject) {
        final String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        if (jSONObject == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        }
        BdpPoolUtils.postEventTask(new Runnable() { // from class: com.tt.miniapphost.process.HostProcessBridge.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                HostProcessBridge.getMainCustomIpcProvider().logMisc(str, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
        });
    }

    public static void notifyAppContextDestroy(final String str, final String str2) {
        Runnable runnable = new Runnable() { // from class: com.tt.miniapphost.process.HostProcessBridge.19
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                HostProcessBridge.getMainCustomIpcProvider().handleAppContextDestroy(str, str2);
            }
        };
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onCPU();
        builder.nonCancel();
        builder.runnable(runnable);
        builder.start();
    }

    public static void preloadMiniApp(final String str, final IpcBaseCallback<Bundle> ipcBaseCallback) {
        Runnable runnable = new Runnable() { // from class: com.tt.miniapphost.process.HostProcessBridge.13
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                HostProcessBridge.getMainCustomIpcProvider().preloadMiniApp(str, ipcBaseCallback);
            }
        };
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onCPU();
        builder.nonCancel();
        builder.runnable(runnable);
        builder.start();
    }

    public static void onMiniAppStart(AppInfo appInfo, boolean z, Integer num) {
        onMiniAppLifeCycleChange("open", appInfo, z, num, null);
    }

    public static void handleUserRelation(final String str, final String str2, final IpcBaseCallback<String> ipcBaseCallback) {
        Runnable runnable = new Runnable() { // from class: com.tt.miniapphost.process.HostProcessBridge.6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                HostProcessBridge.getMainCustomIpcProvider().handleUserRelation(str, str2, ipcBaseCallback);
            }
        };
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onCPU();
        builder.nonCancel();
        builder.runnable(runnable);
        builder.start();
    }

    public static void uploadFeedback(final String str, final JSONObject jSONObject, final IpcBaseCallback<String> ipcBaseCallback) {
        Runnable runnable = new Runnable() { // from class: com.tt.miniapphost.process.HostProcessBridge.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                HostProcessBridge.getMainCustomIpcProvider().uploadFeedback(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), ipcBaseCallback);
            }
        };
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onCPU();
        builder.nonCancel();
        builder.runnable(runnable);
        builder.start();
    }

    public static void callHostLifecycleAction(Activity activity, final String str, final String str2) {
        final String className;
        if (!(activity instanceof BaseContainerActivity)) {
            return;
        }
        if (activity.getComponentName() != null) {
            className = activity.getComponentName().getClassName();
        } else {
            className = null;
        }
        final int iHashCode = activity.hashCode();
        Runnable runnable = new Runnable() { // from class: com.tt.miniapphost.process.HostProcessBridge.7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                HostProcessBridge.getMainCustomIpcProvider().callHostLifecycleAction(str, str2, className, iHashCode);
            }
        };
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onCPU();
        builder.nonCancel();
        builder.runnable(runnable);
        builder.start();
    }

    public static void onMiniAppStop(AppInfo appInfo, boolean z, Integer num, String str) {
        onMiniAppLifeCycleChange("close", appInfo, z, num, str);
    }

    public static void anchorHandleRequire(final String str, final String str2, final String str3, final IpcBaseCallback<Bundle> ipcBaseCallback) {
        if (!enableAnchorHandleRequire()) {
            BdpLogger.w("HostProcessBridge", "anchorHandleRequire false remoteMethod NotExit");
        }
        Runnable runnable = new Runnable() { // from class: com.tt.miniapphost.process.HostProcessBridge.18
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                HostProcessBridge.getMainCustomIpcProvider().anchorRequire(str, str2, str3, ipcBaseCallback);
            }
        };
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onCPU();
        builder.nonCancel();
        builder.runnable(runnable);
        builder.start();
    }

    public static void notifyLifecycle(Activity activity, final String str, final String str2, final Bundle bundle) {
        final String className;
        if (!(activity instanceof BaseContainerActivity)) {
            return;
        }
        if (activity.getComponentName() != null) {
            className = activity.getComponentName().getClassName();
        } else {
            className = null;
        }
        final int iHashCode = activity.hashCode();
        Runnable runnable = new Runnable() { // from class: com.tt.miniapphost.process.HostProcessBridge.8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                MainCustomIpcProvider mainCustomIpcProvider = HostProcessBridge.getMainCustomIpcProvider();
                String str3 = str;
                String str4 = str2;
                String str5 = className;
                int i = iHashCode;
                Bundle bundle2 = bundle;
                if (bundle2 == null) {
                    bundle2 = new Bundle();
                }
                mainCustomIpcProvider.notifyLifecycle(str3, str4, str5, i, bundle2);
            }
        };
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onCPU();
        builder.nonCancel();
        builder.runnable(runnable);
        builder.start();
    }

    public static void onMiniAppLifeCycleChange(final String str, final AppInfo appInfo, final boolean z, final Integer num, final String str2) {
        if (appInfo == null) {
            BdpLogger.e("HostProcessBridge", "onMiniAppLifeCycleChange appInfo == null");
            return;
        }
        Runnable runnable = new Runnable() { // from class: com.tt.miniapphost.process.HostProcessBridge.9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("isGame", z);
                    jSONObject.put("miniAppId", appInfo.getAppId());
                    jSONObject.put("miniAppIcon", appInfo.getIcon());
                    jSONObject.put("miniAppName", appInfo.getAppName());
                    jSONObject.put("miniAppType", appInfo.getType());
                    jSONObject.put("miniAppLaunchFrom", appInfo.getLaunchFrom());
                    jSONObject.put("miniAppScene", appInfo.getScene());
                    jSONObject.put("miniAppSubScene", appInfo.getSubScene());
                    jSONObject.put("shareTicket", appInfo.getShareTicket());
                    jSONObject.put("ttId", appInfo.getTtId());
                    jSONObject.put("miniAppOrientation", num);
                    jSONObject.put("miniAppStopReason", str2);
                    if (appInfo.getSchemeInfo() != null) {
                        jSONObject.put("miniAppSchema", appInfo.getSchemeInfo().toSchema());
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.tt.min1.pro3.HostProcessBridge$9", "ru", "org/json/JSONException", ProfileManager.VERSION);
                    BdpLogger.e("HostProcessBridge", e);
                }
                HostProcessBridge.getMainCustomIpcProvider().onMiniAppLifeCycleChange(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            }
        };
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onCPU();
        builder.nonCancel();
        builder.runnable(runnable);
        builder.start();
    }

    public static void sendLogV1(final String str, final String str2, final String str3, final long j, final long j2, JSONObject jSONObject) {
        final String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        if (jSONObject == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        }
        Runnable runnable = new Runnable() { // from class: com.tt.miniapphost.process.HostProcessBridge.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                HostProcessBridge.getMainIpcProvider().logEventV1(str, str2, str3, j, j2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
        };
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onCPU();
        builder.nonCancel();
        builder.runnable(runnable);
        builder.start();
    }
}
