package com.bytedance.xbridge.cn.gen;

import android.app.Activity;
import android.os.Bundle;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class xbridge_Creator_showThemeLoginPanel {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0KlO
            public final String a = "showThemeLoginPanel";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final void handle(XReadableMap params, final XBridgeMethod.Callback callback, XBridgePlatformType type) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                String string = params.getString("theme_id");
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                Bundle bundle = new Bundle();
                bundle.putBoolean("is_from_coin_pendant", true);
                bundle.putString("themeId", string);
                AccountProxyService.showLogin(currentActivity, string, string, bundle, new AccountProxyService.OnLoginCallback() { // from class: X.0KTs
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultOK() throws JSONException {
                        XBridgeMethod.Callback callback2 = callback;
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("status", "loggedIn");
                        jSONObject.put("alreadyLoggedIn", true);
                        callback2.invoke(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("code", 1), TuplesKt.to("msg", "login success"), TuplesKt.to("data", jSONObject)));
                    }

                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultCancelled(Bundle bundle2) throws JSONException {
                        XBridgeMethod.Callback callback2 = callback;
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("status", "cancelled");
                        jSONObject.put("alreadyLoggedIn", false);
                        callback2.invoke(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("code", 0), TuplesKt.to("msg", "login cancel or login fail"), TuplesKt.to("data", jSONObject)));
                    }
                });
            }
        };
    }
}
