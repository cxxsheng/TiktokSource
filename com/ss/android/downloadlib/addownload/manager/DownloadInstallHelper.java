package com.ss.android.downloadlib.addownload.manager;

import com.ss.android.downloadlib.addownload.model.DownloadInstallInfo;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadAsyncTask;
import java.util.List;

/* loaded from: classes26.dex */
public class DownloadInstallHelper extends PthreadAsyncTask<Void, Void, Void> {
    public DownloadInstallCallback mCallback;
    public List<DownloadInstallInfo> mQueryList;

    public interface DownloadInstallCallback {
        void onInstallQueryComplete(List<DownloadInstallInfo> list);
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(Void r3) {
        DownloadInstallCallback downloadInstallCallback = this.mCallback;
        if (downloadInstallCallback != null) {
            downloadInstallCallback.onInstallQueryComplete(this.mQueryList);
        }
    }

    @Override // android.os.AsyncTask
    public Void doInBackground(Void... voidArr) {
        List<DownloadInstallInfo> list = this.mQueryList;
        if (list == null) {
            return null;
        }
        for (DownloadInstallInfo downloadInstallInfo : list) {
            downloadInstallInfo.setInstallStatus(ToolUtils.getInstalledAppStatus(downloadInstallInfo.getAppPackageName(), downloadInstallInfo.getVersionCode(), downloadInstallInfo.getVersionName()));
        }
        return null;
    }

    public DownloadInstallHelper(List<DownloadInstallInfo> list, DownloadInstallCallback downloadInstallCallback) {
        this.mQueryList = list;
        this.mCallback = downloadInstallCallback;
    }
}
