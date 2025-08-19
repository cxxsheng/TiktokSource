package com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;

/* loaded from: classes30.dex */
public abstract class AbsAuthenticateRealNameApiHandler extends AbsGameAsyncApiHandler {
    public final void callbackAlreadyAuthenticated() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "user already verified", 21103, 1, "U").build());
    }

    public final void callbackAuthCanceled() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "user reject", 21101, 90, "U").build());
    }

    public final void callbackDataError() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "real name auth data invalid", 21112, 3, "F").build());
    }

    public final void callbackInternalError() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "internal error", 21120, 91, "F").build());
    }

    public final void callbackNetworkError() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "network error", 21110, 85, "U").build());
    }

    public final void callbackNotTriggerByGesture() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "no user tap action", 21102, 78, "D").build());
    }

    public final void callbackUnLogged() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "no user login", 21100, 96, "D").build());
    }

    public final void callbackAuthFailed(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("real name auth service fail %s", str), 21111, 2, "F").build());
    }

    public AbsAuthenticateRealNameApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }
}
