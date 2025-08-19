package com.bytedance.xbridge.cn.gen;

import X.AbstractC805230Vba;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.prefetchv2.PrefetchRequestKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.api.ICommonRequestApi;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.bytedance.sdk.xbridge.cn.auth.SecurityContextUtils;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.account.business.settings.AccountFetchMethodAddSecurityParamSettings;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class xbridge3_Creator_accountFetch {
    public static IDLXBridgeMethod create() {
        return new AbstractC805230Vba() { // from class: X.0Vbc
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
                Map<String, String> mapMapOf;
                final InterfaceC805240Vbb params = (InterfaceC805240Vbb) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                AccountLog.LIZJ("account_fetch_jsb_bridge", "AccountFetchMethod handle");
                try {
                    ICommonRequestApi commonRequestProxy = BDAccountDelegate.getCommonRequestProxy();
                    Intrinsics.checkNotNullExpressionValue(commonRequestProxy, "getCommonRequestProxy(...)");
                    AbsApiCall<CommonRequestResponse> absApiCall = new AbsApiCall<CommonRequestResponse>() { // from class: X.0VbZ
                        /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
                        /* JADX WARN: Removed duplicated region for block: B:54:0x00d7  */
                        @Override // com.bytedance.sdk.account.api.call.AbsApiCall
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void onResponse(com.bytedance.sdk.account.api.call.BaseApiResponse r9) {
                            /*
                                r8 = this;
                                com.bytedance.sdk.account.api.response.CommonRequestResponse r9 = (com.bytedance.sdk.account.api.response.CommonRequestResponse) r9
                                com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock<X.0Vbd> r5 = r1
                                java.lang.Class<X.0Vbd> r0 = X.InterfaceC805260Vbd.class
                                kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
                                com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel r4 = com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt.createXModel(r0)
                                r6 = r4
                                X.0Vbd r6 = (X.InterfaceC805260Vbd) r6
                                r2 = 0
                                if (r9 == 0) goto Ldd
                                org.json.JSONObject r1 = r9.result
                            L16:
                                java.lang.String r3 = "data"
                                if (r1 == 0) goto L22
                                java.lang.Object r0 = r1.opt(r3)
                                if (r0 != 0) goto Lad
                                if (r1 != 0) goto L26
                            L22:
                                java.util.Map r1 = kotlin.collections.MapsKt.emptyMap()
                            L26:
                                r6.setData(r1)
                                java.lang.String r7 = ""
                                if (r9 == 0) goto L39
                                org.json.JSONObject r1 = r9.result
                                if (r1 == 0) goto L39
                                java.lang.String r0 = "message"
                                java.lang.String r0 = r1.optString(r0)
                                if (r0 != 0) goto L3a
                            L39:
                                r0 = r7
                            L3a:
                                r6.setMessage(r0)
                                if (r9 == 0) goto L44
                                java.lang.String r0 = r9.logId
                                if (r0 == 0) goto L44
                                r7 = r0
                            L44:
                                r6.setLogId(r7)
                                com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel r4 = (com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel) r4
                                r0 = 2
                                com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock.DefaultImpls.onSuccess$default(r5, r4, r2, r0, r2)
                                r4 = 1
                                if (r9 == 0) goto Lac
                                boolean r0 = r9.success
                                if (r0 != r4) goto Lac
                                org.json.JSONObject r0 = r9.result
                                if (r0 == 0) goto Lac
                                java.lang.Object r0 = r0.opt(r3)
                                if (r0 == 0) goto Lac
                                X.0Vbb r0 = r2
                                java.lang.Boolean r1 = r0.getNeedUpdateUserInfo()
                                java.lang.Boolean r0 = java.lang.Boolean.TRUE
                                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                                if (r0 == 0) goto Lac
                                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                                java.lang.String r0 = "fetch success, data: "
                                r1.append(r0)
                                org.json.JSONObject r0 = r9.result
                                if (r0 == 0) goto L83
                                java.lang.Object r0 = r0.opt(r3)
                                if (r0 == 0) goto L83
                                java.lang.String r2 = r0.toString()
                            L83:
                                r1.append(r2)
                                java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                                java.lang.String r0 = "account_fetch_jsb_bridge"
                                com.ss.android.ugc.aweme.account.log.AccountLog.LIZJ(r0, r1)
                                X.0Vbc r3 = r3
                                org.json.JSONObject r2 = r9.result
                                java.lang.String r0 = "result"
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
                                com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
                                android.app.Activity r1 = r0.getCurrentActivity()
                                X.0Vbb r0 = r2
                                java.lang.String r0 = r0.getCallbackSchema()
                                r3.getClass()
                                if (r1 == 0) goto Lac
                                X.C799690VIm.LIZ(r1, r0, r2, r4)
                            Lac:
                                return
                            Lad:
                                boolean r0 = r0 instanceof org.json.JSONArray
                                if (r0 == 0) goto Lcb
                                com.bytedance.sdk.xbridge.cn.utils.ConvertUtils r1 = com.bytedance.sdk.xbridge.cn.utils.ConvertUtils.INSTANCE
                                org.json.JSONObject r0 = r9.result
                                if (r0 == 0) goto Lbd
                                org.json.JSONArray r0 = r0.optJSONArray(r3)
                                if (r0 != 0) goto Lc2
                            Lbd:
                                org.json.JSONArray r0 = new org.json.JSONArray
                                r0.<init>()
                            Lc2:
                                r1.getClass()
                                java.util.List r1 = com.bytedance.sdk.xbridge.cn.utils.ConvertUtils.LIZ(r0)
                                goto L26
                            Lcb:
                                org.json.JSONObject r1 = r9.data
                                if (r1 == 0) goto Ld7
                                com.bytedance.sdk.xbridge.cn.utils.ConvertUtils r0 = com.bytedance.sdk.xbridge.cn.utils.ConvertUtils.INSTANCE
                                java.util.Map r1 = r0.jsonToMap(r1)
                                if (r1 != 0) goto L26
                            Ld7:
                                java.util.Map r1 = kotlin.collections.MapsKt.emptyMap()
                                goto L26
                            Ldd:
                                r1 = r2
                                goto L16
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C805220VbZ.onResponse(com.bytedance.sdk.account.api.call.BaseApiResponse):void");
                        }
                    };
                    if (((Number) AccountFetchMethodAddSecurityParamSettings.LIZ.getValue()).intValue() > 0) {
                        List<String> list = SecurityContextUtils.LIZ;
                        mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("x-security-argus", SecurityContextUtils.LIZLLL(bridgeContext)));
                    } else {
                        mapMapOf = null;
                    }
                    String methodName = params.getMethodName();
                    if (Intrinsics.areEqual(methodName, "GET")) {
                        commonRequestProxy.LIZJ(params.getUrl(), mapMapOf, PrefetchRequestKt.toStringMap(params.getParams()), absApiCall);
                    } else if (Intrinsics.areEqual(methodName, "POST")) {
                        commonRequestProxy.LIZLLL(params.getUrl(), mapMapOf, PrefetchRequestKt.toStringMap(params.getData()), absApiCall);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.com.acc29", "h", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
    }
}
