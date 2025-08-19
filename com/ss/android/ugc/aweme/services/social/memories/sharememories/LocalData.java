package com.ss.android.ugc.aweme.services.social.memories.sharememories;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class LocalData {
    public final long durationMs;
    public final int height;
    public final boolean isVideo;
    public final double score;
    public final long taken;
    public final String uri;
    public final int width;

    private Object[] getObjects() {
        return new Object[]{this.uri, Long.valueOf(this.taken), Long.valueOf(this.durationMs), Boolean.valueOf(this.isVideo), Integer.valueOf(this.width), Integer.valueOf(this.height), Double.valueOf(this.score)};
    }

    public final LocalData copy(String uri, long j, long j2, boolean z, int i, int i2, double d) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return new LocalData(uri, j, j2, z, i, i2, d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LocalData) {
            return CheckNpe.checkEqual(((LocalData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LocalData:%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final long getDurationMs() {
        return this.durationMs;
    }

    public final int getHeight() {
        return this.height;
    }

    public final double getScore() {
        return this.score;
    }

    public final long getTaken() {
        return this.taken;
    }

    public final String getUri() {
        return this.uri;
    }

    public final int getWidth() {
        return this.width;
    }

    public final boolean isVideo() {
        return this.isVideo;
    }

    public LocalData(String uri, long j, long j2, boolean z, int i, int i2, double d) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.uri = uri;
        this.taken = j;
        this.durationMs = j2;
        this.isVideo = z;
        this.width = i;
        this.height = i2;
        this.score = d;
    }
}
