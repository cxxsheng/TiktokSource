package com.bytedance.ies.bullet.service.base;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class PreloadVideoConfig {
    public final boolean enableMemory;
    public final long expire;
    public final boolean h265;
    public final String id;
    public final int priority;
    public final boolean serial;
    public final String uri;
    public final List<String> url;

    private Object[] getObjects() {
        return new Object[]{this.id, Boolean.valueOf(this.h265), this.uri, this.url, Integer.valueOf(this.priority), Boolean.valueOf(this.serial), Boolean.valueOf(this.enableMemory), Long.valueOf(this.expire)};
    }

    public final PreloadVideoConfig copy(String id, boolean z, String uri, List<String> url, int i, boolean z2, boolean z3, long j) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(url, "url");
        return new PreloadVideoConfig(id, z, uri, url, i, z2, z3, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PreloadVideoConfig) {
            return CheckNpe.checkEqual(((PreloadVideoConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PreloadVideoConfig:%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final boolean getEnableMemory() {
        return this.enableMemory;
    }

    public final long getExpire() {
        return this.expire;
    }

    public final boolean getH265() {
        return this.h265;
    }

    public final String getId() {
        return this.id;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final boolean getSerial() {
        return this.serial;
    }

    public final String getUri() {
        return this.uri;
    }

    public final List<String> getUrl() {
        return this.url;
    }

    public PreloadVideoConfig(String id, boolean z, String uri, List<String> url, int i, boolean z2, boolean z3, long j) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(url, "url");
        this.id = id;
        this.h265 = z;
        this.uri = uri;
        this.url = url;
        this.priority = i;
        this.serial = z2;
        this.enableMemory = z3;
        this.expire = j;
    }
}
