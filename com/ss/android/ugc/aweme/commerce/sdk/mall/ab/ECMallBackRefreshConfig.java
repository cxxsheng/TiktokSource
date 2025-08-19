package com.ss.android.ugc.aweme.commerce.sdk.mall.ab;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes7.dex */
public final class ECMallBackRefreshConfig {

    @SerializedName("back_top_animate_opt")
    public final boolean backTopAnimateOpt;

    @SerializedName("refresh_strategy")
    public final int refreshStrategy;

    @SerializedName("support_back_refresh")
    public final int supportBackRefresh;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.supportBackRefresh), Integer.valueOf(this.refreshStrategy), Boolean.valueOf(this.backTopAnimateOpt)};
    }

    public final ECMallBackRefreshConfig copy(int i, int i2, boolean z) {
        return new ECMallBackRefreshConfig(i, i2, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ECMallBackRefreshConfig) {
            return CheckNpe.checkEqual(((ECMallBackRefreshConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ECMallBackRefreshConfig:%s,%s,%s", getObjects());
    }

    public final boolean getBackTopAnimateOpt() {
        return this.backTopAnimateOpt;
    }

    public final int getRefreshStrategy() {
        return this.refreshStrategy;
    }

    public final int getSupportBackRefresh() {
        return this.supportBackRefresh;
    }

    public ECMallBackRefreshConfig() {
        this(0, 0, false);
    }

    public ECMallBackRefreshConfig(int i, int i2, boolean z) {
        this.supportBackRefresh = i;
        this.refreshStrategy = i2;
        this.backTopAnimateOpt = z;
    }
}
