package com.ss.android.downloadlib.addownload;

import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.AdDownloadCompletedEventHandlerImpl;
import com.ss.android.downloadlib.DownloadComponentManager;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class InstallFinishThreadCheckHandler {
    public static final String TAG = "InstallFinishThreadCheckHandler";

    public static class SingleTonHolder {
        public static InstallFinishThreadCheckHandler instance = new InstallFinishThreadCheckHandler();
    }

    public InstallFinishThreadCheckHandler() {
    }

    public static InstallFinishThreadCheckHandler getInstance() {
        return SingleTonHolder.instance;
    }

    public class ListenInstallFinishRunnable implements Runnable {
        public CallbackRunnable _d_p;
        public final NativeDownloadModel nativeModel;

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    this.nativeModel.setIsListeningInstallFinish(true);
                    InstallFinishThreadCheckHandler.this.tryListenInstallFinishEvent(this.nativeModel);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.InstallFinishThreadCheckHandler$ListenInstallFinishRunnable", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            } finally {
                TTDownloaderLogger.INSTANCE.innerLogD(InstallFinishThreadCheckHandler.TAG, "tryListenInstallFinish", "轮询结束,将正在监听安装完成事件的状态置为false");
                this.nativeModel.setIsListeningInstallFinish(false);
            }
        }

        public ListenInstallFinishRunnable(NativeDownloadModel nativeDownloadModel) {
            this.nativeModel = nativeDownloadModel;
        }
    }

    public void tryListenInstallFinishEvent(NativeDownloadModel nativeDownloadModel) throws JSONException {
        realListenInstallFinishEvent(nativeDownloadModel, 15, 20000, new JSONObject());
    }

    public void tryListenInstallFinish(NativeDownloadModel nativeDownloadModel) {
        TTDownloaderLogger.INSTANCE.innerLogD(TAG, "tryListenInstallFinish", "开始通过轮询线程监听安装完成事件");
        DownloadComponentManager.getInstance().submitInstallFinishCheckCPUTask(new ListenInstallFinishRunnable(nativeDownloadModel));
    }

    private boolean realListenInstallFinishEvent(NativeDownloadModel nativeDownloadModel, int i, int i2, JSONObject jSONObject) throws JSONException {
        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("开始轮询检测,轮询时间间隔为");
        sb.append(i2);
        sb.append(",轮询次数为");
        sb.append(i);
        tTDownloaderLogger.innerLogD(str, "realListenInstallFinishEvent", StringBuilderCache.release(sb));
        long j = i2;
        SystemClock.sleep(j);
        while (i > 0) {
            if (ToolUtils.isInstalledApp(nativeDownloadModel)) {
                AdDownloadCompletedEventHandlerImpl.getInstance().onAppInstalled(nativeDownloadModel.getPackageName(), 2);
                ToolUtils.safePut(jSONObject, "install_finish_loop_count", Integer.valueOf(i));
                ToolUtils.safePut(jSONObject, "install_finish_check_loop_sum_time", Long.valueOf(System.currentTimeMillis() - nativeDownloadModel.getStartInstallFinishLoopTimeStamp()));
                TTDownloaderLogger tTDownloaderLogger2 = TTDownloaderLogger.INSTANCE;
                String str2 = TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("检测到安装成功，当前剩余的轮询次数为");
                sb2.append(i);
                tTDownloaderLogger2.innerLogD(str2, "realListenInstallFinishEvent", StringBuilderCache.release(sb2));
                return true;
            }
            i--;
            if (i == 0) {
                break;
            }
            SystemClock.sleep(j);
        }
        TTDownloaderLogger.INSTANCE.innerLogD(TAG, "realListenInstallFinishEvent", "轮询时间结束，依然没有检测到安装事件");
        return false;
    }
}
