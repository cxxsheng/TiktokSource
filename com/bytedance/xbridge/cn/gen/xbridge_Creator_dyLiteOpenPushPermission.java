package com.bytedance.xbridge.cn.gen;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_dyLiteOpenPushPermission {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0foG
            public Context a;

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return "dyLiteOpenPushPermission";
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

            /* JADX WARN: Type inference failed for: r1v2, types: [X.0foI] */
            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final void handle(XReadableMap params, final XBridgeMethod.Callback callback, XBridgePlatformType type) throws JSONException {
                boolean z;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                new JSONObject(params.toMap());
                Context context = this.a;
                if (context != null && ((z = context instanceof FragmentActivity))) {
                    final ?? r1 = new InterfaceC1145690foK() { // from class: X.0foI
                        @Override // X.InterfaceC1145690foK
                        public final void LIZ(int i, String dataMsg) throws JSONException {
                            Intrinsics.checkNotNullParameter(dataMsg, "dataMsg");
                            XBridgeMethod.Callback callback2 = callback;
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("success_code", i);
                            jSONObject.put("message", dataMsg);
                            C639802Uv.LIZ(callback2, 1, "success", jSONObject);
                        }
                    };
                    if (z) {
                        C0L29.LIZ((Activity) context, new C0L2B() { // from class: X.0foH
                            @Override // X.C0L2B
                            public final void onPermissionDenied() {
                                InterfaceC1145690foK interfaceC1145690foK = r1;
                                if (interfaceC1145690foK != null) {
                                    interfaceC1145690foK.LIZ(0, "");
                                }
                            }

                            @Override // X.C0L2B
                            public final void onPermissionGranted() {
                                InterfaceC1145690foK interfaceC1145690foK = r1;
                                if (interfaceC1145690foK != null) {
                                    interfaceC1145690foK.LIZ(1, "");
                                }
                            }
                        });
                        return;
                    } else {
                        C639802Uv.LIZ(callback, 0, "fail", new JSONObject());
                        return;
                    }
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("err_msg", "context is null or not FragmentActivity");
                C639802Uv.LIZ(callback, 0, "fail", jSONObject);
            }
        };
    }
}
