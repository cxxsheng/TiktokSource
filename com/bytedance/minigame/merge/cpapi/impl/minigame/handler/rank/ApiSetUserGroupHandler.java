package com.bytedance.minigame.merge.cpapi.impl.minigame.handler.rank;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.app.minigame.business.social.rank.RankService;
import com.bytedance.minigame.merge.app.minigame.business.social.rank.UserGroupCallback;
import com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsSetUserGroupApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class ApiSetUserGroupHandler extends AbsSetUserGroupApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiSetUserGroupHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsSetUserGroupApiHandler
    public void handleApi(AbsSetUserGroupApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ((RankService) getContext().getService(RankService.class)).setUserGroup(paramParser.groupId, new UserGroupCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.minigame.handler.rank.ApiSetUserGroupHandler.handleApi.1
            @Override // com.bytedance.minigame.merge.app.minigame.business.social.rank.UserGroupCallback
            public void onNullResult() {
                ApiSetUserGroupHandler.this.callbackNullResult();
            }

            @Override // com.bytedance.minigame.merge.app.minigame.business.social.rank.UserGroupCallback
            public void onSucceed() {
                ApiSetUserGroupHandler.this.callbackOk();
            }

            @Override // com.bytedance.minigame.merge.app.minigame.business.social.rank.UserGroupCallback
            public void onException(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                ApiSetUserGroupHandler.this.callbackNativeException(e);
            }

            @Override // com.bytedance.minigame.merge.app.minigame.business.social.rank.UserGroupCallback
            public void onInternalFailed(String extraMsg) {
                Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                ApiSetUserGroupHandler.this.callbackInternalError(extraMsg);
            }

            @Override // com.bytedance.minigame.merge.app.minigame.business.social.rank.UserGroupCallback
            public void onServerError(String errorMessage, int i) {
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                ApiSetUserGroupHandler.this.callbackServerError(errorMessage, String.valueOf(i));
            }

            @Override // com.bytedance.minigame.merge.app.minigame.business.social.rank.UserGroupCallback
            public void onUserGroupParamError(String str, String str2, String str3) {
                ApiSetUserGroupHandler.this.callbackParamError(str, str2, str3);
            }
        });
    }
}
