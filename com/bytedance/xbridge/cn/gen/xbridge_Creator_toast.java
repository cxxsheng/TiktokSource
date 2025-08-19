package com.bytedance.xbridge.cn.gen;

import android.text.TextUtils;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class xbridge_Creator_toast {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0L5i
            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return "toast";
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) throws JSONException {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                String strOptString = XCollectionsKt.optString(params, "text", "");
                if (!TextUtils.isEmpty(strOptString)) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(AppContextManager.INSTANCE.getApplicationContext(), strOptString, 0));
                    C639802Uv.LIZ(callback, 1, "success", new JSONObject());
                } else {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("err_msg", "toast text is empty");
                    C639802Uv.LIZ(callback, 0, "fail", jSONObject);
                }
            }
        };
    }
}
