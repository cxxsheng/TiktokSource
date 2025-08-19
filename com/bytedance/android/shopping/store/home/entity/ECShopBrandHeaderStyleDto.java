package com.bytedance.android.shopping.store.home.entity;

import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class ECShopBrandHeaderStyleDto implements Serializable {

    @SerializedName("header_background_img")
    public final ECUrlModel headerBackgroundImg;

    public final ECUrlModel getHeaderBackgroundImg() {
        return this.headerBackgroundImg;
    }
}
