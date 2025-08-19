package com.ss.android.downloadlib.addownload.pause;

import android.content.Context;
import android.text.TextUtils;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes35.dex */
public class PauseInterceptorManager {
    public static PauseInterceptorManager sInstance;
    public List<IPauseInterceptor> mPauseInterceptorList;

    public static PauseInterceptorManager getInstance() {
        if (sInstance == null) {
            synchronized (PauseInterceptorManager.class) {
                if (sInstance == null) {
                    sInstance = new PauseInterceptorManager();
                }
            }
        }
        return sInstance;
    }

    public PauseInterceptorManager() {
        ArrayList arrayList = new ArrayList();
        this.mPauseInterceptorList = arrayList;
        arrayList.add(new MistakeClickInterceptor());
        this.mPauseInterceptorList.add(new ReserveWifiInterceptor());
        this.mPauseInterceptorList.add(new DownloadPercentInterceptor());
        this.mPauseInterceptorList.add(new ApkSizeInterceptor());
    }

    public void handlePause(NativeDownloadModel nativeDownloadModel, int i, IPauseCallback iPauseCallback, boolean z, Context context) {
        DownloadInfo downloadInfo;
        List<IPauseInterceptor> list = this.mPauseInterceptorList;
        if (list != null && list.size() != 0 && nativeDownloadModel != null && nativeDownloadModel.getActionManually() != 0) {
            boolean z2 = true;
            if (nativeDownloadModel.isEnableDownloadHandlerTaskKey() && !TextUtils.isEmpty(nativeDownloadModel.getDownloadHandlerTaskKey())) {
                downloadInfo = TTDownloader.inst(GlobalInfo.getContext()).getDownloadInfo(nativeDownloadModel.getDownloadHandlerTaskKey(), null, true);
            } else {
                downloadInfo = TTDownloader.inst(GlobalInfo.getContext()).getDownloadInfo(nativeDownloadModel.getDownloadUrl());
            }
            if ((downloadInfo != null || (downloadInfo = Downloader.getInstance(GlobalInfo.getContext()).getDownloadInfo(nativeDownloadModel.getDownloadId())) != null) && "application/vnd.android.package-archive".equals(downloadInfo.getMimeType())) {
                if (nativeDownloadModel.getActionManually() == 0) {
                    return;
                }
                if (DownloadSetting.obtain(nativeDownloadModel.getDownloadId()).optInt("pause_optimise_switch", 0) != 1) {
                    z2 = false;
                }
                for (IPauseInterceptor iPauseInterceptor : this.mPauseInterceptorList) {
                    if (z2 || (iPauseInterceptor instanceof ReserveWifiInterceptor)) {
                        if (!(iPauseInterceptor instanceof DownloadPercentInterceptor) || nativeDownloadModel.getModel() == null || !nativeDownloadModel.getModel().isFromDownloadManagement()) {
                            if (iPauseInterceptor.interceptor(nativeDownloadModel, i, iPauseCallback, z, context, downloadInfo)) {
                                return;
                            }
                        }
                    }
                }
                iPauseCallback.pause(nativeDownloadModel);
                return;
            }
            iPauseCallback.pause(nativeDownloadModel);
            return;
        }
        iPauseCallback.pause(nativeDownloadModel);
    }
}
