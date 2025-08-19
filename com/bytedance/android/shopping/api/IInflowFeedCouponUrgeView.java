package com.bytedance.android.shopping.api;

import android.view.View;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductCouponsStruct;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes53.dex */
public interface IInflowFeedCouponUrgeView {
    void bindData(PromotionProductCouponsStruct promotionProductCouponsStruct, AnchorV3Param anchorV3Param);

    void setCountDownFinishCallback(Function0<Unit> function0);

    void stopCountDown();

    View view();
}
