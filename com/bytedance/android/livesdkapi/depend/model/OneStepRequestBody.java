package com.bytedance.android.livesdkapi.depend.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class OneStepRequestBody {
    public final List<Long> amount_list;
    public final Map<Long, String> coupon_info_map;
    public final String cupon_info;
    public final String extra;
    public final Map<Long, String> pre_calc_info_map;

    public final OneStepRequestBody copy(String extra, List<Long> amount_list, String cupon_info, Map<Long, String> map, Map<Long, String> map2) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(amount_list, "amount_list");
        Intrinsics.checkNotNullParameter(cupon_info, "cupon_info");
        return new OneStepRequestBody(extra, amount_list, cupon_info, map, map2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OneStepRequestBody)) {
            return false;
        }
        OneStepRequestBody oneStepRequestBody = (OneStepRequestBody) obj;
        return Intrinsics.areEqual(this.extra, oneStepRequestBody.extra) && Intrinsics.areEqual(this.amount_list, oneStepRequestBody.amount_list) && Intrinsics.areEqual(this.cupon_info, oneStepRequestBody.cupon_info) && Intrinsics.areEqual(this.coupon_info_map, oneStepRequestBody.coupon_info_map) && Intrinsics.areEqual(this.pre_calc_info_map, oneStepRequestBody.pre_calc_info_map);
    }

    public int hashCode() {
        int iHashCode = ((((this.extra.hashCode() * 31) + this.amount_list.hashCode()) * 31) + this.cupon_info.hashCode()) * 31;
        Map<Long, String> map = this.coupon_info_map;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Map<Long, String> map2 = this.pre_calc_info_map;
        return iHashCode2 + (map2 != null ? map2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OneStepRequestBody(extra=");
        sb.append(this.extra);
        sb.append(", amount_list=");
        sb.append(this.amount_list);
        sb.append(", cupon_info=");
        sb.append(this.cupon_info);
        sb.append(", coupon_info_map=");
        sb.append(this.coupon_info_map);
        sb.append(", pre_calc_info_map=");
        sb.append(this.pre_calc_info_map);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Long> getAmount_list() {
        return this.amount_list;
    }

    public final Map<Long, String> getCoupon_info_map() {
        return this.coupon_info_map;
    }

    public final String getCupon_info() {
        return this.cupon_info;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final Map<Long, String> getPre_calc_info_map() {
        return this.pre_calc_info_map;
    }

    public OneStepRequestBody(String extra, List<Long> amount_list, String cupon_info, Map<Long, String> map, Map<Long, String> map2) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(amount_list, "amount_list");
        Intrinsics.checkNotNullParameter(cupon_info, "cupon_info");
        this.extra = extra;
        this.amount_list = amount_list;
        this.cupon_info = cupon_info;
        this.coupon_info_map = map;
        this.pre_calc_info_map = map2;
    }
}
