package com.bytedance.xbridge.cn.gen;

import android.app.Activity;
import android.content.Context;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.timon.calendar.TimonCalendarManager;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class xbridge_Creator_requestCalendarAuthority {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0Kxs
            public Context a;

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return "requestCalendarAuthority";
            }

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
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
            public final void handle(XReadableMap params, final XBridgeMethod.Callback callback, XBridgePlatformType type) throws JSONException {
                final Activity activity;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                int iOptInt = XCollectionsKt.optInt(params, "if_guide", 0);
                Context context = this.a;
                if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                    if (iOptInt != 0) {
                        if (iOptInt == 1) {
                            TimonCalendarManager.INSTANCE.getClass();
                            if (TimonCalendarManager.LIZ(activity)) {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("opened", 1);
                                C639802Uv.LIZ(callback, 1, "", jSONObject);
                                return;
                            } else {
                                EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(activity, TokenCert.Companion.with("bpea-dylite-ug-write-calender-event"));
                                ezPermissionRequestBuilderWith.permissions("android.permission.WRITE_CALENDAR");
                                ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.0Kxo
                                    /* JADX WARN: Removed duplicated region for block: B:17:0x0099  */
                                    @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                                    /*
                                        Code decompiled incorrectly, please refer to instructions dump.
                                        To view partially-correct add '--show-bad-code' argument
                                    */
                                    public final void onResult(boolean r19, java.util.List<java.lang.String> r20, java.util.List<java.lang.String> r21) throws org.json.JSONException {
                                        /*
                                            r18 = this;
                                            java.lang.String r0 = "grantedList"
                                            r1 = r20
                                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                                            java.lang.String r0 = "deniedList"
                                            r1 = r21
                                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                                            java.lang.String r5 = "opened"
                                            java.lang.String r4 = ""
                                            r3 = 1
                                            r2 = r18
                                            if (r19 == 0) goto L25
                                            com.bytedance.ies.xbridge.XBridgeMethod$Callback r1 = r1
                                            org.json.JSONObject r0 = new org.json.JSONObject
                                            r0.<init>()
                                            r0.put(r5, r3)
                                            X.C639802Uv.LIZ(r1, r3, r4, r0)
                                            return
                                        L25:
                                            android.app.Activity r14 = r2
                                            r1 = 102609(0x190d1, float:1.43786E-40)
                                            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r14)
                                            java.lang.String r6 = "android.permission.WRITE_CALENDAR"
                                            if (r0 != 0) goto L99
                                            java.lang.Object[] r15 = new java.lang.Object[r3]
                                            r9 = 0
                                            r15[r9] = r6
                                            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r14, r15)
                                            if (r0 != 0) goto L99
                                            com.bytedance.helios.statichook.api.HeliosApiHook r10 = new com.bytedance.helios.statichook.api.HeliosApiHook
                                            r10.<init>()
                                            com.bytedance.helios.statichook.api.ExtraInfo r7 = new com.bytedance.helios.statichook.api.ExtraInfo
                                            java.lang.String r0 = "(Ljava/lang/String;)Z"
                                            r7.<init>(r9, r0)
                                            r8 = 973905795(0x3a0c9f83, float:5.364345E-4)
                                            java.lang.String r1 = java.lang.String.valueOf(r8)
                                            java.lang.String r0 = "auto_cert_"
                                            java.lang.String r0 = r0.concat(r1)
                                            r7.proxyCallerToken = r0
                                            r7.setHashTokenValue(r8)
                                            r7.psm = r9
                                            r11 = 102609(0x190d1, float:1.43786E-40)
                                            java.lang.String r12 = "android/app/Activity"
                                            java.lang.String r13 = "shouldShowRequestPermissionRationale"
                                            java.lang.String r16 = "boolean"
                                            r17 = r7
                                            com.bytedance.helios.statichook.api.Result r1 = r10.preInvoke(r11, r12, r13, r14, r15, r16, r17)
                                            boolean r0 = r1.isIntercept()
                                            if (r0 == 0) goto L99
                                            java.lang.Object r0 = r1.getReturnValue()
                                            java.lang.Boolean r0 = (java.lang.Boolean) r0
                                            boolean r0 = r0.booleanValue()
                                        L7c:
                                            r7 = 2131834758(0x7f113786, float:1.9302635E38)
                                            java.lang.String r6 = "error_message"
                                            if (r0 != 0) goto L9e
                                            com.bytedance.ies.xbridge.XBridgeMethod$Callback r2 = r1
                                            org.json.JSONObject r1 = new org.json.JSONObject
                                            r1.<init>()
                                            r0 = 3
                                            r1.put(r5, r0)
                                            java.lang.String r0 = X.C817760Vvn.LJFF(r7)
                                            r1.put(r6, r0)
                                            X.C639802Uv.LIZ(r2, r3, r4, r1)
                                            return
                                        L99:
                                            boolean r0 = r14.shouldShowRequestPermissionRationale(r6)
                                            goto L7c
                                        L9e:
                                            com.bytedance.ies.xbridge.XBridgeMethod$Callback r2 = r1
                                            org.json.JSONObject r1 = new org.json.JSONObject
                                            r1.<init>()
                                            r0 = 2
                                            r1.put(r5, r0)
                                            java.lang.String r0 = X.C817760Vvn.LJFF(r7)
                                            r1.put(r6, r0)
                                            X.C639802Uv.LIZ(r2, r3, r4, r1)
                                            return
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: X.C538730Kxo.onResult(boolean, java.util.List, java.util.List):void");
                                    }
                                });
                                return;
                            }
                        }
                        return;
                    }
                    TimonCalendarManager.INSTANCE.getClass();
                    if (TimonCalendarManager.LIZ(activity)) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("opened", 1);
                        C639802Uv.LIZ(callback, 1, "", jSONObject2);
                        return;
                    } else {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("opened", 0);
                        C639802Uv.LIZ(callback, 1, "", jSONObject3);
                        return;
                    }
                }
                C639802Uv.LIZ(callback, 0, "failed", new JSONObject());
            }
        };
    }
}
