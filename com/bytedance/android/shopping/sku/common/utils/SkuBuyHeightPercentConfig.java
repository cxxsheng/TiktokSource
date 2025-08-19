package com.bytedance.android.shopping.sku.common.utils;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SkuBuyHeightPercentConfig implements Serializable {

    @SerializedName("sub_height_percent")
    public int subHeightPercent;

    @SerializedName("url_white_list")
    public final List<String> urlWhiteList;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.subHeightPercent), this.urlWhiteList};
    }

    public final SkuBuyHeightPercentConfig copy(int i, List<String> urlWhiteList) {
        Intrinsics.checkNotNullParameter(urlWhiteList, "urlWhiteList");
        return new SkuBuyHeightPercentConfig(i, urlWhiteList);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SkuBuyHeightPercentConfig) {
            return CheckNpe.checkEqual(((SkuBuyHeightPercentConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SkuBuyHeightPercentConfig:%s,%s", LIZ());
    }

    public final int getSubHeightPercent() {
        return this.subHeightPercent;
    }

    public final List<String> getUrlWhiteList() {
        return this.urlWhiteList;
    }

    public SkuBuyHeightPercentConfig() {
        this(73, CollectionsKt__CollectionsKt.emptyList());
    }

    public final void setSubHeightPercent(int i) {
        this.subHeightPercent = i;
    }

    public SkuBuyHeightPercentConfig(int i, List<String> urlWhiteList) {
        Intrinsics.checkNotNullParameter(urlWhiteList, "urlWhiteList");
        this.subHeightPercent = i;
        this.urlWhiteList = urlWhiteList;
    }
}
