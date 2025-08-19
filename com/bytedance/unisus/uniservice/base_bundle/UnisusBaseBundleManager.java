package com.bytedance.unisus.uniservice.base_bundle;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unisus.uniservice.IUnisusService;
import com.bytedance.unisus.uniservice.logger.UnisusLogger;
import com.bytedance.unisus.uniservice.task.UnisusPool;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class UnisusBaseBundleManager implements IBaseBundleManager, IUnisusService {
    public final AtomicInteger mState = new AtomicInteger(0);
    public AtomicBoolean hasUpdated = new AtomicBoolean(false);
    public CopyOnWriteArrayList<IBaseBundleCallback> listeners = new CopyOnWriteArrayList<>();

    public static List com_bytedance_unisus_uniservice_base_bundle_UnisusBaseBundleManager_478459390_android_app_ActivityManager_getRunningAppProcesses(ActivityManager activityManager) {
        if (HeliosOptimize.shouldSkip(101303, activityManager)) {
            return activityManager.getRunningAppProcesses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101303, activityManager, objArr)) {
            return activityManager.getRunningAppProcesses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/List;");
        extraInfo.setHashTokenValue(478459390);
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

    public static List com_bytedance_unisus_uniservice_base_bundle_UnisusBaseBundleManager_645332208_android_app_ActivityManager_getRunningAppProcesses(ActivityManager activityManager) {
        if (HeliosOptimize.shouldSkip(101303, activityManager)) {
            return activityManager.getRunningAppProcesses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101303, activityManager, objArr)) {
            return activityManager.getRunningAppProcesses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/List;");
        extraInfo.setHashTokenValue(645332208);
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

    private native void nativeCheckUpdate();

    private native void nativeClearLowVersionBaseBundle(long j);

    private native void nativeClearUnusedBaseBundle(String[] strArr, int[] iArr);

    private native void nativeClearUnusedBaseBundleByType(String str, String[] strArr, int[] iArr);

    private native UnisusBaseBundleBizPair[] nativeGetConfigVersion();

    private native UnisusBaseBundleVersionInfo nativeGetCurrentVersionInfo();

    private native UnisusBaseBundleBizPair[] nativeGetLocalExistVersion();

    private native String[] nativeGetMarkFileListByType(String str);

    private native void nativeInit(int i, String str, boolean z, boolean z2, int i2, String str2, String[] strArr, int[] iArr);

    private native void nativePrepareDebugBaseBundle(String str, String str2);

    private native void nativeRegisterBaseBundleUpdateListener();

    private native BaseBundleModel nativeSelectBestBaseBundle(int i);

    public abstract String builtInAnnieVersion(Context context);

    public abstract String builtInAnnieVersionV2(Context context);

    public abstract Map<String, Integer> builtInBizVersionMap(Context context);

    public abstract int builtInVersion(Context context);

    public abstract int builtInVersionV2(Context context);

    public abstract boolean canUseDebugZipFile(Context context);

    public abstract void clearDeprecatedDirs(Context context);

    public abstract String debugZipDir(Context context);

    public abstract String debugZipPath(Context context);

    public abstract JSONObject getHostSettingsConfig(String str);

    public abstract JSONObject getSettingsConfig(String str);

    public native String[] nativeGetMarkFileList();

    public abstract void tryClearV1BaseBundle(Context context);

    public abstract boolean useBaseBundleV2();

    public abstract boolean useBaseBundleV2Preset(Context context);

    @Override // com.bytedance.unisus.uniservice.base_bundle.IBaseBundleManager
    public UnisusBaseBundleBizPair[] getConfigVersion() {
        return nativeGetConfigVersion();
    }

    @Override // com.bytedance.unisus.uniservice.base_bundle.IBaseBundleManager
    public IBaseBundleVersionInfo getCurrentVersionInfo() {
        return nativeGetCurrentVersionInfo();
    }

    @Override // com.bytedance.unisus.uniservice.base_bundle.IBaseBundleManager
    public UnisusBaseBundleBizPair[] getLocalExistVersion() {
        return nativeGetLocalExistVersion();
    }

    public String nativeGetHostLibraConfig() {
        JSONObject hostSettingsConfig = getHostSettingsConfig("bdp_basebundle_experiment_ab");
        if (hostSettingsConfig != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(hostSettingsConfig);
        }
        return "";
    }

    public void nativeNotifyBaseBundleUpdate() {
        this.hasUpdated.set(true);
        UnisusLogger.i("UnisusBaseBundleManager", "nativeNotifyBaseBundleUpdate");
        Iterator<IBaseBundleCallback> it = this.listeners.iterator();
        while (it.hasNext()) {
            it.next().onUpdated(true);
        }
    }

    private void clearLowVersionBaseBundle(IBaseBundleVersionInfo iBaseBundleVersionInfo) {
        nativeClearLowVersionBaseBundle(iBaseBundleVersionInfo.getUpdateVersionInt());
    }

    @Override // com.bytedance.unisus.uniservice.base_bundle.IBaseBundleManager
    public void checkUpdate(Context context) {
        if (this.mState.get() < 2) {
            return;
        }
        nativeCheckUpdate();
    }

    @Override // com.bytedance.unisus.uniservice.base_bundle.IBaseBundleManager
    public BaseBundleModel selectBestBaseBundle(Context context) {
        return nativeSelectBestBaseBundle(Process.myPid());
    }

    public boolean nativeShouldRollback(String str) {
        JSONObject settingsConfig;
        JSONArray jSONArrayOptJSONArray;
        if (TextUtils.isEmpty(str) || (settingsConfig = getSettingsConfig("bdp_jssdk_rollback")) == null || (jSONArrayOptJSONArray = settingsConfig.optJSONArray("error_versions")) == null) {
            return false;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            if (TextUtils.equals(str, jSONArrayOptJSONArray.optString(i))) {
                return true;
            }
        }
        return false;
    }

    public void clearLowVersionBaseBundleV1(Context context) {
        UnisusLogger.i("UnisusBaseBundleManager", "clear by mark file");
        selectBestBaseBundle(context);
        String[] strArrNativeGetMarkFileList = nativeGetMarkFileList();
        if (strArrNativeGetMarkFileList != null && strArrNativeGetMarkFileList.length != 0) {
            try {
                List listCom_bytedance_unisus_uniservice_base_bundle_UnisusBaseBundleManager_478459390_android_app_ActivityManager_getRunningAppProcesses = com_bytedance_unisus_uniservice_base_bundle_UnisusBaseBundleManager_478459390_android_app_ActivityManager_getRunningAppProcesses((ActivityManager) context.getSystemService("activity"));
                if (listCom_bytedance_unisus_uniservice_base_bundle_UnisusBaseBundleManager_478459390_android_app_ActivityManager_getRunningAppProcesses != null && !listCom_bytedance_unisus_uniservice_base_bundle_UnisusBaseBundleManager_478459390_android_app_ActivityManager_getRunningAppProcesses.isEmpty()) {
                    int[] iArr = new int[listCom_bytedance_unisus_uniservice_base_bundle_UnisusBaseBundleManager_478459390_android_app_ActivityManager_getRunningAppProcesses.size()];
                    for (int i = 0; i < listCom_bytedance_unisus_uniservice_base_bundle_UnisusBaseBundleManager_478459390_android_app_ActivityManager_getRunningAppProcesses.size(); i++) {
                        iArr[i] = ((ActivityManager.RunningAppProcessInfo) listCom_bytedance_unisus_uniservice_base_bundle_UnisusBaseBundleManager_478459390_android_app_ActivityManager_getRunningAppProcesses.get(i)).pid;
                    }
                    nativeClearUnusedBaseBundle(strArrNativeGetMarkFileList, iArr);
                    return;
                }
                UnisusLogger.w("UnisusBaseBundleManager", "get runningAppProcessInfoList fail!");
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.uni3.uni7.base_bundle.UnisusBaseBundleManager", "clearLowVersionBaseBundleV1", "java/lang/Exception", ProfileManager.VERSION);
                UnisusLogger.e("UnisusBaseBundleManager", "clear by mark fail!", e);
                return;
            }
        }
        UnisusLogger.w("UnisusBaseBundleManager", "get empty markFileList! skip clear");
    }

    @Override // com.bytedance.unisus.uniservice.base_bundle.IBaseBundleManager
    public void prepareDebugBaseBundle(Context context) {
        if (!canUseDebugZipFile(context)) {
            return;
        }
        if (!useBaseBundleV2()) {
            nativePrepareDebugBaseBundle("base", debugZipPath(context));
            return;
        }
        File file = new File(debugZipDir(context));
        nativePrepareDebugBaseBundle("base", new File(file, "baseV2.zip").getAbsolutePath());
        Iterator<Map.Entry<String, Integer>> it = builtInBizVersionMap(context).entrySet().iterator();
        while (it.hasNext()) {
            String key = it.next().getKey();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(key);
            sb.append(".zip");
            nativePrepareDebugBaseBundle(key, new File(file, StringBuilderCache.release(sb)).getAbsolutePath());
        }
    }

    public void registerListener(IBaseBundleCallback iBaseBundleCallback, boolean z) {
        if (z && this.hasUpdated.get()) {
            iBaseBundleCallback.onUpdated(true);
        }
        this.listeners.add(iBaseBundleCallback);
    }

    public void clearLowVersionBaseBundleV2(Context context, List<String> list) {
        UnisusLogger.i("UnisusBaseBundleManager", "clear by mark file v2");
        selectBestBaseBundle(context);
        try {
            List listCom_bytedance_unisus_uniservice_base_bundle_UnisusBaseBundleManager_645332208_android_app_ActivityManager_getRunningAppProcesses = com_bytedance_unisus_uniservice_base_bundle_UnisusBaseBundleManager_645332208_android_app_ActivityManager_getRunningAppProcesses((ActivityManager) context.getSystemService("activity"));
            if (listCom_bytedance_unisus_uniservice_base_bundle_UnisusBaseBundleManager_645332208_android_app_ActivityManager_getRunningAppProcesses != null && !listCom_bytedance_unisus_uniservice_base_bundle_UnisusBaseBundleManager_645332208_android_app_ActivityManager_getRunningAppProcesses.isEmpty()) {
                int[] iArr = new int[listCom_bytedance_unisus_uniservice_base_bundle_UnisusBaseBundleManager_645332208_android_app_ActivityManager_getRunningAppProcesses.size()];
                for (int i = 0; i < listCom_bytedance_unisus_uniservice_base_bundle_UnisusBaseBundleManager_645332208_android_app_ActivityManager_getRunningAppProcesses.size(); i++) {
                    iArr[i] = ((ActivityManager.RunningAppProcessInfo) listCom_bytedance_unisus_uniservice_base_bundle_UnisusBaseBundleManager_645332208_android_app_ActivityManager_getRunningAppProcesses.get(i)).pid;
                }
                for (String str : list) {
                    nativeClearUnusedBaseBundleByType(str, nativeGetMarkFileListByType(str), iArr);
                }
                tryClearV1BaseBundle(context);
                return;
            }
            UnisusLogger.w("UnisusBaseBundleManager", "get runningAppProcessInfoList fail!");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.uni3.uni7.base_bundle.UnisusBaseBundleManager", "clearLowVersionBaseBundleV2", "java/lang/Exception", ProfileManager.VERSION);
            UnisusLogger.e("UnisusBaseBundleManager", "clear by mark fail!", e);
        }
    }

    @Override // com.bytedance.unisus.uniservice.base_bundle.IBaseBundleManager
    public void init(final Context context, boolean z) {
        int i = 0;
        if (!this.mState.compareAndSet(0, 1)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("UnisusBaseBundleManager has call init(), return, this=");
            sb.append(this);
            UnisusLogger.i("UnisusBaseBundleManager", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("UnisusBaseBundleManager initing, this=");
        sb2.append(this);
        UnisusLogger.i("UnisusBaseBundleManager", StringBuilderCache.release(sb2));
        Map<String, Integer> mapBuiltInBizVersionMap = builtInBizVersionMap(context);
        final String[] strArr = new String[mapBuiltInBizVersionMap.size()];
        int[] iArr = new int[mapBuiltInBizVersionMap.size()];
        for (Map.Entry<String, Integer> entry : mapBuiltInBizVersionMap.entrySet()) {
            strArr[i] = entry.getKey();
            iArr[i] = entry.getValue().intValue();
            i++;
        }
        nativeInit(builtInVersion(context), builtInAnnieVersion(context), useBaseBundleV2(), useBaseBundleV2Preset(context), builtInVersionV2(context), builtInAnnieVersionV2(context), strArr, iArr);
        if (z) {
            prepareDebugBaseBundle(context);
            nativeRegisterBaseBundleUpdateListener();
            UnisusPool.execute(new Runnable() { // from class: com.bytedance.unisus.uniservice.base_bundle.UnisusBaseBundleManager.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    if (UnisusBaseBundleManager.this.useBaseBundleV2()) {
                        ArrayList arrayList = new ArrayList(Arrays.asList(strArr));
                        arrayList.add("base");
                        UnisusBaseBundleManager.this.clearLowVersionBaseBundleV2(context, arrayList);
                    } else {
                        UnisusBaseBundleManager.this.clearLowVersionBaseBundleV1(context);
                    }
                    UnisusBaseBundleManager.this.mState.set(2);
                    UnisusBaseBundleManager.this.checkUpdate(context);
                    UnisusBaseBundleManager.this.clearDeprecatedDirs(context);
                }
            });
            return;
        }
        this.mState.set(2);
    }
}
