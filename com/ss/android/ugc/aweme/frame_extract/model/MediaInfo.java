package com.ss.android.ugc.aweme.frame_extract.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class MediaInfo {
    public final int endTime;
    public final ExtractConfig extractConfig;
    public final int height;
    public final int mediaType;
    public final String path;
    public final int startTime;
    public final int width;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.mediaType), this.path, Integer.valueOf(this.startTime), Integer.valueOf(this.endTime), Integer.valueOf(this.width), Integer.valueOf(this.height), this.extractConfig};
    }

    public final MediaInfo copy(int i, String path, int i2, int i3, int i4, int i5, ExtractConfig extractConfig) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(extractConfig, "extractConfig");
        return new MediaInfo(i, path, i2, i3, i4, i5, extractConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MediaInfo) {
            return CheckNpe.checkEqual(((MediaInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MediaInfo:%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final int getEndTime() {
        return this.endTime;
    }

    public final ExtractConfig getExtractConfig() {
        return this.extractConfig;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getMediaType() {
        return this.mediaType;
    }

    public final String getPath() {
        return this.path;
    }

    public final int getStartTime() {
        return this.startTime;
    }

    public final int getWidth() {
        return this.width;
    }

    public MediaInfo(int i, String path, int i2, int i3, int i4, int i5, ExtractConfig extractConfig) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(extractConfig, "extractConfig");
        this.mediaType = i;
        this.path = path;
        this.startTime = i2;
        this.endTime = i3;
        this.width = i4;
        this.height = i5;
        this.extractConfig = extractConfig;
    }
}
