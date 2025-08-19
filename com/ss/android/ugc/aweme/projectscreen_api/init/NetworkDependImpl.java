package com.ss.android.ugc.aweme.projectscreen_api.init;

import X.AbstractC1518490pVc;
import X.C1561640qdD;
import X.C1561650qdE;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.ies.android.base.runtime.network.RequestMethod;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ott.sourceui.api.common.bean.CastUrlRedirectResult;
import com.bytedance.ott.sourceui.api.common.bean.Response;
import com.bytedance.ott.sourceui.api.common.interfaces.IGetRedirectUrlCallback;
import com.bytedance.ott.sourceui.api.common.interfaces.INetworkDepend;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.http.AddCommonParam;
import com.bytedance.retrofit2.http.ExtraInfo;
import com.bytedance.retrofit2.http.HEAD;
import com.bytedance.retrofit2.http.HeaderList;
import com.bytedance.retrofit2.http.MaxLength;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Streaming;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.ttnet.INetworkApi;
import com.bytedance.ttnet.http.RequestContext;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes26.dex */
public final class NetworkDependImpl implements INetworkDepend {
    public static final NetworkDependImpl LIZ = new NetworkDependImpl();

    /* loaded from: classes3.dex */
    public interface IRedirectApi {
        @HEAD
        @Streaming
        Call<Void> doHead(@AddCommonParam boolean z, @MaxLength int i, @Url String str, @QueryMap(encode = true) Map<String, String> map, @HeaderList List<Header> list, @ExtraInfo Object obj);
    }

    public static Map LIZ(List list) {
        if (list != null && (!list.isEmpty())) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Header header = (Header) it.next();
                linkedHashMap.put(header.getName(), header.getValue());
            }
            return linkedHashMap;
        }
        return null;
    }

    public static List LIZIZ(Map map) {
        if (map != null && (!map.isEmpty())) {
            LinkedList linkedList = new LinkedList();
            for (Map.Entry entry : map.entrySet()) {
                linkedList.add(new Header((String) entry.getKey(), (String) entry.getValue()));
            }
            return linkedList;
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.INetworkDepend
    public final Response doGet(String url, Map<String, String> headers) {
        INetworkApi iNetworkApi;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Pair<String, String> url2 = UrlUtils.parseUrl(url, linkedHashMap);
            if (url2 == null || (iNetworkApi = (INetworkApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create((String) url2.first).create(INetworkApi.class)) == null) {
                return null;
            }
            SsResponse<String> ssResponseExecute = iNetworkApi.doGet(true, -1, (String) url2.second, linkedHashMap, LIZIZ(headers), null).execute();
            String strBody = ssResponseExecute.body();
            Intrinsics.checkNotNullExpressionValue(strBody, "body(...)");
            return new Response(strBody, ssResponseExecute.code(), ssResponseExecute.raw().getReason(), LIZ(ssResponseExecute.headers()));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro11.ini.NetworkDependImpl", "dog", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.INetworkDepend
    public final Response doHead(String url, Map<String, String> headers) {
        int iIntValue;
        String string;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        try {
            C1561650qdE c1561650qdE = new C1561650qdE(url);
            c1561650qdE.LJFF = "application/json";
            c1561650qdE.LIZJ = false;
            AbstractC1518490pVc abstractC1518490pVcLIZ = C1561640qdD.LIZ(RequestMethod.HEAD, c1561650qdE);
            if (abstractC1518490pVcLIZ == null) {
                return new Response("", -10, "result=null", MapsKt__MapsKt.emptyMap());
            }
            String strLJ = abstractC1518490pVcLIZ.LJ();
            if (strLJ == null) {
                strLJ = "";
            }
            Integer numLIZJ = abstractC1518490pVcLIZ.LIZJ();
            if (numLIZJ != null) {
                iIntValue = numLIZJ.intValue();
            } else {
                iIntValue = -20;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("errorMsg=");
            sb.append(abstractC1518490pVcLIZ.LIZ());
            sb.append(",exception=");
            Throwable thLIZIZ = abstractC1518490pVcLIZ.LIZIZ();
            if (thLIZIZ != null) {
                string = thLIZIZ.toString();
            } else {
                string = null;
            }
            sb.append(string);
            return new Response(strLJ, iIntValue, StringBuilderCache.release(sb), abstractC1518490pVcLIZ.LIZLLL());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro11.ini.NetworkDependImpl", "doHead", "java/lang/Exception", ProfileManager.VERSION);
            return new Response("", -30, e.toString(), MapsKt__MapsKt.emptyMap());
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [T, com.bytedance.ott.sourceui.api.common.bean.CastUrlRedirectResult] */
    @Override // com.bytedance.ott.sourceui.api.common.interfaces.INetworkDepend
    public final void TTNetRedirectUrl(final String originUrl, long j, final IGetRedirectUrlCallback callback) {
        Intrinsics.checkNotNullParameter(originUrl, "originUrl");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Pair<String, String> url = UrlUtils.parseUrl(originUrl, linkedHashMap);
        if (url == null) {
            return;
        }
        IRedirectApi iRedirectApi = (IRedirectApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create((String) url.first).create(IRedirectApi.class);
        RequestContext requestContext = new RequestContext();
        requestContext.force_handle_response = true;
        requestContext.followRedirectInternal = false;
        long j2 = j / 3;
        requestContext.timeout_read = j2;
        requestContext.timeout_connect = j2;
        requestContext.timeout_write = j2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Header("x-ttnet-dns-query-type", ProfileManager.VERSION));
        arrayList.add(new Header("x-ttnet-isolation-info", originUrl));
        Call<Void> callDoHead = iRedirectApi.doHead(true, -1, (String) url.second, linkedHashMap, arrayList, requestContext);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new CastUrlRedirectResult();
        if (callDoHead != null) {
            callDoHead.enqueue(new Callback<Void>() { // from class: X.0qtR
                @Override // com.bytedance.retrofit2.Callback
                public final void onFailure(Call<Void> call, Throwable t2) {
                    Intrinsics.checkNotNullParameter(t2, "t");
                    objectRef.element.setErrorCode(-20);
                    objectRef.element.setFailMsg(t2.getMessage());
                    objectRef.element.setOriginUrl(originUrl);
                    callback.setRedirectUrl(objectRef.element);
                }

                /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
                /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
                @Override // com.bytedance.retrofit2.Callback
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onResponse(com.bytedance.retrofit2.Call<java.lang.Void> r6, com.bytedance.retrofit2.SsResponse<java.lang.Void> r7) {
                    /*
                        r5 = this;
                        kotlin.jvm.internal.Ref$ObjectRef<com.bytedance.ott.sourceui.api.common.bean.CastUrlRedirectResult> r0 = r1     // Catch: java.lang.Throwable -> L70
                        T r1 = r0.element     // Catch: java.lang.Throwable -> L70
                        com.bytedance.ott.sourceui.api.common.bean.CastUrlRedirectResult r1 = (com.bytedance.ott.sourceui.api.common.bean.CastUrlRedirectResult) r1     // Catch: java.lang.Throwable -> L70
                        r2 = 0
                        if (r7 == 0) goto L2f
                        int r0 = r7.code()     // Catch: java.lang.Throwable -> L70
                        java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L70
                    L11:
                        r1.setHttpCode(r0)     // Catch: java.lang.Throwable -> L70
                        kotlin.jvm.internal.Ref$ObjectRef<com.bytedance.ott.sourceui.api.common.bean.CastUrlRedirectResult> r0 = r1     // Catch: java.lang.Throwable -> L70
                        T r1 = r0.element     // Catch: java.lang.Throwable -> L70
                        com.bytedance.ott.sourceui.api.common.bean.CastUrlRedirectResult r1 = (com.bytedance.ott.sourceui.api.common.bean.CastUrlRedirectResult) r1     // Catch: java.lang.Throwable -> L70
                        r0 = 0
                        r1.setErrorCode(r0)     // Catch: java.lang.Throwable -> L70
                        kotlin.jvm.internal.Ref$ObjectRef<com.bytedance.ott.sourceui.api.common.bean.CastUrlRedirectResult> r0 = r1     // Catch: java.lang.Throwable -> L70
                        T r3 = r0.element     // Catch: java.lang.Throwable -> L70
                        com.bytedance.ott.sourceui.api.common.bean.CastUrlRedirectResult r3 = (com.bytedance.ott.sourceui.api.common.bean.CastUrlRedirectResult) r3     // Catch: java.lang.Throwable -> L70
                        if (r7 == 0) goto L36
                        int r1 = r7.code()     // Catch: java.lang.Throwable -> L70
                        r0 = 302(0x12e, float:4.23E-43)
                        if (r1 != r0) goto L36
                        goto L31
                    L2f:
                        r0 = r2
                        goto L11
                    L31:
                        if (r7 == 0) goto L34
                        goto L38
                    L34:
                        r0 = r2
                        goto L3c
                    L36:
                        r0 = r2
                        goto L4c
                    L38:
                        java.util.List r0 = r7.headers()     // Catch: java.lang.Throwable -> L70
                    L3c:
                        java.util.Map r1 = com.ss.android.ugc.aweme.projectscreen_api.init.NetworkDependImpl.LIZ(r0)     // Catch: java.lang.Throwable -> L70
                        if (r1 == 0) goto L36
                        java.lang.String r0 = "Location"
                        java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1     // Catch: java.lang.Throwable -> L70
                        java.lang.Object r0 = r1.get(r0)     // Catch: java.lang.Throwable -> L70
                        java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L70
                    L4c:
                        r3.setRedirectUrl(r0)     // Catch: java.lang.Throwable -> L70
                        kotlin.jvm.internal.Ref$ObjectRef<com.bytedance.ott.sourceui.api.common.bean.CastUrlRedirectResult> r0 = r1     // Catch: java.lang.Throwable -> L70
                        T r1 = r0.element     // Catch: java.lang.Throwable -> L70
                        com.bytedance.ott.sourceui.api.common.bean.CastUrlRedirectResult r1 = (com.bytedance.ott.sourceui.api.common.bean.CastUrlRedirectResult) r1     // Catch: java.lang.Throwable -> L70
                        java.lang.String r0 = r2     // Catch: java.lang.Throwable -> L70
                        r1.setOriginUrl(r0)     // Catch: java.lang.Throwable -> L70
                        kotlin.jvm.internal.Ref$ObjectRef<com.bytedance.ott.sourceui.api.common.bean.CastUrlRedirectResult> r0 = r1     // Catch: java.lang.Throwable -> L70
                        T r1 = r0.element     // Catch: java.lang.Throwable -> L70
                        com.bytedance.ott.sourceui.api.common.bean.CastUrlRedirectResult r1 = (com.bytedance.ott.sourceui.api.common.bean.CastUrlRedirectResult) r1     // Catch: java.lang.Throwable -> L70
                        if (r7 == 0) goto L6c
                        com.bytedance.retrofit2.client.Response r0 = r7.raw()     // Catch: java.lang.Throwable -> L70
                        if (r0 == 0) goto L6c
                        java.lang.String r2 = r0.getReason()     // Catch: java.lang.Throwable -> L70
                    L6c:
                        r1.setFailMsg(r2)     // Catch: java.lang.Throwable -> L70
                        goto Lad
                    L70:
                        r4 = move-exception
                        java.lang.String r3 = "c.s.a.u.aw.pro11.ini.NetworkDependImpl$TTNetRedirectUrl$1"
                        java.lang.String r2 = "ores1"
                        java.lang.String r1 = "java/lang/Throwable"
                        java.lang.String r0 = "1"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> Lbe
                        kotlin.jvm.internal.Ref$ObjectRef<com.bytedance.ott.sourceui.api.common.bean.CastUrlRedirectResult> r0 = r1     // Catch: java.lang.Throwable -> Lbe
                        T r1 = r0.element     // Catch: java.lang.Throwable -> Lbe
                        com.bytedance.ott.sourceui.api.common.bean.CastUrlRedirectResult r1 = (com.bytedance.ott.sourceui.api.common.bean.CastUrlRedirectResult) r1     // Catch: java.lang.Throwable -> Lbe
                        r0 = -10
                        r1.setErrorCode(r0)     // Catch: java.lang.Throwable -> Lbe
                        kotlin.jvm.internal.Ref$ObjectRef<com.bytedance.ott.sourceui.api.common.bean.CastUrlRedirectResult> r0 = r1     // Catch: java.lang.Throwable -> Lbe
                        T r1 = r0.element     // Catch: java.lang.Throwable -> Lbe
                        com.bytedance.ott.sourceui.api.common.bean.CastUrlRedirectResult r1 = (com.bytedance.ott.sourceui.api.common.bean.CastUrlRedirectResult) r1     // Catch: java.lang.Throwable -> Lbe
                        java.lang.String r0 = r4.getMessage()     // Catch: java.lang.Throwable -> Lbe
                        r1.setFailMsg(r0)     // Catch: java.lang.Throwable -> Lbe
                        kotlin.jvm.internal.Ref$ObjectRef<com.bytedance.ott.sourceui.api.common.bean.CastUrlRedirectResult> r0 = r1     // Catch: java.lang.Throwable -> Lbe
                        T r1 = r0.element     // Catch: java.lang.Throwable -> Lbe
                        com.bytedance.ott.sourceui.api.common.bean.CastUrlRedirectResult r1 = (com.bytedance.ott.sourceui.api.common.bean.CastUrlRedirectResult) r1     // Catch: java.lang.Throwable -> Lbe
                        java.lang.String r0 = r2     // Catch: java.lang.Throwable -> Lbe
                        r1.setOriginUrl(r0)     // Catch: java.lang.Throwable -> Lbe
                        com.bytedance.ott.sourceui.api.common.interfaces.IGetRedirectUrlCallback r1 = r3
                        kotlin.jvm.internal.Ref$ObjectRef<com.bytedance.ott.sourceui.api.common.bean.CastUrlRedirectResult> r0 = r1
                        T r0 = r0.element
                        com.bytedance.ott.sourceui.api.common.bean.CastUrlRedirectResult r0 = (com.bytedance.ott.sourceui.api.common.bean.CastUrlRedirectResult) r0
                        r1.setRedirectUrl(r0)
                        if (r6 == 0) goto Lbd
                        goto Lba
                    Lad:
                        com.bytedance.ott.sourceui.api.common.interfaces.IGetRedirectUrlCallback r1 = r3
                        kotlin.jvm.internal.Ref$ObjectRef<com.bytedance.ott.sourceui.api.common.bean.CastUrlRedirectResult> r0 = r1
                        T r0 = r0.element
                        com.bytedance.ott.sourceui.api.common.bean.CastUrlRedirectResult r0 = (com.bytedance.ott.sourceui.api.common.bean.CastUrlRedirectResult) r0
                        r1.setRedirectUrl(r0)
                        if (r6 == 0) goto Lbd
                    Lba:
                        r6.cancel()
                    Lbd:
                        return
                    Lbe:
                        r2 = move-exception
                        com.bytedance.ott.sourceui.api.common.interfaces.IGetRedirectUrlCallback r1 = r3
                        kotlin.jvm.internal.Ref$ObjectRef<com.bytedance.ott.sourceui.api.common.bean.CastUrlRedirectResult> r0 = r1
                        T r0 = r0.element
                        com.bytedance.ott.sourceui.api.common.bean.CastUrlRedirectResult r0 = (com.bytedance.ott.sourceui.api.common.bean.CastUrlRedirectResult) r0
                        r1.setRedirectUrl(r0)
                        if (r6 == 0) goto Lcf
                        r6.cancel()
                    Lcf:
                        throw r2
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1571700qtR.onResponse(com.bytedance.retrofit2.Call, com.bytedance.retrofit2.SsResponse):void");
                }
            });
        }
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.INetworkDepend
    public final Response doPost(String url, Map<String, String> params, Map<String, String> headers) {
        INetworkApi iNetworkApi;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(headers, "headers");
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Pair<String, String> url2 = UrlUtils.parseUrl(url, linkedHashMap);
            if (url2 == null || (iNetworkApi = (INetworkApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create((String) url2.first).create(INetworkApi.class)) == null) {
                return null;
            }
            SsResponse<String> ssResponseExecute = iNetworkApi.doPost(-1, (String) url2.second, linkedHashMap, params, LIZIZ(headers), null).execute();
            String strBody = ssResponseExecute.body();
            Intrinsics.checkNotNullExpressionValue(strBody, "body(...)");
            return new Response(strBody, ssResponseExecute.code(), ssResponseExecute.raw().getReason(), LIZ(ssResponseExecute.headers()));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro11.ini.NetworkDependImpl", "dopo", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.INetworkDepend
    public final Response doPost(String url, String body, Map<String, String> headers, String str) {
        INetworkApi iNetworkApi;
        String str2 = str;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(headers, "headers");
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Pair<String, String> url2 = UrlUtils.parseUrl(url, linkedHashMap);
            if (url2 == null || (iNetworkApi = (INetworkApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create((String) url2.first).create(INetworkApi.class)) == null) {
                return null;
            }
            String str3 = (String) url2.second;
            if (str2 == null) {
                str2 = "application/json";
            }
            Charset charsetForName = Charset.forName("UTF-8");
            Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
            byte[] bytes = body.getBytes(charsetForName);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            SsResponse<String> ssResponseExecute = iNetworkApi.postBody(-1, str3, linkedHashMap, new TypedByteArray(str2, bytes, new String[0]), LIZIZ(headers)).execute();
            String strBody = ssResponseExecute.body();
            Intrinsics.checkNotNullExpressionValue(strBody, "body(...)");
            return new Response(strBody, ssResponseExecute.code(), ssResponseExecute.raw().getReason(), LIZ(ssResponseExecute.headers()));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro11.ini.NetworkDependImpl", "dopo", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
