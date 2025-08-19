package com.bytedance.android.livesdk.livecommerce.promotionlist.model;

import X.C622370OMm;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes7.dex */
public final class LivePromotionPageRoomInfo implements Serializable {
    public static final C622370OMm Companion = new Object() { // from class: X.0OMm
    };

    @SerializedName("address_strategy_type")
    public final String addressStrategy;

    @SerializedName("address_type")
    public final String addressType;

    @SerializedName("event_params")
    public final Map<String, String> eventParams;

    @SerializedName("hourly_purchase_shop_id")
    public final String hourlyPurchaseShopId;

    @SerializedName("instant_room_type")
    public final int instantRoomType;

    @SerializedName("minimum_guarantee_address")
    public final long minimumGuaranteeAddress;

    @SerializedName("receive_address_id")
    public final String receiveAddressId;

    @SerializedName("room_type")
    public final int roomType;

    @SerializedName("store_id")
    public String storeId;

    @SerializedName("user_choose_store")
    public final boolean userChooseStore;

    @SerializedName("virtual_room_id")
    public final long virtualRoomId;

    public final String getAddressStrategy() {
        return this.addressStrategy;
    }

    public final String getAddressType() {
        return this.addressType;
    }

    public final Map<String, String> getEventParams() {
        return this.eventParams;
    }

    public final String getHourlyPurchaseShopId() {
        return this.hourlyPurchaseShopId;
    }

    public final int getInstantRoomType() {
        return this.instantRoomType;
    }

    public final long getMinimumGuaranteeAddress() {
        return this.minimumGuaranteeAddress;
    }

    public final String getReceiveAddressId() {
        return this.receiveAddressId;
    }

    public final int getRoomType() {
        return this.roomType;
    }

    public final String getStoreId() {
        return this.storeId;
    }

    public final boolean getUserChooseStore() {
        return this.userChooseStore;
    }

    public final long getVirtualRoomId() {
        return this.virtualRoomId;
    }

    public final void setStoreId(String str) {
        this.storeId = str;
    }
}
