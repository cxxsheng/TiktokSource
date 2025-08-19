package com.bytedance.android.shopping.new_cart.params;

import X.C360210DxY;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CartParams implements Serializable {
    public static final C360210DxY Companion = new Object() { // from class: X.0DxY
    };
    public static final long serialVersionUID = 1;

    @SerializedName("anchor_cart_id")
    public String anchorCartId;

    @SerializedName("cart_ids")
    public String cartIds;

    @SerializedName("delivery_session_id")
    public String deliverySessionId;

    @SerializedName("ec_monitor_key")
    public String durationMonitorKey;

    @SerializedName("ecom_scene_id")
    public String ecomSceneId;

    @SerializedName("enter_from_live_saas")
    public final String enterFromLiveSaas;

    @SerializedName("height_percent")
    public int heightPercent;

    @SerializedName("history_path")
    public final String historyPath;

    @SerializedName("new_source_type")
    public final String newSourceType;

    @SerializedName("schema_params")
    public HashMap<String, String> schemaParams;

    @SerializedName("shop_ids")
    public String shopIds;

    @SerializedName("show_shop_ids")
    public String showShopIds;

    @SerializedName("transparent_params")
    public String transparentParams;

    @SerializedName("yata_monitor_key")
    public String yataPerfMonitorKey;

    public final CartParams copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, HashMap<String, String> map, String str9, String str10, String str11, int i, String str12) {
        return new CartParams(str, str2, str3, str4, str5, str6, str7, str8, map, str9, str10, str11, i, str12);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CartParams)) {
            return false;
        }
        CartParams cartParams = (CartParams) obj;
        return Intrinsics.areEqual(this.newSourceType, cartParams.newSourceType) && Intrinsics.areEqual(this.historyPath, cartParams.historyPath) && Intrinsics.areEqual(this.enterFromLiveSaas, cartParams.enterFromLiveSaas) && Intrinsics.areEqual(this.ecomSceneId, cartParams.ecomSceneId) && Intrinsics.areEqual(this.cartIds, cartParams.cartIds) && Intrinsics.areEqual(this.shopIds, cartParams.shopIds) && Intrinsics.areEqual(this.showShopIds, cartParams.showShopIds) && Intrinsics.areEqual(this.anchorCartId, cartParams.anchorCartId) && Intrinsics.areEqual(this.schemaParams, cartParams.schemaParams) && Intrinsics.areEqual(this.durationMonitorKey, cartParams.durationMonitorKey) && Intrinsics.areEqual(this.yataPerfMonitorKey, cartParams.yataPerfMonitorKey) && Intrinsics.areEqual(this.transparentParams, cartParams.transparentParams) && this.heightPercent == cartParams.heightPercent && Intrinsics.areEqual(this.deliverySessionId, cartParams.deliverySessionId);
    }

    public int hashCode() {
        String str = this.newSourceType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.historyPath;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.enterFromLiveSaas;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.ecomSceneId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.cartIds;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.shopIds;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.showShopIds;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.anchorCartId;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        HashMap<String, String> map = this.schemaParams;
        int iHashCode9 = (iHashCode8 + (map == null ? 0 : map.hashCode())) * 31;
        String str9 = this.durationMonitorKey;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.yataPerfMonitorKey;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.transparentParams;
        int iHashCode12 = (((iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31) + this.heightPercent) * 31;
        String str12 = this.deliverySessionId;
        return iHashCode12 + (str12 != null ? str12.hashCode() : 0);
    }

    public String toString() {
        return "CartParams(newSourceType=" + this.newSourceType + ", historyPath=" + this.historyPath + ", enterFromLiveSaas=" + this.enterFromLiveSaas + ", ecomSceneId=" + this.ecomSceneId + ", cartIds=" + this.cartIds + ", shopIds=" + this.shopIds + ", showShopIds=" + this.showShopIds + ", anchorCartId=" + this.anchorCartId + ", schemaParams=" + this.schemaParams + ", durationMonitorKey=" + this.durationMonitorKey + ", yataPerfMonitorKey=" + this.yataPerfMonitorKey + ", transparentParams=" + this.transparentParams + ", heightPercent=" + this.heightPercent + ", deliverySessionId=" + this.deliverySessionId + ')';
    }

    public final String getAnchorCartId() {
        return this.anchorCartId;
    }

    public final String getCartIds() {
        return this.cartIds;
    }

    public final String getDeliverySessionId() {
        return this.deliverySessionId;
    }

    public final String getDurationMonitorKey() {
        return this.durationMonitorKey;
    }

    public final String getEcomSceneId() {
        return this.ecomSceneId;
    }

    public final String getEnterFromLiveSaas() {
        return this.enterFromLiveSaas;
    }

    public final int getHeightPercent() {
        return this.heightPercent;
    }

    public final String getHistoryPath() {
        return this.historyPath;
    }

    public final String getNewSourceType() {
        return this.newSourceType;
    }

    public final HashMap<String, String> getSchemaParams() {
        return this.schemaParams;
    }

    public final String getShopIds() {
        return this.shopIds;
    }

    public final String getShowShopIds() {
        return this.showShopIds;
    }

    public final String getTransparentParams() {
        return this.transparentParams;
    }

    public final String getYataPerfMonitorKey() {
        return this.yataPerfMonitorKey;
    }

    public final Map<String, String> getSchemaParamsOrCreate() {
        HashMap<String, String> map = this.schemaParams;
        if (map == null) {
            return new HashMap();
        }
        return map;
    }

    public CartParams() {
        this(null, null, null, null, null, null, null, null, new HashMap(), null, null, null, 0, null);
    }

    public final void setAnchorCartId(String str) {
        this.anchorCartId = str;
    }

    public final void setCartIds(String str) {
        this.cartIds = str;
    }

    public final void setDeliverySessionId(String str) {
        this.deliverySessionId = str;
    }

    public final void setDurationMonitorKey(String str) {
        this.durationMonitorKey = str;
    }

    public final void setEcomSceneId(String str) {
        this.ecomSceneId = str;
    }

    public final void setHeightPercent(int i) {
        this.heightPercent = i;
    }

    public final void setSchemaParams(HashMap<String, String> map) {
        this.schemaParams = map;
    }

    public final void setShopIds(String str) {
        this.shopIds = str;
    }

    public final void setShowShopIds(String str) {
        this.showShopIds = str;
    }

    public final void setTransparentParams(String str) {
        this.transparentParams = str;
    }

    public final void setYataPerfMonitorKey(String str) {
        this.yataPerfMonitorKey = str;
    }

    public CartParams(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, HashMap<String, String> map, String str9, String str10, String str11, int i, String str12) {
        this.newSourceType = str;
        this.historyPath = str2;
        this.enterFromLiveSaas = str3;
        this.ecomSceneId = str4;
        this.cartIds = str5;
        this.shopIds = str6;
        this.showShopIds = str7;
        this.anchorCartId = str8;
        this.schemaParams = map;
        this.durationMonitorKey = str9;
        this.yataPerfMonitorKey = str10;
        this.transparentParams = str11;
        this.heightPercent = i;
        this.deliverySessionId = str12;
    }
}
