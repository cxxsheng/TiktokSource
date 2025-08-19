package com.ss.android.ugc.aweme.videoquality.meta;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class VideoQualityRemux {
    public final String bitrateLimit;
    public final String resolutionLimit;

    public final VideoQualityRemux copy(String str, String str2) {
        return new VideoQualityRemux(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoQualityRemux)) {
            return false;
        }
        VideoQualityRemux videoQualityRemux = (VideoQualityRemux) obj;
        return Intrinsics.areEqual(this.bitrateLimit, videoQualityRemux.bitrateLimit) && Intrinsics.areEqual(this.resolutionLimit, videoQualityRemux.resolutionLimit);
    }

    public int hashCode() {
        String str = this.bitrateLimit;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.resolutionLimit;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoQualityRemux(bitrateLimit=");
        sb.append(this.bitrateLimit);
        sb.append(", resolutionLimit=");
        sb.append(this.resolutionLimit);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBitrateLimit() {
        return this.bitrateLimit;
    }

    public final String getResolutionLimit() {
        return this.resolutionLimit;
    }

    public VideoQualityRemux() {
        this(null, null);
    }

    public VideoQualityRemux(String str, String str2) {
        this.bitrateLimit = str;
        this.resolutionLimit = str2;
    }
}
