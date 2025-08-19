package com.ss.android.ugc.aweme.services.download;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class DownloadCustomConfig {
    public final long cacheExpireTime;
    public final String saveDirPath;

    private Object[] getObjects() {
        return new Object[]{this.saveDirPath, Long.valueOf(this.cacheExpireTime)};
    }

    public final DownloadCustomConfig copy(String saveDirPath, long j) {
        Intrinsics.checkNotNullParameter(saveDirPath, "saveDirPath");
        return new DownloadCustomConfig(saveDirPath, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DownloadCustomConfig) {
            return CheckNpe.checkEqual(((DownloadCustomConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("DownloadCustomConfig:%s,%s", getObjects());
    }

    public final long getCacheExpireTime() {
        return this.cacheExpireTime;
    }

    public final String getSaveDirPath() {
        return this.saveDirPath;
    }

    public DownloadCustomConfig(String saveDirPath, long j) {
        Intrinsics.checkNotNullParameter(saveDirPath, "saveDirPath");
        this.saveDirPath = saveDirPath;
        this.cacheExpireTime = j;
    }
}
