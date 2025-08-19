package com.bytedance.android.shopping.store.home.presenter;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class SlideHintConfig implements Serializable {

    @SerializedName("product_show_num")
    public Integer productShowNum;

    @SerializedName("product_total_num")
    public Integer productTotalNum;

    public final Integer getProductShowNum() {
        return this.productShowNum;
    }

    public final Integer getProductTotalNum() {
        return this.productTotalNum;
    }

    public final void setProductShowNum(Integer num) {
        this.productShowNum = num;
    }

    public final void setProductTotalNum(Integer num) {
        this.productTotalNum = num;
    }
}
