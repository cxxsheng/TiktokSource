package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import android.app.Activity;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckybirdOpenLynxPopup {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0fz8
            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return "luckybirdOpenLynxPopup";
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) throws JSONException {
                String targetSchema = XCollectionsKt.optString(xReadableMap, "schema", "");
                String strOptString = XCollectionsKt.optString(xReadableMap, "fe_data", "");
                Activity topActivity = LifecycleSDK.getTopActivity();
                if (!(topActivity instanceof FragmentActivity)) {
                    topActivity = null;
                }
                FragmentActivity fragmentActivity = (FragmentActivity) topActivity;
                if (fragmentActivity == null) {
                    C1160410gC4.LIZ("luckybirdOpenLynxPopup", "top activity is not null");
                    XCoreBridgeMethod.onFailure$default(this, c1151110fx4, 0, "top activity is not null", null, 8, null);
                    return;
                }
                if (TextUtils.isEmpty(targetSchema)) {
                    C1160410gC4.LIZ("luckybirdOpenLynxPopup", "schema is null");
                    XCoreBridgeMethod.onFailure$default(this, c1151110fx4, 0, "schema is null", null, 8, null);
                    return;
                }
                if (!C1155470g46.LJIILIIL(targetSchema)) {
                    C1160410gC4.LIZ("luckybirdOpenLynxPopup", "schema is not cat schema");
                    XCoreBridgeMethod.onFailure$default(this, c1151110fx4, 0, "schema is not cat schema", null, 8, null);
                    return;
                }
                if (!TextUtils.isEmpty(targetSchema) && C633902So.LIZIZ(targetSchema)) {
                    targetSchema = C1155740g4X.LIZ(null, targetSchema, null);
                }
                if (!TextUtils.isEmpty(targetSchema)) {
                    C1155410g40 c1155410g40 = C1155410g40.b;
                    Intrinsics.checkExpressionValueIsNotNull(targetSchema, "targetSchema");
                    JSONObject jSONObject = new JSONObject();
                    if (strOptString == null) {
                        strOptString = "";
                    }
                    jSONObject.put("fe_data", strOptString);
                    c1155410g40.showPopup(fragmentActivity, targetSchema, jSONObject, null, false);
                }
                XCoreBridgeMethod.onSuccess$default(this, c1151110fx4, new LinkedHashMap(), null, 4, null);
            }
        };
    }
}
