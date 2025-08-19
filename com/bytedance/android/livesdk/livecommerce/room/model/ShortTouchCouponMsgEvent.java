package com.bytedance.android.livesdk.livecommerce.room.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ShortTouchCouponMsgEvent implements Serializable {

    @SerializedName("has_coupon")
    public final boolean hasCoupon;

    @SerializedName("short_touch_coupon_infos")
    public final List<ShortTouchCouponInfo> infos;

    @SerializedName("room_id")
    public final String roomId;

    public final ShortTouchCouponMsgEvent copy(String roomId, boolean z, List<ShortTouchCouponInfo> list) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        return new ShortTouchCouponMsgEvent(roomId, z, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShortTouchCouponMsgEvent)) {
            return false;
        }
        ShortTouchCouponMsgEvent shortTouchCouponMsgEvent = (ShortTouchCouponMsgEvent) obj;
        return Intrinsics.areEqual(this.roomId, shortTouchCouponMsgEvent.roomId) && this.hasCoupon == shortTouchCouponMsgEvent.hasCoupon && Intrinsics.areEqual(this.infos, shortTouchCouponMsgEvent.infos);
    }

    public int hashCode() {
        int iHashCode = ((this.roomId.hashCode() * 31) + (this.hasCoupon ? 1231 : 1237)) * 31;
        List<ShortTouchCouponInfo> list = this.infos;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShortTouchCouponMsgEvent(roomId=");
        sb.append(this.roomId);
        sb.append(", hasCoupon=");
        sb.append(this.hasCoupon);
        sb.append(", infos=");
        sb.append(this.infos);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getHasCoupon() {
        return this.hasCoupon;
    }

    public final List<ShortTouchCouponInfo> getInfos() {
        return this.infos;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public ShortTouchCouponMsgEvent() {
        this("", false, null);
    }

    public ShortTouchCouponMsgEvent(String roomId, boolean z, List<ShortTouchCouponInfo> list) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        this.roomId = roomId;
        this.hasCoupon = z;
        this.infos = list;
    }
}
