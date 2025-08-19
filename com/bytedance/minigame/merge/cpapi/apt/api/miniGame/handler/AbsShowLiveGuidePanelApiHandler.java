package com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;

/* loaded from: classes47.dex */
public abstract class AbsShowLiveGuidePanelApiHandler extends AbsGameAsyncApiHandler {
    public final void callbackDenied() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "current cannot show guide panel", 21103).build());
    }

    public final void callbackLiveDenied() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "current environment cannot open live, because banned", 21105).build());
    }

    public final void callbackNetwork() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "current network environment cannot supported live", 21107).build());
    }

    public final void callbackNotLogged() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "current no user logged", 21104).build());
    }

    public final void callbackUnsupported() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "current app not support this feature", 21101).build());
    }

    public final void callbackUseless() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "current is living now", 21102).build());
    }

    public final void callbackYounger() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "current user already certified, but cannot open live for age", 21106).build());
    }

    public final void callbackFailed(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("show guide failed%s", str), 21108).build());
    }

    public AbsShowLiveGuidePanelApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }
}
