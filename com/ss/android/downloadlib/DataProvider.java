package com.ss.android.downloadlib;

import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes35.dex */
public class DataProvider {

    public static class SingleTonHolder {
        public static DataProvider INSTANCE = new DataProvider();
    }

    public DataProvider() {
    }

    public static DataProvider getInstance() {
        return SingleTonHolder.INSTANCE;
    }

    public List<NativeDownloadModel> getRecentUnInstalledModels(int i) {
        DownloadInfo downloadInfo;
        ArrayList arrayList = new ArrayList();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (i <= 0) {
            return arrayList;
        }
        ModelManager.getInstance().init();
        for (NativeDownloadModel nativeDownloadModel : ModelManager.getInstance().getAllNativeModels().values()) {
            if (nativeDownloadModel.isAd() && !ToolUtils.isInstalledApp(nativeDownloadModel) && nativeDownloadModel.getInstallScene() != 4 && nativeDownloadModel.getDownloadStatus() == 2 && jCurrentTimeMillis - nativeDownloadModel.getTimeStamp() <= 86400000 * i && (downloadInfo = Downloader.getInstance(GlobalInfo.getContext()).getDownloadInfo(nativeDownloadModel.getDownloadId())) != null && DownloadUtils.isFileDownloaded(downloadInfo, false, downloadInfo.getMd5())) {
                arrayList.add(nativeDownloadModel);
            }
        }
        return arrayList;
    }
}
