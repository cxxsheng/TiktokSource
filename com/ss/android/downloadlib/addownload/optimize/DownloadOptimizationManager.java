package com.ss.android.downloadlib.addownload.optimize;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes35.dex */
public class DownloadOptimizationManager {
    public static volatile DownloadOptimizationManager mInstance;
    public ICleanSpaceResultListener mCleanResultListener;
    public long mLastClearSpaceTime;
    public ConcurrentHashMap<String, ICleanSpaceResultListener> mCleanSpaceResultMap = new ConcurrentHashMap<>();
    public HashMap<String, Integer> mRestartDownloadTaskMap = new HashMap<>();
    public List<String> mNoNeedCleanSpaceUrl = new CopyOnWriteArrayList();

    public long getLastClearSpaceTime() {
        return this.mLastClearSpaceTime;
    }

    public void updateLastClearSpaceTime() {
        this.mLastClearSpaceTime = System.currentTimeMillis();
    }

    public static DownloadOptimizationManager getInstance() {
        if (mInstance == null) {
            synchronized (DownloadOptimizationManager.class) {
                if (mInstance == null) {
                    mInstance = new DownloadOptimizationManager();
                }
            }
        }
        return mInstance;
    }

    public void addRestartTaskTimes(String str) {
        this.mRestartDownloadTaskMap.put(str, Integer.valueOf(getRestartTaskTimes(str) + 1));
    }

    public void removeCleanResultListener(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.mCleanSpaceResultMap.remove(str);
        }
    }

    public ICleanSpaceResultListener getCleanResultListener(String str) {
        if (!TextUtils.isEmpty(str)) {
            return this.mCleanSpaceResultMap.get(str);
        }
        return null;
    }

    public static void deleteDownloadFileWhenInstall(NativeDownloadModel nativeDownloadModel) {
        DownloadInfo downloadInfo;
        if (nativeDownloadModel == null || nativeDownloadModel.getId() <= 0 || (downloadInfo = Downloader.getInstance(GlobalInfo.getContext()).getDownloadInfo(nativeDownloadModel.getDownloadId())) == null) {
            return;
        }
        deleteFileWhenInstall(downloadInfo);
    }

    public int getRestartTaskTimes(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        if (this.mRestartDownloadTaskMap == null) {
            this.mRestartDownloadTaskMap = new HashMap<>();
        }
        if (!this.mRestartDownloadTaskMap.containsKey(str)) {
            return 0;
        }
        return this.mRestartDownloadTaskMap.get(str).intValue();
    }

    public boolean isDownloadTaskCanRestart(String str) {
        if (this.mRestartDownloadTaskMap == null || TextUtils.isEmpty(str) || !this.mRestartDownloadTaskMap.containsKey(str) || this.mRestartDownloadTaskMap.get(str).intValue() <= 1) {
            return false;
        }
        return true;
    }

    public static void deleteFileWhenInstall(DownloadInfo downloadInfo) {
        if (downloadInfo == null || DownloadSetting.obtain(downloadInfo.getId()).optInt("delete_file_after_install", 0) == 0) {
            return;
        }
        try {
            String targetFilePath = downloadInfo.getTargetFilePath();
            if (TextUtils.isEmpty(targetFilePath)) {
                return;
            }
            File file = new File(targetFilePath);
            if (file.isFile() && file.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.opt.DownloadOptimizationManager", "deleteFileWhenInstall", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void setCleanResultListener(String str, ICleanSpaceResultListener iCleanSpaceResultListener) {
        if (!TextUtils.isEmpty(str)) {
            this.mCleanSpaceResultMap.put(str, iCleanSpaceResultListener);
        }
    }
}
