package com.bytedance.minigame.merge.cpapi.impl.handler.follow;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.FollowService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsFollowOfficialAccountApiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class ApiFollowOfficialAccountHandler extends AbsFollowOfficialAccountApiHandler {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ((FollowService) getContext().getService(FollowService.class)).followOfficialAccount(new FollowService.FollowOfficialAccountListener() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.follow.ApiFollowOfficialAccountHandler.handleApi.1
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.FollowService.FollowOfficialAccountListener
            public void onInternalError(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                ApiFollowOfficialAccountHandler.this.callbackInternalError(msg);
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.FollowService.FollowOfficialAccountListener
            public void onSuccess(int i, String errMsg) {
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                ApiFollowOfficialAccountHandler apiFollowOfficialAccountHandler = ApiFollowOfficialAccountHandler.this;
                AbsFollowOfficialAccountApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsFollowOfficialAccountApiHandler.CallbackParamBuilder.create();
                callbackParamBuilderCreate.errCode(Integer.valueOf(i));
                callbackParamBuilderCreate.errMsg(errMsg);
                apiFollowOfficialAccountHandler.callbackOk(callbackParamBuilderCreate.build());
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.FollowService.FollowOfficialAccountListener
            public void followOfficialAccountFail(String msg, int i) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("errCode", i);
                    ApiFollowOfficialAccountHandler.this.callbackFollowOfficialAccountFail(msg, new SandboxJsonObject(jSONObject));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.mi.me.cp.im.ha.fo.ApiFollowOfficialAccountHandler$handleApi$1", "followOfficialAccountFail", "java/lang/Throwable", ProfileManager.VERSION);
                    ApiFollowOfficialAccountHandler.this.callbackNativeException(th);
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiFollowOfficialAccountHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
