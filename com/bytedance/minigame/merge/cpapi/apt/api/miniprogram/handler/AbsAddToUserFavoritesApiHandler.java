package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;

/* loaded from: classes4.dex */
public abstract class AbsAddToUserFavoritesApiHandler extends AbsGameAsyncApiHandler {
    public final void callbackBoxAppNotSupport() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "box app not support", 21000).build());
    }

    public final void callbackClientNotLogin() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "Client NOT login", 21003).build());
    }

    public final void callbackFavoritesFunctionOffline() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "favorites function offline", 21001).build());
    }

    public final void callbackHadAddedToFavoritesList() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "had added to favorites list", 21002).build());
    }

    public AbsAddToUserFavoritesApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }
}
