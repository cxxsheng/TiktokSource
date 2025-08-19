package com.ss.android.ugc.aweme.favorites.bean;

import X.C16J2;
import X.C207526162n;
import X.C207527162o;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PoiCollectionList extends BaseResponse {

    @SerializedName("poi_collect_list")
    public final List<C207527162o> a;

    @SerializedName("nearby_poi_collect_list")
    public final List<C207527162o> b;

    @SerializedName("poi_recommendation_list")
    public final List<C207527162o> c;

    @SerializedName("poi_collect_list_all")
    public final List<C207527162o> d;

    @SerializedName("spu_list")
    public final List<C207526162n> e;

    @SerializedName("all_order_page")
    public final AllOrderPageStruct f;

    @SerializedName("selector")
    public final C16J2 g;

    @SerializedName("cursor")
    public final int h;

    @SerializedName("has_more")
    public final boolean i;

    @SerializedName("total_collection")
    public final int j;

    @SerializedName("type_code_selector")
    public final C16J2 k;

    @SerializedName("log_pb")
    public final LogPbBean l;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiCollectionList)) {
            return false;
        }
        PoiCollectionList poiCollectionList = (PoiCollectionList) obj;
        return Intrinsics.areEqual(this.a, poiCollectionList.a) && Intrinsics.areEqual(this.b, poiCollectionList.b) && Intrinsics.areEqual(this.c, poiCollectionList.c) && Intrinsics.areEqual(this.d, poiCollectionList.d) && Intrinsics.areEqual(this.e, poiCollectionList.e) && Intrinsics.areEqual(this.f, poiCollectionList.f) && Intrinsics.areEqual(this.g, poiCollectionList.g) && this.h == poiCollectionList.h && this.i == poiCollectionList.i && this.j == poiCollectionList.j && Intrinsics.areEqual(this.k, poiCollectionList.k) && Intrinsics.areEqual(this.l, poiCollectionList.l);
    }

    public final int hashCode() {
        List<C207527162o> list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<C207527162o> list2 = this.b;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<C207527162o> list3 = this.c;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<C207527162o> list4 = this.d;
        int iHashCode4 = (iHashCode3 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<C207526162n> list5 = this.e;
        int iHashCode5 = (iHashCode4 + (list5 == null ? 0 : list5.hashCode())) * 31;
        AllOrderPageStruct allOrderPageStruct = this.f;
        int iHashCode6 = (iHashCode5 + (allOrderPageStruct == null ? 0 : allOrderPageStruct.hashCode())) * 31;
        C16J2 c16j2 = this.g;
        int iHashCode7 = (((((((iHashCode6 + (c16j2 == null ? 0 : c16j2.hashCode())) * 31) + this.h) * 31) + (this.i ? 1231 : 1237)) * 31) + this.j) * 31;
        C16J2 c16j22 = this.k;
        int iHashCode8 = (iHashCode7 + (c16j22 == null ? 0 : c16j22.hashCode())) * 31;
        LogPbBean logPbBean = this.l;
        return iHashCode8 + (logPbBean != null ? logPbBean.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        return "PoiCollectionList(items=" + this.a + ", nearItems=" + this.b + ", recommendItems=" + this.c + ", collectListAll=" + this.d + ", groupBuyList=" + this.e + ", allOrderPageStruct=" + this.f + ", selector=" + this.g + ", cursor=" + this.h + ", hasMore=" + this.i + ", totalCollection=" + this.j + ", typeCodeSelector=" + this.k + ", logPbBean=" + this.l + ')';
    }

    public final List<C207527162o> LJJLIIIJLJLI() {
        return this.b;
    }

    public final int getCursor() {
        return this.h;
    }

    public final boolean getHasMore() {
        return this.i;
    }

    public final List<C207527162o> getItems() {
        return this.a;
    }

    public PoiCollectionList() {
        this(CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, null, null, 0, true, 0, null, null);
    }

    public PoiCollectionList(List<C207527162o> list, List<C207527162o> list2, List<C207527162o> list3, List<C207527162o> list4, List<C207526162n> list5, AllOrderPageStruct allOrderPageStruct, C16J2 c16j2, int i, boolean z, int i2, C16J2 c16j22, LogPbBean logPbBean) {
        this.a = list;
        this.b = list2;
        this.c = list3;
        this.d = list4;
        this.e = list5;
        this.f = allOrderPageStruct;
        this.g = c16j2;
        this.h = i;
        this.i = z;
        this.j = i2;
        this.k = c16j22;
        this.l = logPbBean;
    }
}
