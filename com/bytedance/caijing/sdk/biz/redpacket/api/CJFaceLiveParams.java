package com.bytedance.caijing.sdk.biz.redpacket.api;

import java.util.Map;

/* loaded from: classes45.dex */
public interface CJFaceLiveParams {
    String getAppId();

    String getMerchantId();

    String getOrderNo();

    Map<String, String> getRiskStrInfo();

    int getSource();
}
