package com.bytedance.timonbase.commoncache;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;

/* loaded from: classes21.dex */
public final class CacheGroup {

    @SerializedName("api_ids")
    public final List<Integer> apiIds;

    @SerializedName("filter")
    public final String filter;

    @SerializedName("intercept")
    public final boolean intercept;

    @SerializedName("params")
    public final Map<String, String> params;

    @SerializedName("store")
    public final String store;

    @SerializedName("strategy")
    public final String strategy;

    private Object[] getObjects() {
        return new Object[]{this.store, this.strategy, Boolean.valueOf(this.intercept), this.apiIds, this.params, this.filter};
    }

    public final CacheGroup copy(String str, String str2, boolean z, List<Integer> list, Map<String, String> map, String str3) {
        return new CacheGroup(str, str2, z, list, map, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CacheGroup) {
            return CheckNpe.checkEqual(((CacheGroup) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CacheGroup:%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final List<Integer> getApiIds() {
        return this.apiIds;
    }

    public final String getFilter() {
        return this.filter;
    }

    public final boolean getIntercept() {
        return this.intercept;
    }

    public final Map<String, String> getParams() {
        return this.params;
    }

    public final String getStore() {
        return this.store;
    }

    public final String getStrategy() {
        return this.strategy;
    }

    public CacheGroup() {
        this("empty", "", false, CollectionsKt__CollectionsKt.emptyList(), MapsKt__MapsKt.emptyMap(), "");
    }

    public CacheGroup(String str, String str2, boolean z, List<Integer> list, Map<String, String> map, String str3) {
        this.store = str;
        this.strategy = str2;
        this.intercept = z;
        this.apiIds = list;
        this.params = map;
        this.filter = str3;
    }
}
