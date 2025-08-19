package com.bytedance.android.shopping.api.mall.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class BffBizInfo {

    @SerializedName("biz_identity")
    public final Map<String, Object> bizIdentity;

    @SerializedName("ecom_scene_id")
    public final String ecSceneId;

    @SerializedName("filters")
    public final List<String> filters;

    @SerializedName("follow_tab_shop_filters")
    public final List<String> followTabShopFilters;

    @SerializedName("login_status")
    public final Integer loginStatus;

    @SerializedName("recommend_back_up_offset")
    public final Integer offset;

    @SerializedName("request_id")
    public final String requestId;

    public final BffBizInfo copy(Integer num, String str, List<String> list, List<String> list2, String str2, Integer num2, Map<String, ? extends Object> map) {
        return new BffBizInfo(num, str, list, list2, str2, num2, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BffBizInfo)) {
            return false;
        }
        BffBizInfo bffBizInfo = (BffBizInfo) obj;
        return Intrinsics.areEqual(this.offset, bffBizInfo.offset) && Intrinsics.areEqual(this.requestId, bffBizInfo.requestId) && Intrinsics.areEqual(this.filters, bffBizInfo.filters) && Intrinsics.areEqual(this.followTabShopFilters, bffBizInfo.followTabShopFilters) && Intrinsics.areEqual(this.ecSceneId, bffBizInfo.ecSceneId) && Intrinsics.areEqual(this.loginStatus, bffBizInfo.loginStatus) && Intrinsics.areEqual(this.bizIdentity, bffBizInfo.bizIdentity);
    }

    public int hashCode() {
        Integer num = this.offset;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.requestId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.filters;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.followTabShopFilters;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str2 = this.ecSceneId;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.loginStatus;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Map<String, Object> map = this.bizIdentity;
        return iHashCode6 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BffBizInfo(offset=");
        sb.append(this.offset);
        sb.append(", requestId=");
        sb.append(this.requestId);
        sb.append(", filters=");
        sb.append(this.filters);
        sb.append(", followTabShopFilters=");
        sb.append(this.followTabShopFilters);
        sb.append(", ecSceneId=");
        sb.append(this.ecSceneId);
        sb.append(", loginStatus=");
        sb.append(this.loginStatus);
        sb.append(", bizIdentity=");
        sb.append(this.bizIdentity);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Object> getBizIdentity() {
        return this.bizIdentity;
    }

    public final String getEcSceneId() {
        return this.ecSceneId;
    }

    public final List<String> getFilters() {
        return this.filters;
    }

    public final List<String> getFollowTabShopFilters() {
        return this.followTabShopFilters;
    }

    public final Integer getLoginStatus() {
        return this.loginStatus;
    }

    public final Integer getOffset() {
        return this.offset;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public BffBizInfo() {
        this(0, null, null, null, null, null, null);
    }

    public BffBizInfo(Integer num, String str, List<String> list, List<String> list2, String str2, Integer num2, Map<String, ? extends Object> map) {
        this.offset = num;
        this.requestId = str;
        this.filters = list;
        this.followTabShopFilters = list2;
        this.ecSceneId = str2;
        this.loginStatus = num2;
        this.bizIdentity = map;
    }
}
