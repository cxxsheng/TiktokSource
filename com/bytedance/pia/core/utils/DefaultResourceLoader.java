package com.bytedance.pia.core.utils;

import X.C0WAR;
import X.C1FSC;
import X.C1G16;
import X.C1G1A;
import X.C1G1G;
import X.C1GBB;
import X.C1GBK;
import X.InterfaceC1508420pFN;
import X.InterfaceC1526160phz;
import X.InterfaceC410580Fwb;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.pia.core.api.resource.LoadFrom;
import com.bytedance.pia.core.utils.DefaultResourceLoader;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.ExpandCallback;
import com.bytedance.retrofit2.RequestBuilder;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.http.AddCommonParam;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.HeaderList;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Streaming;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.ttnet.utils.RetrofitUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class DefaultResourceLoader implements C1G1A {
    public final C1G1A a;

    /* loaded from: classes3.dex */
    public interface ResourceApi {
        @GET
        @Streaming
        Call<TypedInput> doGet(@AddCommonParam boolean z, @Url String str, @QueryMap(encode = true) Map<String, String> map, @HeaderList List<Header> list);
    }

    public DefaultResourceLoader() {
        this(null);
    }

    public DefaultResourceLoader(C1G1A c1g1a) {
        this.a = c1g1a instanceof DefaultResourceLoader ? null : c1g1a;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x007f  */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.1G16] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1G16 LJ(com.bytedance.retrofit2.SsResponse r6) {
        /*
            java.util.List r2 = r6.headers()
            java.lang.String r0 = "headers()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r2, r0)
            int r1 = kotlin.collections.MapsKt.mapCapacity(r0)
            r0 = 16
            int r0 = kotlin.ranges.RangesKt.coerceAtLeast(r1, r0)
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
            r5.<init>(r0)
            java.util.Iterator r3 = r2.iterator()
        L22:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L47
            java.lang.Object r0 = r3.next()
            com.bytedance.retrofit2.client.Header r0 = (com.bytedance.retrofit2.client.Header) r0
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r1 = r0.getName()
            java.lang.String r0 = r0.getValue()
            r2.<init>(r1, r0)
            java.lang.Object r1 = r2.getFirst()
            java.lang.Object r0 = r2.getSecond()
            r5.put(r1, r0)
            goto L22
        L47:
            java.util.List r1 = r6.headers()
            java.lang.String r0 = "Content-Type"
            java.lang.String r0 = com.bytedance.ttnet.utils.RetrofitUtils.getHeaderValueIgnoreCase(r1, r0)
            okhttp3.MediaType r2 = okhttp3.MediaType.parse(r0)
            if (r2 != 0) goto L88
            java.lang.String r1 = "text/html"
        L59:
            java.lang.String r2 = "UTF-8"
        L5b:
            int r3 = r6.code()
            com.bytedance.retrofit2.client.Response r0 = r6.raw()
            java.lang.String r0 = r0.getReason()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L7f
            java.lang.String r4 = "OK"
        L6f:
            java.lang.Object r0 = r6.body()
            com.bytedance.retrofit2.mime.TypedInput r0 = (com.bytedance.retrofit2.mime.TypedInput) r0
            java.io.InputStream r6 = r0.in()
            X.1G16 r0 = new X.1G16
            r0.<init>()
            return r0
        L7f:
            com.bytedance.retrofit2.client.Response r0 = r6.raw()
            java.lang.String r4 = r0.getReason()
            goto L6f
        L88:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r2.type()
            r1.append(r0)
            r0 = 47
            r1.append(r0)
            java.lang.String r0 = r2.subtype()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.nio.charset.Charset r0 = r2.charset()
            if (r0 == 0) goto L59
            java.lang.String r2 = r0.toString()
            if (r2 != 0) goto L5b
            goto L59
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.pia.core.utils.DefaultResourceLoader.LJ(com.bytedance.retrofit2.SsResponse):X.1G16");
    }

    public static Call LIZLLL(String str, Map map) {
        ResourceApi resourceApi;
        InterfaceC410580Fwb interfaceC410580FwbCreate;
        HashMap map2 = new HashMap();
        Pair<String, String> url = UrlUtils.parseUrl(str, map2);
        ArrayList arrayList = null;
        if (map != null) {
            arrayList = new ArrayList(map.size());
            for (Map.Entry entry : map.entrySet()) {
                arrayList.add(new Header((String) entry.getKey(), (String) entry.getValue()));
            }
        }
        C1G1G<InterfaceC410580Fwb> c1g1g = C1GBB.LJFF;
        if (c1g1g == null || (interfaceC410580FwbCreate = c1g1g.create()) == null || (resourceApi = (ResourceApi) interfaceC410580FwbCreate.create((String) url.first, ResourceApi.class)) == null) {
            resourceApi = (ResourceApi) RetrofitUtils.createSsService((String) url.first, ResourceApi.class);
        }
        return resourceApi.doGet(false, (String) url.second, map2, arrayList);
    }

    @Override // X.C1G1A
    public final C0WAR LIZ(InterfaceC1526160phz request, LoadFrom loadFrom) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(loadFrom, "loadFrom");
        Intrinsics.checkNotNullParameter(request, "request");
        C1G16 c1g16LJ = null;
        try {
            C1G1A c1g1a = this.a;
            if (c1g1a != null) {
                objCreateFailure = c1g1a.LIZ(request, loadFrom);
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pi.co.ut.DefaultResourceLoader", "lo", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        C0WAR c0war = (C0WAR) objCreateFailure;
        if (c0war != null) {
            C1GBK.LJI(6, "[Resource] Custom resource loader load success.", null);
            return c0war;
        }
        C1GBK.LJI(6, "[Resource] Custom resource loader load failed, fallback to default resource loader.", null);
        try {
            String string = request.getUrl().toString();
            Intrinsics.checkNotNullExpressionValue(string, "request.url.toString()");
            SsResponse ssResponseExecute = LIZLLL(string, request.getRequestHeaders()).execute();
            Intrinsics.checkNotNullExpressionValue(ssResponseExecute, "call.execute()");
            c1g16LJ = LJ(ssResponseExecute);
            return c1g16LJ;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.pi.co.ut.DefaultResourceLoader", "loadOnlineInternal", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure2);
            if (thM1869exceptionOrNullimpl != null) {
                C1GBK.LJI(4, "[Resource] Load online failed:", thM1869exceptionOrNullimpl);
            }
            return c1g16LJ;
        }
    }

    public final C1FSC LIZJ(InterfaceC1526160phz request, final InterfaceC1508420pFN<C0WAR> interfaceC1508420pFN, final InterfaceC1508420pFN<Throwable> interfaceC1508420pFN2) {
        Intrinsics.checkNotNullParameter(request, "request");
        C1GBK.LJI(6, "[Resource] Custom resource loader load failed, fallback to default resource loader.", null);
        try {
            String string = request.getUrl().toString();
            Intrinsics.checkNotNullExpressionValue(string, "request.url.toString()");
            final Call callLIZLLL = LIZLLL(string, request.getRequestHeaders());
            callLIZLLL.enqueue(new ExpandCallback<TypedInput>() { // from class: X.1G17
                @Override // com.bytedance.retrofit2.ExpandCallback
                public final void onAsyncPreRequest(RequestBuilder requestBuilder) {
                }

                @Override // com.bytedance.retrofit2.Callback
                public final void onResponse(Call<TypedInput> call, SsResponse<TypedInput> ssResponse) {
                }

                @Override // com.bytedance.retrofit2.Callback
                public final void onFailure(Call<TypedInput> call, Throwable th) {
                    InterfaceC1508420pFN<Throwable> interfaceC1508420pFN3 = interfaceC1508420pFN2;
                    if (interfaceC1508420pFN3 != null) {
                        interfaceC1508420pFN3.accept(th);
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.bytedance.retrofit2.ExpandCallback
                public final void onAsyncResponse(Call<TypedInput> call, SsResponse<TypedInput> ssResponse) {
                    Object objCreateFailure;
                    InterfaceC1508420pFN<C0WAR> interfaceC1508420pFN3;
                    C1GBK.LJI(6, "[Resource] response start.", null);
                    if (ssResponse == null) {
                        InterfaceC1508420pFN<Throwable> interfaceC1508420pFN4 = interfaceC1508420pFN2;
                        if (interfaceC1508420pFN4 != null) {
                            interfaceC1508420pFN4.accept(new NullPointerException("Response is null!"));
                            return;
                        }
                        return;
                    }
                    try {
                        this.getClass();
                        objCreateFailure = DefaultResourceLoader.LJ(ssResponse);
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.pi.co.ut.DefaultResourceLoader$loadOnlineAsyncInternal$1$1", "onAsyncResponse", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    InterfaceC1508420pFN<Throwable> interfaceC1508420pFN5 = interfaceC1508420pFN2;
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null && interfaceC1508420pFN5 != null) {
                        interfaceC1508420pFN5.accept(thM1869exceptionOrNullimpl);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure) || objCreateFailure == null || (interfaceC1508420pFN3 = interfaceC1508420pFN) == 0) {
                        return;
                    }
                    interfaceC1508420pFN3.accept(objCreateFailure);
                }
            });
            return new C1FSC() { // from class: X.1Fns
                @Override // X.C1FSC
                public final void release() {
                    callLIZLLL.cancel();
                }
            };
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pi.co.ut.DefaultResourceLoader", "loadOnlineAsyncInternal", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null && interfaceC1508420pFN2 != null) {
                interfaceC1508420pFN2.accept(thM1869exceptionOrNullimpl);
            }
            return new C1FSC() { // from class: X.1G1C
                @Override // X.C1FSC
                public final void release() {
                }
            };
        }
    }

    @Override // X.C1G1A
    public final C1FSC LIZIZ(final InterfaceC1508420pFN interfaceC1508420pFN, final InterfaceC1508420pFN interfaceC1508420pFN2, final InterfaceC1526160phz request, LoadFrom loadFrom) {
        Intrinsics.checkNotNullParameter(loadFrom, "loadFrom");
        Intrinsics.checkNotNullParameter(request, "request");
        C1G1A c1g1a = this.a;
        if (c1g1a != null) {
            return c1g1a.LIZIZ(new InterfaceC1508420pFN() { // from class: X.1G18
                @Override // X.InterfaceC1508420pFN
                public final void accept(Object obj) {
                    if (obj != null) {
                        C1GBK.LJI(6, "[Resource] Custom resource loader load success.", null);
                        InterfaceC1508420pFN<C0WAR> interfaceC1508420pFN3 = interfaceC1508420pFN;
                        if (interfaceC1508420pFN3 != null) {
                            interfaceC1508420pFN3.accept(obj);
                            return;
                        }
                        return;
                    }
                    this.LIZJ(request, interfaceC1508420pFN, interfaceC1508420pFN2);
                }
            }, new InterfaceC1508420pFN() { // from class: X.1G19
                @Override // X.InterfaceC1508420pFN
                public final void accept(Object obj) {
                    this.LIZJ(request, interfaceC1508420pFN, interfaceC1508420pFN2);
                }
            }, request, loadFrom);
        }
        return LIZJ(request, interfaceC1508420pFN, interfaceC1508420pFN2);
    }
}
