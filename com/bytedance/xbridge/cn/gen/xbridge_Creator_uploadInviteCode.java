package com.bytedance.xbridge.cn.gen;

import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_uploadInviteCode {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0fkk
            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return "uploadInviteCode";
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final void handle(XReadableMap params, final XBridgeMethod.Callback callback, XBridgePlatformType type) throws JSONException {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                if (GoldBoosterDowngradeImpl.LIZ().isCanUploadInviteCode() && AccountProxyService.userService().isLogin()) {
                    C1146860fqD.LIZ.LIZIZ(new InterfaceC1150150fvW() { // from class: X.0fkl
                        @Override // X.InterfaceC1150150fvW
                        public final void onFailed() {
                            C639802Uv.LIZ(callback, 0, "fail", new JSONObject());
                        }

                        @Override // X.InterfaceC1150150fvW
                        public final void onSuccess() {
                            C639802Uv.LIZ(callback, 1, "success", new JSONObject());
                        }
                    }, true);
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("err_msg", "can not upload invite code or user has not login");
                C639802Uv.LIZ(callback, 0, "fail", jSONObject);
            }
        };
    }
}
