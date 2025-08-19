package com.ss.android.ugc.aweme.shortvideo.reaction.download;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class VideoDownloadPartialResult {
    public final Aweme aweme;
    public Long cacheSizeFromZero;
    public final String fullFilePath;
    public String localFilePath;
    public Long mediaSize;
    public final String url;

    public final VideoDownloadPartialResult copy(Aweme aweme, String url, String fullFilePath) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(fullFilePath, "fullFilePath");
        return new VideoDownloadPartialResult(aweme, url, fullFilePath);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoDownloadPartialResult)) {
            return false;
        }
        VideoDownloadPartialResult videoDownloadPartialResult = (VideoDownloadPartialResult) obj;
        return Intrinsics.areEqual(this.aweme, videoDownloadPartialResult.aweme) && Intrinsics.areEqual(this.url, videoDownloadPartialResult.url) && Intrinsics.areEqual(this.fullFilePath, videoDownloadPartialResult.fullFilePath);
    }

    public int hashCode() {
        Aweme aweme = this.aweme;
        return ((((aweme == null ? 0 : aweme.hashCode()) * 31) + this.url.hashCode()) * 31) + this.fullFilePath.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoDownloadPartialResult(aweme=");
        sb.append(this.aweme);
        sb.append(", url=");
        sb.append(this.url);
        sb.append(", fullFilePath=");
        sb.append(this.fullFilePath);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Aweme getAweme() {
        return this.aweme;
    }

    public final Long getCacheSizeFromZero() {
        return this.cacheSizeFromZero;
    }

    public final String getFullFilePath() {
        return this.fullFilePath;
    }

    public final String getLocalFilePath() {
        return this.localFilePath;
    }

    public final Long getMediaSize() {
        return this.mediaSize;
    }

    public final String getUrl() {
        return this.url;
    }

    public final void setCacheSizeFromZero(Long l) {
        this.cacheSizeFromZero = l;
    }

    public final void setLocalFilePath(String str) {
        this.localFilePath = str;
    }

    public final void setMediaSize(Long l) {
        this.mediaSize = l;
    }

    public VideoDownloadPartialResult(Aweme aweme, String url, String fullFilePath) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(fullFilePath, "fullFilePath");
        this.aweme = aweme;
        this.url = url;
        this.fullFilePath = fullFilePath;
    }
}
