package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class InspirationSearchConfig {

    @SerializedName("enable")
    public final boolean enable;

    @SerializedName("search_fetch_count")
    public final int searchFetchCount;

    @SerializedName("search_time_out")
    public final long searchTimeOut;

    @SerializedName("sug_max_count")
    public final int sugMaxCount;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enable), Integer.valueOf(this.sugMaxCount), Integer.valueOf(this.searchFetchCount), Long.valueOf(this.searchTimeOut)};
    }

    public final InspirationSearchConfig copy(boolean z, int i, int i2, long j) {
        return new InspirationSearchConfig(z, i, i2, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof InspirationSearchConfig) {
            return CheckNpe.checkEqual(((InspirationSearchConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("InspirationSearchConfig:%s,%s,%s,%s", getObjects());
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final int getSearchFetchCount() {
        return this.searchFetchCount;
    }

    public final long getSearchTimeOut() {
        return this.searchTimeOut;
    }

    public final int getSugMaxCount() {
        return this.sugMaxCount;
    }

    public InspirationSearchConfig() {
        this(false, 15, 20, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
    }

    public InspirationSearchConfig(boolean z, int i, int i2, long j) {
        this.enable = z;
        this.sugMaxCount = i;
        this.searchFetchCount = i2;
        this.searchTimeOut = j;
    }
}
