package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;

/* loaded from: classes4.dex */
public abstract class AbsHideInteractionBarApiHandler extends AbsGameAsyncApiHandler {
    public final void callbackBarAlreadyHidden() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "interaction bar has already been hidden", 21101).build());
    }

    public final void callbackBarNotExist() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "interaction bar is not available in this scene", 21100).build());
    }

    public AbsHideInteractionBarApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }
}
