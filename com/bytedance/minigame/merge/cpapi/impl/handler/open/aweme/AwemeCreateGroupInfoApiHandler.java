package com.bytedance.minigame.merge.cpapi.impl.handler.open.aweme;

import android.os.Bundle;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.fansgroup.CreateGroupInfoCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.fansgroup.FansGroupService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsAwemeCreateGroupInfoApiHandler;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class AwemeCreateGroupInfoApiHandler extends AbsAwemeCreateGroupInfoApiHandler {
    public static final Companion Companion = new Companion();
    public static final int ERR_USER_NOT_AUTH = 21000;
    public static final int ERR_SERVICE = 21002;
    public static final int ERR_INTERNAL_ERROR = 21003;
    public static final int ERR_USER_NOT_REAL_NAME_AUTHENTICATION = 21004;

    public static final class Companion {
        public final int getERR_INTERNAL_ERROR() {
            return AwemeCreateGroupInfoApiHandler.ERR_INTERNAL_ERROR;
        }

        public final int getERR_SERVICE() {
            return AwemeCreateGroupInfoApiHandler.ERR_SERVICE;
        }

        public final int getERR_USER_NOT_AUTH() {
            return AwemeCreateGroupInfoApiHandler.ERR_USER_NOT_AUTH;
        }

        public final int getERR_USER_NOT_REAL_NAME_AUTHENTICATION() {
            return AwemeCreateGroupInfoApiHandler.ERR_USER_NOT_REAL_NAME_AUTHENTICATION;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwemeCreateGroupInfoApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsAwemeCreateGroupInfoApiHandler
    public void handleApi(AbsAwemeCreateGroupInfoApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        Bundle bundle = new Bundle();
        bundle.putString("groupName", paramParser.groupName);
        bundle.putString("groupDesc", paramParser.groupDesc);
        ((FansGroupService) getContext().getService(FansGroupService.class)).createGroupInfo(bundle, new CreateGroupInfoCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.open.aweme.AwemeCreateGroupInfoApiHandler.handleApi.1
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.fansgroup.CreateGroupInfoCallback
            public void onSuccess(JSONObject data) throws JSONException {
                Intrinsics.checkNotNullParameter(data, "data");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("groupid", data.optString("group_id"));
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("data", jSONObject);
                AwemeCreateGroupInfoApiHandler.this.callbackOk(new SandboxJsonObject(jSONObject2));
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.fansgroup.CreateGroupInfoCallback
            public void onFailure(int i, String errMsg) {
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                Companion companion = AwemeCreateGroupInfoApiHandler.Companion;
                if (i != companion.getERR_USER_NOT_AUTH() && i != 40022) {
                    if (i == 10001) {
                        AwemeCreateGroupInfoApiHandler.this.callbackError(companion.getERR_SERVICE(), "service unavailable");
                        return;
                    } else if (i == 20071) {
                        AwemeCreateGroupInfoApiHandler.this.callbackError(companion.getERR_USER_NOT_REAL_NAME_AUTHENTICATION(), "The user has not completed real-name authentication in app");
                        return;
                    } else {
                        AwemeCreateGroupInfoApiHandler.this.callbackError(companion.getERR_INTERNAL_ERROR(), "internal error");
                        return;
                    }
                }
                AwemeCreateGroupInfoApiHandler.this.callbackUserNotAuthorized();
            }
        });
    }
}
