package com.ss.android.ugc.aweme.feed.experiment;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class FeedCertInfoConfig {

    @SerializedName("gov_period")
    public final int govPeriod;

    @SerializedName("gov_period_max_counts")
    public final int govPeriodMaxCounts;

    @SerializedName("media_period")
    public final int mediaPeriod;

    @SerializedName("media_period_max_counts")
    public final int mediaPeriodMaxCounts;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.govPeriod), Integer.valueOf(this.govPeriodMaxCounts), Integer.valueOf(this.mediaPeriod), Integer.valueOf(this.mediaPeriodMaxCounts)};
    }

    public final FeedCertInfoConfig copy(int i, int i2, int i3, int i4) {
        return new FeedCertInfoConfig(i, i2, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FeedCertInfoConfig) {
            return CheckNpe.checkEqual(((FeedCertInfoConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("FeedCertInfoConfig:%s,%s,%s,%s", getObjects());
    }

    public final int getGovPeriod() {
        return this.govPeriod;
    }

    public final int getGovPeriodMaxCounts() {
        return this.govPeriodMaxCounts;
    }

    public final int getMediaPeriod() {
        return this.mediaPeriod;
    }

    public final int getMediaPeriodMaxCounts() {
        return this.mediaPeriodMaxCounts;
    }

    public FeedCertInfoConfig() {
        this(1, 3, 1, 3);
    }

    public FeedCertInfoConfig(int i, int i2, int i3, int i4) {
        this.govPeriod = i;
        this.govPeriodMaxCounts = i2;
        this.mediaPeriod = i3;
        this.mediaPeriodMaxCounts = i4;
    }
}
