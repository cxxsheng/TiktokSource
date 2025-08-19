package com.tt.miniapp.report.usability.communication.api;

import X.AbstractC2230681CCh;
import X.C2230671CCg;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes43.dex */
public final class ReportDiagnosePointsApiHandler extends AbstractC2230681CCh {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReportDiagnosePointsApiHandler(final IApiRuntime apiRuntime, final ApiInfoEntity apiInfoEntity) {
        new AbsSyncApiHandler(apiRuntime, apiInfoEntity) { // from class: X.1CCh
            public BdpAppContext mContext;

            public abstract ApiCallbackData handleApi(C2230671CCg c2230671CCg, ApiInvokeInfo apiInvokeInfo);

            public BdpAppContext getContext() {
                return this.mContext;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v0, types: [X.1CCg] */
            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo) {
                return handleApi(new Object(apiInvokeInfo) { // from class: X.1CCg
                    {
                        apiInvokeInfo.getApiName();
                        boolean z = apiInvokeInfo.getParam("isBlank", Boolean.class) instanceof Boolean;
                        boolean z2 = apiInvokeInfo.getParam("webviewId", Integer.class) instanceof Integer;
                        boolean z3 = apiInvokeInfo.getParam("points", JSONArray.class) instanceof JSONArray;
                    }
                }, apiInvokeInfo);
            }

            {
                super(apiRuntime, apiInfoEntity);
                this.mContext = apiRuntime.getAppContext();
            }
        };
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // X.AbstractC2230681CCh
    public ApiCallbackData handleApi(C2230671CCg paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
    }
}
