package com.bytedance.minigame.merge.cpapi.impl.handler.lifecycle;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.lifecycle.contextservice.LifecycleService;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.helper.callback.SimpleOperateListenerWrapper;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsExitMiniProgramApiHandler;
import com.minigame.merge.miniapp.game.directplay.FeedDirectPlayCardService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class ApiExitMiniProgramHandler extends AbsExitMiniProgramApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiExitMiniProgramHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsExitMiniProgramApiHandler
    public void handleApi(AbsExitMiniProgramApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Boolean bool;
        boolean z;
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        Boolean bool2 = paramParser.isFullExit;
        boolean z2 = false;
        if ((bool2 != null && bool2.booleanValue()) || ((bool = paramParser.directly) != null && bool.booleanValue())) {
            z = true;
        } else {
            z = false;
        }
        LifecycleService lifecycleService = (LifecycleService) getContext().getService(LifecycleService.class);
        if (!((FeedDirectPlayCardService) getContext().getService(FeedDirectPlayCardService.class)).launchFromFeedDirectPlay()) {
            z2 = z;
        }
        Boolean bool3 = paramParser.isFullExitWithRemoveTask;
        Intrinsics.checkNotNullExpressionValue(bool3, "paramParser.isFullExitWithRemoveTask");
        lifecycleService.exitApp(z2, bool3.booleanValue(), new SimpleOperateListenerWrapper() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.lifecycle.ApiExitMiniProgramHandler.handleApi.1
            @Override // com.bytedance.bdp.appbase.context.service.operate.SimpleOperateListener
            public void onSuccess() {
                ApiExitMiniProgramHandler.this.callbackOk();
            }

            {
                super(ApiExitMiniProgramHandler.this);
            }
        });
    }
}
