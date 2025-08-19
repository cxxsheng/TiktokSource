package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;

/* loaded from: classes4.dex */
public abstract class AbsJoinChatGroupApiHandler extends AbsGameAsyncApiHandler {
    public final void callbackJoinChatGroupFailed() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "user join chat group failed", 21100).build());
    }

    public final void callbackLoginFailed() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "user login failed", 10400).build());
    }

    public AbsJoinChatGroupApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }
}
