package com.bytedance.minigame.merge.appbase.cpapi.impl.common.handler.launchoption;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.launchoption.contextservice.LaunchInfoService;
import com.bytedance.minigame.merge.appbase.launchoption.contextservice.entity.ColdLaunchOptionEntity;
import com.bytedance.minigame.merge.cpapi.apt.api.cpapi.handler.AbsGetLaunchOptionsSyncApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class GetLaunchOptionSyncHandler extends AbsGetLaunchOptionsSyncApiHandler {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
    public ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ColdLaunchOptionEntity coldLaunchOption = ((LaunchInfoService) getContext().getService(LaunchInfoService.class)).getColdLaunchOption();
        AbsGetLaunchOptionsSyncApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsGetLaunchOptionsSyncApiHandler.CallbackParamBuilder.create();
        callbackParamBuilderCreate.path(coldLaunchOption.path);
        callbackParamBuilderCreate.query(coldLaunchOption.query);
        callbackParamBuilderCreate.scene(coldLaunchOption.scene);
        callbackParamBuilderCreate.subScene(coldLaunchOption.subScene);
        callbackParamBuilderCreate.shareTicket(coldLaunchOption.shareTicket);
        callbackParamBuilderCreate.group_id(coldLaunchOption.groupId);
        callbackParamBuilderCreate.refererInfo(coldLaunchOption.refererInfo);
        callbackParamBuilderCreate.extra(coldLaunchOption.extra);
        callbackParamBuilderCreate.isSticky(Boolean.valueOf(coldLaunchOption.isSticky));
        callbackParamBuilderCreate.suggestCreateRoomAutomatically(Boolean.valueOf(coldLaunchOption.suggestCreateRoomAutomatically));
        return buildOkResult(callbackParamBuilderCreate.build());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetLaunchOptionSyncHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
