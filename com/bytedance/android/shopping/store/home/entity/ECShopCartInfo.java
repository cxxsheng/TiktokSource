package com.bytedance.android.shopping.store.home.entity;

import X.C0NV8;
import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes7.dex */
public final class ECShopCartInfo implements Serializable {

    @SerializedName("biz_extra")
    public Map<String, String> bizExtra;

    @SerializedName("bottom_label")
    public C0NV8 bottomLabel;

    @SerializedName("ctrl")
    public CartCtrlInfo cartCtrlInfo;

    @SerializedName("cart_schema")
    public String cartSchema;

    @SerializedName("icon")
    public ECUrlModel icon;

    @SerializedName("log_extra")
    public Map<String, String> logExtra;

    @SerializedName("product_img")
    public ECUrlModel productImg;

    @SerializedName("slide_label")
    public C0NV8 slideLabel;

    public final Map<String, String> getBizExtra() {
        return this.bizExtra;
    }

    public final C0NV8 getBottomLabel() {
        return this.bottomLabel;
    }

    public final CartCtrlInfo getCartCtrlInfo() {
        return this.cartCtrlInfo;
    }

    public final String getCartSchema() {
        return this.cartSchema;
    }

    public final ECUrlModel getIcon() {
        return this.icon;
    }

    public final Map<String, String> getLogExtra() {
        return this.logExtra;
    }

    public final ECUrlModel getProductImg() {
        return this.productImg;
    }

    public final C0NV8 getSlideLabel() {
        return this.slideLabel;
    }

    public final void setBizExtra(Map<String, String> map) {
        this.bizExtra = map;
    }

    public final void setBottomLabel(C0NV8 c0nv8) {
        this.bottomLabel = c0nv8;
    }

    public final void setCartCtrlInfo(CartCtrlInfo cartCtrlInfo) {
        this.cartCtrlInfo = cartCtrlInfo;
    }

    public final void setCartSchema(String str) {
        this.cartSchema = str;
    }

    public final void setIcon(ECUrlModel eCUrlModel) {
        this.icon = eCUrlModel;
    }

    public final void setLogExtra(Map<String, String> map) {
        this.logExtra = map;
    }

    public final void setProductImg(ECUrlModel eCUrlModel) {
        this.productImg = eCUrlModel;
    }

    public final void setSlideLabel(C0NV8 c0nv8) {
        this.slideLabel = c0nv8;
    }
}
