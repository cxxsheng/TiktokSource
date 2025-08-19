package com.ss.android.socialbase.downloader.depend;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.downloader.IReserveWifiStatusListener;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.monitor.InnerEventListener;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes35.dex */
public class GlobalListenerAdaptor {
    public static AtomicBoolean sRunSetter = new AtomicBoolean(false);
    public static volatile boolean sEnabled = false;

    public static boolean isEnabled(Object obj) {
        sRunSetter.compareAndSet(false, true);
        if (!sEnabled || obj == null) {
            return false;
        }
        return true;
    }

    public static INotificationClickCallback addListener(INotificationClickCallback iNotificationClickCallback) {
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("NotificationClickCallback sEnabled:");
            sb.append(sEnabled);
            Logger.globalDebug("GlobalListenerAdaptor", "addListener", StringBuilderCache.release(sb));
        }
        if (!isEnabled(iNotificationClickCallback)) {
            return iNotificationClickCallback;
        }
        NotificationClickCallbackAdaptor notificationClickCallbackAdaptor = NotificationClickCallbackAdaptor.getInstance();
        notificationClickCallbackAdaptor.addListener(iNotificationClickCallback);
        return notificationClickCallbackAdaptor;
    }

    public static IOpenInstallerListener addListener(IOpenInstallerListener iOpenInstallerListener) {
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("OpenInstallerListener sEnabled:");
            sb.append(sEnabled);
            Logger.globalDebug("GlobalListenerAdaptor", "addListener", StringBuilderCache.release(sb));
        }
        if (!isEnabled(iOpenInstallerListener)) {
            return iOpenInstallerListener;
        }
        OpenInstallerListenerAdaptor openInstallerListenerAdaptor = OpenInstallerListenerAdaptor.getInstance();
        openInstallerListenerAdaptor.addListener(iOpenInstallerListener);
        return openInstallerListenerAdaptor;
    }

    public static void setEnabled(boolean z) {
        if (sRunSetter.compareAndSet(false, true)) {
            if (Logger.debug()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("First Run:");
                sb.append(z);
                Logger.globalDebug("GlobalListenerAdaptor", "setEnabled", StringBuilderCache.release(sb));
            }
            sEnabled = z;
            return;
        }
        if (Logger.debug()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Run:");
            sb2.append(z);
            Logger.globalDebug("GlobalListenerAdaptor", "setEnabled", StringBuilderCache.release(sb2));
        }
    }

    public static IReserveWifiStatusListener addListener(IReserveWifiStatusListener iReserveWifiStatusListener) {
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ReserveWifiStatusListener sEnabled:");
            sb.append(sEnabled);
            Logger.globalDebug("GlobalListenerAdaptor", "addListener", StringBuilderCache.release(sb));
        }
        if (!isEnabled(iReserveWifiStatusListener)) {
            return iReserveWifiStatusListener;
        }
        ReserveWifiStatusListenerAdaptor reserveWifiStatusListenerAdaptor = ReserveWifiStatusListenerAdaptor.getInstance();
        reserveWifiStatusListenerAdaptor.addListener(iReserveWifiStatusListener);
        return reserveWifiStatusListenerAdaptor;
    }

    public static InnerEventListener addListener(InnerEventListener innerEventListener) {
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("InnerEventListener sEnabled:");
            sb.append(sEnabled);
            Logger.globalDebug("GlobalListenerAdaptor", "addListener", StringBuilderCache.release(sb));
        }
        if (!isEnabled(innerEventListener)) {
            return innerEventListener;
        }
        InnerEventListenerAdaptor innerEventListenerAdaptor = InnerEventListenerAdaptor.getInstance();
        innerEventListenerAdaptor.addEventListener(innerEventListener);
        return innerEventListenerAdaptor;
    }

    public static IDownloadInterceptor addListener(IDownloadInterceptor iDownloadInterceptor) {
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DownloadInterceptor sEnabled:");
            sb.append(sEnabled);
            Logger.globalDebug("GlobalListenerAdaptor", "addListener", StringBuilderCache.release(sb));
        }
        if (!isEnabled(iDownloadInterceptor)) {
            return iDownloadInterceptor;
        }
        DownloadInterceptorAdaptor downloadInterceptorAdaptor = DownloadInterceptorAdaptor.getInstance();
        downloadInterceptorAdaptor.addListener(iDownloadInterceptor);
        return downloadInterceptorAdaptor;
    }
}
