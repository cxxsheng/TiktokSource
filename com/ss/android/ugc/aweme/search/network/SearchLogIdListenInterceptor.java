package com.ss.android.ugc.aweme.search.network;

import X.C1178280get;
import X.InterfaceC1178290geu;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.ugc.aweme.discover.absettings.SearchLogIdListenInterceptorConfig;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchLogIdListenInterceptor implements Interceptor {
    public static final Lazy<SearchLogIdListenInterceptor> c = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(777));
    public static final Map<String, String> d = (Map) SearchLogIdListenInterceptorConfig.LIZIZ.getValue();
    public final ConcurrentHashSet<InterfaceC1178290geu> a;
    public final ConcurrentHashMap<String, InterfaceC1178290geu> b;

    public /* synthetic */ SearchLogIdListenInterceptor(int i) {
        this();
    }

    public SearchLogIdListenInterceptor() {
        this.a = new ConcurrentHashSet<>();
        this.b = new ConcurrentHashMap<>();
    }

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        SsResponse<?> ssResponseProceed = chain.proceed(request);
        try {
            LIZ(request, ssResponseProceed);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.n.sea317", "int", "java/lang/Exception", ProfileManager.VERSION);
            e.getMessage();
        }
        Intrinsics.checkNotNull(ssResponseProceed);
        return ssResponseProceed;
    }

    public final void LIZ(Request request, SsResponse<Object> ssResponse) {
        List<Header> listHeaders;
        if (request == null || ssResponse == null) {
            return;
        }
        if (request.getPath() != null && d.containsKey(request.getPath()) && (listHeaders = ssResponse.headers()) != null) {
            for (Header header : listHeaders) {
                if (header != null && Intrinsics.areEqual("x-tt-logid", header.getName())) {
                    String str = d.get(request.getPath());
                    String value = header.getValue();
                    if (str != null && value != null) {
                        Iterator<InterfaceC1178290geu> it = this.a.iterator();
                        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                        while (it.hasNext()) {
                            InterfaceC1178290geu next = it.next();
                            if ((next instanceof C1178280get) && ((C1178280get) next).a.get() == null) {
                                it.remove();
                            } else {
                                next.onResponse(str, value);
                            }
                        }
                    }
                }
            }
        }
        InterfaceC1178290geu interfaceC1178290geu = this.b.get(request.getPath());
        if (interfaceC1178290geu != null) {
            List<Header> listHeaders2 = ssResponse.headers();
            Intrinsics.checkNotNullExpressionValue(listHeaders2, "headers(...)");
            for (Header header2 : listHeaders2) {
                if (header2 != null && Intrinsics.areEqual("x-tt-logid", header2.getName())) {
                    if ((interfaceC1178290geu instanceof C1178280get) && ((C1178280get) interfaceC1178290geu).a.get() == null) {
                        this.b.remove(request.getPath());
                    } else {
                        interfaceC1178290geu.onResponse(request.getPath(), header2.getValue());
                    }
                }
            }
        }
    }
}
