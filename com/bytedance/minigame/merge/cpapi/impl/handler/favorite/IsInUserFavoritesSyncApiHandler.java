package com.bytedance.minigame.merge.cpapi.impl.handler.favorite;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService;
import com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsIsInUserFavoritesSyncApiHandler;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class IsInUserFavoritesSyncApiHandler extends AbsIsInUserFavoritesSyncApiHandler {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
    public ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo) {
        String str;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        SandboxAppService sandboxAppService = (SandboxAppService) getContext().getService(SandboxAppService.class);
        FavoriteService favoriteService = (FavoriteService) getContext().getService(FavoriteService.class);
        String appId = sandboxAppService.getAppId();
        if (appId == null) {
            return buildInternalError("appId is null");
        }
        if (!sandboxAppService.isBox()) {
            str = "";
        } else {
            str = "box app not support";
        }
        if (!favoriteService.isDisplayFavoriteEnter(false)) {
            str = "favorites function offline";
        }
        if (!((HostInfoService) getContext().getService(HostInfoService.class)).getHostAppUserInfo().isLogin()) {
            str = "Client NOT login";
        }
        Set<String> data = favoriteService.getFavoritesFromLocal().getData();
        if (data == null || !data.contains(appId)) {
            str = "not added to favorites list";
        }
        boolean zAreEqual = Intrinsics.areEqual(str, "");
        AbsIsInUserFavoritesSyncApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsIsInUserFavoritesSyncApiHandler.CallbackParamBuilder.create();
        callbackParamBuilderCreate.isIn(Boolean.valueOf(zAreEqual));
        callbackParamBuilderCreate.msg(str);
        return buildOkResult(callbackParamBuilderCreate.build());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IsInUserFavoritesSyncApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
