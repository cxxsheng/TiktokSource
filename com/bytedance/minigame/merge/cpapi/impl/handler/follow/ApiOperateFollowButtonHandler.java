package com.bytedance.minigame.merge.cpapi.impl.handler.follow;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.FollowService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsOperateFollowButtonApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class ApiOperateFollowButtonHandler extends AbsOperateFollowButtonApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiOperateFollowButtonHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsOperateFollowButtonApiHandler
    public void handleApi(AbsOperateFollowButtonApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        FollowService followService = (FollowService) getContext().getService(FollowService.class);
        String str = paramParser.buttonId;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.buttonId");
        String str2 = paramParser.type;
        Intrinsics.checkNotNullExpressionValue(str2, "paramParser.type");
        followService.operateFollowButton(str, str2, new FollowService.OperateFollowButtonListener() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.follow.ApiOperateFollowButtonHandler.handleApi.1
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.FollowService.OperateFollowButtonListener
            public void illegalButtonId() {
                ApiOperateFollowButtonHandler.this.callbackIllegalButtonId();
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.FollowService.OperateFollowButtonListener
            public void nativeViewNotFound() {
                ApiOperateFollowButtonHandler.this.callbackNativeViewNotFound();
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.FollowService.OperateFollowButtonListener
            public void onSuccess() {
                ApiOperateFollowButtonHandler.this.callbackOk();
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.FollowService.OperateFollowButtonListener
            public void onInternalError(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                ApiOperateFollowButtonHandler.this.callbackInternalError(msg);
            }
        });
    }
}
