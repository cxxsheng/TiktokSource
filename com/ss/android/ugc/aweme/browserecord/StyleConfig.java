package com.ss.android.ugc.aweme.browserecord;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class StyleConfig {

    @SerializedName("limted_days")
    public final int limitedDays;

    @SerializedName("thresholds")
    public final Integer[] thresholds;

    public final StyleConfig copy(int i, Integer[] thresholds) {
        Intrinsics.checkNotNullParameter(thresholds, "thresholds");
        return new StyleConfig(i, thresholds);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StyleConfig)) {
            return false;
        }
        StyleConfig styleConfig = (StyleConfig) obj;
        return this.limitedDays == styleConfig.limitedDays && Intrinsics.areEqual(this.thresholds, styleConfig.thresholds);
    }

    public int hashCode() {
        return (this.limitedDays * 31) + Arrays.hashCode(this.thresholds);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StyleConfig(limitedDays=");
        sb.append(this.limitedDays);
        sb.append(", thresholds=");
        sb.append(Arrays.toString(this.thresholds));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getLimitedDays() {
        return this.limitedDays;
    }

    public final Integer[] getThresholds() {
        return this.thresholds;
    }

    public StyleConfig() {
        this(14, new Integer[]{100, Integer.valueOf(CameraPositionSearchWaitTime.DEFAULT), 300, 400, Integer.valueOf(LivePhotoEditExperiments.DEFAULT), 600, 700, 800, 900, 1000, Integer.valueOf(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL), 3000, Integer.valueOf(ReportExperiment.REPORT_RANDOM_MAX), 5000, 10000, 50000, 100000, 500000, 1000000, 5000000, 10000000, 50000000});
    }

    public StyleConfig(int i, Integer[] thresholds) {
        Intrinsics.checkNotNullParameter(thresholds, "thresholds");
        this.limitedDays = i;
        this.thresholds = thresholds;
    }
}
