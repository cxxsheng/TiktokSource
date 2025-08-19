package com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.utils;

import X.C1240610iHQ;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ChooseBestFeedPreloadConfig {

    @SerializedName("restore_choose_first_feed_config")
    public final C1240610iHQ config;

    @SerializedName("enable_lower_preload")
    public final boolean enableLowerPreload;

    @SerializedName("enable")
    public final boolean isEnable;

    @SerializedName("start_after_index")
    public final int startAfterIndex;

    public final ChooseBestFeedPreloadConfig copy(boolean z, boolean z2, int i, C1240610iHQ c1240610iHQ) {
        return new ChooseBestFeedPreloadConfig(z, z2, i, c1240610iHQ);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChooseBestFeedPreloadConfig)) {
            return false;
        }
        ChooseBestFeedPreloadConfig chooseBestFeedPreloadConfig = (ChooseBestFeedPreloadConfig) obj;
        return this.isEnable == chooseBestFeedPreloadConfig.isEnable && this.enableLowerPreload == chooseBestFeedPreloadConfig.enableLowerPreload && this.startAfterIndex == chooseBestFeedPreloadConfig.startAfterIndex && Intrinsics.areEqual(this.config, chooseBestFeedPreloadConfig.config);
    }

    public int hashCode() {
        int i = (((((this.isEnable ? 1231 : 1237) * 31) + (this.enableLowerPreload ? 1231 : 1237)) * 31) + this.startAfterIndex) * 31;
        C1240610iHQ c1240610iHQ = this.config;
        return i + (c1240610iHQ == null ? 0 : c1240610iHQ.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChooseBestFeedPreloadConfig(isEnable=");
        sb.append(this.isEnable);
        sb.append(", enableLowerPreload=");
        sb.append(this.enableLowerPreload);
        sb.append(", startAfterIndex=");
        sb.append(this.startAfterIndex);
        sb.append(", config=");
        sb.append(this.config);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1240610iHQ getConfig() {
        return this.config;
    }

    public final boolean getEnableLowerPreload() {
        return this.enableLowerPreload;
    }

    public final int getStartAfterIndex() {
        return this.startAfterIndex;
    }

    public final boolean isEnable() {
        return this.isEnable;
    }

    public ChooseBestFeedPreloadConfig() {
        this(false, false, 0, null);
    }

    public ChooseBestFeedPreloadConfig(boolean z, boolean z2, int i, C1240610iHQ c1240610iHQ) {
        this.isEnable = z;
        this.enableLowerPreload = z2;
        this.startAfterIndex = i;
        this.config = c1240610iHQ;
    }
}
