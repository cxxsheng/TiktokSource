package com.ss.android.ugc.aweme.account.business.network;

import X.C0V2F;
import X.C0VP9;
import X.InterfaceC794120Uyl;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class NetworkHelperKt {
    public static final void LIZ(BaseApiResponse baseApiResponse) {
        C0VP9 c0vp9;
        InterfaceC794120Uyl interfaceC794120UylLJIILL;
        String strOptString;
        JSONObject jSONObjectOptJSONObject;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(225));
        if (baseApiResponse != null && baseApiResponse.mErrorCodeTask == null && (c0vp9 = (C0VP9) lazy.getValue()) != null && (interfaceC794120UylLJIILL = c0vp9.LJIILL()) != null && interfaceC794120UylLJIILL.LIZ(baseApiResponse.error)) {
            int i = baseApiResponse.error;
            if (i != 2129) {
                if (i == 4029) {
                    String errorCode = String.valueOf(i);
                    Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                    C0V2F c0v2f = new C0V2F(4029);
                    c0v2f.LIZJ = "check_phone_state";
                    JSONObject jSONObject = baseApiResponse.result;
                    if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) == null || (strOptString = jSONObjectOptJSONObject.optString("url")) == null) {
                        strOptString = "";
                    }
                    c0v2f.LIZLLL = strOptString;
                    baseApiResponse.mErrorCodeTask = c0v2f;
                    return;
                }
                return;
            }
            String errorCode2 = String.valueOf(i);
            Intrinsics.checkNotNullParameter(errorCode2, "errorCode");
            C0V2F c0v2f2 = new C0V2F(2129);
            c0v2f2.LIZJ = "forbid_creating_sub_accounts";
            c0v2f2.LIZLLL = baseApiResponse.errorMsg;
            baseApiResponse.mErrorCodeTask = c0v2f2;
        }
    }
}
