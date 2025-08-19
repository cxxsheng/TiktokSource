package com.bytedance.android.shopping.store.home.entity;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECShopToolsInfo implements Serializable {

    @SerializedName("cart_entry_info")
    public final ToolEntryInfo cartEntry;

    @SerializedName("coupon_icon")
    public ECUrlModel couponIcon;

    @SerializedName("coupon_red_pack_entry_info")
    public final CouponRedPackEntryInfo couponRedPackEntry;

    @SerializedName("service_entry_info")
    public final ToolEntryInfo customServiceEntry;

    @SerializedName("render_lynx_url")
    public final String lynxUrl;

    @SerializedName("order_entry_info")
    public final ToolEntryInfo orderEntry;

    @SerializedName("share_entry_info")
    public final ToolEntryInfo shareEntry;

    public final ECShopToolsInfo copy(ToolEntryInfo toolEntryInfo, ToolEntryInfo toolEntryInfo2, ToolEntryInfo toolEntryInfo3, ToolEntryInfo toolEntryInfo4, CouponRedPackEntryInfo couponRedPackEntryInfo, String str, ECUrlModel eCUrlModel) {
        return new ECShopToolsInfo(toolEntryInfo, toolEntryInfo2, toolEntryInfo3, toolEntryInfo4, couponRedPackEntryInfo, str, eCUrlModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECShopToolsInfo)) {
            return false;
        }
        ECShopToolsInfo eCShopToolsInfo = (ECShopToolsInfo) obj;
        return Intrinsics.areEqual(this.customServiceEntry, eCShopToolsInfo.customServiceEntry) && Intrinsics.areEqual(this.shareEntry, eCShopToolsInfo.shareEntry) && Intrinsics.areEqual(this.cartEntry, eCShopToolsInfo.cartEntry) && Intrinsics.areEqual(this.orderEntry, eCShopToolsInfo.orderEntry) && Intrinsics.areEqual(this.couponRedPackEntry, eCShopToolsInfo.couponRedPackEntry) && Intrinsics.areEqual(this.lynxUrl, eCShopToolsInfo.lynxUrl) && Intrinsics.areEqual(this.couponIcon, eCShopToolsInfo.couponIcon);
    }

    public int hashCode() {
        ToolEntryInfo toolEntryInfo = this.customServiceEntry;
        int iHashCode = (toolEntryInfo == null ? 0 : toolEntryInfo.hashCode()) * 31;
        ToolEntryInfo toolEntryInfo2 = this.shareEntry;
        int iHashCode2 = (iHashCode + (toolEntryInfo2 == null ? 0 : toolEntryInfo2.hashCode())) * 31;
        ToolEntryInfo toolEntryInfo3 = this.cartEntry;
        int iHashCode3 = (iHashCode2 + (toolEntryInfo3 == null ? 0 : toolEntryInfo3.hashCode())) * 31;
        ToolEntryInfo toolEntryInfo4 = this.orderEntry;
        int iHashCode4 = (iHashCode3 + (toolEntryInfo4 == null ? 0 : toolEntryInfo4.hashCode())) * 31;
        CouponRedPackEntryInfo couponRedPackEntryInfo = this.couponRedPackEntry;
        int iHashCode5 = (iHashCode4 + (couponRedPackEntryInfo == null ? 0 : couponRedPackEntryInfo.hashCode())) * 31;
        String str = this.lynxUrl;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        ECUrlModel eCUrlModel = this.couponIcon;
        return iHashCode6 + (eCUrlModel != null ? eCUrlModel.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECShopToolsInfo(customServiceEntry=");
        sb.append(this.customServiceEntry);
        sb.append(", shareEntry=");
        sb.append(this.shareEntry);
        sb.append(", cartEntry=");
        sb.append(this.cartEntry);
        sb.append(", orderEntry=");
        sb.append(this.orderEntry);
        sb.append(", couponRedPackEntry=");
        sb.append(this.couponRedPackEntry);
        sb.append(", lynxUrl=");
        sb.append(this.lynxUrl);
        sb.append(", couponIcon=");
        sb.append(this.couponIcon);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ToolEntryInfo getCartEntry() {
        return this.cartEntry;
    }

    public final ECUrlModel getCouponIcon() {
        return this.couponIcon;
    }

    public final CouponRedPackEntryInfo getCouponRedPackEntry() {
        return this.couponRedPackEntry;
    }

    public final ToolEntryInfo getCustomServiceEntry() {
        return this.customServiceEntry;
    }

    public final String getLynxUrl() {
        return this.lynxUrl;
    }

    public final ToolEntryInfo getOrderEntry() {
        return this.orderEntry;
    }

    public final ToolEntryInfo getShareEntry() {
        return this.shareEntry;
    }

    public ECShopToolsInfo() {
        this(null, null, null, null, null, null, null);
    }

    public final void setCouponIcon(ECUrlModel eCUrlModel) {
        this.couponIcon = eCUrlModel;
    }

    public ECShopToolsInfo(ToolEntryInfo toolEntryInfo, ToolEntryInfo toolEntryInfo2, ToolEntryInfo toolEntryInfo3, ToolEntryInfo toolEntryInfo4, CouponRedPackEntryInfo couponRedPackEntryInfo, String str, ECUrlModel eCUrlModel) {
        this.customServiceEntry = toolEntryInfo;
        this.shareEntry = toolEntryInfo2;
        this.cartEntry = toolEntryInfo3;
        this.orderEntry = toolEntryInfo4;
        this.couponRedPackEntry = couponRedPackEntryInfo;
        this.lynxUrl = str;
        this.couponIcon = eCUrlModel;
    }
}
