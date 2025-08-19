package com.bytedance.ies.bullet.service.base;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PreloadImageConfig {
    public final boolean enableMemory;
    public final int priority;
    public final boolean serial;
    public final String url;

    private Object[] getObjects() {
        return new Object[]{this.url, Integer.valueOf(this.priority), Boolean.valueOf(this.serial), Boolean.valueOf(this.enableMemory)};
    }

    public final PreloadImageConfig copy(String url, int i, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(url, "url");
        return new PreloadImageConfig(url, i, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PreloadImageConfig) {
            return CheckNpe.checkEqual(((PreloadImageConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PreloadImageConfig:%s,%s,%s,%s", getObjects());
    }

    public final boolean getEnableMemory() {
        return this.enableMemory;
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

    public PreloadImageConfig(String url, int i, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.url = url;
        this.priority = i;
        this.serial = z;
        this.enableMemory = z2;
    }
}
