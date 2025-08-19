package com.bytedance.ies.bullet.service.base;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PreloadFontConfig {
    public final boolean enableMemory;
    public final long expire;
    public final int priority;
    public final boolean serial;
    public final String url;

    private Object[] getObjects() {
        return new Object[]{this.url, Integer.valueOf(this.priority), Boolean.valueOf(this.serial), Boolean.valueOf(this.enableMemory), Long.valueOf(this.expire)};
    }

    public final PreloadFontConfig copy(String url, int i, boolean z, boolean z2, long j) {
        Intrinsics.checkNotNullParameter(url, "url");
        return new PreloadFontConfig(url, i, z, z2, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PreloadFontConfig) {
            return CheckNpe.checkEqual(((PreloadFontConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PreloadFontConfig:%s,%s,%s,%s,%s", getObjects());
    }

    public final boolean getEnableMemory() {
        return this.enableMemory;
    }

    public final long getExpire() {
        return this.expire;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final boolean getSerial() {
        return this.serial;
    }

    public final String getUrl() {
        return this.url;
    }

    public PreloadFontConfig(String url, int i, boolean z, boolean z2, long j) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.url = url;
        this.priority = i;
        this.serial = z;
        this.enableMemory = z2;
        this.expire = j;
    }
}
