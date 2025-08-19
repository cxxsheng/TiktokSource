package com.bytedance.minigame.merge.cpapi.impl.handler.open.aweme;

import android.os.Bundle;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.fansgroup.FansGroupService;
import com.bytedance.minigame.merge.appbase.service.protocol.fansgroup.JoinGroupCallBack;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsAwemeJoinGroupApiHandler;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class AwemeJoinGroupApiHandler extends AbsAwemeJoinGroupApiHandler {
    public static final Companion Companion = new Companion();
    public static final int ERR_GROUP_NOT_AUTH = 21000;

    public static final class Companion {
        public final int getERR_GROUP_NOT_AUTH() {
            return AwemeJoinGroupApiHandler.ERR_GROUP_NOT_AUTH;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwemeJoinGroupApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsAwemeJoinGroupApiHandler
    public void handleApi(final AbsAwemeJoinGroupApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        Bundle bundle = new Bundle();
        bundle.putString("groupid", paramParser.groupid);
        ((FansGroupService) getContext().getService(FansGroupService.class)).joinGroup(bundle, new JoinGroupCallBack() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.open.aweme.AwemeJoinGroupApiHandler.handleApi.1
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.fansgroup.JoinGroupCallBack
            public void onSuccess() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                AbsAwemeJoinGroupApiHandler.ParamParser paramParser2 = paramParser;
                AwemeJoinGroupApiHandler awemeJoinGroupApiHandler = AwemeJoinGroupApiHandler.this;
                jSONObject.put("groupid", paramParser2.groupid);
                jSONObject.put("openid", ((UserInfoManager) awemeJoinGroupApiHandler.getContext().getService(UserInfoManager.class)).requestOpenId());
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("data", jSONObject);
                AwemeJoinGroupApiHandler.this.callbackOk(new SandboxJsonObject(jSONObject2));
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.fansgroup.JoinGroupCallBack
            public void onFailure(int i, String errMsg) {
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                if (i == AwemeJoinGroupApiHandler.Companion.getERR_GROUP_NOT_AUTH()) {
                    AwemeJoinGroupApiHandler.this.callbackGroupNotAuthorized();
                } else {
                    AwemeJoinGroupApiHandler.this.callbackError(errMsg);
                }
            }
        });
    }
}
