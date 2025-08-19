package com.bytedance.minigame.merge.cpapi.impl.minigame.handler.rank;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.app.minigame.business.social.rank.RankDataCallback;
import com.bytedance.minigame.merge.app.minigame.business.social.rank.RankService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsGetRankDataApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class ApiGetRankDataHandler extends AbsGetRankDataApiHandler {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ((RankService) getContext().getService(RankService.class)).getRankData(apiInvokeInfo.getJsonParams().toJson(), new RankDataCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.minigame.handler.rank.ApiGetRankDataHandler.handleApi.1
            @Override // com.bytedance.minigame.merge.app.minigame.business.social.rank.RankDataCallback
            public void onRequestFail() {
                ApiGetRankDataHandler.this.callbackRequestFail();
            }

            @Override // com.bytedance.minigame.merge.app.minigame.business.social.rank.RankDataCallback
            public void onException(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                ApiGetRankDataHandler.this.callbackNativeException(e);
            }

            @Override // com.bytedance.minigame.merge.app.minigame.business.social.rank.RankDataCallback
            public void onInternalFailed(String extraMsg) {
                Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                ApiGetRankDataHandler.this.callbackInternalError(extraMsg);
            }

            @Override // com.bytedance.minigame.merge.app.minigame.business.social.rank.RankDataCallback
            public void onSucceed(String result) {
                Intrinsics.checkNotNullParameter(result, "result");
                ApiGetRankDataHandler apiGetRankDataHandler = ApiGetRankDataHandler.this;
                AbsGetRankDataApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsGetRankDataApiHandler.CallbackParamBuilder.create();
                callbackParamBuilderCreate.result(result);
                apiGetRankDataHandler.callbackOk(callbackParamBuilderCreate.build());
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiGetRankDataHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
