package com.ss.android.ugc.aweme.services.download;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes44.dex */
public final class DownloadMonitorData {
    public final int activityVideoType;
    public long downloadStartTime = -1;
    public final boolean isPic;
    public final boolean isPreDownload;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.isPic), Boolean.valueOf(this.isPreDownload), Integer.valueOf(this.activityVideoType)};
    }

    public final DownloadMonitorData copy(boolean z, boolean z2, int i) {
        return new DownloadMonitorData(z, z2, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DownloadMonitorData) {
            return CheckNpe.checkEqual(((DownloadMonitorData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("DownloadMonitorData:%s,%s,%s", getObjects());
    }

    public final int getActivityVideoType() {
        return this.activityVideoType;
    }

    public final long getDownloadStartTime() {
        return this.downloadStartTime;
    }

    public final boolean isPic() {
        return this.isPic;
    }

    public final boolean isPreDownload() {
        return this.isPreDownload;
    }

    public final void setDownloadStartTime(long j) {
        this.downloadStartTime = j;
    }

    public DownloadMonitorData(boolean z, boolean z2, int i) {
        this.isPic = z;
        this.isPreDownload = z2;
        this.activityVideoType = i;
    }
}
