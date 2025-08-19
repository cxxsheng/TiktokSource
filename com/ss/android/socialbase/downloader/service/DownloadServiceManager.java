package com.ss.android.socialbase.downloader.service;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.ss.android.socialbase.downloader.downloader.IDownloadServiceLoader;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.service.IDownloadComponentManagerService;
import com.ss.android.socialbase.downloader.service.IDownloadGlobalThrottleService;
import com.ss.android.socialbase.downloader.service.IDownloadIdGeneratorService;
import com.ss.android.socialbase.downloader.service.IDownloadMonitorHelperService;
import com.ss.android.socialbase.downloader.service.IDownloadMultiProcService;
import com.ss.android.socialbase.downloader.service.IDownloadNetTrafficManagerService;
import com.ss.android.socialbase.downloader.service.IDownloadNetworkService;
import com.ss.android.socialbase.downloader.service.IDownloadNotificationManagerService;
import com.ss.android.socialbase.downloader.service.IDownloadProcessDispatcherService;
import com.ss.android.socialbase.downloader.service.IDownloadRetrySchedulerService;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes35.dex */
public class DownloadServiceManager {
    public static final String TAG = "DownloadServiceManager";
    public static final ConcurrentHashMap<Class, Object> SERVICES = new ConcurrentHashMap<>();
    public static String defaultLoadMsg = null;
    public static volatile boolean isLoadService = false;

    public static void setServiceLoaded() {
        isLoadService = true;
    }

    public static <T> T getService(Class<T> cls) {
        if (!isLoadService) {
            loadDefaultService("com.ss.android.socialbase.downloader.service.DownloadServiceLoader");
        }
        return (T) SERVICES.get(cls);
    }

    public static void loadService(IDownloadServiceLoader iDownloadServiceLoader) {
        boolean z;
        if (iDownloadServiceLoader != null) {
            iDownloadServiceLoader.load();
            String str = defaultLoadMsg;
            if (str == null) {
                z = true;
            } else {
                z = false;
            }
            iDownloadServiceLoader.defaultLoadCallback(z, str);
        }
    }

    public static boolean runLoad(String str) {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod(TrackLoadSettingsAtom.TYPE, new Class[0]), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.newInstance(), new Object[0]);
            if (Logger.debug()) {
                Logger.globalDebug(TAG, "runLoad", O.C("Run load :", str, " success"));
                return true;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.se.DownloadServiceManager", "runLoad", "java/lang/Throwable", ProfileManager.VERSION);
            defaultLoadMsg = th.toString();
            Logger.globalError(TAG, "runLoad", O.C("Run load :", str, "fail, ", th.toString()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return false;
        }
    }

    public static void loadDefaultService(String str) {
        synchronized (DownloadServiceManager.class) {
            if (isLoadService) {
                return;
            }
            if (runLoad(str)) {
                isLoadService = true;
                return;
            }
            registerService(IDownloadMonitorHelperService.class, new IDownloadMonitorHelperService.DefaultDownloadMonitorHelperService());
            registerService(IDownloadIdGeneratorService.class, new IDownloadIdGeneratorService.DefaultDownloadIdGeneratorService());
            registerService(IDownloadComponentManagerService.class, new IDownloadComponentManagerService.DefaultDownloadComponentManagerService());
            registerService(IDownloadProcessDispatcherService.class, new IDownloadProcessDispatcherService.DefaultDownloadProcessDispatcherService());
            registerService(IDownloadNetTrafficManagerService.class, new IDownloadNetTrafficManagerService.DefaultDownloadNetTrafficManagerService());
            registerService(IDownloadNotificationManagerService.class, new IDownloadNotificationManagerService.DefaultDownloadNotificationManagerService());
            registerService(IDownloadNetworkService.class, new IDownloadNetworkService.DefaultDownloadNetworkService());
            registerService(IDownloadRetrySchedulerService.class, new IDownloadRetrySchedulerService.DefaultDownloadRetrySchedulerService());
            registerService(IDownloadMultiProcService.class, new IDownloadMultiProcService.DefaultDownloadMultiProcService());
            registerService(IDownloadGlobalThrottleService.class, new IDownloadGlobalThrottleService.DefaultDownloadGlobalThrottleService());
            Logger.globalError(TAG, "loadDefaultService", "Run");
            isLoadService = true;
        }
    }

    public static <T> void registerService(Class<T> cls, T t2) {
        SERVICES.put(cls, t2);
    }
}
