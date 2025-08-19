package com.ss.android.ugc.aweme.shortvideo.network.impl;

import X.C0GH8;
import X.C0GH9;
import X.InterfaceC2318561FiV;
import X.InterfaceC2318581FiX;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.google.gson.Gson;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.property.EnableNetworkInterceptor;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.network.impl.CreativeNetworkServiceImpl;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes47.dex */
public final class CreativeNetworkServiceImpl implements InterfaceC2318561FiV {
    public final boolean LIZ;

    @Override // X.InterfaceC2318561FiV
    public final String LIZIZ() {
        String API_URL_PREFIX_API = CommonConstants.API_URL_PREFIX_API;
        Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX_API, "API_URL_PREFIX_API");
        return API_URL_PREFIX_API;
    }

    @Override // X.InterfaceC2318561FiV
    public final Gson getGson() {
        Gson gson = GsonProvider.CC.get().getGson();
        Intrinsics.checkNotNullExpressionValue(gson, "getGson(...)");
        return gson;
    }

    public CreativeNetworkServiceImpl() {
        Lazy lazy = EnableNetworkInterceptor.LIZ;
        this.LIZ = ((Boolean) EnableNetworkInterceptor.LIZ.getValue()).booleanValue();
    }

    @Override // X.InterfaceC2318561FiV
    public final C0GH9 LIZJ(final int i, C0GH9 c0gh9) {
        C0GH9 c0gh92 = new C0GH9();
        String str = c0gh9.LIZ;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c0gh92.LIZ = str;
        c0gh92.LIZIZ = c0gh9.LIZIZ;
        List<? extends InterfaceC2318581FiX> list = c0gh9.LJIIJ;
        ArrayList arrayList = new ArrayList();
        InterfaceC2318581FiX interfaceC2318581FiX = new InterfaceC2318581FiX() { // from class: X.1FiW
            @Override // X.InterfaceC2318581FiX
            public final C2321741Fnd LIZ(C2321741Fnd c2321741Fnd) throws Exception {
                long j;
                long jLIZIZ;
                String str2;
                String str3 = "";
                long jCurrentTimeMillis = -1;
                try {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    C2321721Fnb c2321721Fnb = c2321741Fnd.LIZ;
                    if (c2321721Fnb != null && (str2 = c2321721Fnb.LIZ) != null) {
                        str3 = str2;
                    }
                    C1GFP c1gfp = c2321741Fnd.LJFF;
                    if (c1gfp != null) {
                        jLIZIZ = c1gfp.LIZIZ();
                    } else {
                        jLIZIZ = -1;
                    }
                    try {
                        jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                        CreativeNetworkServiceImpl creativeNetworkServiceImpl = this.LIZ;
                        int i2 = i;
                        creativeNetworkServiceImpl.getClass();
                        CreativeNetworkServiceImpl.LIZLLL(str3, (int) jLIZIZ, (int) jCurrentTimeMillis, i2, null);
                        return c2321741Fnd;
                    } catch (Exception e) {
                        e = e;
                        j = jCurrentTimeMillis;
                        jCurrentTimeMillis = jLIZIZ;
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.n.im.CreativeNetworkServiceImpl$buildInterceptorByKmp$interceptor$1", "int", "java/lang/Exception", ProfileManager.VERSION);
                        CreativeNetworkServiceImpl creativeNetworkServiceImpl2 = this.LIZ;
                        int i3 = i;
                        creativeNetworkServiceImpl2.getClass();
                        CreativeNetworkServiceImpl.LIZLLL(str3, (int) jCurrentTimeMillis, (int) j, i3, e);
                        throw e;
                    }
                } catch (Exception e2) {
                    e = e2;
                    j = -1;
                }
            }
        };
        if (list != null) {
            arrayList.addAll(list);
        }
        if (this.LIZ) {
            arrayList.add(interfaceC2318581FiX);
        }
        c0gh92.LJIIJ = arrayList;
        c0gh92.LIZJ = c0gh9.LIZJ;
        c0gh92.LJI = c0gh9.LJI;
        long j = c0gh9.LJI;
        c0gh92.LJII = j;
        c0gh92.LJIIIIZZ = j;
        return c0gh92;
    }

    @Override // X.InterfaceC2318561FiV
    public final <T> T LIZ(String baseUrl, Class<T> api, final int i, C0GH8 c0gh8) {
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(api, "api");
        IBuilder iBuilderCreateBuilder = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(baseUrl);
        if (c0gh8 != null) {
            iBuilderCreateBuilder.needCommonParams(c0gh8.LIZ);
            Object obj = c0gh8.LIZJ;
            if (obj != null) {
                iBuilderCreateBuilder.setCommonExtraInfo(obj);
            }
            List<? extends Interceptor> list = c0gh8.LIZIZ;
            ArrayList arrayList = new ArrayList();
            Interceptor interceptor = new Interceptor() { // from class: X.0jI2
                @Override // com.bytedance.retrofit2.intercept.Interceptor
                public final SsResponse intercept(Interceptor.Chain chain) throws Exception {
                    String url;
                    long j;
                    long jCurrentTimeMillis;
                    Request request;
                    SsResponse ssResponseProceed;
                    long length;
                    long jCurrentTimeMillis2 = -1;
                    try {
                        jCurrentTimeMillis = System.currentTimeMillis();
                        request = chain.request();
                        url = request.getUrl();
                        Intrinsics.checkNotNullExpressionValue(url, "getUrl(...)");
                    } catch (Exception e) {
                        e = e;
                        url = "";
                    }
                    try {
                        ssResponseProceed = chain.proceed(request);
                        length = ssResponseProceed.raw().getBody().length();
                    } catch (Exception e2) {
                        e = e2;
                        j = -1;
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.n.im.CreativeNetworkServiceImpl$buildInterceptor$interceptor$1", "int", "java/lang/Exception", ProfileManager.VERSION);
                        CreativeNetworkServiceImpl creativeNetworkServiceImpl = this.a;
                        int i2 = i;
                        creativeNetworkServiceImpl.getClass();
                        CreativeNetworkServiceImpl.LIZLLL(url, (int) jCurrentTimeMillis2, (int) j, i2, e);
                        throw e;
                    }
                    try {
                        jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        CreativeNetworkServiceImpl creativeNetworkServiceImpl2 = this.a;
                        int i3 = i;
                        creativeNetworkServiceImpl2.getClass();
                        CreativeNetworkServiceImpl.LIZLLL(url, (int) length, (int) jCurrentTimeMillis2, i3, null);
                        return ssResponseProceed;
                    } catch (Exception e3) {
                        e = e3;
                        j = jCurrentTimeMillis2;
                        jCurrentTimeMillis2 = length;
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.n.im.CreativeNetworkServiceImpl$buildInterceptor$interceptor$1", "int", "java/lang/Exception", ProfileManager.VERSION);
                        CreativeNetworkServiceImpl creativeNetworkServiceImpl3 = this.a;
                        int i22 = i;
                        creativeNetworkServiceImpl3.getClass();
                        CreativeNetworkServiceImpl.LIZLLL(url, (int) jCurrentTimeMillis2, (int) j, i22, e);
                        throw e;
                    }
                }
            };
            if (list != null) {
                arrayList.addAll(list);
            }
            if (this.LIZ) {
                arrayList.add(interceptor);
            }
            iBuilderCreateBuilder.addInterceptors(arrayList);
        }
        return (T) iBuilderCreateBuilder.build().create(api);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v9, types: [T, java.lang.Object, java.lang.String] */
    public static void LIZLLL(String str, final int i, final int i2, final int i3, final Exception exc) {
        T t2;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String str2 = "";
        objectRef.element = "";
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = "";
        try {
            ?? path = new URL(str).getPath();
            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
            objectRef.element = path;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.n.im.cre28", "hnetmo", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "effect", false, 2, (Object) null)) {
            try {
                HashMap map = new HashMap();
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"?"}, false, 0, 6, (Object) null);
                if (listSplit$default.size() > 1) {
                    Iterator it = StringsKt__StringsKt.split$default((CharSequence) listSplit$default.get(1), new String[]{"&"}, false, 0, 6, (Object) null).iterator();
                    while (it.hasNext()) {
                        List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) it.next(), new String[]{"="}, false, 0, 6, (Object) null);
                        if (listSplit$default2.size() > 1) {
                            map.put(listSplit$default2.get(0), listSplit$default2.get(1));
                        }
                    }
                }
                Object obj = map.get("panel");
                t2 = str2;
                if (obj != null) {
                    t2 = obj;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.n.im.cre28", "paurp", "java/lang/Exception", ProfileManager.VERSION);
                t2 = str2;
            }
            objectRef2.element = t2;
        }
        CreativeMonitorExperiment.LJII("av_network_req", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.network.impl.CreativeNetworkServiceImpl$handleNetworkMonitor$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:36:0x0094  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.ss.android.ugc.aweme.app.event.EventMapBuilder r4) {
                /*
                    r3 = this;
                    com.ss.android.ugc.aweme.app.event.EventMapBuilder r4 = (com.ss.android.ugc.aweme.app.event.EventMapBuilder) r4
                    java.lang.String r0 = "$this$creativeMobEvent"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                    kotlin.jvm.internal.Ref$ObjectRef<java.lang.String> r0 = r2
                    T r1 = r0.element
                    java.lang.String r1 = (java.lang.String) r1
                    java.lang.String r0 = "path"
                    r4.appendParam(r0, r1)
                    java.lang.String r1 = "size"
                    int r0 = r3
                    r4.appendParam(r1, r0)
                    java.lang.String r1 = "duration"
                    int r0 = r4
                    r4.appendParam(r1, r0)
                    java.lang.String r1 = "act_scene"
                    int r0 = r5
                    r4.appendParam(r1, r0)
                    kotlin.jvm.internal.Ref$ObjectRef<java.lang.String> r0 = r6
                    T r1 = r0.element
                    java.lang.String r1 = (java.lang.String) r1
                    java.lang.String r0 = "effect_panel"
                    r4.appendParam(r0, r1)
                    java.lang.Exception r1 = r7
                    java.lang.String r2 = "error_code"
                    if (r1 != 0) goto L3f
                    r0 = 0
                    r4.appendParam(r2, r0)
                L3c:
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    return r0
                L3f:
                    boolean r0 = r1 instanceof com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException
                    if (r0 == 0) goto L57
                    r0 = -2
                L44:
                    r4.appendParam(r2, r0)
                    java.lang.Exception r0 = r7
                    java.lang.String r1 = r0.getMessage()
                    if (r1 != 0) goto L51
                    java.lang.String r1 = ""
                L51:
                    java.lang.String r0 = "error_msg"
                    r4.appendParam(r0, r1)
                    goto L3c
                L57:
                    boolean r0 = r1 instanceof com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException
                    if (r0 == 0) goto L5d
                    r0 = -3
                    goto L44
                L5d:
                    boolean r0 = r1 instanceof com.ss.android.http.legacy.client.HttpResponseException
                    if (r0 == 0) goto L63
                    r0 = -4
                    goto L44
                L63:
                    boolean r0 = r1 instanceof java.io.IOException
                    if (r0 == 0) goto L69
                    r0 = -5
                    goto L44
                L69:
                    boolean r0 = r1 instanceof com.ss.android.ugc.aweme.base.api.exceptions.local.JSONParseException
                    if (r0 != 0) goto L94
                    java.lang.Throwable r0 = r1.getCause()
                    boolean r0 = r0 instanceof com.ss.android.ugc.aweme.base.api.exceptions.local.JSONParseException
                    if (r0 != 0) goto L94
                    java.lang.Exception r1 = r7
                    boolean r0 = r1 instanceof com.google.gson.JsonSyntaxException
                    if (r0 != 0) goto L94
                    java.lang.Throwable r0 = r1.getCause()
                    boolean r0 = r0 instanceof com.google.gson.JsonSyntaxException
                    if (r0 != 0) goto L94
                    java.lang.Exception r1 = r7
                    boolean r0 = r1 instanceof com.google.gson.stream.MalformedJsonException
                    if (r0 != 0) goto L94
                    java.lang.Throwable r0 = r1.getCause()
                    boolean r0 = r0 instanceof com.google.gson.stream.MalformedJsonException
                    if (r0 != 0) goto L94
                    r0 = -1001(0xfffffffffffffc17, float:NaN)
                    goto L44
                L94:
                    r0 = -6
                    goto L44
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.network.impl.CreativeNetworkServiceImpl$handleNetworkMonitor$1.invoke(java.lang.Object):java.lang.Object");
            }
        });
    }
}
