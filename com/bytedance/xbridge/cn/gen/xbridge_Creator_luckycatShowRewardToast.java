package com.bytedance.xbridge.cn.gen;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.utils.PolarisToastUtils;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatShowRewardToast {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0fIk
            public Context a;

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return "luckycatShowRewardToast";
            }

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod
            public final void setProviderFactory(XContextProviderFactory xContextProviderFactory) {
                Context context;
                setContextProviderFactory(xContextProviderFactory);
                if (xContextProviderFactory != null) {
                    context = (Context) xContextProviderFactory.provideInstance(Context.class);
                } else {
                    context = null;
                }
                this.a = context;
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) throws JSONException {
                boolean z;
                InterfaceC1126030fIc toastService;
                C1126060fIf c1126060fIfLIZ;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                String strOptString = XCollectionsKt.optString(params, "text", "");
                int iOptInt = XCollectionsKt.optInt(params, "amount", 0);
                if (strOptString != null && strOptString.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("err_code", 3);
                    jSONObject.put("err_message", "input_params_empty");
                    C639802Uv.LIZ(callback, 1, "fail", jSONObject);
                    return;
                }
                if (iOptInt > 0 && !TextUtils.isEmpty(strOptString)) {
                    IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
                    if (iGoldBoosterServiceLIZ != null && (toastService = iGoldBoosterServiceLIZ.getToastService()) != null && (c1126060fIfLIZ = toastService.LIZ()) != null) {
                        c1126060fIfLIZ.LIZJ(iOptInt, strOptString);
                    }
                } else {
                    PolarisToastUtils.LIZJ(1, this.a, strOptString);
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("err_code", 0);
                jSONObject2.put("err_message", "");
                C639802Uv.LIZ(callback, 1, "success", jSONObject2);
            }
        };
    }
}
