package com.bytedance.webx.extension.webview.ttnet;

import X.AbstractC822500W8f;
import X.C0W8O;
import X.C822450W8a;
import X.C822510W8g;
import X.C822540W8j;
import X.InterfaceC822460W8b;
import android.net.Uri;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.bytedance.webx.WebXEnv;
import com.bytedance.webx.core.webview.WebViewContainer;
import com.bytedance.webx.extension.webview.ttnet.TtnetRetrofitApi;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class TtnetExtension extends AbstractC822500W8f<WebViewContainer> implements InterfaceC822460W8b {
    public final C822510W8g g = new AbstractC822500W8f<C0W8O>() { // from class: X.0W8g
        public final C0WT9 g = new C0W8P() { // from class: X.0WT9
            @Override // X.AbstractC822490W8e
            public final AbstractC822500W8f<?> LIZJ() {
                return this.c;
            }

            /* JADX WARN: Removed duplicated region for block: B:12:0x0059 A[PHI: r5
              0x0059: PHI (r5v1 java.util.LinkedHashMap) = (r5v0 java.util.LinkedHashMap), (r5v3 java.util.LinkedHashMap) binds: [B:3:0x0005, B:11:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:19:0x007b  */
            /* JADX WARN: Removed duplicated region for block: B:22:0x0084  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static android.webkit.WebResourceResponse LJJIFFI(com.bytedance.retrofit2.SsResponse r6, java.io.InputStream r7) {
                /*
                    java.util.List r2 = r6.headers()
                    r5 = 0
                    if (r2 == 0) goto L59
                    r0 = 10
                    int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r2, r0)
                    int r1 = kotlin.collections.MapsKt.mapCapacity(r0)
                    r0 = 16
                    int r0 = kotlin.ranges.RangesKt.coerceAtLeast(r1, r0)
                    java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
                    r5.<init>(r0)
                    java.util.Iterator r3 = r2.iterator()
                L20:
                    boolean r0 = r3.hasNext()
                    if (r0 == 0) goto L45
                    java.lang.Object r0 = r3.next()
                    com.bytedance.retrofit2.client.Header r0 = (com.bytedance.retrofit2.client.Header) r0
                    kotlin.Pair r2 = new kotlin.Pair
                    java.lang.String r1 = r0.getName()
                    java.lang.String r0 = r0.getValue()
                    r2.<init>(r1, r0)
                    java.lang.Object r1 = r2.getFirst()
                    java.lang.Object r0 = r2.getSecond()
                    r5.put(r1, r0)
                    goto L20
                L45:
                    java.lang.String r0 = "Content-Type"
                    java.lang.Object r0 = r5.get(r0)
                    java.lang.String r0 = (java.lang.String) r0
                    if (r0 != 0) goto L5b
                    java.lang.String r0 = "content-type"
                    java.lang.Object r0 = r5.get(r0)
                    java.lang.String r0 = (java.lang.String) r0
                    if (r0 != 0) goto L5b
                L59:
                    java.lang.String r0 = "text/html; charset=UTF-8"
                L5b:
                    okhttp3.MediaType r2 = okhttp3.MediaType.parse(r0)
                    if (r2 != 0) goto L8d
                    java.lang.String r1 = "text/html"
                L63:
                    java.lang.String r2 = "utf-8"
                L65:
                    com.bytedance.retrofit2.client.Response r0 = r6.raw()
                    int r3 = r0.getStatus()
                    com.bytedance.retrofit2.client.Response r0 = r6.raw()
                    java.lang.String r0 = r0.getReason()
                    boolean r0 = android.text.TextUtils.isEmpty(r0)
                    if (r0 == 0) goto L84
                    java.lang.String r4 = "OK"
                L7d:
                    android.webkit.WebResourceResponse r0 = new android.webkit.WebResourceResponse
                    r6 = r7
                    r0.<init>(r1, r2, r3, r4, r5, r6)
                    return r0
                L84:
                    com.bytedance.retrofit2.client.Response r0 = r6.raw()
                    java.lang.String r4 = r0.getReason()
                    goto L7d
                L8d:
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = r2.type()
                    r1.append(r0)
                    r0 = 47
                    r1.append(r0)
                    java.lang.String r0 = r2.subtype()
                    r1.append(r0)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.nio.charset.Charset r0 = r2.charset()
                    if (r0 == 0) goto L63
                    java.lang.String r2 = r0.toString()
                    if (r2 != 0) goto L65
                    goto L63
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0WT9.LJJIFFI(com.bytedance.retrofit2.SsResponse, java.io.InputStream):android.webkit.WebResourceResponse");
            }

            @Override // X.C0W8P
            public final WebResourceResponse LJIJJ(WebView webView, WebResourceRequest webResourceRequest) {
                Uri url;
                String strRelease;
                ArrayList arrayList;
                InputStream inputStreamIn;
                WebResourceResponse webResourceResponseLJIJJ = super.LJIJJ(webView, webResourceRequest);
                if (webResourceResponseLJIJJ != null) {
                    return webResourceResponseLJIJJ;
                }
                WebResourceResponse webResourceResponseLJJIFFI = null;
                if (webResourceRequest == null || !webResourceRequest.isForMainFrame() || (url = webResourceRequest.getUrl()) == null) {
                    return null;
                }
                if (url.getHost() != null && url.getScheme() != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(url.getScheme());
                    sb.append("://");
                    sb.append(url.getHost());
                    sb.append("/");
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    strRelease = null;
                }
                if (strRelease == null) {
                    return null;
                }
                Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
                if (requestHeaders != null) {
                    arrayList = new ArrayList(requestHeaders.size());
                    for (Map.Entry<String, String> entry : requestHeaders.entrySet()) {
                        arrayList.add(new Header(entry.getKey(), entry.getValue()));
                    }
                } else {
                    arrayList = null;
                }
                String string = url.toString();
                Intrinsics.checkNotNullExpressionValue(string, "requestUri.toString()");
                Call<TypedInput> callStreamRequest = ((TtnetRetrofitApi) RetrofitUtils.createSsService(strRelease, TtnetRetrofitApi.class)).streamRequest(string, arrayList);
                WebXEnv.LIZIZ();
                C0H2Q.LIZ("TtnetInterceptExtension");
                try {
                    SsResponse<TypedInput> ssResponseExecute = callStreamRequest.execute();
                    if (ssResponseExecute != null) {
                        TypedInput typedInputBody = ssResponseExecute.body();
                        if (typedInputBody != null) {
                            inputStreamIn = typedInputBody.in();
                        } else {
                            inputStreamIn = null;
                        }
                        if (inputStreamIn == null) {
                            callStreamRequest.cancel();
                        }
                        C0H2Q.LIZ("TtnetInterceptExtension");
                        webResourceResponseLJJIFFI = LJJIFFI(ssResponseExecute, inputStreamIn);
                        return webResourceResponseLJJIFFI;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.webx.ext1.we.ttn.TtnetExtension$WebViewContainerClientExtension$mWebViewContainerClientListenerStub$1", "ttnetRequest", "java/lang/Exception", ProfileManager.VERSION);
                    e.toString();
                    C0H2Q.LIZ("TtnetInterceptExtension");
                    callStreamRequest.cancel();
                }
                return webResourceResponseLJJIFFI;
            }
        };

        @Override // X.AbstractC822500W8f
        public final boolean LIZIZ() {
            return this.h.d;
        }

        @Override // X.AbstractC822500W8f
        public final void LIZJ() {
            LIZLLL("shouldInterceptRequest", this.g, 7000);
        }
    };

    @Override // X.AbstractC822500W8f
    public final void LIZJ() {
        C822540W8j c822540W8j = AbstractC822500W8f.f;
        this.c = "ttnet";
        Intrinsics.checkNotNull(c822540W8j);
        C822540W8j.LIZ(((C822450W8a) LIZ()).getExtendableWebViewClient(), this.g);
    }
}
