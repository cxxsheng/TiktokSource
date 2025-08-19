package com.ss.android.socialbase.appdownloader.util;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.appdownloader.AppDownloadUtils;
import com.ss.android.socialbase.appdownloader.AppDownloader;
import com.ss.android.socialbase.appdownloader.depend.IAppInstallDetectorListener;
import com.ss.android.socialbase.appdownloader.depend.IPrivacyPolicyCallback;
import com.ss.android.socialbase.appdownloader.service.AppDownloadServiceManager;
import com.ss.android.socialbase.appdownloader.service.IDownloadAppInstallService;
import com.ss.android.socialbase.downloader.common.AppStatusManager;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class ApkInstallDetector implements AppStatusManager.AppStatusChangeListener {
    public IAppInstallDetectorListener mAppInstallDetectorListener;
    public Map<Integer, DetectItem> mBackgroundDownloadInfo;
    public volatile boolean mIsRunDetector;
    public Object mLock;
    public Map<Integer, DetectItem> mMonitorDownloadInfo;
    public AtomicBoolean mRegisterAppStatusManager;

    public static class SingletonHolder {
        public static final ApkInstallDetector INSTANCE = new ApkInstallDetector();
    }

    @Override // com.ss.android.socialbase.downloader.common.AppStatusManager.AppStatusChangeListener
    public void onAppBackground() {
    }

    public static ApkInstallDetector getInstance() {
        return SingletonHolder.INSTANCE;
    }

    public ApkInstallDetector() {
        this.mLock = new Object();
        this.mMonitorDownloadInfo = new ConcurrentHashMap();
        this.mBackgroundDownloadInfo = new ConcurrentHashMap();
        this.mRegisterAppStatusManager = new AtomicBoolean(false);
    }

    @Override // com.ss.android.socialbase.downloader.common.AppStatusManager.AppStatusChangeListener
    public void onAppForeground() {
        if (this.mBackgroundDownloadInfo.isEmpty()) {
            return;
        }
        final ArrayList arrayList = new ArrayList();
        Iterator<DetectItem> it = this.mBackgroundDownloadInfo.values().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        this.mBackgroundDownloadInfo.clear();
        DownloadComponentManager.submitIOTask(new Runnable() { // from class: com.ss.android.socialbase.appdownloader.util.ApkInstallDetector.2
            public CallbackRunnable _d_p;

            /* renamed from: com_ss_android_socialbase_appdownloader_util_ApkInstallDetector$2_-1304356557_android_content_pm_PackageInfo_packageName, reason: not valid java name */
            public static String m792xb52b2f8b(PackageInfo packageInfo) {
                if (HeliosOptimize.shouldSkip(101321, packageInfo)) {
                    return packageInfo.packageName;
                }
                Object[] objArr = new Object[0];
                if (HeliosOptimize.shouldSkip(101321, packageInfo, objArr)) {
                    return packageInfo.packageName;
                }
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
                extraInfo.setHashTokenValue(-1304356557);
                extraInfo.psm = 1;
                Result resultPreInvoke = heliosApiHook.preInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, "java.lang.String", extraInfo);
                if (resultPreInvoke.isIntercept()) {
                    heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                    return (String) resultPreInvoke.getReturnValue();
                }
                String str = packageInfo.packageName;
                heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, str, extraInfo, true);
                return str;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    checkApkInstall();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.uti.ApkInstallDetector$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    Logger.globalError("ApkInstallDetector", "onAppForeground", "Error:" + th);
                }
            }

            private void checkApkInstall() {
                int iOptInt = DownloadSetting.getGlobalSettings().optInt("app_install_detect_interval_ms");
                if (iOptInt <= 0) {
                    return;
                }
                for (DetectItem detectItem : arrayList) {
                    SystemClock.sleep(iOptInt);
                    if (AppDownloadUtils.isApkInstalled(DownloadComponentManager.getAppContext(), detectItem.downloadInfo, detectItem.packageInfo)) {
                        if (Logger.debugScene(detectItem.downloadInfo)) {
                            DownloadInfo downloadInfo = detectItem.downloadInfo;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Installed detectCount:");
                            sb.append(detectItem.detectCount);
                            sb.append(" duration:");
                            sb.append(SystemClock.uptimeMillis() - detectItem.time);
                            Logger.taskDebug("ApkInstallDetector", downloadInfo, "checkApkInstall", StringBuilderCache.release(sb));
                        }
                        ((IDownloadAppInstallService) AppDownloadServiceManager.getService(IDownloadAppInstallService.class)).handleApkInstalled(m792xb52b2f8b(detectItem.packageInfo));
                    }
                }
            }
        });
    }

    public void setAppInstallDetectorListener(IAppInstallDetectorListener iAppInstallDetectorListener) {
        this.mAppInstallDetectorListener = iAppInstallDetectorListener;
    }

    private void registerAppStatusManager(Context context) {
        if (this.mRegisterAppStatusManager.compareAndSet(false, true)) {
            try {
                AppStatusManager.getInstance().init(context);
                AppStatusManager.getInstance().registerAppSwitchListener(this);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.uti.ApkInstallDetector", "registerAppStatusManager", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                Logger.globalError("ApkInstallDetector", "startImpl", "Error:" + th);
                this.mRegisterAppStatusManager.set(false);
            }
        }
    }

    public static class DetectItem {
        public long detectCount;
        public DownloadInfo downloadInfo;
        public PackageInfo packageInfo;
        public long time;

        public DetectItem(DownloadInfo downloadInfo, PackageInfo packageInfo) {
            this.time = SystemClock.uptimeMillis();
            this.downloadInfo = downloadInfo;
            this.packageInfo = packageInfo;
        }
    }

    public void start(Context context, DownloadInfo downloadInfo, PackageInfo packageInfo) {
        start(context, downloadInfo, packageInfo, DownloadSetting.getGlobalSettings());
    }

    public void start(Context context, DownloadInfo downloadInfo, PackageInfo packageInfo, JSONObject jSONObject) {
        try {
            startImpl(context, downloadInfo, packageInfo, jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.uti.ApkInstallDetector", "st", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Error:");
            sb.append(th);
            Logger.globalError("ApkInstallDetector", "start", StringBuilderCache.release(sb));
        }
    }

    private void startImpl(final Context context, DownloadInfo downloadInfo, PackageInfo packageInfo, JSONObject jSONObject) {
        IPrivacyPolicyCallback privacyPolicyCallback = AppDownloader.getInstance().getPrivacyPolicyCallback();
        if (privacyPolicyCallback != null && !privacyPolicyCallback.isUserAgreePrivacyPolicy()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Before UserAgreePrivacyPolicy:");
            sb.append(downloadInfo);
            Logger.globalError("ApkInstallDetector", "startImpl", StringBuilderCache.release(sb));
            return;
        }
        if (context != null && packageInfo != null && downloadInfo != null && jSONObject != null) {
            final int iOptInt = jSONObject.optInt("app_install_detect_interval_ms", Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
            final int iOptInt2 = jSONObject.optInt("app_install_detect_count", 400);
            final int iOptInt3 = jSONObject.optInt("app_background_install_detect_limit_s", 120);
            if (Logger.debugScene(downloadInfo)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("DetectInterval:");
                sb2.append(iOptInt);
                sb2.append(" detectCount:");
                sb2.append(iOptInt2);
                sb2.append(" backgroundLimitTime:");
                sb2.append(iOptInt3);
                Logger.taskDebug("ApkInstallDetector", downloadInfo, "startImpl", StringBuilderCache.release(sb2));
            }
            if (iOptInt > 0 && iOptInt2 > 0) {
                if (Logger.debugScene(downloadInfo)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("PackageInfo:");
                    sb3.append(packageInfo);
                    Logger.taskDebug("ApkInstallDetector", downloadInfo, "startImpl", StringBuilderCache.release(sb3));
                }
                registerAppStatusManager(context);
                if (this.mBackgroundDownloadInfo.containsKey(Integer.valueOf(downloadInfo.getId()))) {
                    if (Logger.debugScene(downloadInfo)) {
                        Logger.taskDebug("ApkInstallDetector", downloadInfo, "startImpl", "In background");
                        return;
                    }
                    return;
                }
                synchronized (this.mLock) {
                    this.mMonitorDownloadInfo.put(Integer.valueOf(downloadInfo.getId()), new DetectItem(downloadInfo, packageInfo));
                    if (this.mIsRunDetector) {
                        return;
                    }
                    this.mIsRunDetector = true;
                    DownloadComponentManager.getApkInstallThreadExecutor().submit(new Runnable() { // from class: com.ss.android.socialbase.appdownloader.util.ApkInstallDetector.1
                        public CallbackRunnable _d_p;

                        public static String com_ss_android_socialbase_appdownloader_util_ApkInstallDetector$1_1859555129_android_content_pm_PackageInfo_packageName(PackageInfo packageInfo2) {
                            if (HeliosOptimize.shouldSkip(101321, packageInfo2)) {
                                return packageInfo2.packageName;
                            }
                            Object[] objArr = new Object[0];
                            if (HeliosOptimize.shouldSkip(101321, packageInfo2, objArr)) {
                                return packageInfo2.packageName;
                            }
                            HeliosApiHook heliosApiHook = new HeliosApiHook();
                            ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
                            extraInfo.setHashTokenValue(1859555129);
                            extraInfo.psm = 1;
                            Result resultPreInvoke = heliosApiHook.preInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo2, objArr, "java.lang.String", extraInfo);
                            if (resultPreInvoke.isIntercept()) {
                                heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo2, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                                return (String) resultPreInvoke.getReturnValue();
                            }
                            String str = packageInfo2.packageName;
                            heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo2, objArr, str, extraInfo, true);
                            return str;
                        }

                        private void afterDetect() {
                            IAppInstallDetectorListener iAppInstallDetectorListener = ApkInstallDetector.this.mAppInstallDetectorListener;
                            if (iAppInstallDetectorListener == null) {
                                return;
                            }
                            try {
                                iAppInstallDetectorListener.onFinish();
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.uti.ApkInstallDetector$1", "afterDetect", "java/lang/Throwable", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                            }
                        }

                        private void beforeDetect() {
                            IAppInstallDetectorListener iAppInstallDetectorListener = ApkInstallDetector.this.mAppInstallDetectorListener;
                            if (iAppInstallDetectorListener == null) {
                                return;
                            }
                            try {
                                iAppInstallDetectorListener.onStart();
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.uti.ApkInstallDetector$1", "beforeDetect", "java/lang/Throwable", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                            }
                        }

                        /* JADX WARN: Removed duplicated region for block: B:11:0x003f  */
                        /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public void run() {
                            /*
                                r8 = this;
                                java.lang.String r7 = "Error:"
                                boolean r0 = com.ss.android.socialbase.downloader.logger.Logger.debug()
                                java.lang.String r6 = "ApkInstallDetector"
                                java.lang.String r5 = "run"
                                if (r0 == 0) goto L11
                                java.lang.String r0 = "Before"
                                com.ss.android.socialbase.downloader.logger.Logger.globalDebug(r6, r5, r0)
                            L11:
                                r8.beforeDetect()
                                r8.runDetect()     // Catch: java.lang.Throwable -> L18
                                goto L36
                            L18:
                                r4 = move-exception
                                java.lang.String r3 = "c.s.a.soc26.app16.uti.ApkInstallDetector$1"
                                java.lang.String r2 = "ru"
                                java.lang.String r1 = "java/lang/Throwable"
                                java.lang.String r0 = "1"
                                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L45
                                com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)     // Catch: java.lang.Throwable -> L45
                                java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L45
                                r0.<init>(r7)     // Catch: java.lang.Throwable -> L45
                                r0.append(r4)     // Catch: java.lang.Throwable -> L45
                                java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L45
                                com.ss.android.socialbase.appdownloader.AppDownloadUtils.addStats(r5, r0)     // Catch: java.lang.Throwable -> L45
                            L36:
                                r8.afterDetect()
                                boolean r0 = com.ss.android.socialbase.downloader.logger.Logger.debug()
                                if (r0 == 0) goto L44
                                java.lang.String r0 = "After"
                                com.ss.android.socialbase.downloader.logger.Logger.globalDebug(r6, r5, r0)
                            L44:
                                return
                            L45:
                                r0 = move-exception
                                r8.afterDetect()
                                throw r0
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.appdownloader.util.ApkInstallDetector.AnonymousClass1.run():void");
                        }

                        private void runDetect() {
                            SystemClock.sleep(iOptInt);
                            while (true) {
                                synchronized (ApkInstallDetector.this.mLock) {
                                    if (ApkInstallDetector.this.mMonitorDownloadInfo.isEmpty()) {
                                        ApkInstallDetector.this.mIsRunDetector = false;
                                        return;
                                    }
                                }
                                Iterator<DetectItem> it = ApkInstallDetector.this.mMonitorDownloadInfo.values().iterator();
                                while (it.hasNext()) {
                                    DetectItem next = it.next();
                                    if (canCheckPackageInfo(next) && AppDownloadUtils.isApkInstalled(context, next.downloadInfo, next.packageInfo)) {
                                        if (Logger.debugScene(next.downloadInfo)) {
                                            DownloadInfo downloadInfo2 = next.downloadInfo;
                                            StringBuilder sb4 = StringBuilderCache.get();
                                            sb4.append("Installed detectCount:");
                                            sb4.append(next.detectCount);
                                            sb4.append(" duration:");
                                            sb4.append(SystemClock.uptimeMillis() - next.time);
                                            Logger.taskDebug("ApkInstallDetector", downloadInfo2, "runDetect", StringBuilderCache.release(sb4));
                                        }
                                        ((IDownloadAppInstallService) AppDownloadServiceManager.getService(IDownloadAppInstallService.class)).handleApkInstalled(com_ss_android_socialbase_appdownloader_util_ApkInstallDetector$1_1859555129_android_content_pm_PackageInfo_packageName(next.packageInfo));
                                        it.remove();
                                    } else {
                                        long j = next.detectCount + 1;
                                        next.detectCount = j;
                                        if (j > iOptInt2) {
                                            if (Logger.debugScene(next.downloadInfo)) {
                                                DownloadInfo downloadInfo3 = next.downloadInfo;
                                                StringBuilder sb5 = StringBuilderCache.get();
                                                sb5.append("Not Installed detectCount:");
                                                sb5.append(next.detectCount);
                                                sb5.append(" duration:");
                                                sb5.append(SystemClock.uptimeMillis() - next.time);
                                                Logger.taskDebug("ApkInstallDetector", downloadInfo3, "runDetect", StringBuilderCache.release(sb5));
                                            }
                                            it.remove();
                                            if (AppStatusManager.getInstance().isAppBackground()) {
                                                ApkInstallDetector.this.mBackgroundDownloadInfo.put(Integer.valueOf(next.downloadInfo.getId()), next);
                                            }
                                        }
                                    }
                                }
                                SystemClock.sleep(iOptInt);
                            }
                        }

                        private boolean canCheckPackageInfo(DetectItem detectItem) {
                            if (!AppStatusManager.getInstance().isAppForeground() && iOptInt3 >= 0) {
                                long jUptimeMillis = (SystemClock.uptimeMillis() - detectItem.time) / 1000;
                                if (jUptimeMillis < iOptInt3) {
                                    if (Logger.debugScene(detectItem.downloadInfo)) {
                                        DownloadInfo downloadInfo2 = detectItem.downloadInfo;
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("BackgroundTime: ");
                                        sb4.append(jUptimeMillis);
                                        sb4.append(" < backgroundLimitTime:");
                                        sb4.append(iOptInt3);
                                        Logger.taskDebug("ApkInstallDetector", downloadInfo2, "canCheckPackageInfo", StringBuilderCache.release(sb4));
                                    }
                                    return true;
                                }
                                if (Logger.debugScene(detectItem.downloadInfo)) {
                                    Logger.taskDebug("ApkInstallDetector", detectItem.downloadInfo, "canCheckPackageInfo", "Can't detect");
                                    return false;
                                }
                                return false;
                            }
                            if (Logger.debugScene(detectItem.downloadInfo)) {
                                Logger.taskDebug("ApkInstallDetector", detectItem.downloadInfo, "canCheckPackageInfo", "Foreground");
                            }
                            return true;
                        }
                    });
                    return;
                }
            }
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("Disable downloadInfo:");
        sb4.append(downloadInfo);
        Logger.globalError("ApkInstallDetector", "startImpl", StringBuilderCache.release(sb4));
    }
}
