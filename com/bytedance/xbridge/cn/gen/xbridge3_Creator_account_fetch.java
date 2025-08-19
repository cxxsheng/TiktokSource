package com.bytedance.xbridge.cn.gen;

import X.AbstractC804450VaK;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeResultModelArguments;
import com.ss.android.account.TTAccountInit;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class xbridge3_Creator_account_fetch {
    public static IDLXBridgeMethod create() {
        return new AbstractC804450VaK() { // from class: X.0VZx
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r7v0, types: [X.0VZz, com.bytedance.sdk.account.api.call.AbsApiCall] */
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext iBDXBridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock completionBlock) {
                String strLIZ;
                InterfaceC804230VZy interfaceC804230VZy;
                Pair<String, String> pairLIZ;
                final InterfaceC804280Va3 interfaceC804280Va3 = (InterfaceC804280Va3) xBaseParamModel;
                final long jCurrentTimeMillis = System.currentTimeMillis();
                String host = interfaceC804280Va3.getHost();
                if (host != null && host.length() != 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("https://");
                    sb.append(interfaceC804280Va3.getHost());
                    sb.append(interfaceC804280Va3.getPath());
                    strLIZ = StringBuilderCache.release(sb);
                } else {
                    strLIZ = C0VT7.LIZ(interfaceC804280Va3.getPath());
                }
                ?? r7 = new AbsApiCall<CommonRequestResponse>() { // from class: X.0VZz
                    @Override // com.bytedance.sdk.account.api.call.AbsApiCall
                    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
                    public final void onResponse(CommonRequestResponse commonRequestResponse) {
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                        String str;
                        JSONObject jSONObject;
                        CompletionBlock completionBlock2 = completionBlock;
                        XBaseModel xBaseModelCreateModel = XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC804290Va4.class);
                        InterfaceC804290Va4 interfaceC804290Va4 = (InterfaceC804290Va4) xBaseModelCreateModel;
                        if (commonRequestResponse == null || (jSONObject = commonRequestResponse.result) == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)) == null) {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                        }
                        interfaceC804290Va4.setResponse(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        interfaceC804290Va4.setStatus(Integer.valueOf(CameraPositionSearchWaitTime.DEFAULT));
                        if (commonRequestResponse != null) {
                            str = commonRequestResponse.logId;
                        } else {
                            str = null;
                        }
                        interfaceC804290Va4.setLogId(str);
                        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock2, (XBaseResultModel) xBaseModelCreateModel, null, 2, null);
                        String str2 = this.c.a;
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        JSONObject jSONObject2 = new JSONObject();
                        String host2 = interfaceC804280Va3.getHost();
                        if (host2 != null && host2.length() > 0) {
                            jSONObject2.put("host", interfaceC804280Va3.getHost());
                        }
                        jSONObject2.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, interfaceC804280Va3.getPath());
                        jSONObject2.put("method", interfaceC804280Va3.getMethod());
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                        JSONObject jSONObject3 = new JSONObject();
                        if (commonRequestResponse != null) {
                            jSONObject3.put("code", commonRequestResponse.error);
                            String str3 = commonRequestResponse.errorMsg;
                            if (str3 != null) {
                                jSONObject3.put("message", str3);
                            }
                        }
                        C804270Va2.LIZIZ(str2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3), jCurrentTimeMillis2, null, null, 112);
                    }

                    @Override // com.bytedance.sdk.account.api.call.AbsApiCall
                    public final Map onSendBDAccountEvent(BaseApiResponse baseApiResponse) {
                        Object next;
                        String str;
                        C795340V1t c795340V1t = (C795340V1t) baseApiResponse;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        String callbackSchema = interfaceC804280Va3.getCallbackSchema();
                        if (callbackSchema == null) {
                            callbackSchema = "";
                        }
                        linkedHashMap.put("callback_schema", callbackSchema);
                        if (c795340V1t != null && c795340V1t.LIZ != null && c795340V1t.LIZ.LIZ > 0) {
                            List<C0VTE> list = c795340V1t.headers;
                            Intrinsics.checkExpressionValueIsNotNull(list, "response.headers");
                            Iterator<T> it = list.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    C0VTE it2 = (C0VTE) next;
                                    Intrinsics.checkExpressionValueIsNotNull(it2, "it");
                                    if (StringsKt__StringsJVMKt.equals("X-Tt-Token", it2.LIZ, true)) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            C0VTE c0vte = (C0VTE) next;
                            if (c0vte != null && (str = c0vte.LIZIZ) != null && str.length() != 0) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("path=");
                                sb2.append(interfaceC804280Va3.getPath());
                                sb2.append(", response has userInfo, not has x-tt-token");
                                C0VYC.LIZLLL("UcSdkFetchMethod", StringBuilderCache.release(sb2));
                                linkedHashMap.put(Scene.SCENE_SERVICE, "h5_login");
                            }
                        }
                        return linkedHashMap;
                    }
                };
                HashMap map = new HashMap();
                Map<String, Object> headers = interfaceC804280Va3.getHeaders();
                if (headers != null) {
                    for (Map.Entry<String, Object> entry : headers.entrySet()) {
                        if (entry.getKey().length() > 0 && entry.getValue() != null) {
                            map.put(entry.getKey(), entry.getValue().toString());
                        }
                    }
                }
                C0VY8 c0vy8 = TTAccountInit.LIZJ;
                if (c0vy8 != null && (interfaceC804230VZy = c0vy8.LIZIZ) != null && (pairLIZ = interfaceC804230VZy.LIZ(iBDXBridgeContext)) != null) {
                    Object obj = pairLIZ.first;
                    Intrinsics.checkExpressionValueIsNotNull(obj, "it.first");
                    Object obj2 = pairLIZ.second;
                    Intrinsics.checkExpressionValueIsNotNull(obj2, "it.second");
                    map.put(obj, obj2);
                } else {
                    C0VYC.LJ("UcSdkFetchMethod", "jsbSafeHeaderHandler or safeHeader is null");
                }
                String method = interfaceC804280Va3.getMethod();
                if (method != null) {
                    Locale locale = Locale.ROOT;
                    Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.ROOT");
                    String upperCase = method.toUpperCase(locale);
                    Intrinsics.checkExpressionValueIsNotNull(upperCase, "(this as java.lang.String).toUpperCase(locale)");
                    int iHashCode = upperCase.hashCode();
                    if (iHashCode != 70454) {
                        if (iHashCode == 2461856 && upperCase.equals("POST")) {
                            HashMap map2 = new HashMap();
                            Map<String, Object> data = interfaceC804280Va3.getData();
                            if (data != null) {
                                for (Map.Entry<String, Object> entry2 : data.entrySet()) {
                                    if (entry2.getKey().length() > 0 && entry2.getValue() != null) {
                                        map2.put(entry2.getKey(), entry2.getValue().toString());
                                    }
                                }
                            }
                            ((C801230VOk) C801230VOk.LJIIIIZZ()).LIZLLL(strLIZ, map, map2, r7);
                            return;
                        }
                    } else if (upperCase.equals("GET")) {
                        HashMap map3 = new HashMap();
                        Map<String, Object> params = interfaceC804280Va3.getParams();
                        if (params != null) {
                            for (Map.Entry<String, Object> entry3 : params.entrySet()) {
                                if (entry3.getKey().length() > 0 && entry3.getValue() != null) {
                                    map3.put(entry3.getKey(), entry3.getValue().toString());
                                }
                            }
                        }
                        ((C801230VOk) C801230VOk.LJIIIIZZ()).LIZJ(strLIZ, map, map3, r7);
                        return;
                    }
                }
                CommonRequestResponse commonRequestResponse = new CommonRequestResponse(false);
                commonRequestResponse.errorMsg = "error:unsupported method type";
                commonRequestResponse.mDetailErrorMsg = "error:unsupported method type";
                r7.onResponse(commonRequestResponse);
            }
        };
    }
}
