package com.bytedance.android.shopping.store.home.entity;

import X.C600880Nal;
import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class ECAbnormalShopBasicInfo implements Serializable {

    @SerializedName("extra_status")
    public ShopExtraStatus extraStatus;

    @SerializedName("shop_display_name")
    public C600880Nal shopDisplayName;

    @SerializedName("shop_id")
    public String shopId;

    @SerializedName("shop_logo")
    public ECUrlModel shopLogo;

    public final ShopExtraStatus getExtraStatus() {
        return this.extraStatus;
    }

    public final C600880Nal getShopDisplayName() {
        return this.shopDisplayName;
    }

    public final String getShopId() {
        return this.shopId;
    }

    public final ECUrlModel getShopLogo() {
        return this.shopLogo;
    }

    public final void setExtraStatus(ShopExtraStatus shopExtraStatus) {
        this.extraStatus = shopExtraStatus;
    }

    public final void setShopDisplayName(C600880Nal c600880Nal) {
        this.shopDisplayName = c600880Nal;
    }

    public final void setShopId(String str) {
        this.shopId = str;
    }

    public final void setShopLogo(ECUrlModel eCUrlModel) {
        this.shopLogo = eCUrlModel;
    }
}
