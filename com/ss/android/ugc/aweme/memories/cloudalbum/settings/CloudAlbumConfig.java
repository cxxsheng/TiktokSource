package com.ss.android.ugc.aweme.memories.cloudalbum.settings;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes5.dex */
public final class CloudAlbumConfig {

    @SerializedName("max_media_size")
    public final long maxMediaSize;

    @SerializedName("max_storage")
    public final long maxStorage;

    @SerializedName("max_upload_count")
    public final int maxUploadCount;

    @SerializedName("video_max_duration")
    public final long videoMaxDuration;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.videoMaxDuration), Long.valueOf(this.maxMediaSize), Long.valueOf(this.maxStorage), Integer.valueOf(this.maxUploadCount)};
    }

    public final CloudAlbumConfig copy(long j, long j2, long j3, int i) {
        return new CloudAlbumConfig(j, j2, j3, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CloudAlbumConfig) {
            return CheckNpe.checkEqual(((CloudAlbumConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CloudAlbumConfig:%s,%s,%s,%s", getObjects());
    }

    public final long getMaxMediaSize() {
        return this.maxMediaSize;
    }

    public final long getMaxStorage() {
        return this.maxStorage;
    }

    public final int getMaxUploadCount() {
        return this.maxUploadCount;
    }

    public final long getVideoMaxDuration() {
        return this.videoMaxDuration;
    }

    public CloudAlbumConfig() {
        this(600L, 1000L, 5120L, 999);
    }

    public CloudAlbumConfig(long j, long j2, long j3, int i) {
        this.videoMaxDuration = j;
        this.maxMediaSize = j2;
        this.maxStorage = j3;
        this.maxUploadCount = i;
    }
}
