package com.bytedance.android.shopping.api.sku;

import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.android.ec.model.sku.SkuProductDetailInfo;
import com.bytedance.android.ec.model.sku.SkuShowAndDismissState;

/* loaded from: classes53.dex */
public interface ISkuStandardCallBack {
    void LIZ();

    void adLogCallBack(SkuParams skuParams, long j);

    void refreshDetailInfoCallback(SkuProductDetailInfo skuProductDetailInfo);

    void showAndDismissListener(SkuShowAndDismissState skuShowAndDismissState);
}
