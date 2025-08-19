package com.bytedance.minigame.merge.cpapi.impl.handler.open.aweme;

import android.os.Bundle;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.fansgroup.CheckGroupInfoCallBack;
import com.bytedance.minigame.merge.appbase.service.protocol.fansgroup.FansGroupService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsAwemeCheckGroupInfoApiHandler;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class AwemeCheckGroupInfoApiHandler extends AbsAwemeCheckGroupInfoApiHandler {
    public static final Companion Companion = new Companion();
    public static final int ERR_USER_NOT_AUTH = 21000;
    public static final int ERR_SERVICE = 21002;
    public static final int ERR_INTERNAL_ERROR = 21003;

    public static final class Companion {
        public final int getERR_INTERNAL_ERROR() {
            return AwemeCheckGroupInfoApiHandler.ERR_INTERNAL_ERROR;
        }

        public final int getERR_SERVICE() {
            return AwemeCheckGroupInfoApiHandler.ERR_SERVICE;
        }

        public final int getERR_USER_NOT_AUTH() {
            return AwemeCheckGroupInfoApiHandler.ERR_USER_NOT_AUTH;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwemeCheckGroupInfoApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsAwemeCheckGroupInfoApiHandler
    public void handleApi(AbsAwemeCheckGroupInfoApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        Bundle bundle = new Bundle();
        bundle.putString("openid", paramParser.openId);
        ((FansGroupService) getContext().getService(FansGroupService.class)).checkGroupInfo(bundle, new CheckGroupInfoCallBack() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.open.aweme.AwemeCheckGroupInfoApiHandler.handleApi.1
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.fansgroup.CheckGroupInfoCallBack
            public void onSuccess(JSONObject data) throws JSONException {
                Intrinsics.checkNotNullParameter(data, "data");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("groupInfoList", data.opt("group_info_list"));
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("data", jSONObject);
                AwemeCheckGroupInfoApiHandler.this.callbackOk(new SandboxJsonObject(jSONObject2));
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.fansgroup.CheckGroupInfoCallBack
            public void onFailure(int i, String errMsg) {
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                if (i != AwemeCheckGroupInfoApiHandler.Companion.getERR_USER_NOT_AUTH() && i != 40022) {
                    if (i == 10001) {
                        AwemeCheckGroupInfoApiHandler.this.callbackServiceError();
                        return;
                    } else {
                        AwemeCheckGroupInfoApiHandler.this.callbackInternalError();
                        return;
                    }
                }
                AwemeCheckGroupInfoApiHandler.this.callbackUserNotAuthorized();
            }
        });
    }
}
