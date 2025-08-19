package com.ss.android.ugc.aweme.basic.experiment;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes17.dex */
public final class PreOpenConfig {

    @SerializedName("enable_goods_detail")
    public final boolean enableGoodsDetail;

    @SerializedName("enable_poi_detail")
    public final boolean enablePoiDetail;

    @SerializedName("enable_search_result")
    public final boolean enableSearchResult;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enablePoiDetail), Boolean.valueOf(this.enableGoodsDetail), Boolean.valueOf(this.enableSearchResult)};
    }

    public final PreOpenConfig copy(boolean z, boolean z2, boolean z3) {
        return new PreOpenConfig(z, z2, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PreOpenConfig) {
            return CheckNpe.checkEqual(((PreOpenConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PreOpenConfig:%s,%s,%s", getObjects());
    }

    public final boolean getEnableGoodsDetail() {
        return this.enableGoodsDetail;
    }

    public final boolean getEnablePoiDetail() {
        return this.enablePoiDetail;
    }

    public final boolean getEnableSearchResult() {
        return this.enableSearchResult;
    }

    public PreOpenConfig() {
        this(true, true, false);
    }

    public PreOpenConfig(boolean z, boolean z2, boolean z3) {
        this.enablePoiDetail = z;
        this.enableGoodsDetail = z2;
        this.enableSearchResult = z3;
    }
}
