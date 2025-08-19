package com.bytedance.minigame.nativegame.downloader;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class UcDownloadTask {
    public final String fileName;
    public final boolean force;
    public final String md5;
    public final String saveDir;
    public final long totalSize;
    public final String url;

    private Object[] getObjects() {
        return new Object[]{this.url, this.saveDir, this.fileName, Boolean.valueOf(this.force), Long.valueOf(this.totalSize), this.md5};
    }

    public final UcDownloadTask copy(String url, String saveDir, String fileName, boolean z, long j, String md5) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(saveDir, "saveDir");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(md5, "md5");
        return new UcDownloadTask(url, saveDir, fileName, z, j, md5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UcDownloadTask) {
            return CheckNpe.checkEqual(((UcDownloadTask) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("UcDownloadTask:%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final String getFileName() {
        return this.fileName;
    }

    public final boolean getForce() {
        return this.force;
    }

    public final String getMd5() {
        return this.md5;
    }

    public final String getSaveDir() {
        return this.saveDir;
    }

    public final long getTotalSize() {
        return this.totalSize;
    }

    public final String getUrl() {
        return this.url;
    }

    public UcDownloadTask(String url, String saveDir, String fileName, boolean z, long j, String md5) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(saveDir, "saveDir");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(md5, "md5");
        this.url = url;
        this.saveDir = saveDir;
        this.fileName = fileName;
        this.force = z;
        this.totalSize = j;
        this.md5 = md5;
    }
}
