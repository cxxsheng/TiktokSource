package com.ss.android.ugc.aweme.commerce.sdk.mall.ab;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes7.dex */
public final class ECMallDisableBackRefreshModel {

    @SerializedName("back_refresh_disable")
    public final boolean disableBackRefresh;

    @SerializedName("exit_count_threshold")
    public final int exitCountThreshold;

    @SerializedName("first_refresh_days_threshold")
    public final int firstRefreshDaysThreshold;

    @SerializedName("invalid_rate_threshold")
    public final int invalidRateThreshold;

    @SerializedName("reset_days")
    public final int resetDays;

    @SerializedName("use_pitaya")
    public final boolean usePitaya;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.disableBackRefresh), Boolean.valueOf(this.usePitaya), Integer.valueOf(this.firstRefreshDaysThreshold), Integer.valueOf(this.exitCountThreshold), Integer.valueOf(this.invalidRateThreshold), Integer.valueOf(this.resetDays)};
    }

    public final ECMallDisableBackRefreshModel copy(boolean z, boolean z2, int i, int i2, int i3, int i4) {
        return new ECMallDisableBackRefreshModel(z, z2, i, i2, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ECMallDisableBackRefreshModel) {
            return CheckNpe.checkEqual(((ECMallDisableBackRefreshModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ECMallDisableBackRefreshModel:%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final boolean getDisableBackRefresh() {
        return this.disableBackRefresh;
    }

    public final int getExitCountThreshold() {
        return this.exitCountThreshold;
    }

    public final int getFirstRefreshDaysThreshold() {
        return this.firstRefreshDaysThreshold;
    }

    public final int getInvalidRateThreshold() {
        return this.invalidRateThreshold;
    }

    public final int getResetDays() {
        return this.resetDays;
    }

    public final boolean getUsePitaya() {
        return this.usePitaya;
    }

    public ECMallDisableBackRefreshModel() {
        this(false, true, 7, 10, 75, 30);
    }

    public ECMallDisableBackRefreshModel(boolean z, boolean z2, int i, int i2, int i3, int i4) {
        this.disableBackRefresh = z;
        this.usePitaya = z2;
        this.firstRefreshDaysThreshold = i;
        this.exitCountThreshold = i2;
        this.invalidRateThreshold = i3;
        this.resetDays = i4;
    }
}
