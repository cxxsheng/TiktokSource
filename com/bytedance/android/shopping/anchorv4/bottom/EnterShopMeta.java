package com.bytedance.android.shopping.anchorv4.bottom;

import X.C337620D5h;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.google.gson.annotations.SerializedName;
import com.google.gson.internal.LinkedTreeMap;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class EnterShopMeta implements Serializable {

    @SerializedName("enter_shop_log")
    public final LinkedTreeMap<String, Object> enterShopLog;
    public String entranceInfo;
    public boolean fromVideo;
    public String itemId;
    public String liveRoomId;
    public String productId;

    @SerializedName("shop_schema")
    public String shopSchema;

    public final LinkedTreeMap<String, Object> getEnterShopLog() {
        return this.enterShopLog;
    }

    public final String getEntranceInfo() {
        return this.entranceInfo;
    }

    public final boolean getFromVideo() {
        return this.fromVideo;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final String getLiveRoomId() {
        return this.liveRoomId;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getShopSchema() {
        return this.shopSchema;
    }

    public EnterShopMeta() {
        this(null, null, false, null, null, null, null);
    }

    public final void setEntranceInfo(String str) {
        this.entranceInfo = str;
    }

    public final void setFromVideo(boolean z) {
        this.fromVideo = z;
    }

    public final void setItemId(String str) {
        this.itemId = str;
    }

    public final void setLiveRoomId(String str) {
        this.liveRoomId = str;
    }

    public final void setProductId(String str) {
        this.productId = str;
    }

    public final void setShopSchema(String str) {
        this.shopSchema = str;
    }

    public final EnterShopMeta fillCommonMeta(CommonMeta commonMeta) {
        Boolean boolValueOf;
        String entranceInfo;
        String productId;
        String liveRoomId;
        String itemId = null;
        if (commonMeta != null) {
            boolValueOf = Boolean.valueOf(commonMeta.getFromVideo());
        } else {
            boolValueOf = null;
        }
        this.fromVideo = C337620D5h.LJIIIIZZ(boolValueOf);
        if (commonMeta == null || (entranceInfo = commonMeta.getEntranceInfo()) == null) {
            entranceInfo = "";
        }
        this.entranceInfo = entranceInfo;
        if (commonMeta != null) {
            productId = commonMeta.getProductId();
        } else {
            productId = null;
        }
        this.productId = productId;
        if (commonMeta != null) {
            liveRoomId = commonMeta.getLiveRoomId();
        } else {
            liveRoomId = null;
        }
        this.liveRoomId = liveRoomId;
        if (commonMeta != null) {
            itemId = commonMeta.getItemId();
        }
        this.itemId = itemId;
        return this;
    }

    public EnterShopMeta(String str, LinkedTreeMap<String, Object> linkedTreeMap, boolean z, String str2, String str3, String str4, String str5) {
        this.shopSchema = str;
        this.enterShopLog = linkedTreeMap;
        this.fromVideo = z;
        this.entranceInfo = str2;
        this.productId = str3;
        this.liveRoomId = str4;
        this.itemId = str5;
    }
}
