package com.bytedance.ies.bullet.service.base;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class PreloadJsConfig {
    public final boolean enableMemory;
    public final long expire;
    public final String memoryPriority;
    public final int priority;
    public final boolean serial;
    public final String url;

    private Object[] getObjects() {
        return new Object[]{this.url, Integer.valueOf(this.priority), Boolean.valueOf(this.serial), Boolean.valueOf(this.enableMemory), this.memoryPriority, Long.valueOf(this.expire)};
    }

    public final PreloadJsConfig copy(String url, int i, boolean z, boolean z2, String memoryPriority, long j) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(memoryPriority, "memoryPriority");
        return new PreloadJsConfig(url, i, z, z2, memoryPriority, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PreloadJsConfig) {
            return CheckNpe.checkEqual(((PreloadJsConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PreloadJsConfig:%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final boolean getEnableMemory() {
        return this.enableMemory;
    }

    public final long getExpire() {
        return this.expire;
    }

    public final String getMemoryPriority() {
        return this.memoryPriority;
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

    public PreloadJsConfig(String url, int i, boolean z, boolean z2, String memoryPriority, long j) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(memoryPriority, "memoryPriority");
        this.url = url;
        this.priority = i;
        this.serial = z;
        this.enableMemory = z2;
        this.memoryPriority = memoryPriority;
        this.expire = j;
    }
}
