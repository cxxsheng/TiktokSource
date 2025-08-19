package com.bytedance.android.shopping.store.hybridproduct;

import X.C337620D5h;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.json.JsonUtilKt;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECShopHybridProductReqParams implements Serializable {
    public String clickProducts;
    public String clientState;
    public Map<String, ? extends Object> clientStateFromLynx;
    public Integer customIdType;
    public String customIds;
    public Map<String, ? extends Object> filterParamsFromLynx;
    public String filterProductIds;
    public String hybridParams;
    public boolean isFilterRequest;
    public String moduleType;
    public int order;
    public String paginationParams;
    public volatile String passThroughApi;
    public String querySource;
    public Integer requestTabType;
    public String selectParams;
    public String shuffleProductIds;
    public long sortType;
    public String unexposedIds;
    public String secShopId = "";
    public String filterParams = "";
    public String filterEventParams = "";
    public Integer pickType = 0;
    public transient String a = "";

    public final String getClickProducts() {
        return this.clickProducts;
    }

    public final String getClientState() {
        return this.clientState;
    }

    public final Map<String, Object> getClientStateFromLynx() {
        return this.clientStateFromLynx;
    }

    public final Integer getCustomIdType() {
        return this.customIdType;
    }

    public final String getCustomIds() {
        return this.customIds;
    }

    public final String getFilterEventParams() {
        return this.filterEventParams;
    }

    public final String getFilterParams() {
        return this.filterParams;
    }

    public final Map<String, Object> getFilterParamsFromLynx() {
        return this.filterParamsFromLynx;
    }

    public final String getFilterProductIds() {
        return this.filterProductIds;
    }

    public final String getHybridParams() {
        return this.hybridParams;
    }

    public final String getLocalTemplateVersions() {
        return this.a;
    }

    public final String getModuleType() {
        return this.moduleType;
    }

    public final int getOrder() {
        return this.order;
    }

    public final String getPaginationParams() {
        return this.paginationParams;
    }

    public final String getPassThroughApi() {
        return this.passThroughApi;
    }

    public final Integer getPickType() {
        return this.pickType;
    }

    public final String getQuerySource() {
        return this.querySource;
    }

    public final Integer getRequestTabType() {
        return this.requestTabType;
    }

    public final String getSecShopId() {
        return this.secShopId;
    }

    public final String getSelectParams() {
        return this.selectParams;
    }

    public final String getShuffleProductIds() {
        return this.shuffleProductIds;
    }

    public final long getSortType() {
        return this.sortType;
    }

    public final String getUnexposedIds() {
        return this.unexposedIds;
    }

    public final boolean isFilterRequest() {
        return this.isFilterRequest;
    }

    public final String getClientStateMerge() throws JSONException {
        JSONObject jSONObjectLJIJI = C337620D5h.LJIJI(this.clientState);
        if (jSONObjectLJIJI == null) {
            jSONObjectLJIJI = new JSONObject();
        }
        Map<String, ? extends Object> map = this.clientStateFromLynx;
        if (map != null) {
            for (String str : map.keySet()) {
                jSONObjectLJIJI.put(str, map.get(str));
            }
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJIJI);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final String getFilterParamsMerge() throws JSONException {
        JSONObject jSONObject;
        if (C337620D5h.LIZJ(this.filterParams)) {
            jSONObject = JsonUtilKt.toJsonObject(this.filterParams);
        } else {
            jSONObject = new JSONObject();
        }
        Map<String, ? extends Object> map = this.filterParamsFromLynx;
        if (map != null) {
            for (String str : map.keySet()) {
                jSONObject.put(str, map.get(str));
            }
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final void setClickProducts(String str) {
        this.clickProducts = str;
    }

    public final void setClientState(String str) {
        this.clientState = str;
    }

    public final void setClientStateFromLynx(Map<String, ? extends Object> map) {
        this.clientStateFromLynx = map;
    }

    public final void setCustomIdType(Integer num) {
        this.customIdType = num;
    }

    public final void setCustomIds(String str) {
        this.customIds = str;
    }

    public final void setFilterEventParams(String str) {
        this.filterEventParams = str;
    }

    public final void setFilterParamsFromLynx(Map<String, ? extends Object> map) {
        this.filterParamsFromLynx = map;
    }

    public final void setFilterProductIds(String str) {
        this.filterProductIds = str;
    }

    public final void setFilterRequest(boolean z) {
        this.isFilterRequest = z;
    }

    public final void setHybridParams(String str) {
        this.hybridParams = str;
    }

    public final void setModuleType(String str) {
        this.moduleType = str;
    }

    public final void setOrder(int i) {
        this.order = i;
    }

    public final void setPaginationParams(String str) {
        this.paginationParams = str;
    }

    public final void setPassThroughApi(String str) {
        this.passThroughApi = str;
    }

    public final void setPickType(Integer num) {
        this.pickType = num;
    }

    public final void setQuerySource(String str) {
        this.querySource = str;
    }

    public final void setRequestTabType(Integer num) {
        this.requestTabType = num;
    }

    public final void setSelectParams(String str) {
        this.selectParams = str;
    }

    public final void setShuffleProductIds(String str) {
        this.shuffleProductIds = str;
    }

    public final void setSortType(long j) {
        this.sortType = j;
    }

    public final void setUnexposedIds(String str) {
        this.unexposedIds = str;
    }

    public final void setFilterParams(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.filterParams = str;
    }

    public final void setLocalTemplateVersions(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.a = str;
    }

    public final void setSecShopId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.secShopId = str;
    }
}
