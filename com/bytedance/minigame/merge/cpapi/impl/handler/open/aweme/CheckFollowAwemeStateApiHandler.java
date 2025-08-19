package com.bytedance.minigame.merge.cpapi.impl.handler.open.aweme;

import android.text.TextUtils;
import com.byted.mgl.merge.service.api.aweme.FollowAwemeCallback;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeService;
import com.bytedance.minigame.merge.appbase.service.protocol.aweme.FollowAwemeModel;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsCheckFollowAwemeStateApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class CheckFollowAwemeStateApiHandler extends AbsCheckFollowAwemeStateApiHandler {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        final AwemeService awemeService = (AwemeService) getContext().getService(AwemeService.class);
        if (!awemeService.hasAwemeDepend()) {
            callbackFeatureNotSupport();
        } else {
            awemeService.getFollowAwemeModel(new AwemeCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.open.aweme.CheckFollowAwemeStateApiHandler.handleApi.1
                @Override // com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeCallback
                public void onFailure(String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    CheckFollowAwemeStateApiHandler.this.callbackFailure(msg);
                }

                @Override // com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeCallback
                public void onSuccess(FollowAwemeModel awemeModel) {
                    Intrinsics.checkNotNullParameter(awemeModel, "awemeModel");
                    if (!awemeModel.getHasFollowedCallback()) {
                        CheckFollowAwemeStateApiHandler.this.callbackFeatureNotSupport();
                        return;
                    }
                    if ((TextUtils.isEmpty(awemeModel.getUid()) || Intrinsics.areEqual("0", awemeModel.getUid())) && TextUtils.isEmpty(awemeModel.getSecUid())) {
                        CheckFollowAwemeStateApiHandler.this.callbackUidIsNull();
                        return;
                    }
                    if (!awemeService.hasLogin()) {
                        CheckFollowAwemeStateApiHandler.this.callbackNotLogin();
                        return;
                    }
                    AwemeService awemeService2 = awemeService;
                    String uid = awemeModel.getUid();
                    String secUid = awemeModel.getSecUid();
                    final CheckFollowAwemeStateApiHandler checkFollowAwemeStateApiHandler = CheckFollowAwemeStateApiHandler.this;
                    awemeService2.checkFollowAwemeState(uid, secUid, new FollowAwemeCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.open.aweme.CheckFollowAwemeStateApiHandler$handleApi$1$onSuccess$1
                        @Override // com.byted.mgl.merge.service.api.aweme.FollowAwemeCallback
                        public void onFollowAwemeResult(Boolean bool) {
                            CheckFollowAwemeStateApiHandler checkFollowAwemeStateApiHandler2 = checkFollowAwemeStateApiHandler;
                            AbsCheckFollowAwemeStateApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsCheckFollowAwemeStateApiHandler.CallbackParamBuilder.create();
                            callbackParamBuilderCreate.hasFollowed(bool);
                            checkFollowAwemeStateApiHandler2.callbackOk(callbackParamBuilderCreate.build());
                        }

                        @Override // com.byted.mgl.merge.service.api.aweme.FollowAwemeCallback
                        public void onFailure(int i, String str) {
                            if (i == -2) {
                                checkFollowAwemeStateApiHandler.callbackFeatureNotSupport();
                                return;
                            }
                            CheckFollowAwemeStateApiHandler checkFollowAwemeStateApiHandler2 = checkFollowAwemeStateApiHandler;
                            if (str == null) {
                                str = "unknown";
                            }
                            checkFollowAwemeStateApiHandler2.callbackFailure(str);
                        }
                    });
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CheckFollowAwemeStateApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
