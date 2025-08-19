package com.bytedance.minigame.merge.cpapi.impl.minigame.handler.rank;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.app.minigame.business.social.rank.RankDataCallback;
import com.bytedance.minigame.merge.app.minigame.business.social.rank.RankService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsSetRankDataApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class ApiSetRankDataHandler extends AbsSetRankDataApiHandler {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ((RankService) getContext().getService(RankService.class)).setRankData(apiInvokeInfo.getJsonParams().toJson(), new RankDataCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.minigame.handler.rank.ApiSetRankDataHandler.handleApi.1
            @Override // com.bytedance.minigame.merge.app.minigame.business.social.rank.RankDataCallback
            public void onRequestFail() {
                ApiSetRankDataHandler.this.callbackRequestFail();
            }

            @Override // com.bytedance.minigame.merge.app.minigame.business.social.rank.RankDataCallback
            public void onException(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                ApiSetRankDataHandler.this.callbackNativeException(e);
            }

            @Override // com.bytedance.minigame.merge.app.minigame.business.social.rank.RankDataCallback
            public void onInternalFailed(String extraMsg) {
                Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                ApiSetRankDataHandler.this.callbackInternalError(extraMsg);
            }

            @Override // com.bytedance.minigame.merge.app.minigame.business.social.rank.RankDataCallback
            public void onSucceed(String result) {
                Intrinsics.checkNotNullParameter(result, "result");
                ApiSetRankDataHandler apiSetRankDataHandler = ApiSetRankDataHandler.this;
                AbsSetRankDataApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsSetRankDataApiHandler.CallbackParamBuilder.create();
                callbackParamBuilderCreate.result(result);
                apiSetRankDataHandler.callbackOk(callbackParamBuilderCreate.build());
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiSetRankDataHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
