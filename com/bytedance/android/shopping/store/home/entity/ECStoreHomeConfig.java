package com.bytedance.android.shopping.store.home.entity;

import X.C599580NWv;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class ECStoreHomeConfig implements Serializable {
    public static final C599580NWv Companion = new C599580NWv();

    @SerializedName("custom_id_type")
    public Integer customIdType;

    @SerializedName("custom_ids")
    public String customIds;

    @SerializedName("shop_logo_shrink")
    public String shopLogoShrink;

    @SerializedName("tmp_id")
    public String tmpId;

    @SerializedName("token")
    public String token;

    public final Integer getCustomIdType() {
        return this.customIdType;
    }

    public final String getCustomIds() {
        return this.customIds;
    }

    public final String getShopLogoShrink() {
        return this.shopLogoShrink;
    }

    public final String getTmpId() {
        return this.tmpId;
    }

    public final String getToken() {
        return this.token;
    }

    public final void setCustomIdType(Integer num) {
        this.customIdType = num;
    }

    public final void setCustomIds(String str) {
        this.customIds = str;
    }

    public final void setShopLogoShrink(String str) {
        this.shopLogoShrink = str;
    }

    public final void setTmpId(String str) {
        this.tmpId = str;
    }

    public final void setToken(String str) {
        this.token = str;
    }
}
