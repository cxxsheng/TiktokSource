package com.bytedance.xbridge.cn.gen;

import X.AbstractC1506330pC0;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class bullet_Creator_handleSharedKv {
    public static BridgeMethod create(final ContextProviderFactory contextProviderFactory) {
        return new AbstractC1506330pC0(contextProviderFactory) { // from class: X.0Ky3
            public final String a;
            public final String b;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            public final JSONObject LIZIZ(int i) throws JSONException {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("code", i);
                return jSONObject;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                this.a = "handleSharedKv";
                this.b = "live_share_js_kv_methods";
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                try {
                    iReturn.onSuccess(LIZJ(getContext(), params));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bri.liv510", "h", "java/lang/Exception", ProfileManager.VERSION);
                    iReturn.onFailed(-1, e.getMessage());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }

            public final JSONObject LIZJ(Context context, JSONObject params) throws JSONException {
                Intrinsics.checkNotNullParameter(params, "params");
                String strOptString = params.optString("key");
                if (context != null && strOptString != null && strOptString.length() != 0) {
                    int iOptInt = params.optInt("action");
                    if (iOptInt != 1) {
                        if (iOptInt != 2) {
                            if (iOptInt != 3) {
                                return LIZIZ(0);
                            }
                            SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, this.b, 0).edit();
                            Intrinsics.checkNotNullExpressionValue(editorEdit, "edit(...)");
                            editorEdit.remove(strOptString).commit();
                            return LIZIZ(1);
                        }
                        JSONObject jSONObjectLIZIZ = LIZIZ(1);
                        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, this.b, 0);
                        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
                        jSONObjectLIZIZ.put("value", sharedPreferences.getString(strOptString, ""));
                        return jSONObjectLIZIZ;
                    }
                    String strOptString2 = params.optString("value");
                    SharedPreferences.Editor editorEdit2 = KevaSpAopHook.getSharedPreferences(context, this.b, 0).edit();
                    Intrinsics.checkNotNullExpressionValue(editorEdit2, "edit(...)");
                    editorEdit2.putString(strOptString, strOptString2).commit();
                    return LIZIZ(1);
                }
                return LIZIZ(0);
            }
        };
    }
}
