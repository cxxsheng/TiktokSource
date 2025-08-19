package com.bytedance.ies.bullet.service.base;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class PreDownloadConfig {
    public final PreloadSourceType loaderType;
    public final int priority;
    public final boolean serial;
    public final List<String> url;

    private Object[] getObjects() {
        return new Object[]{this.url, this.loaderType, Integer.valueOf(this.priority), Boolean.valueOf(this.serial)};
    }

    public final PreDownloadConfig copy(List<String> url, PreloadSourceType loaderType, int i, boolean z) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(loaderType, "loaderType");
        return new PreDownloadConfig(url, loaderType, i, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PreDownloadConfig) {
            return CheckNpe.checkEqual(((PreDownloadConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PreDownloadConfig:%s,%s,%s,%s", getObjects());
    }

    public final PreloadSourceType getLoaderType() {
        return this.loaderType;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final boolean getSerial() {
        return this.serial;
    }

    public final List<String> getUrl() {
        return this.url;
    }

    public PreDownloadConfig(List<String> url, PreloadSourceType loaderType, int i, boolean z) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(loaderType, "loaderType");
        this.url = url;
        this.loaderType = loaderType;
        this.priority = i;
        this.serial = z;
    }
}
