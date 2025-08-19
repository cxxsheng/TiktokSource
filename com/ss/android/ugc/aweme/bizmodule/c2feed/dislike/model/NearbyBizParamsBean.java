package com.ss.android.ugc.aweme.bizmodule.c2feed.dislike.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class NearbyBizParamsBean {

    @SerializedName("dislike_dimension_list")
    public final List<NearbyDislikeDimension> dimensionList;

    public final NearbyBizParamsBean copy(List<NearbyDislikeDimension> list) {
        return new NearbyBizParamsBean(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof NearbyBizParamsBean) && Intrinsics.areEqual(this.dimensionList, ((NearbyBizParamsBean) obj).dimensionList);
    }

    public int hashCode() {
        List<NearbyDislikeDimension> list = this.dimensionList;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyBizParamsBean(dimensionList=");
        sb.append(this.dimensionList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<NearbyDislikeDimension> getDimensionList() {
        return this.dimensionList;
    }

    public NearbyBizParamsBean() {
        this(CollectionsKt__CollectionsKt.emptyList());
    }

    public NearbyBizParamsBean(List<NearbyDislikeDimension> list) {
        this.dimensionList = list;
    }
}
