package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;

/* loaded from: classes4.dex */
public abstract class AbsOpenCustomerServiceApiHandler extends AbsGameAsyncApiHandler {
    public final void callbackOnLoginFail() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "login failed", 21101).build());
    }

    public final void callbackOnLoginUnSupport() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "login is not supported in app", 21103).build());
    }

    public final void callbackOnLoginWhenBackground() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "login fail background", 21102).build());
    }

    public final void callbackOpenCustomerServiceFail(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("%s", str), 21104).build());
    }

    public AbsOpenCustomerServiceApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }
}
