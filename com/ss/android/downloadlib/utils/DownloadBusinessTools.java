package com.ss.android.downloadlib.utils;

import android.text.TextUtils;
import com.ss.android.download.api.runtime.IAdSDKSettingsProvider;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.downloadlib.addownload.DownloadAdRuntimeProvider;
import com.ss.android.downloadlib.addownload.DownloadInsideHelper;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.socialbase.downloader.model.DownloadInfo;

/* loaded from: classes35.dex */
public final class DownloadBusinessTools {
    public static final String TAG = "DownloadBusinessTools";

    public static class SingleTonHolder {
        public static DownloadBusinessTools instance = new DownloadBusinessTools();
    }

    public DownloadBusinessTools() {
    }

    public static DownloadBusinessTools getInstance() {
        return SingleTonHolder.instance;
    }

    private String getNameFromExistedNativeDownloadModel(NativeDownloadModel nativeDownloadModel) {
        boolean z;
        if (!TextUtils.isEmpty(nativeDownloadModel.getModel().getFileName())) {
            return nativeDownloadModel.getModel().getFileName();
        }
        if (DownloadInsideHelper.getAntihijackErrorCode(nativeDownloadModel) == 0) {
            z = true;
        } else {
            z = false;
        }
        String mimeType = nativeDownloadModel.getModel().getMimeType();
        if (TextUtils.isEmpty(mimeType)) {
            mimeType = "application/vnd.android.package-archive";
        }
        return DownloadInsideHelper.createTTDownloaderFileName(nativeDownloadModel, mimeType, z);
    }

    public String getDownloadTaskName(String str, long j) {
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        if (iAdSDKSettingsProvider != null && iAdSDKSettingsProvider.getTTDownloaderAdSettings().optInt("enable_anr_opt_for_getting_name_from_download_info_for_game_union", 0) == 1) {
            TTDownloaderLogger.INSTANCE.innerLogD(TAG, "getDownloadTaskName", "命中ANR修复逻辑，由上层库完成name的获取，不依赖底层库接口");
            NativeDownloadModel nativeModelByUrl = ModelManager.getInstance().getNativeModelByUrl(str);
            if (nativeModelByUrl != null) {
                return getNameFromExistedNativeDownloadModel(nativeModelByUrl);
            }
            NativeDownloadModel nativeDownloadModel = ModelManager.getInstance().getNativeDownloadModel(j);
            if (nativeDownloadModel == null) {
                return null;
            }
            return getNameFromExistedNativeDownloadModel(nativeDownloadModel);
        }
        TTDownloaderLogger.INSTANCE.innerLogD(TAG, "getDownloadTaskName", "未命中修复逻辑，通过底层库接口实现name的获取");
        DownloadInfo downloadInfo = TTDownloader.inst(GlobalInfo.getContext()).getDownloadInfo(str);
        if (downloadInfo == null || TextUtils.isEmpty(downloadInfo.getName())) {
            return null;
        }
        return downloadInfo.getName();
    }
}
