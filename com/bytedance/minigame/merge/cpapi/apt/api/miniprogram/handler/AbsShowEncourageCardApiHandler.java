package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;

/* loaded from: classes30.dex */
public abstract class AbsShowEncourageCardApiHandler extends AbsGameAsyncApiHandler {
    public final void callbackActivityIsNull() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "activity is null", 21100).build());
    }

    public final void callbackIsNotLogin() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "not login", 21101).build());
    }

    public final void callbackFailure(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("showEncourageCard:%s", str), 21102).build());
    }

    public AbsShowEncourageCardApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }
}
