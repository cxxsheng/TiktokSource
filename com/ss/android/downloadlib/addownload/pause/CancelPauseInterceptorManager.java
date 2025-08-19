package com.ss.android.downloadlib.addownload.pause;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.addownload.dialog.IDeleteBtnListener;
import com.ss.android.downloadlib.utils.DownloadSettingUtils;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes35.dex */
public class CancelPauseInterceptorManager {
    public static final String TAG = "CancelPauseInterceptorManager";
    public static CancelPauseInterceptorManager sInstance;
    public IDeleteBtnListener iDeleteBtnListener;
    public List<IPauseInterceptor> mCancelPauseInterceptorList;
    public int pauseOptimiseCount;

    public IDeleteBtnListener getDeleteBtnListener() {
        return this.iDeleteBtnListener;
    }

    public int getPauseOptimiseCount() {
        return this.pauseOptimiseCount;
    }

    public static CancelPauseInterceptorManager getInstance() {
        if (sInstance == null) {
            synchronized (PauseInterceptorManager.class) {
                if (sInstance == null) {
                    sInstance = new CancelPauseInterceptorManager();
                }
            }
        }
        return sInstance;
    }

    public CancelPauseInterceptorManager() {
        ArrayList arrayList = new ArrayList();
        this.mCancelPauseInterceptorList = arrayList;
        arrayList.add(new MistakeClickInterceptor());
        this.mCancelPauseInterceptorList.add(new CancelReverseWifiInterceptor());
        this.mCancelPauseInterceptorList.add(new CancelApkSizeInterceptor());
        this.mCancelPauseInterceptorList.add(new CancelDownloadPercentInterceptor());
    }

    public void setPauseOptimiseCount(int i) {
        this.pauseOptimiseCount = i;
    }

    private DownloadInfo innerGetDownloadInfo(NativeDownloadModel nativeDownloadModel) {
        DownloadInfo downloadInfo;
        if (nativeDownloadModel == null) {
            return null;
        }
        if (nativeDownloadModel.isEnableDownloadHandlerTaskKey() && !TextUtils.isEmpty(nativeDownloadModel.getDownloadHandlerTaskKey())) {
            downloadInfo = TTDownloader.inst(GlobalInfo.getContext()).getDownloadInfo(nativeDownloadModel.getDownloadHandlerTaskKey(), null, true);
        } else {
            downloadInfo = TTDownloader.inst(GlobalInfo.getContext()).getDownloadInfo(nativeDownloadModel.getDownloadUrl());
        }
        if (downloadInfo == null) {
            return Downloader.getInstance(GlobalInfo.getContext()).getDownloadInfo(nativeDownloadModel.getDownloadId());
        }
        return downloadInfo;
    }

    public void handlePauseWithCancel(NativeDownloadModel nativeDownloadModel, int i, IPauseCallback iPauseCallback, IDeleteBtnListener iDeleteBtnListener, boolean z, Context context) {
        IPauseInterceptor next;
        List<IPauseInterceptor> list;
        if (nativeDownloadModel == null || (list = this.mCancelPauseInterceptorList) == null || list.size() == 0 || nativeDownloadModel.getActionManually() == 0) {
            iPauseCallback.pause(nativeDownloadModel);
        }
        DownloadInfo downloadInfoInnerGetDownloadInfo = innerGetDownloadInfo(nativeDownloadModel);
        if (downloadInfoInnerGetDownloadInfo != null && "application/vnd.android.package-archive".equals(downloadInfoInnerGetDownloadInfo.getMimeType()) && !nativeDownloadModel.isDisableShowDialog() && !DownloadSettingUtils.whetherDisableInGameLive(nativeDownloadModel)) {
            if (iDeleteBtnListener != null) {
                this.iDeleteBtnListener = iDeleteBtnListener;
            }
            if (nativeDownloadModel.getActionManually() == 0) {
                return;
            }
            int hasShowPauseOptimiseDialogCount = nativeDownloadModel.getHasShowPauseOptimiseDialogCount();
            if (hasShowPauseOptimiseDialogCount < getPauseOptimiseCount()) {
                TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
                String str = TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("已展示暂停挽留弹窗的次数未达上限,目前的次数为:");
                sb.append(hasShowPauseOptimiseDialogCount);
                tTDownloaderLogger.innerLogD(str, "handlePauseWithCancel", StringBuilderCache.release(sb));
                Iterator<IPauseInterceptor> it = this.mCancelPauseInterceptorList.iterator();
                do {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((next instanceof CancelReverseWifiInterceptor) || (next instanceof CancelApkSizeInterceptor) || (next instanceof CancelPauseInterceptorManager)) && nativeDownloadModel.getModel().isFromDownloadManagement()) {
                            TTDownloaderLogger.INSTANCE.innerLogD(TAG, "handlePauseWithCancel", "来自下载管理页面,不展示暂停挽留弹窗");
                        }
                    }
                } while (!next.interceptor(nativeDownloadModel, i, iPauseCallback, z, context, downloadInfoInnerGetDownloadInfo));
                return;
            }
            iPauseCallback.pause(nativeDownloadModel);
            return;
        }
        iPauseCallback.pause(nativeDownloadModel);
    }
}
