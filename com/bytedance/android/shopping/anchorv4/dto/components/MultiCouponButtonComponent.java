package com.bytedance.android.shopping.anchorv4.dto.components;

import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.dto.base.ShowEvent;
import com.bytedance.android.shopping.anchorv4.dto.elements.CouponButtonElement;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class MultiCouponButtonComponent implements Serializable {

    @SerializedName("action")
    public final Action action;

    @SerializedName("align_strategy")
    public final int alignStrategy;

    @SerializedName("coupon_list")
    public final List<CouponButtonElement> buttonList;

    @SerializedName("coupon_type")
    public final int couponType;

    @SerializedName("left_space")
    public final int leftSpace;

    @SerializedName("show_event")
    public final List<ShowEvent> showEvent;

    @SerializedName("space")
    public final int space;

    @SerializedName("states")
    public final List<MultiCouponButtonComponent> states;

    @SerializedName("status_id")
    public final String statusId;

    public final MultiCouponButtonComponent copy(Action action, int i, int i2, int i3, List<CouponButtonElement> list, int i4, String str, List<MultiCouponButtonComponent> list2, List<ShowEvent> list3) {
        return new MultiCouponButtonComponent(action, i, i2, i3, list, i4, str, list2, list3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MultiCouponButtonComponent)) {
            return false;
        }
        MultiCouponButtonComponent multiCouponButtonComponent = (MultiCouponButtonComponent) obj;
        return Intrinsics.areEqual(this.action, multiCouponButtonComponent.action) && this.space == multiCouponButtonComponent.space && this.leftSpace == multiCouponButtonComponent.leftSpace && this.couponType == multiCouponButtonComponent.couponType && Intrinsics.areEqual(this.buttonList, multiCouponButtonComponent.buttonList) && this.alignStrategy == multiCouponButtonComponent.alignStrategy && Intrinsics.areEqual(this.statusId, multiCouponButtonComponent.statusId) && Intrinsics.areEqual(this.states, multiCouponButtonComponent.states) && Intrinsics.areEqual(this.showEvent, multiCouponButtonComponent.showEvent);
    }

    public int hashCode() {
        Action action = this.action;
        int iHashCode = (((((((action == null ? 0 : action.hashCode()) * 31) + this.space) * 31) + this.leftSpace) * 31) + this.couponType) * 31;
        List<CouponButtonElement> list = this.buttonList;
        int iHashCode2 = (((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.alignStrategy) * 31;
        String str = this.statusId;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        List<MultiCouponButtonComponent> list2 = this.states;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<ShowEvent> list3 = this.showEvent;
        return iHashCode4 + (list3 != null ? list3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiCouponButtonComponent(action=");
        sb.append(this.action);
        sb.append(", space=");
        sb.append(this.space);
        sb.append(", leftSpace=");
        sb.append(this.leftSpace);
        sb.append(", couponType=");
        sb.append(this.couponType);
        sb.append(", buttonList=");
        sb.append(this.buttonList);
        sb.append(", alignStrategy=");
        sb.append(this.alignStrategy);
        sb.append(", statusId=");
        sb.append(this.statusId);
        sb.append(", states=");
        sb.append(this.states);
        sb.append(", showEvent=");
        sb.append(this.showEvent);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Action getAction() {
        return this.action;
    }

    public final int getAlignStrategy() {
        return this.alignStrategy;
    }

    public final List<CouponButtonElement> getButtonList() {
        return this.buttonList;
    }

    public final int getCouponType() {
        return this.couponType;
    }

    public final int getLeftSpace() {
        return this.leftSpace;
    }

    public final List<ShowEvent> getShowEvent() {
        return this.showEvent;
    }

    public final int getSpace() {
        return this.space;
    }

    public final List<MultiCouponButtonComponent> getStates() {
        return this.states;
    }

    public final String getStatusId() {
        return this.statusId;
    }

    public MultiCouponButtonComponent() {
        this(null, 0, 0, 0, null, 0, null, null, null);
    }

    public MultiCouponButtonComponent(Action action, int i, int i2, int i3, List<CouponButtonElement> list, int i4, String str, List<MultiCouponButtonComponent> list2, List<ShowEvent> list3) {
        this.action = action;
        this.space = i;
        this.leftSpace = i2;
        this.couponType = i3;
        this.buttonList = list;
        this.alignStrategy = i4;
        this.statusId = str;
        this.states = list2;
        this.showEvent = list3;
    }
}
