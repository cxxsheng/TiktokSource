package com.ss.android.ugc.aweme.miniluna.idl.user;

import X.C777450UUy;
import com.google.gson.annotations.SerializedName;
import com.luna.biz.entitlement.bean.SubsInfo;
import com.ss.android.ugc.aweme.miniluna.idl.base.LunaBaseResponse;
import com.ss.android.ugc.aweme.miniluna.idl.vip.Offer;
import com.ss.android.ugc.aweme.miniluna.util.JSONUtil;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class GetMySubscriptionsResponse extends LunaBaseResponse {

    @SerializedName("subs_info")
    public final SubsInfo a;

    @SerializedName("to_purchase_offers")
    public final List<Offer> b;

    @SerializedName("to_purchase_svip_offers")
    public final List<Offer> c;

    @SerializedName("free_vip_activity_detail")
    public final C777450UUy d;

    @SerializedName("default_purchase_price")
    public final Integer e;

    @SerializedName("vip_center_retention_popup")
    public final VipCenterQuitRetentionPopup f;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetMySubscriptionsResponse)) {
            return false;
        }
        GetMySubscriptionsResponse getMySubscriptionsResponse = (GetMySubscriptionsResponse) obj;
        return Intrinsics.areEqual(this.a, getMySubscriptionsResponse.a) && Intrinsics.areEqual(this.b, getMySubscriptionsResponse.b) && Intrinsics.areEqual(this.c, getMySubscriptionsResponse.c) && Intrinsics.areEqual(this.d, getMySubscriptionsResponse.d) && Intrinsics.areEqual(this.e, getMySubscriptionsResponse.e) && Intrinsics.areEqual(this.f, getMySubscriptionsResponse.f);
    }

    public final int hashCode() {
        SubsInfo subsInfo = this.a;
        int iHashCode = (subsInfo == null ? 0 : subsInfo.hashCode()) * 31;
        List<Offer> list = this.b;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<Offer> list2 = this.c;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        C777450UUy c777450UUy = this.d;
        int iHashCode4 = (iHashCode3 + (c777450UUy == null ? 0 : c777450UUy.hashCode())) * 31;
        Integer num = this.e;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        VipCenterQuitRetentionPopup vipCenterQuitRetentionPopup = this.f;
        return iHashCode5 + (vipCenterQuitRetentionPopup != null ? vipCenterQuitRetentionPopup.hashCode() : 0);
    }

    public final C777450UUy LJJLIIIJLJLI() {
        return this.d;
    }

    public final SubsInfo LJJLIIIJLLLLLLLZ() {
        return this.a;
    }

    public GetMySubscriptionsResponse() {
        this(null, null, null, null, null, null);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        Lazy lazy = JSONUtil.LIZ;
        return JSONUtil.LIZJ(this, "");
    }

    public GetMySubscriptionsResponse(SubsInfo subsInfo, List<Offer> list, List<Offer> list2, C777450UUy c777450UUy, Integer num, VipCenterQuitRetentionPopup vipCenterQuitRetentionPopup) {
        this.a = subsInfo;
        this.b = list;
        this.c = list2;
        this.d = c777450UUy;
        this.e = num;
        this.f = vipCenterQuitRetentionPopup;
    }
}
