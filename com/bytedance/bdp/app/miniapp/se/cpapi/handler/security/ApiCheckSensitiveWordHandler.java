package com.bytedance.bdp.app.miniapp.se.cpapi.handler.security;

import X.AbstractC2226091Bxk;
import com.bytedance.bdp.app.miniapp.business.security.DetectionCallback;
import com.bytedance.bdp.app.miniapp.business.security.SensitiveService;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.security.ApiCheckSensitiveWordHandler;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.unisus.uniservice.security.UnisusSecuritySearchResult;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class ApiCheckSensitiveWordHandler extends AbstractC2226091Bxk {
    public final Lazy LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiCheckSensitiveWordHandler(final IApiRuntime sandboxAppApiRuntime, final ApiInfoEntity apiInfoEntity) {
        new AbsAsyncApiHandler(sandboxAppApiRuntime, apiInfoEntity) { // from class: X.1Bxk
            public final BdpAppContext LIZ;

            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
            public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
                C2226081Bxj c2226081Bxj = new C2226081Bxj(apiInvokeInfo);
                ApiCallbackData apiCallbackData = c2226081Bxj.LIZ;
                if (apiCallbackData != null) {
                    callbackData(apiCallbackData);
                    return;
                }
                final ApiCheckSensitiveWordHandler apiCheckSensitiveWordHandler = (ApiCheckSensitiveWordHandler) this;
                Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
                String appId = apiCheckSensitiveWordHandler.LIZ.getAppInfo().getAppId();
                if (appId != null && appId.length() != 0) {
                    SensitiveService sensitiveService = (SensitiveService) apiCheckSensitiveWordHandler.LIZIZ.getValue();
                    JSONObject jSONObject = c2226081Bxj.LIZIZ;
                    Intrinsics.checkNotNullExpressionValue(jSONObject, "paramParser.words");
                    sensitiveService.detectSensitiveWords(jSONObject, appId, new DetectionCallback() { // from class: X.1Bxl
                        @Override // com.bytedance.bdp.app.miniapp.business.security.DetectionCallback
                        public final void onFail(String errMsg) {
                            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                            apiCheckSensitiveWordHandler.callbackInternalError(errMsg);
                        }

                        @Override // com.bytedance.bdp.app.miniapp.business.security.DetectionCallback
                        public final void LIZ(boolean z, ArrayList<UnisusSecuritySearchResult> arrayList, C473310IaU c473310IaU) {
                            ApiCheckSensitiveWordHandler apiCheckSensitiveWordHandler2 = apiCheckSensitiveWordHandler;
                            C2226111Bxm c2226111Bxm = new C2226111Bxm();
                            c2226111Bxm.LIZ.put("isSensitive", Integer.valueOf(z ? 1 : 0));
                            c2226111Bxm.LIZ.put("errNo", 0);
                            c2226111Bxm.LIZ.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, "checkSensitiveWord: ok");
                            apiCheckSensitiveWordHandler2.callbackOk(c2226111Bxm.LIZ);
                        }
                    });
                    return;
                }
                apiCheckSensitiveWordHandler.callbackCancel();
            }

            {
                super(sandboxAppApiRuntime, apiInfoEntity);
                this.LIZ = sandboxAppApiRuntime.getAppContext();
            }
        };
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(123));
    }
}
