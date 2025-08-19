package com.bytedance.ies.xbridge.network.idl;

import X.C0KPI;
import X.C0KPK;
import X.C0KPM;
import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostLogDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostNetworkDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.network.idl.XRequestMethod;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.Charsets;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class XRequestMethod extends C0KPI {

    public enum RequestMethodType {
        GET(FetchV3Method.METHOD_GET),
        POST("post"),
        PUT("put"),
        DELETE("delete"),
        UNSUPPORTED("unsupported");

        public static final C0KPM Companion = new Object() { // from class: X.0KPM
        };
        public final String method;

        public final String getMethod() {
            return this.method;
        }

        RequestMethodType(String str) {
            this.method = str;
        }
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, final CompletionBlock callback, final XBridgePlatformType type) {
        final RequestMethodType requestMethodTypeValueOf;
        final Object string;
        final C0KPK params = (C0KPK) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        C0KPM c0kpm = RequestMethodType.Companion;
        String method = params.getMethod();
        c0kpm.getClass();
        if (method != null) {
            try {
                Locale ROOT = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                String upperCase = method.toUpperCase(ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                requestMethodTypeValueOf = RequestMethodType.valueOf(upperCase);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.xb.n.idl3.xre14", "gremettybna", "java/lang/Exception", ProfileManager.VERSION);
                requestMethodTypeValueOf = RequestMethodType.UNSUPPORTED;
            }
        } else {
            requestMethodTypeValueOf = RequestMethodType.UNSUPPORTED;
        }
        if (requestMethodTypeValueOf == RequestMethodType.UNSUPPORTED) {
            String method2 = params.getMethod();
            String url = params.getUrl();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Illegal method ");
            sb.append(params.getMethod());
            LIZJ(method2, -3, url, StringBuilderCache.release(sb), type.name(), 0);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Illegal method ");
            sb2.append(params.getMethod());
            CompletionBlock.DefaultImpls.onFailure$default(callback, -3, StringBuilderCache.release(sb2), null, 4, null);
            return;
        }
        final Map<String, Object> header = params.getHeader();
        Object body = params.getBody();
        final String bodyType = params.getBodyType();
        if (body == null) {
            string = "";
        } else if (body instanceof Map) {
            string = new JSONObject((Map) body);
        } else if (body instanceof List) {
            string = new JSONArray((Collection) body);
        } else {
            string = body.toString();
        }
        final Map<String, Object> params2 = params.getParams();
        if (!TextUtils.isEmpty(params.getUrl()) && !TextUtils.isEmpty(params.getMethod())) {
            provideContext(XBaseRuntime.class);
            XBaseRuntime.Companion.getINSTANCE();
            ExecutorService normalExecutor = TTExecutors.getNormalExecutor();
            Intrinsics.checkNotNullExpressionValue(normalExecutor, "getNormalExecutor()");
            normalExecutor.execute(new Runnable() { // from class: X.0KQx
                public CallbackRunnable _d_p;

                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                @Override // java.lang.Runnable
                public final void run() {
                    XBaseRuntime instance;
                    IHostNetworkDepend c1525120pgJ;
                    JSONObject jSONObject;
                    JSONObject jSONObject2;
                    XBaseRuntime instance2;
                    C0KYX c0kyx = C0KYX.LIZ;
                    Map<String, Object> map = header;
                    c0kyx.getClass();
                    LinkedHashMap linkedHashMapLJII = C0KYX.LJII(map);
                    String str = null;
                    if (linkedHashMapLJII.containsKey("content-type")) {
                        str = (String) linkedHashMapLJII.get("content-type");
                    } else if (linkedHashMapLJII.containsKey("Content-Type")) {
                        str = (String) linkedHashMapLJII.get("Content-Type");
                    }
                    String strLIZIZ = C0KYX.LIZIZ(params.getUrl(), params2, type, params.getAddCommonParams());
                    C08DJ c08dj = new C08DJ(params, callback, type, this) { // from class: X.0KPL
                        public final String LIZ;
                        public final String LIZIZ;
                        public final /* synthetic */ CompletionBlock<C0KPF> LIZJ;
                        public final /* synthetic */ XBridgePlatformType LIZLLL;
                        public final /* synthetic */ XRequestMethod LJ;

                        @Override // X.C08DJ
                        public final void LIZJ(int i, Integer num, Throwable throwable) {
                            int i2;
                            int iIntValue;
                            Integer num2;
                            Intrinsics.checkNotNullParameter(throwable, "throwable");
                            if (throwable instanceof NetworkNotAvailabeException) {
                                i2 = -1001;
                            } else {
                                i2 = 0;
                            }
                            XRequestMethod xRequestMethod = this.LJ;
                            String str2 = this.LIZ;
                            String str3 = this.LIZIZ;
                            int iIntValue2 = -408;
                            if (num != null) {
                                iIntValue = num.intValue();
                            } else {
                                iIntValue = -408;
                            }
                            xRequestMethod.LIZJ(str2, i2, str3, throwable.toString(), this.LIZLLL.name(), Integer.valueOf(iIntValue));
                            CompletionBlock<C0KPF> completionBlock = this.LIZJ;
                            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0KPF.class));
                            C0KPF c0kpf = (C0KPF) xBaseModelCreateXModel;
                            if (num != null) {
                                num2 = num;
                            } else {
                                num2 = -408;
                            }
                            c0kpf.setHttpCode(num2);
                            c0kpf.setClientCode(Integer.valueOf(i));
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            if (num != null) {
                                iIntValue2 = num.intValue();
                            }
                            linkedHashMap.put("errCode", Integer.valueOf(iIntValue2));
                            String message = throwable.getMessage();
                            if (message == null) {
                                message = "";
                            }
                            linkedHashMap.put("message", message);
                            linkedHashMap.put("prompts", "");
                            c0kpf.setResponse(linkedHashMap);
                            completionBlock.onFailure(i2, "", (XBaseResultModel) xBaseModelCreateXModel);
                        }

                        {
                            this.LIZJ = completionBlock;
                            this.LIZLLL = xBridgePlatformType;
                            this.LJ = xRequestMethod;
                            this.LIZ = c0kpk.getMethod();
                            this.LIZIZ = c0kpk.getUrl();
                        }

                        @Override // X.C08DJ
                        public final void LIZ(JSONObject body2, LinkedHashMap<String, String> responseHeader, Integer num, int i) {
                            Intrinsics.checkNotNullParameter(body2, "body");
                            Intrinsics.checkNotNullParameter(responseHeader, "responseHeader");
                            CompletionBlock<C0KPF> completionBlock = this.LIZJ;
                            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0KPF.class));
                            C0KPF c0kpf = (C0KPF) xBaseModelCreateXModel;
                            if (num == null) {
                                num = -1;
                            }
                            c0kpf.setHttpCode(num);
                            c0kpf.setClientCode(Integer.valueOf(i));
                            c0kpf.setHeader(responseHeader);
                            try {
                                responseHeader.get("x-tt-logid");
                                c0kpf.setResponse(XBridgeKTXKt.LIZ(body2));
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.ie.xb.n.idl3.XRequestMethod$handle$1$responseCallback$1", "osu", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                        }

                        @Override // X.C08DJ
                        public final Unit LIZIZ(JSONObject body2, LinkedHashMap<String, String> responseHeader, String rawResponse, Throwable throwable, Integer num, int i) {
                            Integer num2 = num;
                            Intrinsics.checkNotNullParameter(body2, "body");
                            Intrinsics.checkNotNullParameter(responseHeader, "responseHeader");
                            Intrinsics.checkNotNullParameter(rawResponse, "rawResponse");
                            Intrinsics.checkNotNullParameter(throwable, "throwable");
                            this.LJ.LIZJ(this.LIZ, 0, this.LIZIZ, throwable.toString(), this.LIZLLL.name(), num2);
                            CompletionBlock<C0KPF> completionBlock = this.LIZJ;
                            String string2 = throwable.toString();
                            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0KPF.class));
                            C0KPF c0kpf = (C0KPF) xBaseModelCreateXModel;
                            if (num2 == null) {
                                num2 = -1;
                            }
                            c0kpf.setHttpCode(num2);
                            c0kpf.setClientCode(Integer.valueOf(i));
                            c0kpf.setHeader(responseHeader);
                            try {
                                responseHeader.get("x-tt-logid");
                                c0kpf.setResponse(XBridgeKTXKt.LIZ(body2));
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.ie.xb.n.idl3.XRequestMethod$handle$1$responseCallback$1", "onParsingFailed", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                            c0kpf.setRawResponse(rawResponse);
                            completionBlock.onFailure(0, string2, (XBaseResultModel) xBaseModelCreateXModel);
                            return Unit.INSTANCE;
                        }
                    };
                    final CompletionBlock<C0KPF> completionBlock = callback;
                    C0KR0 c0kr0 = new C0KR0() { // from class: X.0KQv
                        /* JADX WARN: Removed duplicated region for block: B:54:0x00c1 A[Catch: IOException -> 0x00ca, TryCatch #5 {IOException -> 0x00ca, blocks: (B:32:0x008a, B:52:0x00bc, B:54:0x00c1, B:56:0x00c6), top: B:72:0x0050 }] */
                        /* JADX WARN: Removed duplicated region for block: B:56:0x00c6 A[Catch: IOException -> 0x00ca, TryCatch #5 {IOException -> 0x00ca, blocks: (B:32:0x008a, B:52:0x00bc, B:54:0x00c1, B:56:0x00c6), top: B:72:0x0050 }] */
                        /* JADX WARN: Removed duplicated region for block: B:65:0x00da A[Catch: IOException -> 0x00e3, TryCatch #8 {IOException -> 0x00e3, blocks: (B:63:0x00d5, B:65:0x00da, B:67:0x00df), top: B:75:0x00d5 }] */
                        /* JADX WARN: Removed duplicated region for block: B:67:0x00df A[Catch: IOException -> 0x00e3, TRY_LEAVE, TryCatch #8 {IOException -> 0x00e3, blocks: (B:63:0x00d5, B:65:0x00da, B:67:0x00df), top: B:75:0x00d5 }] */
                        /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
                        @Override // X.C0KR0
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void LIZ(X.C0KTL r20) throws java.lang.Throwable {
                            /*
                                Method dump skipped, instructions count: 235
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C521580KQv.LIZ(X.0KTL):void");
                        }
                    };
                    if (params.getAddCommonParams()) {
                        XRequestMethod xRequestMethod = this;
                        xRequestMethod.getClass();
                        XBaseRuntime xBaseRuntime = (XBaseRuntime) xRequestMethod.provideContext(XBaseRuntime.class);
                        if ((xBaseRuntime == null || (c1525120pgJ = xBaseRuntime.LJIIIIZZ) == null) && ((instance2 = XBaseRuntime.Companion.getINSTANCE()) == null || (c1525120pgJ = instance2.LJIIIIZZ) == null)) {
                            c1525120pgJ = new C1525120pgJ();
                        }
                    } else {
                        XRequestMethod xRequestMethod2 = this;
                        xRequestMethod2.getClass();
                        XBaseRuntime xBaseRuntime2 = (XBaseRuntime) xRequestMethod2.provideContext(XBaseRuntime.class);
                        if ((xBaseRuntime2 == null || (c1525120pgJ = xBaseRuntime2.LJIIIZ) == null) && ((instance = XBaseRuntime.Companion.getINSTANCE()) == null || (c1525120pgJ = instance.LJIIIZ) == null)) {
                            c1525120pgJ = new C1525120pgJ();
                        }
                    }
                    String method3 = requestMethodTypeValueOf.getMethod();
                    String str2 = "application/x-www-form-urlencoded";
                    switch (method3.hashCode()) {
                        case -1335458389:
                            if (method3.equals("delete")) {
                                C0KYX.LJ(strLIZIZ, linkedHashMapLJII, c08dj, c1525120pgJ, params.getAddCommonParams());
                                break;
                            }
                            break;
                        case 102230:
                            if (method3.equals(FetchV3Method.METHOD_GET)) {
                                C0KYX.LJIIIIZZ(strLIZIZ, linkedHashMapLJII, c08dj, c1525120pgJ, params.getAddCommonParams());
                                break;
                            }
                            break;
                        case 111375:
                            if (method3.equals("put")) {
                                Object obj = string;
                                if (obj != null) {
                                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONObject");
                                    jSONObject2 = (JSONObject) obj;
                                } else {
                                    jSONObject2 = new JSONObject();
                                }
                                if (str != null) {
                                    str2 = str;
                                }
                                C0KYX.LJIILL(strLIZIZ, linkedHashMapLJII, str2, jSONObject2, c08dj, c1525120pgJ, params.getAddCommonParams());
                                break;
                            }
                            break;
                        case 3446944:
                            if (method3.equals("post")) {
                                if (str != null) {
                                    str2 = str;
                                }
                                linkedHashMapLJII.put("Content-Type", str2);
                                Object obj2 = string;
                                if (obj2 instanceof String) {
                                    if (Intrinsics.areEqual(bodyType, "base64")) {
                                        byte[] bArrDecode = Base64.decode((String) string, 0);
                                        Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(body, Base64.DEFAULT)");
                                        boolean addCommonParams = params.getAddCommonParams();
                                        c0kyx.getClass();
                                        C0KYX.LJIILIIL(strLIZIZ, linkedHashMapLJII, str2, bArrDecode, c0kr0, c1525120pgJ, addCommonParams);
                                        break;
                                    } else {
                                        byte[] bytes = ((String) string).getBytes(Charsets.UTF_8);
                                        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                                        C0KYX.LJIIL(strLIZIZ, linkedHashMapLJII, str2, bytes, c08dj, c1525120pgJ, params.getAddCommonParams());
                                        break;
                                    }
                                } else {
                                    if (obj2 != null) {
                                        if (obj2 instanceof JSONArray) {
                                            byte[] bytes2 = obj2.toString().getBytes(Charsets.UTF_8);
                                            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                                            C0KYX.LJIIL(strLIZIZ, linkedHashMapLJII, str2, bytes2, c08dj, c1525120pgJ, params.getAddCommonParams());
                                            break;
                                        } else {
                                            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type org.json.JSONObject");
                                            jSONObject = (JSONObject) obj2;
                                        }
                                    } else {
                                        jSONObject = new JSONObject();
                                    }
                                    C0KYX.LJIIJJI(strLIZIZ, linkedHashMapLJII, str2, jSONObject, c08dj, c1525120pgJ, params.getAddCommonParams());
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
            return;
        }
        LIZJ(params.getMethod(), -3, params.getUrl(), "Invalid params", type.name(), 0);
        CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "url or method is empty", null, 4, null);
    }

    public final void LIZJ(final String str, final int i, final String str2, final String str3, final String str4, final Integer num) {
        provideContext(XBaseRuntime.class);
        XBaseRuntime.Companion.getINSTANCE();
        ExecutorService normalExecutor = TTExecutors.getNormalExecutor();
        Intrinsics.checkNotNullExpressionValue(normalExecutor, "getNormalExecutor()");
        normalExecutor.execute(new Runnable() { // from class: X.0KPO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int iIntValue;
                XBaseRuntime instance;
                IHostLogDepend iHostLogDepend;
                String str5 = str;
                String str6 = str2;
                Integer num2 = num;
                int i2 = i;
                String str7 = str3;
                String str8 = str4;
                XRequestMethod xRequestMethod = this;
                try {
                    Pair[] pairArr = new Pair[6];
                    pairArr[0] = TuplesKt.to("method", str5);
                    pairArr[1] = TuplesKt.to("url", str6);
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    } else {
                        iIntValue = -1;
                    }
                    pairArr[2] = TuplesKt.to("statusCode", Integer.valueOf(iIntValue));
                    pairArr[3] = TuplesKt.to("requestErrorCode", Integer.valueOf(i2));
                    pairArr[4] = TuplesKt.to("requestErrorMsg", str7);
                    pairArr[5] = TuplesKt.to("platform", str8);
                    Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                    xRequestMethod.getClass();
                    XBaseRuntime xBaseRuntime = (XBaseRuntime) xRequestMethod.provideContext(XBaseRuntime.class);
                    Unit unitReportJSBFetchError = null;
                    if ((xBaseRuntime != null && (iHostLogDepend = xBaseRuntime.LIZIZ) != null) || ((instance = XBaseRuntime.Companion.getINSTANCE()) != null && (iHostLogDepend = instance.LIZIZ) != null)) {
                        unitReportJSBFetchError = iHostLogDepend.reportJSBFetchError(xRequestMethod.getContextProviderFactory(), mapMutableMapOf);
                    }
                    Result.m1866constructorimpl(unitReportJSBFetchError);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.xb.n.idl3.XRequestMethod$reportJSBFetchError$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        });
    }
}
