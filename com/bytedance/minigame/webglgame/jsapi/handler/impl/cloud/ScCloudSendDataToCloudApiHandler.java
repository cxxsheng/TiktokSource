package com.bytedance.minigame.webglgame.jsapi.handler.impl.cloud;

import X.C19865212hD;
import X.C489900J2z;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.minigame.merge.miniapp.cloudminigame.base.IBatManManger;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class ScCloudSendDataToCloudApiHandler extends AbsAsyncApiHandler {
    public final IApiRuntime sandboxAppApiRuntime;

    public final IApiRuntime getSandboxAppApiRuntime() {
        return this.sandboxAppApiRuntime;
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(ApiInvokeInfo apiInvokeInfo) throws JSONException {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        String strLIZ = C19865212hD.LIZ();
        Object param = apiInvokeInfo.getParam("data", JSONObject.class);
        if (param instanceof JSONObject) {
            JSONObject jSONObjectLIZLLL = C19865212hD.LIZLLL("ClientGameDataEvent", strLIZ, (JSONObject) param);
            IBatManManger iBatManMangerLIZ = C489900J2z.LIZ();
            if (iBatManMangerLIZ != null) {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZLLL);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "callbackJson.toString()");
                iBatManMangerLIZ.sendMessage(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
            callbackOk();
            return;
        }
        callbackFail("param error", -1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScCloudSendDataToCloudApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.sandboxAppApiRuntime = sandboxAppApiRuntime;
    }
}
