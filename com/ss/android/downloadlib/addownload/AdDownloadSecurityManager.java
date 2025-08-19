package com.ss.android.downloadlib.addownload;

import android.content.Context;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.runtime.IAdHostUIProvider;
import com.ss.android.download.api.runtime.IAdSDKSettingsProvider;
import com.ss.android.downloadlib.DownloadDispatcher;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.file.DownloadFile;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes35.dex */
public class AdDownloadSecurityManager {
    public static volatile AdDownloadSecurityManager sInstance;
    public Handler mMainHandler;

    public static AdDownloadSecurityManager inst() {
        if (sInstance == null) {
            synchronized (AdDownloadSecurityManager.class) {
                if (sInstance == null) {
                    sInstance = new AdDownloadSecurityManager();
                }
            }
        }
        return sInstance;
    }

    public boolean isEnableInvalidateDownloadFile() {
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        if (iAdSDKSettingsProvider == null || iAdSDKSettingsProvider.getTTDownloaderAdSettings().optInt("forbid_invalidte_download_file_install", 0) != 1) {
            return false;
        }
        return true;
    }

    public void dealInvalidateDownloadFile(Context context, DownloadInfo downloadInfo) {
        if (!isEnableInvalidateDownloadFile() || downloadInfo == null) {
            return;
        }
        try {
            DownloadFile downloadFile = new DownloadFile(downloadInfo.getSavePath(), downloadInfo.getName());
            if (downloadFile.exists()) {
                downloadFile.delete();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.AdDownloadSecurityManager", "dealInvalidateDownloadFile", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (this.mMainHandler == null) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "AdDownloadSecurityManager_dealInvalidateDownloadFile_mMainHandler");
            this.mMainHandler = transmitHandler;
        }
        final String url = downloadInfo.getUrl();
        Downloader.getInstance(context).clearDownloadData(downloadInfo.getId());
        final IAdHostUIProvider iAdHostUIProvider = (IAdHostUIProvider) DownloadAdRuntimeProvider.getInnerService(IAdHostUIProvider.class);
        this.mMainHandler.post(new Runnable() { // from class: com.ss.android.downloadlib.addownload.AdDownloadSecurityManager.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                IAdHostUIProvider iAdHostUIProvider2 = iAdHostUIProvider;
                if (iAdHostUIProvider2 != null) {
                    iAdHostUIProvider2.showToast(3, GlobalInfo.getContext(), null, "下载失败，请重试！", null, 0);
                }
                CommonDownloadHandler commonDownloadHandler = DownloadDispatcher.getInstance().getCommonDownloadHandler(url);
                if (commonDownloadHandler != null) {
                    commonDownloadHandler.resetDownloadStatus();
                }
            }
        });
    }
}
