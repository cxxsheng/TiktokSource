package com.bytedance.android.shopping.mall.homepage.card.headercard.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class Coupon4Activity {

    @SerializedName("amount")
    public final Integer amount;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Map<String, String> extra;

    @SerializedName("id")
    public final Long id;

    public final Coupon4Activity copy(Long l, Integer num, Map<String, String> map) {
        return new Coupon4Activity(l, num, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Coupon4Activity)) {
            return false;
        }
        Coupon4Activity coupon4Activity = (Coupon4Activity) obj;
        return Intrinsics.areEqual(this.id, coupon4Activity.id) && Intrinsics.areEqual(this.amount, coupon4Activity.amount) && Intrinsics.areEqual(this.extra, coupon4Activity.extra);
    }

    public int hashCode() {
        Long l = this.id;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Integer num = this.amount;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Map<String, String> map = this.extra;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Coupon4Activity(id=");
        sb.append(this.id);
        sb.append(", amount=");
        sb.append(this.amount);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getAmount() {
        return this.amount;
    }

    public final Map<String, String> getExtra() {
        return this.extra;
    }

    public final Long getId() {
        return this.id;
    }

    public Coupon4Activity() {
        this(null, null, null);
    }

    public Coupon4Activity(Long l, Integer num, Map<String, String> map) {
        this.id = l;
        this.amount = num;
        this.extra = map;
    }
}
