package com.bytedance.xbridge.cn.gen;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatApplyContactsPermission {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0foS
            public Context a;

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return "luckycatApplyContactsPermission";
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

            /* JADX WARN: Type inference failed for: r7v0, types: [X.0foO] */
            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final void handle(XReadableMap params, final XBridgeMethod.Callback callback, XBridgePlatformType type) throws JSONException {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                new JSONObject(params.toMap());
                final Context context = this.a;
                if (context != null && (context instanceof FragmentActivity)) {
                    final ?? r7 = new InterfaceC1145690foK() { // from class: X.0foO
                        @Override // X.InterfaceC1145690foK
                        public final void LIZ(int i, String dataMsg) throws JSONException {
                            Intrinsics.checkNotNullParameter(dataMsg, "dataMsg");
                            XBridgeMethod.Callback callback2 = callback;
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("err_code", i);
                            jSONObject.put("err_message", dataMsg);
                            C639802Uv.LIZ(callback2, 1, "success", jSONObject);
                        }
                    };
                    if (context instanceof FragmentActivity) {
                        C0W3K c0w3kLIZIZ = C19343610fH.LIZIZ.LIZIZ();
                        TokenCert tokenCertWith = TokenCert.Companion.with("bpea-contact_jsb_lucky_cat_request_permission");
                        C1146250fpE c1146250fpE = new C1146250fpE();
                        c1146250fpE.LIZJ("js_bridge");
                        C0W32 c0w32 = new C0W32((Activity) context, tokenCertWith, c1146250fpE.LIZ());
                        c0w32.LJI = false;
                        c0w32.LJFF = false;
                        c0w32.LIZLLL = 2;
                        c0w32.LJ = new InterfaceC19353310gq() { // from class: X.0fp7
                            @Override // X.InterfaceC19353310gq
                            public final void onSuccess() {
                                InterfaceC1145690foK interfaceC1145690foK = r7;
                                if (interfaceC1145690foK != null) {
                                    interfaceC1145690foK.LIZ(1, "");
                                }
                            }

                            /* JADX WARN: Removed duplicated region for block: B:19:0x0073  */
                            @Override // X.InterfaceC19353310gq
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void onFail() {
                                /*
                                    r13 = this;
                                    android.content.Context r9 = r2
                                    java.lang.String r0 = "null cannot be cast to non-null type android.app.Activity"
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(r9, r0)
                                    android.app.Activity r9 = (android.app.Activity) r9
                                    r1 = 102609(0x190d1, float:1.43786E-40)
                                    boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r9)
                                    java.lang.String r3 = "android.permission.READ_CONTACTS"
                                    if (r0 != 0) goto L73
                                    r0 = 1
                                    java.lang.Object[] r10 = new java.lang.Object[r0]
                                    r4 = 0
                                    r10[r4] = r3
                                    boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r9, r10)
                                    if (r0 != 0) goto L73
                                    com.bytedance.helios.statichook.api.HeliosApiHook r5 = new com.bytedance.helios.statichook.api.HeliosApiHook
                                    r5.<init>()
                                    com.bytedance.helios.statichook.api.ExtraInfo r12 = new com.bytedance.helios.statichook.api.ExtraInfo
                                    java.lang.String r0 = "(Ljava/lang/String;)Z"
                                    r12.<init>(r4, r0)
                                    r2 = -944819042(0xffffffffc7af349e, float:-89705.234)
                                    java.lang.String r1 = java.lang.String.valueOf(r2)
                                    java.lang.String r0 = "auto_cert_"
                                    java.lang.String r0 = r0.concat(r1)
                                    r12.proxyCallerToken = r0
                                    r12.setHashTokenValue(r2)
                                    r12.psm = r4
                                    r6 = 102609(0x190d1, float:1.43786E-40)
                                    java.lang.String r7 = "android/app/Activity"
                                    java.lang.String r8 = "shouldShowRequestPermissionRationale"
                                    java.lang.String r11 = "boolean"
                                    com.bytedance.helios.statichook.api.Result r1 = r5.preInvoke(r6, r7, r8, r9, r10, r11, r12)
                                    boolean r0 = r1.isIntercept()
                                    if (r0 == 0) goto L73
                                    java.lang.Object r0 = r1.getReturnValue()
                                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                                    boolean r0 = r0.booleanValue()
                                L5d:
                                    java.lang.String r2 = ""
                                    if (r0 == 0) goto L6a
                                    X.0foK r1 = r1
                                    if (r1 == 0) goto L69
                                    r0 = 2
                                    r1.LIZ(r0, r2)
                                L69:
                                    return
                                L6a:
                                    X.0foK r1 = r1
                                    if (r1 == 0) goto L69
                                    r0 = 3
                                    r1.LIZ(r0, r2)
                                    return
                                L73:
                                    boolean r0 = r9.shouldShowRequestPermissionRationale(r3)
                                    goto L5d
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C1146180fp7.onFail():void");
                            }
                        };
                        c0w3kLIZIZ.LJI(c0w32.LIZ());
                        return;
                    }
                    C639802Uv.LIZ(callback, 0, "fail", new JSONObject());
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("err_message", "context is null or not FragmentActivity");
                C639802Uv.LIZ(callback, 0, "fail", jSONObject);
            }
        };
    }
}
