package com.ss.android.downloadlib.runtime.impl;

import android.content.Context;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadEventConfig;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.runtime.IAdDownloadActionProvider;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;

/* loaded from: classes35.dex */
public final class AdDownloadActionProviderImpl implements IAdDownloadActionProvider {
    public static final Companion Companion = new Companion();
    public final boolean inserted;

    public static final class Companion {
    }

    public AdDownloadActionProviderImpl() {
        boolean z;
        if (GlobalInfo.getDownloadActionFactory() != null) {
            z = true;
        } else {
            z = false;
        }
        this.inserted = z;
    }

    @Override // com.ss.android.download.api.runtime.IAdDownloadActionProvider
    public boolean openUrl(Context context, String str) {
        if (this.inserted) {
            IAdDownloadActionProvider downloadActionFactory = GlobalInfo.getDownloadActionFactory();
            if (downloadActionFactory == null) {
                return false;
            }
            return downloadActionFactory.openUrl(context, str);
        }
        TTDownloaderLogger.INSTANCE.innerLogE("AdDownloadActionProviderImpl", "openUrl", "未注入跳转能力,执行失败");
        return false;
    }

    @Override // com.ss.android.download.api.runtime.IAdDownloadActionProvider
    public void onItemStart(Context context, DownloadModel downloadModel, DownloadController downloadController) {
        if (this.inserted) {
            IAdDownloadActionProvider downloadActionFactory = GlobalInfo.getDownloadActionFactory();
            if (downloadActionFactory != null) {
                downloadActionFactory.onItemStart(context, downloadModel, downloadController);
                return;
            }
            return;
        }
        TTDownloaderLogger.INSTANCE.innerLogE("AdDownloadActionProviderImpl", "onItemStart", "未注入跳转能力,执行失败");
    }

    @Override // com.ss.android.download.api.runtime.IAdDownloadActionProvider
    public void onItemClick(Context context, DownloadModel downloadModel, DownloadController downloadController, DownloadEventConfig downloadEventConfig) {
        if (this.inserted) {
            IAdDownloadActionProvider downloadActionFactory = GlobalInfo.getDownloadActionFactory();
            if (downloadActionFactory != null) {
                downloadActionFactory.onItemClick(context, downloadModel, downloadController, downloadEventConfig);
                return;
            }
            return;
        }
        TTDownloaderLogger.INSTANCE.innerLogE("AdDownloadActionProviderImpl", "onItemClick", "未注入跳转能力,执行失败");
    }

    @Override // com.ss.android.download.api.runtime.IAdDownloadActionProvider
    public void onJumpManagementPage(Context context, DownloadModel downloadModel, DownloadController downloadController, DownloadEventConfig downloadEventConfig) {
        if (this.inserted) {
            IAdDownloadActionProvider downloadActionFactory = GlobalInfo.getDownloadActionFactory();
            if (downloadActionFactory != null) {
                downloadActionFactory.onJumpManagementPage(context, downloadModel, downloadController, downloadEventConfig);
                return;
            }
            return;
        }
        TTDownloaderLogger.INSTANCE.innerLogE("AdDownloadActionProviderImpl", "onJumpManagementPage", "未注入跳转能力,执行失败");
    }

    @Override // com.ss.android.download.api.runtime.IAdDownloadActionProvider
    public void onDelayCheckOpenAppState(Context context, DownloadModel downloadModel, DownloadController downloadController, DownloadEventConfig downloadEventConfig, String str, String str2) {
        if (this.inserted) {
            IAdDownloadActionProvider downloadActionFactory = GlobalInfo.getDownloadActionFactory();
            if (downloadActionFactory != null) {
                downloadActionFactory.onDelayCheckOpenAppState(context, downloadModel, downloadController, downloadEventConfig, str, str2);
                return;
            }
            return;
        }
        TTDownloaderLogger.INSTANCE.innerLogE("AdDownloadActionProviderImpl", "onDelayCheckOpenAppState", "未注入跳转能力,执行失败");
    }

    @Override // com.ss.android.download.api.runtime.IAdDownloadActionProvider
    public void onOpenApp(Context context, DownloadModel downloadModel, DownloadController downloadController, DownloadEventConfig downloadEventConfig, String str, String str2) {
        if (this.inserted) {
            IAdDownloadActionProvider downloadActionFactory = GlobalInfo.getDownloadActionFactory();
            if (downloadActionFactory != null) {
                downloadActionFactory.onOpenApp(context, downloadModel, downloadController, downloadEventConfig, str, str2);
                return;
            }
            return;
        }
        TTDownloaderLogger.INSTANCE.innerLogE("AdDownloadActionProviderImpl", "onOpenApp", "未注入跳转能力,执行失败");
    }
}
