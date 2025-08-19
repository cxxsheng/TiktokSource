package com.ss.android.socialbase.downloader.notification;

import android.app.Notification;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes35.dex */
public abstract class AbsNotificationItem {
    public AtomicInteger clickInstallTimes = new AtomicInteger(0);
    public long curBytes;
    public String description;
    public long firstShowTime;
    public int id;
    public Notification notification;
    public boolean ongoing;
    public int status;
    public String title;
    public long totalBytes;

    public abstract void updateNotification(BaseException baseException, boolean z);

    public long getCurBytes() {
        return this.curBytes;
    }

    public String getDescription() {
        return this.description;
    }

    public int getId() {
        return this.id;
    }

    public Notification getNotification() {
        return this.notification;
    }

    public int getStatus() {
        return this.status;
    }

    public String getTitle() {
        return this.title;
    }

    public long getTotalBytes() {
        return this.totalBytes;
    }

    public boolean isOngoing() {
        return this.ongoing;
    }

    public int getClickInstallTimes() {
        return this.clickInstallTimes.get();
    }

    public void recordClickInstall() {
        this.clickInstallTimes.incrementAndGet();
    }

    public void cancel() {
        if (this.id == 0) {
            return;
        }
        DownloadNotificationManager.getInstance().cancel(this.id);
    }

    public long getFirstShowTime() {
        if (this.firstShowTime == 0) {
            this.firstShowTime = System.currentTimeMillis();
        }
        return this.firstShowTime;
    }

    public void setCurBytes(long j) {
        this.curBytes = j;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setId(int i) {
        this.id = i;
    }

    public void setOngoing(boolean z) {
        this.ongoing = z;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setTotalBytes(long j) {
        this.totalBytes = j;
    }

    public void updateNotificationItem(DownloadInfo downloadInfo) {
        if (downloadInfo == null) {
            return;
        }
        this.id = downloadInfo.getId();
        this.title = downloadInfo.getTitle();
    }

    public void notify(Notification notification) {
        if (this.id != 0 && notification != null) {
            DownloadNotificationManager.getInstance().notifyByService(this.id, this.status, notification);
        }
    }

    public AbsNotificationItem(int i, String str) {
        this.id = i;
        this.title = str;
    }

    public void refreshProgress(long j, long j2) {
        this.curBytes = j;
        this.totalBytes = j2;
        this.status = 4;
        updateNotification(null, false);
    }

    public void refreshStatus(int i, BaseException baseException, boolean z) {
        refreshStatus(i, baseException, z, false);
    }

    public void refreshStatus(int i, BaseException baseException, boolean z, boolean z2) {
        if (!z2 && this.status == i) {
            return;
        }
        this.status = i;
        updateNotification(baseException, z);
    }
}
