package com.ss.android.ugc.aweme.feed.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FeedColouringOptConfig {
    public final ScoreConfig blackEdgeScoreConfig;
    public final ScoreConfig colorDiffScoreConfig;
    public final ScoreConfig frameColorScoreConfig;
    public final boolean optEnable;
    public final boolean useFrameUrl;

    public final FeedColouringOptConfig copy(boolean z, ScoreConfig scoreConfig, ScoreConfig scoreConfig2, ScoreConfig scoreConfig3, boolean z2) {
        return new FeedColouringOptConfig(z, scoreConfig, scoreConfig2, scoreConfig3, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeedColouringOptConfig)) {
            return false;
        }
        FeedColouringOptConfig feedColouringOptConfig = (FeedColouringOptConfig) obj;
        return this.optEnable == feedColouringOptConfig.optEnable && Intrinsics.areEqual(this.colorDiffScoreConfig, feedColouringOptConfig.colorDiffScoreConfig) && Intrinsics.areEqual(this.frameColorScoreConfig, feedColouringOptConfig.frameColorScoreConfig) && Intrinsics.areEqual(this.blackEdgeScoreConfig, feedColouringOptConfig.blackEdgeScoreConfig) && this.useFrameUrl == feedColouringOptConfig.useFrameUrl;
    }

    public int hashCode() {
        int i = (this.optEnable ? 1231 : 1237) * 31;
        ScoreConfig scoreConfig = this.colorDiffScoreConfig;
        int iHashCode = (i + (scoreConfig == null ? 0 : scoreConfig.hashCode())) * 31;
        ScoreConfig scoreConfig2 = this.frameColorScoreConfig;
        int iHashCode2 = (iHashCode + (scoreConfig2 == null ? 0 : scoreConfig2.hashCode())) * 31;
        ScoreConfig scoreConfig3 = this.blackEdgeScoreConfig;
        return ((iHashCode2 + (scoreConfig3 != null ? scoreConfig3.hashCode() : 0)) * 31) + (this.useFrameUrl ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedColouringOptConfig(optEnable=");
        sb.append(this.optEnable);
        sb.append(", colorDiffScoreConfig=");
        sb.append(this.colorDiffScoreConfig);
        sb.append(", frameColorScoreConfig=");
        sb.append(this.frameColorScoreConfig);
        sb.append(", blackEdgeScoreConfig=");
        sb.append(this.blackEdgeScoreConfig);
        sb.append(", useFrameUrl=");
        sb.append(this.useFrameUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ScoreConfig getBlackEdgeScoreConfig() {
        return this.blackEdgeScoreConfig;
    }

    public final ScoreConfig getColorDiffScoreConfig() {
        return this.colorDiffScoreConfig;
    }

    public final ScoreConfig getFrameColorScoreConfig() {
        return this.frameColorScoreConfig;
    }

    public final boolean getOptEnable() {
        return this.optEnable;
    }

    public final boolean getUseFrameUrl() {
        return this.useFrameUrl;
    }

    public FeedColouringOptConfig() {
        this(false, null, null, null, false);
    }

    public FeedColouringOptConfig(boolean z, ScoreConfig scoreConfig, ScoreConfig scoreConfig2, ScoreConfig scoreConfig3, boolean z2) {
        this.optEnable = z;
        this.colorDiffScoreConfig = scoreConfig;
        this.frameColorScoreConfig = scoreConfig2;
        this.blackEdgeScoreConfig = scoreConfig3;
        this.useFrameUrl = z2;
    }
}
