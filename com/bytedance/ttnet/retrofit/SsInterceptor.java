package com.bytedance.ttnet.retrofit;

import O.O;
import X.C1882730yz6;
import X.C20214613wT;
import X.C21715719s0;
import X.C443340HJx;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.frameworks.baselib.network.http.NetworkParams;
import com.bytedance.frameworks.baselib.network.http.retrofit.BaseSsInterceptor;
import com.bytedance.frameworks.baselib.network.http.util.UrlBuilder;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.frameworks.core.encrypt.RequestEncryptUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.RetrofitMetrics;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.client.Response;
import com.bytedance.ttnet.clientkey.ClientKeyManager;
import com.bytedance.ttnet.http.HttpRequestInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes41.dex */
public final class SsInterceptor extends BaseSsInterceptor {
    public static volatile boolean sEncryptQueryEnabled;
    public static volatile boolean sHttpInfoInjectedByInterceptor;

    public static void EnableEncryptQuery(boolean z) {
        sEncryptQueryEnabled = z;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.retrofit.BaseSsInterceptor
    public Request processBeforeSendRequest(Request request) {
        Request requestProcessBeforeSendRequest = super.processBeforeSendRequest(request);
        String strValueOf = null;
        if (requestProcessBeforeSendRequest == null) {
            return null;
        }
        if (!sHttpInfoInjectedByInterceptor) {
            HttpRequestInfo.injectCreate();
            sHttpInfoInjectedByInterceptor = true;
        }
        Request.Builder builderNewBuilder = requestProcessBeforeSendRequest.newBuilder();
        String url = requestProcessBeforeSendRequest.getUrl();
        ArrayList arrayList = new ArrayList();
        if (requestProcessBeforeSendRequest.getHeaders() != null) {
            arrayList.addAll(requestProcessBeforeSendRequest.getHeaders());
        }
        String strTryFilterDupQuery = tryFilterDupQuery(url, requestProcessBeforeSendRequest.getMetrics());
        tryEncryptRequestHeader(strTryFilterDupQuery, builderNewBuilder, arrayList, requestProcessBeforeSendRequest.getMetrics());
        RetrofitMetrics metrics = requestProcessBeforeSendRequest.getMetrics();
        if (C20214613wT.LIZIZ) {
            metrics.genReqTicketStart();
            try {
                if (C443340HJx.LIZIZ(strTryFilterDupQuery).getHost().endsWith(C1882730yz6.LIZ())) {
                    strValueOf = String.valueOf(System.currentTimeMillis());
                }
                if (!StringUtils.isEmpty(strValueOf)) {
                    arrayList.add(new Header("X-SS-REQ-TICKET", strValueOf));
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ttn.ut.RequestTicketUtil", "tryGenReqTicket", "java/lang/Throwable", ProfileManager.VERSION);
            }
            metrics.genReqTicketEnd();
        }
        RetrofitMetrics metrics2 = requestProcessBeforeSendRequest.getMetrics();
        if (C21715719s0.LIZ) {
            if (metrics2 != null) {
                metrics2.preCdnCacheVerifyStart();
            }
            try {
                String strLIZ = C21715719s0.LIZ(C443340HJx.LIZIZ(strTryFilterDupQuery));
                if (!TextUtils.isEmpty(strLIZ)) {
                    arrayList.add(new Header("X-TT-VERIFY-ID", strLIZ));
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.ttn.ut.CdnCacheVerifyUtils", "preProcessingImpl", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
            }
            if (metrics2 != null) {
                metrics2.preCdnCacheVerifyEnd();
            }
        }
        ClientKeyManager clientKeyManagerLJI = ClientKeyManager.LJI();
        RetrofitMetrics metrics3 = requestProcessBeforeSendRequest.getMetrics();
        clientKeyManagerLJI.getClass();
        if (ClientKeyManager.LJIIIIZZ != null && ClientKeyManager.LJIIIZ && !TextUtils.isEmpty(clientKeyManagerLJI.LIZJ) && !TextUtils.isEmpty(clientKeyManagerLJI.LJFF)) {
            if (metrics3 != null) {
                metrics3.addClientKeyStart();
            }
            arrayList.add(new Header("x-bd-client-key", clientKeyManagerLJI.LIZJ));
            arrayList.add(new Header("x-bd-kmsv", clientKeyManagerLJI.LJFF));
            if (metrics3 != null) {
                metrics3.addClientKeyEnd();
            }
        }
        builderNewBuilder.url(strTryFilterDupQuery);
        builderNewBuilder.headers(arrayList);
        return builderNewBuilder.build();
    }

    private void checkCommandHeader(Request request, Response response) {
        List<Header> listHeaders;
        if (NetworkParams.getCommandListener() != null) {
            request.getMetrics().commandListenerStart();
            try {
                String strLIZ = NetworkParams.getCommandListener().LIZ();
                if (!StringUtils.isEmpty(strLIZ) && (listHeaders = response.headers(strLIZ)) != null && listHeaders.size() > 0) {
                    ArrayList arrayList = new ArrayList();
                    Iterator<Header> it = listHeaders.iterator();
                    while (it.hasNext()) {
                        arrayList.add(it.next().getValue());
                    }
                    NetworkParams.getCommandListener().LIZIZ();
                }
            } finally {
                try {
                } finally {
                }
            }
        }
    }

    @Override // com.bytedance.frameworks.baselib.network.http.retrofit.BaseSsInterceptor
    public void processAfterReceiveResponse(Request request, SsResponse ssResponse) {
        super.processAfterReceiveResponse(request, ssResponse);
        if (request != null && ssResponse != null) {
            Response responseRaw = ssResponse.raw();
            checkCommandHeader(request, responseRaw);
            ClientKeyManager clientKeyManagerLJI = ClientKeyManager.LJI();
            synchronized (clientKeyManagerLJI) {
                if (ClientKeyManager.LJIIIIZZ != null && ClientKeyManager.LJIIIZ) {
                    if (request.getMetrics() != null) {
                        request.getMetrics().updateClientKeyStart();
                    }
                    clientKeyManagerLJI.LIZLLL(request, responseRaw);
                    if (request.getMetrics() != null) {
                        request.getMetrics().updateClientKeyEnd();
                    }
                }
            }
            checkRequestTicket(request, responseRaw, null);
        }
    }

    private String tryFilterDupQuery(String str, RetrofitMetrics retrofitMetrics) {
        List list;
        List list2;
        if (StringUtils.isEmpty(str)) {
            return str;
        }
        retrofitMetrics.filterDupQueryStart();
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Pair<String, String> urlWithValueList = UrlUtils.parseUrlWithValueList(str, linkedHashMap);
            if (urlWithValueList == null) {
                return str;
            }
            if (!linkedHashMap.isEmpty()) {
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    if (entry != null && (list2 = (List) entry.getValue()) != null && !list2.isEmpty()) {
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            String str2 = (String) it.next();
                            if (linkedHashSet.contains(str2)) {
                                it.remove();
                            } else {
                                linkedHashSet.add(str2);
                            }
                        }
                    }
                }
            }
            new StringBuilder();
            UrlBuilder urlBuilder = new UrlBuilder(O.C((String) urlWithValueList.first, (String) urlWithValueList.second));
            if (!linkedHashMap.isEmpty()) {
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    if (entry2 != null && entry2.getKey() != null && (list = (List) entry2.getValue()) != null && !list.isEmpty()) {
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            urlBuilder.addParam((String) entry2.getKey(), (String) it2.next());
                        }
                    }
                }
            }
            return urlBuilder.build();
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.ttn.retrofit.SsInterceptor", "tryFilterDupQuery", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return str;
            } finally {
                retrofitMetrics.filterDupQueryEnd();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00be A[Catch: all -> 0x015e, TryCatch #4 {all -> 0x015e, blocks: (B:38:0x00a6, B:41:0x00be, B:43:0x00d4, B:45:0x00da, B:46:0x00de, B:48:0x00e4, B:49:0x00eb, B:51:0x00fe, B:57:0x011d, B:59:0x0125, B:60:0x012c, B:62:0x0132, B:63:0x013f, B:65:0x0148, B:66:0x014c, B:68:0x0155, B:56:0x011a, B:69:0x0158, B:52:0x0109, B:54:0x0113), top: B:88:0x00a6, outer: #0, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void checkRequestTicket(com.bytedance.retrofit2.client.Request r19, com.bytedance.retrofit2.client.Response r20, com.bytedance.ttnet.http.HttpRequestInfo r21) {
        /*
            Method dump skipped, instructions count: 379
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ttnet.retrofit.SsInterceptor.checkRequestTicket(com.bytedance.retrofit2.client.Request, com.bytedance.retrofit2.client.Response, com.bytedance.ttnet.http.HttpRequestInfo):void");
    }

    private void tryEncryptRequestHeader(String str, Request.Builder builder, List<Header> list, RetrofitMetrics retrofitMetrics) {
        if (!sEncryptQueryEnabled) {
            return;
        }
        try {
            LinkedList linkedList = new LinkedList();
            retrofitMetrics.encryptRequestStart();
            String strTryEncryptRequest = RequestEncryptUtils.tryEncryptRequest(str, linkedList);
            retrofitMetrics.encryptRequestEnd();
            if (strTryEncryptRequest != null) {
                builder.url(strTryEncryptRequest);
            }
            if (!linkedList.isEmpty()) {
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    if (pair != null) {
                        list.add(new Header((String) pair.first, (String) pair.second));
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ttn.retrofit.SsInterceptor", "tryEncryptRequestHeader", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
