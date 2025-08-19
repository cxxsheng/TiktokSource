package com.bytedance.caijing.sdk.biz.googleiap.api;

import android.app.Activity;
import android.content.Context;
import com.bytedance.caijing.sdk.biz.googleiap.api.bean.CJIAPContext;
import com.bytedance.caijing.sdk.biz.googleiap.api.bean.CJIAPPayParams;
import com.bytedance.caijing.sdk.biz.googleiap.api.bean.CJIAPQueryProductsParams;
import com.bytedance.caijing.sdk.biz.googleiap.api.bean.CJIAPQueryPurchasesParams;
import com.bytedance.caijing.sdk.biz.googleiap.api.service.CJIAPInitListener;
import com.bytedance.caijing.sdk.biz.googleiap.api.service.CJIAPPayListener;
import com.bytedance.caijing.sdk.biz.googleiap.api.service.CJIAPQueryProductsListener;
import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;

/* loaded from: classes49.dex */
public interface CJIAPService extends ICJService {
    void initIAP(CJIAPContext cJIAPContext, Context context, CJIAPInitListener cJIAPInitListener);

    boolean isFeatureSupported(CJIAPContext cJIAPContext, String str);

    void pay(CJIAPContext cJIAPContext, Activity activity, CJIAPPayParams cJIAPPayParams, CJIAPPayListener cJIAPPayListener);

    void queryProductDetails(CJIAPContext cJIAPContext, CJIAPQueryProductsParams cJIAPQueryProductsParams, CJIAPQueryProductsListener cJIAPQueryProductsListener);

    void queryPurchases(CJIAPContext cJIAPContext, CJIAPQueryPurchasesParams cJIAPQueryPurchasesParams);
}
