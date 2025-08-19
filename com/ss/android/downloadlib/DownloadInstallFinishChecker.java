package com.ss.android.downloadlib;

import android.content.pm.PackageInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.addownload.InstallFinishThreadCheckHandler;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.downloadlib.addownload.model.SharedPrefsManager;
import com.ss.android.downloadlib.event.AdEventHandler;
import com.ss.android.downloadlib.exception.TTDownloaderMonitor;
import com.ss.android.downloadlib.utils.DownloadSettingUtils;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.socialbase.appdownloader.AppDownloader;
import com.ss.android.socialbase.appdownloader.depend.IAppInstallDetectorListener;
import com.ss.android.socialbase.appdownloader.depend.ITempAppInstallDownloadReceiverListener;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class DownloadInstallFinishChecker {
    public static final String TAG = "DownloadInstallFinishChecker";
    public static boolean mHasSetBroadcastReceiver = false;

    public static class SingleTonHolder {
        public static DownloadInstallFinishChecker instance = new DownloadInstallFinishChecker();
    }

    /* renamed from: com_ss_android_downloadlib_DownloadInstallFinishChecker_-983169970_android_content_pm_PackageInfo_packageName, reason: not valid java name */
    public static void m768xae98fdd7(PackageInfo packageInfo, String str) {
        if (HeliosOptimize.shouldSkip(101321, packageInfo)) {
            packageInfo.packageName = str;
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101321, packageInfo, objArr)) {
            packageInfo.packageName = str;
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(-983169970);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            resultPreInvoke.getReturnValue();
        } else {
            packageInfo.packageName = str;
            heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, null, extraInfo, true);
        }
    }

    public DownloadInstallFinishChecker() {
    }

    public static DownloadInstallFinishChecker getInstance() {
        return SingleTonHolder.instance;
    }

    private JSONObject generateInstallSettings() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("app_install_detect_interval_ms", Integer.valueOf(GlobalInfo.getDownloadSettings().optInt("app_install_detect_interval_ms", Constants.ASSEMBLE_PUSH_RETRY_INTERVAL)));
            jSONObject.putOpt("app_install_detect_count", Integer.valueOf(GlobalInfo.getDownloadSettings().optInt("app_install_detect_count", 300)));
            jSONObject.putOpt("app_background_install_detect_limit_s", Integer.valueOf(GlobalInfo.getDownloadSettings().optInt("app_background_install_detect_limit_s", 120)));
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.DownloadInstallFinishChecker", "generateInstallSettings", "org/json/JSONException", ProfileManager.VERSION);
            TTDownloaderLogger.INSTANCE.innerLogE(TAG, "generateInstallSettings", "解析安装相关settings时出错");
            return jSONObject;
        }
    }

    private PackageInfo generatePackageInfo(NativeDownloadModel nativeDownloadModel) {
        PackageInfo packageInfo = new PackageInfo();
        packageInfo.versionName = nativeDownloadModel.getVersionName();
        packageInfo.versionCode = nativeDownloadModel.getVersionCode();
        m768xae98fdd7(packageInfo, nativeDownloadModel.getPackageName());
        return packageInfo;
    }

    private void checkMarketInstallFinishEventForReboot(final NativeDownloadModel nativeDownloadModel) {
        if (nativeDownloadModel == null) {
            TTDownloaderLogger.INSTANCE.innerLogE(TAG, "checkMarketInstallFinishEventForReboot", "nativeDownloadModel为空,不符合预期");
            return;
        }
        if (nativeDownloadModel.hasDoRebootMarketInstallFinishCheck.get() && System.currentTimeMillis() - nativeDownloadModel.getMarketInstallFinishCheckTimeStamp() > 30000) {
            TTDownloaderLogger.INSTANCE.innerLogD(TAG, "checkMarketInstallFinishEventForReboot", "兜底过一次了,不进行重复兜底");
            return;
        }
        final JSONObject jSONObject = new JSONObject();
        if (GlobalInfo.getDownloadSettings().optInt("market_install_finish_opt_broadcast", 0) == 1 || DownloadSettingUtils.getSetting(nativeDownloadModel).optInt("market_install_finish_opt_broadcast", 0) == 1) {
            final long jOptInt = GlobalInfo.getDownloadSettings().optInt("market_install_finish_check_time", 600) * 1000;
            TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("针对冷启兜底场景,后续广播生效持续时长暂时定为与正常场景一致");
            sb.append(jOptInt);
            tTDownloaderLogger.innerLogD(str, "checkMarketInstallFinishEventForReboot", StringBuilderCache.release(sb));
            registerMarketInstallFinishBroadcast((int) (jOptInt / 1000), new ITempAppInstallDownloadReceiverListener() { // from class: com.ss.android.downloadlib.DownloadInstallFinishChecker.3
                @Override // com.ss.android.socialbase.appdownloader.depend.ITempAppInstallDownloadReceiverListener
                public void onRegister() throws JSONException {
                    TTDownloaderLogger.INSTANCE.innerLogD(DownloadInstallFinishChecker.TAG, "checkMarketInstallFinishEventForReboot", "进程被杀,重新注册广播监听成功,正式执行冷启兜底逻辑");
                    nativeDownloadModel.hasDoRebootMarketInstallFinishCheck.compareAndSet(false, true);
                    ToolUtils.safePut(jSONObject, "market_install_finish_start_check_timestamp", Long.valueOf(System.currentTimeMillis()));
                    ToolUtils.safePut(jSONObject, "market_install_finish_reboot_check_time_duration", Long.valueOf(jOptInt));
                    AdEventHandler.getInstance().sendUserEvent("bdal_market_download_reboot_install_finish_check", jSONObject, nativeDownloadModel);
                    SharedPrefsManager.getInstance().saveNativeDownloadModel(nativeDownloadModel);
                }

                @Override // com.ss.android.socialbase.appdownloader.depend.ITempAppInstallDownloadReceiverListener
                public void onUnRegister() throws JSONException {
                    TTDownloaderLogger.INSTANCE.innerLogD(DownloadInstallFinishChecker.TAG, "checkMarketInstallFinishEventForReboot", "兜底监听执行完毕,解除广播监听");
                    if (!ToolUtils.isInstalledApp(nativeDownloadModel)) {
                        ToolUtils.safePut(jSONObject, "market_install_failed_source", 1);
                        ToolUtils.safePut(jSONObject, "market_install_finish_reboot_check_sign", 1);
                        AdEventHandler.getInstance().sendUserEvent("bdal_market_download_install_failed", jSONObject, nativeDownloadModel);
                    }
                    nativeDownloadModel.hasDoRebootMarketInstallFinishCheck.compareAndSet(true, false);
                    nativeDownloadModel.setIsListeningInstallFinish(false);
                    SharedPrefsManager.getInstance().saveNativeDownloadModel(nativeDownloadModel);
                }
            });
        }
    }

    private void checkMarketInstallFinishEventByDynamicBroadcast(final NativeDownloadModel nativeDownloadModel) throws JSONException {
        if (nativeDownloadModel == null) {
            TTDownloaderLogger.INSTANCE.innerLogE(TAG, "checkMarketInstallFinishEventByDynamicBroadcast", "nativeDownloadModel为空,不符合预期");
            return;
        }
        if (nativeDownloadModel.isListeningInstallFinish()) {
            TTDownloaderLogger.INSTANCE.innerLogE(TAG, "checkMarketInstallFinishEventByDynamicBroadcast", "正在监听中,不重复监听");
            return;
        }
        final JSONObject jSONObject = new JSONObject();
        try {
            TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
            String str = TAG;
            tTDownloaderLogger.innerLogD(str, "checkMarketInstallFinishEventByDynamicBroadcast", "针对商店直投广告,检测安装完成事件");
            if (GlobalInfo.getDownloadSettings().optInt("market_install_finish_opt_broadcast", 0) == 1 || DownloadSettingUtils.getSetting(nativeDownloadModel).optInt("market_install_finish_opt_broadcast", 0) == 1) {
                tTDownloaderLogger.innerLogD(str, "checkMarketInstallFinishEventByDynamicBroadcast", "进行动态广播监听");
                jSONObject.putOpt("market_broadcast_check_sign", 1);
                int iOptInt = GlobalInfo.getDownloadSettings().optInt("market_install_finish_check_time", 600);
                if (nativeDownloadModel.getMarketInstallFinishCheckTimeStamp() != 0 && System.currentTimeMillis() - nativeDownloadModel.getMarketInstallFinishCheckTimeStamp() <= iOptInt * 1000) {
                    tTDownloaderLogger.innerLogD(str, "checkMarketInstallFinishEventByDynamicBroadcast", "目前仍在广播监听的生效期内,不进行重复注册");
                } else {
                    if (nativeDownloadModel.getMarketInstallFinishCheckTimeStamp() > 0 && !ToolUtils.isInstalledApp(nativeDownloadModel) && !nativeDownloadModel.hasSendInstallFinish.get()) {
                        int marketInstallFinishCheckRounds = nativeDownloadModel.getMarketInstallFinishCheckRounds() + 1;
                        jSONObject.putOpt("market_install_finish_check_rounds", Integer.valueOf(marketInstallFinishCheckRounds));
                        jSONObject.putOpt("market_install_finish_check_time_duration", Long.valueOf(System.currentTimeMillis() - nativeDownloadModel.getMarketInstallFinishCheckRounds()));
                        nativeDownloadModel.setMarketInstallFinishCheckRounds(marketInstallFinishCheckRounds);
                    }
                    tTDownloaderLogger.innerLogD(str, "checkMarketInstallFinishEventByDynamicBroadcast", "调用底层库能力,注册广播监听");
                    nativeDownloadModel.setMarketInstallFinishCheckTimeStamp(System.currentTimeMillis());
                    jSONObject.putOpt("market_install_finish_start_check_timestamp", Long.valueOf(nativeDownloadModel.getMarketInstallFinishCheckTimeStamp()));
                    registerMarketInstallFinishBroadcast(iOptInt, new ITempAppInstallDownloadReceiverListener() { // from class: com.ss.android.downloadlib.DownloadInstallFinishChecker.2
                        @Override // com.ss.android.socialbase.appdownloader.depend.ITempAppInstallDownloadReceiverListener
                        public void onRegister() {
                            TTDownloaderLogger tTDownloaderLogger2 = TTDownloaderLogger.INSTANCE;
                            String str2 = DownloadInstallFinishChecker.TAG;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("注册广播监听成功,注册耗时");
                            sb.append(System.currentTimeMillis() - nativeDownloadModel.getMarketInstallFinishCheckTimeStamp());
                            tTDownloaderLogger2.innerLogD(str2, "checkMarketInstallFinishEventByDynamicBroadcast", StringBuilderCache.release(sb));
                            nativeDownloadModel.setIsListeningInstallFinish(true);
                            ModelManager.getInstance().putNativeModel(nativeDownloadModel);
                        }

                        @Override // com.ss.android.socialbase.appdownloader.depend.ITempAppInstallDownloadReceiverListener
                        public void onUnRegister() throws JSONException {
                            TTDownloaderLogger.INSTANCE.innerLogD(DownloadInstallFinishChecker.TAG, "checkMarketInstallFinishEventByDynamicBroadcast", "广播监听时间结束,主动解除了广播监听");
                            if (!ToolUtils.isInstalledApp(nativeDownloadModel)) {
                                ToolUtils.safePut(jSONObject, "market_install_failed_source", 1);
                                AdEventHandler.getInstance().sendUserEvent("bdal_market_download_install_failed", jSONObject, nativeDownloadModel);
                            }
                            nativeDownloadModel.setIsListeningInstallFinish(false);
                            ModelManager.getInstance().putNativeModel(nativeDownloadModel);
                        }
                    });
                }
            }
            if (GlobalInfo.getDownloadSettings().optInt("market_install_finish_opt_polling_thread", 0) == 1 || DownloadSettingUtils.getSetting(nativeDownloadModel).optInt("market_install_finish_opt_polling_thread", 0) == 1) {
                tTDownloaderLogger.innerLogD(str, "checkMarketInstallFinishEventByDynamicBroadcast", "开启轮询线程能力,作为容灾手段");
                jSONObject.putOpt("market_polling_thread_sign", 1);
                checkInstallFinishEventByThread(nativeDownloadModel, false);
            }
            AdEventHandler.getInstance().sendUserEvent("bdal_market_download_start_check_install_finish", jSONObject, nativeDownloadModel);
            SharedPrefsManager.getInstance().saveNativeDownloadModel(nativeDownloadModel);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.DownloadInstallFinishChecker", "checkMarketInstallFinishEventByDynamicBroadcast", "org/json/JSONException", ProfileManager.VERSION);
            TTDownloaderMonitor.inst().monitorDataError(false, "监听商店场景安装完成事件发生异常");
        }
    }

    public void registerMarketInstallFinishBroadcast(int i, ITempAppInstallDownloadReceiverListener iTempAppInstallDownloadReceiverListener) {
        if (!mHasSetBroadcastReceiver) {
            AppDownloader.getInstance().setTempAppInstallDownloadReceiverListener(iTempAppInstallDownloadReceiverListener);
            mHasSetBroadcastReceiver = true;
        }
        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("当前设置的动态广播监听持续时间为:");
        sb.append(i);
        tTDownloaderLogger.innerLogD(str, "registerMarketInstallFinishBroadcast", StringBuilderCache.release(sb));
        AppDownloader.getInstance().tryRegisterTempAppInstallDownloadReceiver(i);
    }

    private void checkInstallFinishEventByThread(final NativeDownloadModel nativeDownloadModel, boolean z) {
        if (DownloadSettingUtils.checkInstallFinishComplianceOptRollBack(nativeDownloadModel)) {
            TTDownloaderLogger.INSTANCE.innerLogD(TAG, "checkInstallFinishEventByThread", "底层库线程轮训优化回滚开关开启，走上层库线程轮询");
            InstallFinishThreadCheckHandler.getInstance().tryListenInstallFinish(nativeDownloadModel);
        } else if ((!nativeDownloadModel.isListeningInstallFinish() || z) && !nativeDownloadModel.hasSendInstallFinish.get()) {
            TTDownloaderLogger.INSTANCE.innerLogD(TAG, "checkInstallFinishEventByThread", "使用底层库能力进行安装完成事件的检测");
            AppDownloader.getInstance().setAppInstallDetectorListener(new IAppInstallDetectorListener() { // from class: com.ss.android.downloadlib.DownloadInstallFinishChecker.1
                @Override // com.ss.android.socialbase.appdownloader.depend.IAppInstallDetectorListener
                public void onStart() {
                    TTDownloaderLogger.INSTANCE.innerLogD(DownloadInstallFinishChecker.TAG, "checkInstallFinishEventByThread", "开始安装完成事件的检测");
                    nativeDownloadModel.setIsListeningInstallFinish(true);
                    ModelManager.getInstance().putNativeModel(nativeDownloadModel);
                }

                @Override // com.ss.android.socialbase.appdownloader.depend.IAppInstallDetectorListener
                public void onFinish() throws JSONException {
                    int i;
                    TTDownloaderLogger.INSTANCE.innerLogD(DownloadInstallFinishChecker.TAG, "checkInstallFinishEventByThread", "底层库的检测时间结束");
                    JSONObject jSONObject = new JSONObject();
                    if (!ToolUtils.isInstalledApp(nativeDownloadModel) && nativeDownloadModel.isListeningInstallFinish() && !nativeDownloadModel.hasSendInstallFinish.get()) {
                        if (nativeDownloadModel.getInstallScene() == 4) {
                            i = 2;
                        } else {
                            i = 1;
                        }
                        ToolUtils.safePut(jSONObject, "install_finish_overtime_source", Integer.valueOf(i));
                        AdEventHandler.getInstance().sendUserEvent("bdal_install_finish_check_overtime", jSONObject, nativeDownloadModel);
                    }
                    nativeDownloadModel.setIsListeningInstallFinish(false);
                    ModelManager.getInstance().putNativeModel(nativeDownloadModel);
                }
            });
            AppDownloader.getInstance().startAppInstallDetector(GlobalInfo.getContext(), generatePackageInfo(nativeDownloadModel), generateInstallSettings());
        }
    }

    public void handleInstallFinishCheck(NativeDownloadModel nativeDownloadModel, boolean z) {
        if (GlobalInfo.getDownloadSettings().optInt("market_install_finish_opt_switch", 0) != 1 && DownloadSettingUtils.getSetting(nativeDownloadModel).optInt("market_install_finish_opt_switch", 0) != 1) {
            TTDownloaderLogger.INSTANCE.innerLogD(TAG, "handleInstallFinishCheck", "尝试通过轮训线程获取安装完成事件,包括正常场景以及冷启兜底场景");
            checkInstallFinishEventByThread(nativeDownloadModel, z);
            return;
        }
        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
        String str = TAG;
        tTDownloaderLogger.innerLogD(str, "handleInstallFinishCheck", "开启了动态广播监听开关，执行动态广播监听方案");
        if (!z) {
            tTDownloaderLogger.innerLogD(str, "handleInstallFinishCheck", "正常场景下，执行动态广播监听策略");
            checkMarketInstallFinishEventByDynamicBroadcast(nativeDownloadModel);
        } else if (GlobalInfo.getDownloadSettings().optInt("market_install_finish_opt_broadcast_for_reboot", 0) != 1 && DownloadSettingUtils.getSetting(nativeDownloadModel).optInt("market_install_finish_opt_broadcast_for_reboot", 0) != 1) {
            tTDownloaderLogger.innerLogD(str, "handleInstallFinishCheck", "使用线程轮训策略，进行冷启兜底，正常场景依然是动态广播监听");
            checkInstallFinishEventByThread(nativeDownloadModel, true);
        } else {
            tTDownloaderLogger.innerLogD(str, "handleInstallFinishCheck", "开启了冷启兜底场景的动态监听策略，在冷启场景执行动态广播监听方法");
            checkMarketInstallFinishEventForReboot(nativeDownloadModel);
        }
    }
}
