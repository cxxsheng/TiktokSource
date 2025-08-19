package com.bytedance.android.shopping.orderlist.common.repo;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class OrderCommonYataRequest implements Serializable {

    @SerializedName("ex_params")
    public final Map<String, Object> exParams;

    @SerializedName("query_params")
    public final String queryParams;

    @SerializedName("yata_version")
    public final String yataVersion;

    public final OrderCommonYataRequest copy(Map<String, ? extends Object> map, String str, String yataVersion) {
        Intrinsics.checkNotNullParameter(yataVersion, "yataVersion");
        return new OrderCommonYataRequest(map, str, yataVersion);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrderCommonYataRequest)) {
            return false;
        }
        OrderCommonYataRequest orderCommonYataRequest = (OrderCommonYataRequest) obj;
        return Intrinsics.areEqual(this.exParams, orderCommonYataRequest.exParams) && Intrinsics.areEqual(this.queryParams, orderCommonYataRequest.queryParams) && Intrinsics.areEqual(this.yataVersion, orderCommonYataRequest.yataVersion);
    }

    public int hashCode() {
        Map<String, Object> map = this.exParams;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        String str = this.queryParams;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.yataVersion.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OrderCommonYataRequest(exParams=");
        sb.append(this.exParams);
        sb.append(", queryParams=");
        sb.append(this.queryParams);
        sb.append(", yataVersion=");
        sb.append(this.yataVersion);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Object> getExParams() {
        return this.exParams;
    }

    public final String getQueryParams() {
        return this.queryParams;
    }

    public final String getYataVersion() {
        return this.yataVersion;
    }

    public OrderCommonYataRequest() {
        this(null, null, "");
    }

    public OrderCommonYataRequest(Map<String, ? extends Object> map, String str, String yataVersion) {
        Intrinsics.checkNotNullParameter(yataVersion, "yataVersion");
        this.exParams = map;
        this.queryParams = str;
        this.yataVersion = yataVersion;
    }
}
