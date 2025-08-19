package com.bytedance.minigame.nativegame.download;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class FileInfo {
    public final String downloadUrl;
    public boolean hasDownLoad;
    public long hasDownLoadSize;
    public final String md5;
    public final String saveFileName;
    public final String savePathDir;

    private Object[] getObjects() {
        return new Object[]{this.downloadUrl, this.md5, this.savePathDir, this.saveFileName, Long.valueOf(this.hasDownLoadSize), Boolean.valueOf(this.hasDownLoad)};
    }

    public final FileInfo copy(String downloadUrl, String md5, String savePathDir, String saveFileName, long j, boolean z) {
        Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
        Intrinsics.checkNotNullParameter(md5, "md5");
        Intrinsics.checkNotNullParameter(savePathDir, "savePathDir");
        Intrinsics.checkNotNullParameter(saveFileName, "saveFileName");
        return new FileInfo(downloadUrl, md5, savePathDir, saveFileName, j, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FileInfo) {
            return CheckNpe.checkEqual(((FileInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("FileInfo:%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final String getDownloadUrl() {
        return this.downloadUrl;
    }

    public final boolean getHasDownLoad() {
        return this.hasDownLoad;
    }

    public final long getHasDownLoadSize() {
        return this.hasDownLoadSize;
    }

    public final String getMd5() {
        return this.md5;
    }

    public final String getSaveFileName() {
        return this.saveFileName;
    }

    public final String getSavePathDir() {
        return this.savePathDir;
    }

    public final void setHasDownLoad(boolean z) {
        this.hasDownLoad = z;
    }

    public final void setHasDownLoadSize(long j) {
        this.hasDownLoadSize = j;
    }

    public FileInfo(String downloadUrl, String md5, String savePathDir, String saveFileName, long j, boolean z) {
        Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
        Intrinsics.checkNotNullParameter(md5, "md5");
        Intrinsics.checkNotNullParameter(savePathDir, "savePathDir");
        Intrinsics.checkNotNullParameter(saveFileName, "saveFileName");
        this.downloadUrl = downloadUrl;
        this.md5 = md5;
        this.savePathDir = savePathDir;
        this.saveFileName = saveFileName;
        this.hasDownLoadSize = j;
        this.hasDownLoad = z;
    }
}
