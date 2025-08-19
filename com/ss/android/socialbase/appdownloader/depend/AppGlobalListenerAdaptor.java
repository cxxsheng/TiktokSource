package com.ss.android.socialbase.appdownloader.depend;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.appdownloader.AhUtils;
import com.ss.android.socialbase.appdownloader.notification.IMockNotificationProgressHandler;
import com.ss.android.socialbase.downloader.depend.GlobalListenerAdaptor;
import com.ss.android.socialbase.downloader.logger.Logger;

/* loaded from: classes35.dex */
public class AppGlobalListenerAdaptor extends GlobalListenerAdaptor {
    public static IBeforeAppInstallInterceptor addListener(IBeforeAppInstallInterceptor iBeforeAppInstallInterceptor) {
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BeforeAppInstallInterceptor sEnabled:");
            sb.append(GlobalListenerAdaptor.sEnabled);
            Logger.globalDebug("AppGlobalListenerAdaptor", "addListener", StringBuilderCache.release(sb));
        }
        if (!GlobalListenerAdaptor.isEnabled(iBeforeAppInstallInterceptor)) {
            return iBeforeAppInstallInterceptor;
        }
        BeforeAppInstallInterceptorAdaptor beforeAppInstallInterceptorAdaptor = BeforeAppInstallInterceptorAdaptor.getInstance();
        beforeAppInstallInterceptorAdaptor.addListener(iBeforeAppInstallInterceptor);
        return beforeAppInstallInterceptorAdaptor;
    }

    public static IMockNotificationProgressHandler addListener(IMockNotificationProgressHandler iMockNotificationProgressHandler) {
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MockNotificationProgressHandler sEnabled:");
            sb.append(GlobalListenerAdaptor.sEnabled);
            Logger.globalDebug("AppGlobalListenerAdaptor", "addListener", StringBuilderCache.release(sb));
        }
        if (!GlobalListenerAdaptor.isEnabled(iMockNotificationProgressHandler)) {
            return iMockNotificationProgressHandler;
        }
        MockNotificationProgressHandlerAdaptor mockNotificationProgressHandlerAdaptor = MockNotificationProgressHandlerAdaptor.getInstance();
        mockNotificationProgressHandlerAdaptor.addListener(iMockNotificationProgressHandler);
        return mockNotificationProgressHandlerAdaptor;
    }

    public static IAppDownloadDepend addListener(IAppDownloadDepend iAppDownloadDepend) {
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AppDownloadDepend sEnabled:");
            sb.append(GlobalListenerAdaptor.sEnabled);
            Logger.globalDebug("AppGlobalListenerAdaptor", "addListener", StringBuilderCache.release(sb));
        }
        if (!GlobalListenerAdaptor.isEnabled(iAppDownloadDepend)) {
            return iAppDownloadDepend;
        }
        AppDownloadDependAdaptor appDownloadDependAdaptor = AppDownloadDependAdaptor.getInstance();
        appDownloadDependAdaptor.addListener(iAppDownloadDepend);
        return appDownloadDependAdaptor;
    }

    public static IAppDownloadInterceptor addListener(IAppDownloadInterceptor iAppDownloadInterceptor) {
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AppDownloadInterceptor sEnabled:");
            sb.append(GlobalListenerAdaptor.sEnabled);
            Logger.globalDebug("AppGlobalListenerAdaptor", "addListener", StringBuilderCache.release(sb));
        }
        if (!GlobalListenerAdaptor.isEnabled(iAppDownloadInterceptor)) {
            return iAppDownloadInterceptor;
        }
        AppDownloadInterceptorAdaptor appDownloadInterceptorAdaptor = AppDownloadInterceptorAdaptor.getInstance();
        appDownloadInterceptorAdaptor.addListener(iAppDownloadInterceptor);
        return appDownloadInterceptorAdaptor;
    }

    public static AhUtils.OnAhAttemptListener addListener(AhUtils.OnAhAttemptListener onAhAttemptListener) {
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AhUtils_OnAhAttemptListener sEnabled:");
            sb.append(GlobalListenerAdaptor.sEnabled);
            Logger.globalDebug("AppGlobalListenerAdaptor", "addListener", StringBuilderCache.release(sb));
        }
        if (!GlobalListenerAdaptor.isEnabled(onAhAttemptListener)) {
            return onAhAttemptListener;
        }
        OnAhAttemptListenerAdaptor onAhAttemptListenerAdaptor = OnAhAttemptListenerAdaptor.getInstance();
        onAhAttemptListenerAdaptor.addListener(onAhAttemptListener);
        return onAhAttemptListenerAdaptor;
    }

    public static IAppDownloadLaunchResumeListener addListener(IAppDownloadLaunchResumeListener iAppDownloadLaunchResumeListener) {
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AppDownloadLaunchResumeListener sEnabled:");
            sb.append(GlobalListenerAdaptor.sEnabled);
            Logger.globalDebug("AppGlobalListenerAdaptor", "addListener", StringBuilderCache.release(sb));
        }
        if (!GlobalListenerAdaptor.isEnabled(iAppDownloadLaunchResumeListener)) {
            return iAppDownloadLaunchResumeListener;
        }
        AppDownloadLaunchResumeListenerAdaptor appDownloadLaunchResumeListenerAdaptor = AppDownloadLaunchResumeListenerAdaptor.getInstance();
        appDownloadLaunchResumeListenerAdaptor.addListener(iAppDownloadLaunchResumeListener);
        return appDownloadLaunchResumeListenerAdaptor;
    }

    public static IAppDownloadEventHandler addListener(IAppDownloadEventHandler iAppDownloadEventHandler) {
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AppDownloadEventHandler sEnabled:");
            sb.append(GlobalListenerAdaptor.sEnabled);
            Logger.globalDebug("AppGlobalListenerAdaptor", "addListener", StringBuilderCache.release(sb));
        }
        if (!GlobalListenerAdaptor.isEnabled(iAppDownloadEventHandler)) {
            return iAppDownloadEventHandler;
        }
        AppDownloadEventHandlerAdaptor appDownloadEventHandlerAdaptor = AppDownloadEventHandlerAdaptor.getInstance();
        appDownloadEventHandlerAdaptor.addListener(iAppDownloadEventHandler);
        return appDownloadEventHandlerAdaptor;
    }

    public static IAppDownloadMonitorListener addListener(IAppDownloadMonitorListener iAppDownloadMonitorListener) {
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AppDownloadMonitorListener sEnabled:");
            sb.append(GlobalListenerAdaptor.sEnabled);
            Logger.globalDebug("AppGlobalListenerAdaptor", "addListener", StringBuilderCache.release(sb));
        }
        if (!GlobalListenerAdaptor.isEnabled(iAppDownloadMonitorListener)) {
            return iAppDownloadMonitorListener;
        }
        AppDownloadMonitorListenerAdaptor appDownloadMonitorListenerAdaptor = AppDownloadMonitorListenerAdaptor.getInstance();
        appDownloadMonitorListenerAdaptor.addListener(iAppDownloadMonitorListener);
        return appDownloadMonitorListenerAdaptor;
    }
}
