package com.bytedance.locallife.aweme.groupon.container.impl.model;

import X.C021T;
import X.C800502xk;
import X.C973600bKl;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class HomepageRefreshParams {

    @SerializedName("card_type")
    public final List<Integer> cardType;

    @SerializedName("pull_type")
    public final Integer pullType;

    @SerializedName("refresh_data")
    public final String refreshData;
    public transient C973600bKl refreshEvent;

    @SerializedName("refresh_feed_tab")
    public C800502xk refreshExtra;

    @SerializedName("refresh_type")
    public final List<Integer> refreshType;

    @SerializedName("resource_type")
    public final List<Integer> resourceType;
    public transient Integer tabId;

    public final HomepageRefreshParams copy(List<Integer> list, Integer num, List<Integer> list2, List<Integer> list3, String str, C800502xk c800502xk) {
        return new HomepageRefreshParams(list, num, list2, list3, str, c800502xk);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HomepageRefreshParams)) {
            return false;
        }
        HomepageRefreshParams homepageRefreshParams = (HomepageRefreshParams) obj;
        return Intrinsics.areEqual(this.refreshType, homepageRefreshParams.refreshType) && Intrinsics.areEqual(this.pullType, homepageRefreshParams.pullType) && Intrinsics.areEqual(this.cardType, homepageRefreshParams.cardType) && Intrinsics.areEqual(this.resourceType, homepageRefreshParams.resourceType) && Intrinsics.areEqual(this.refreshData, homepageRefreshParams.refreshData) && Intrinsics.areEqual(this.refreshExtra, homepageRefreshParams.refreshExtra);
    }

    public int hashCode() {
        List<Integer> list = this.refreshType;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Integer num = this.pullType;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        List<Integer> list2 = this.cardType;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Integer> list3 = this.resourceType;
        int iHashCode4 = (iHashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str = this.refreshData;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        C800502xk c800502xk = this.refreshExtra;
        return iHashCode5 + (c800502xk != null ? c800502xk.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HomepageRefreshParams(refreshType=");
        sb.append(this.refreshType);
        sb.append(", pullType=");
        sb.append(this.pullType);
        sb.append(", cardType=");
        sb.append(this.cardType);
        sb.append(", resourceType=");
        sb.append(this.resourceType);
        sb.append(", refreshData=");
        sb.append(this.refreshData);
        sb.append(", refreshExtra=");
        sb.append(this.refreshExtra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Integer> getCardType() {
        return this.cardType;
    }

    public final Integer getPullType() {
        return this.pullType;
    }

    public final String getRefreshData() {
        return this.refreshData;
    }

    public final C973600bKl getRefreshEvent() {
        return this.refreshEvent;
    }

    public final C800502xk getRefreshExtra() {
        return this.refreshExtra;
    }

    public final List<Integer> getRefreshType() {
        return this.refreshType;
    }

    public final List<Integer> getResourceType() {
        return this.resourceType;
    }

    public final Integer getTabId() {
        return this.tabId;
    }

    public HomepageRefreshParams() {
        this(null, null, null, null, null, null);
    }

    public final boolean requestAll() {
        List<Integer> list = this.refreshType;
        if (list == null) {
            return false;
        }
        return list.contains(0);
    }

    public final boolean updateAll() {
        List<Integer> list = this.refreshType;
        if (list != null) {
            return list.contains(4);
        }
        return false;
    }

    public final boolean requestDiamond() {
        List<Integer> list;
        if (requestAll() || updateAll() || ((list = this.refreshType) != null && list.contains(1))) {
            return true;
        }
        return false;
    }

    public final boolean requestFeed() {
        List<Integer> list;
        if (!requestAll() && !updateAll() && ((list = this.refreshType) == null || !list.contains(2))) {
            return false;
        }
        return true;
    }

    public final boolean requestResource() {
        List<Integer> list;
        if (!requestAll() && !updateAll() && ((list = this.refreshType) == null || !list.contains(3))) {
            return false;
        }
        return true;
    }

    public final String toJSONStr() {
        JSONObject jSONObject;
        try {
            jSONObject = FastJSONObject.anyToJSONObject(C021T.LIZIZ(), this);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.con.im.mo.hom46", "tjsonstr2", "org/json/JSONException", ProfileManager.VERSION);
            jSONObject = new JSONObject();
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final void setRefreshEvent(C973600bKl c973600bKl) {
        this.refreshEvent = c973600bKl;
    }

    public final void setRefreshExtra(C800502xk c800502xk) {
        this.refreshExtra = c800502xk;
    }

    public final void setTabId(Integer num) {
        this.tabId = num;
    }

    public HomepageRefreshParams(List<Integer> list, Integer num, List<Integer> list2, List<Integer> list3, String str, C800502xk c800502xk) {
        this.refreshType = list;
        this.pullType = num;
        this.cardType = list2;
        this.resourceType = list3;
        this.refreshData = str;
        this.refreshExtra = c800502xk;
        this.tabId = Integer.valueOf(FeedTab.RECOMMEND.getTabId());
    }
}
