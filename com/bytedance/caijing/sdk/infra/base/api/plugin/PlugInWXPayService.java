package com.bytedance.caijing.sdk.infra.base.api.plugin;

import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;

/* loaded from: classes35.dex */
public interface PlugInWXPayService extends ICJService {
    Object currentMiniAppSession();

    Object currentSession();

    Object getCurrentSessionApi();

    Object getWxSession(String str);

    boolean isFromCJPay();

    boolean isMiniAppFromCJ();

    boolean isWXMiniAppPaySession(Object obj);

    boolean isWXPaySession(Object obj);

    void notifyResult(Object obj, String str);
}
