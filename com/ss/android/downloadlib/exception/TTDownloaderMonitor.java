package com.ss.android.downloadlib.exception;

import android.text.TextUtils;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.inner.ITTDownloaderMonitor;
import com.ss.android.download.api.runtime.IAdHostUIProvider;
import com.ss.android.download.api.runtime.IAdSDKSettingsProvider;
import com.ss.android.download.api.runtime.IAdUserInfoProvider;
import com.ss.android.downloadlib.DownloadDispatcher;
import com.ss.android.downloadlib.addownload.DownloadAdRuntimeProvider;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.socialbase.appdownloader.util.SecurityUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class TTDownloaderMonitor implements ITTDownloaderMonitor {
    public static final String TAG = "TTDownloaderMonitor";

    public static class SingleTonHolder {
        public static TTDownloaderMonitor INSTANCE = new TTDownloaderMonitor();
    }

    /* loaded from: classes13.dex */
    public interface Status {
    }

    public static TTDownloaderMonitor inst() {
        return SingleTonHolder.INSTANCE;
    }

    private boolean disableMonitor() {
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        if (iAdSDKSettingsProvider == null || iAdSDKSettingsProvider.getTTDownloaderAdSettings().optInt("enable_monitor", 1) != 1) {
            return true;
        }
        return false;
    }

    private boolean enableMonitorToast() {
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        if (iAdSDKSettingsProvider != null && iAdSDKSettingsProvider.getTTDownloaderAdSettings().optInt("enable_monitor_toast", 1) == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.download.api.inner.ITTDownloaderMonitor
    public void monitorDataError(String str) {
        monitorDataError(true, true, str);
    }

    @Override // com.ss.android.download.api.inner.ITTDownloaderMonitor
    public void monitorPathError(String str) throws JSONException {
        monitorPathError(true, true, str);
    }

    private void debugCrash(Throwable th) {
        if (!SecurityUtils.isDebug(GlobalInfo.getContext())) {
        } else {
            throw new MonitorException(th);
        }
    }

    public static String printStackTrace(Throwable th) {
        try {
            return Log.getStackTraceString(th);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.exc8.TTDownloaderMonitor", "printStackTrace", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    private void localTestToast(final String str) {
        String channel;
        final IAdHostUIProvider iAdHostUIProvider = (IAdHostUIProvider) DownloadAdRuntimeProvider.getInnerService(IAdHostUIProvider.class);
        IAdUserInfoProvider iAdUserInfoProvider = (IAdUserInfoProvider) DownloadAdRuntimeProvider.getInnerService(IAdUserInfoProvider.class);
        if (iAdUserInfoProvider != null && iAdUserInfoProvider.getAppUserInfo() != null) {
            channel = iAdUserInfoProvider.getAppUserInfo().getChannel();
        } else {
            channel = "";
        }
        if (enableMonitorToast() && "local_test".equals(channel)) {
            DownloadDispatcher.getInstance().getMainHandler().post(new Runnable() { // from class: com.ss.android.downloadlib.exception.TTDownloaderMonitor.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    IAdHostUIProvider iAdHostUIProvider2 = iAdHostUIProvider;
                    if (iAdHostUIProvider2 != null) {
                        iAdHostUIProvider2.showToast(6, GlobalInfo.getContext(), null, str, null, 0);
                    }
                }
            });
        }
    }

    @Override // com.ss.android.download.api.inner.ITTDownloaderMonitor
    public void monitorDataError(boolean z, String str) {
        monitorDataError(z, true, str);
    }

    @Override // com.ss.android.download.api.inner.ITTDownloaderMonitor
    public void monitorPathError(boolean z, String str) throws JSONException {
        monitorPathError(z, true, str);
    }

    @Override // com.ss.android.download.api.inner.ITTDownloaderMonitor
    public void monitorException(Throwable th, String str) {
        monitorException(true, true, th, str);
    }

    @Override // com.ss.android.download.api.inner.ITTDownloaderMonitor
    public void monitorException(boolean z, Throwable th, String str) {
        monitorException(z, true, th, str);
    }

    @Override // com.ss.android.download.api.inner.ITTDownloaderMonitor
    public void monitorDataError(boolean z, boolean z2, String str) {
        if (disableMonitor()) {
            return;
        }
        if (z) {
            debugCrash(new RuntimeException(str));
        }
        if (z2) {
            localTestToast(str);
        }
        JSONObject jSONObject = new JSONObject();
        ToolUtils.safePut(jSONObject, "msg", str);
        ToolUtils.safePut(jSONObject, "stack", printStackTrace(new Throwable()));
        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
        String str2 = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("检测到数据异常:");
        sb.append(jSONObject);
        tTDownloaderLogger.innerAlogE(str2, "monitorDataError", StringBuilderCache.release(sb));
        GlobalInfo.getDownloaderMonitor().monitorStatusRate("service_ttdownloader", 2, jSONObject);
    }

    @Override // com.ss.android.download.api.inner.ITTDownloaderMonitor
    public void monitorPathError(boolean z, boolean z2, String str) throws JSONException {
        if (disableMonitor()) {
            return;
        }
        if (z) {
            debugCrash(new RuntimeException(str));
        }
        if (z2) {
            localTestToast(str);
        }
        JSONObject jSONObject = new JSONObject();
        ToolUtils.safePut(jSONObject, "msg", str);
        ToolUtils.safePut(jSONObject, "stack", printStackTrace(new Throwable()));
        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
        String str2 = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("检测到路径异常:");
        sb.append(jSONObject);
        tTDownloaderLogger.innerAlogE(str2, "monitorPathError", StringBuilderCache.release(sb));
        GlobalInfo.getDownloaderMonitor().monitorStatusRate("service_ttdownloader", 3, jSONObject);
    }

    @Override // com.ss.android.download.api.inner.ITTDownloaderMonitor
    public void monitorException(boolean z, boolean z2, Throwable th, String str) throws JSONException {
        if (disableMonitor()) {
            return;
        }
        if (th == null) {
            th = new Throwable();
        }
        if (z) {
            debugCrash(th);
        }
        if (z2) {
            localTestToast(str);
        }
        JSONObject jSONObject = new JSONObject();
        if (TextUtils.isEmpty(str)) {
            str = th.getMessage();
        }
        ToolUtils.safePut(jSONObject, "msg", str);
        ToolUtils.safePut(jSONObject, "stack", Log.getStackTraceString(th));
        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
        String str2 = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("检测到异常:");
        sb.append(jSONObject);
        tTDownloaderLogger.innerAlogE(str2, "monitorException", StringBuilderCache.release(sb));
        GlobalInfo.getDownloaderMonitor().monitorStatusRate("service_ttdownloader", 1, jSONObject);
    }
}
