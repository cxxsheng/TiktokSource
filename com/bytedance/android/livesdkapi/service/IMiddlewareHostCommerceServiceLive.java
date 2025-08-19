package com.bytedance.android.livesdkapi.service;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.livesdkapi.buynow.IECBuyNowService;
import java.util.Map;

/* loaded from: classes34.dex */
public interface IMiddlewareHostCommerceServiceLive extends IService {
    IECBuyNowService getBuyNowService();

    void roomEnter(String str, String str2, String str3, Map<String, String> map);

    void setAddress(String str, int i, String str2);
}
