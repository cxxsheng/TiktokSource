package com.ss.android.ugc.aweme.commerce.sdk.legou_download.ab;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes35.dex */
public final class LegouDownloadOptConfig implements Serializable {

    @SerializedName("enable_cache")
    public boolean enableCache;

    @SerializedName("enable_fake_progress")
    public boolean enableFakeProgress;

    @SerializedName("enable_retry")
    public boolean enableRetry;

    @SerializedName("enable_segment")
    public boolean enableSegment;

    public final boolean getEnableCache() {
        return this.enableCache;
    }

    public final boolean getEnableFakeProgress() {
        return this.enableFakeProgress;
    }

    public final boolean getEnableRetry() {
        return this.enableRetry;
    }

    public final boolean getEnableSegment() {
        return this.enableSegment;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LegouDownloadOptConfig(enableFakeProgress=");
        sb.append(this.enableFakeProgress);
        sb.append(", enableCache=");
        sb.append(this.enableCache);
        sb.append(", enableSegment=");
        sb.append(this.enableSegment);
        sb.append(", enableRetry=");
        sb.append(this.enableRetry);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setEnableCache(boolean z) {
        this.enableCache = z;
    }

    public final void setEnableFakeProgress(boolean z) {
        this.enableFakeProgress = z;
    }

    public final void setEnableRetry(boolean z) {
        this.enableRetry = z;
    }

    public final void setEnableSegment(boolean z) {
        this.enableSegment = z;
    }
}
