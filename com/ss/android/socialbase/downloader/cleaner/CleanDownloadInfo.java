package com.ss.android.socialbase.downloader.cleaner;

import com.ss.android.socialbase.downloader.model.DownloadInfo;

/* loaded from: classes35.dex */
public class CleanDownloadInfo {
    public int mId;
    public String mMonitorScene;
    public String mName;
    public String mSavePath;
    public String mTempPath;
    public String mUrl;

    public CleanDownloadInfo() {
    }

    public int getId() {
        return this.mId;
    }

    public String getMonitorScene() {
        return this.mMonitorScene;
    }

    public String getName() {
        return this.mName;
    }

    public String getSavePath() {
        return this.mSavePath;
    }

    public String getTempPath() {
        return this.mTempPath;
    }

    public String getUrl() {
        return this.mUrl;
    }

    public void setId(int i) {
        this.mId = i;
    }

    public void setMonitorScene(String str) {
        this.mMonitorScene = str;
    }

    public void setName(String str) {
        this.mName = str;
    }

    public void setSavePath(String str) {
        this.mSavePath = str;
    }

    public void setTempPath(String str) {
        this.mTempPath = str;
    }

    public void setUrl(String str) {
        this.mUrl = str;
    }

    public CleanDownloadInfo(DownloadInfo downloadInfo) {
        this.mId = downloadInfo.getId();
        this.mSavePath = downloadInfo.getSavePath();
        this.mTempPath = downloadInfo.getTempPath();
        this.mName = downloadInfo.getName();
        this.mMonitorScene = downloadInfo.getMonitorScene();
        this.mUrl = downloadInfo.getUrl();
    }
}
