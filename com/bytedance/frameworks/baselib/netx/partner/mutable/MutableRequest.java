package com.bytedance.frameworks.baselib.netx.partner.mutable;

import X.C1288920jXL;
import X.C1292410jcy;
import com.bytedance.retrofit2.RetrofitMetrics;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.MutableRequestBuilder;
import com.bytedance.retrofit2.client.Request;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class MutableRequest {
    public final boolean LIZ;
    public final MutableUrl LIZIZ;
    public final C1288920jXL LIZJ;
    public final C1292410jcy LIZLLL;
    public final int LJ;
    public int LJFF;
    public boolean LJI;
    public final int LJII;
    public Object LJIIIIZZ;
    public final String LJIIIZ;
    public final Lazy LJIIJ;
    public final RetrofitMetrics LJIIJJI;
    public final Request LJIIL;

    public final Request LIZ() {
        Request.Builder builderNewBuilder = this.LJIIL.newBuilder();
        C1292410jcy c1292410jcy = this.LIZLLL;
        builderNewBuilder.method(c1292410jcy.LIZ, c1292410jcy.LIZIZ);
        builderNewBuilder.url(this.LIZIZ.LIZIZ());
        builderNewBuilder.headers(this.LIZJ.LIZIZ());
        builderNewBuilder.requestPriorityLevel(this.LJ);
        builderNewBuilder.requestPriorityLevel(this.LJFF);
        builderNewBuilder.responseStreaming(this.LJI);
        builderNewBuilder.maxLength(this.LJII);
        builderNewBuilder.setExtraInfo(this.LJIIIIZZ);
        builderNewBuilder.serviceType(this.LJIIIZ);
        for (Map.Entry entry : ((Map) this.LJIIJ.getValue()).entrySet()) {
            Object key = entry.getKey();
            if (!(key instanceof Class)) {
                key = null;
            }
            builderNewBuilder.tag((Class) key, entry.getValue());
        }
        if (this.LIZLLL.LIZLLL) {
            new MutableRequestBuilder().setBuilderRequestBody(builderNewBuilder, this.LIZLLL.LIZJ);
        }
        Request it = builderNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(it, "it");
        it.setMetrics(this.LJIIJJI);
        return it;
    }

    public MutableRequest(Request originRequest) {
        C1288920jXL c1288920jXL;
        Intrinsics.checkNotNullParameter(originRequest, "originRequest");
        this.LJIIL = originRequest;
        this.LIZ = originRequest.isAddCommonParam();
        MutableUrl mutableUrlLIZJ = MutableUrl.LIZJ(originRequest.getUrl());
        Intrinsics.checkNotNullExpressionValue(mutableUrlLIZJ, "MutableUrl.parseUrl(originRequest.url)");
        this.LIZIZ = mutableUrlLIZJ;
        if (originRequest.getHeaders() == null) {
            c1288920jXL = new C1288920jXL(CollectionsKt__CollectionsKt.emptyList());
        } else {
            List<Header> headers = originRequest.getHeaders();
            Intrinsics.checkNotNullExpressionValue(headers, "originRequest.headers");
            c1288920jXL = new C1288920jXL(headers);
        }
        this.LIZJ = c1288920jXL;
        this.LIZLLL = new C1292410jcy(originRequest);
        this.LJ = originRequest.getPriorityLevel();
        this.LJFF = originRequest.getRequestPriorityLevel();
        this.LJI = originRequest.isResponseStreaming();
        this.LJII = originRequest.getMaxLength();
        this.LJIIIIZZ = originRequest.getExtraInfo();
        String serviceType = originRequest.getServiceType();
        Intrinsics.checkNotNullExpressionValue(serviceType, "originRequest.serviceType");
        this.LJIIIZ = serviceType;
        this.LJIIJ = LazyKt__LazyJVMKt.lazy((MutableRequest$tags$2) new Function0<HashMap<Class<?>, Object>>() { // from class: com.bytedance.frameworks.baselib.netx.partner.mutable.MutableRequest$tags$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ HashMap<Class<?>, Object> invoke() {
                return new HashMap<>();
            }
        });
        RetrofitMetrics metrics = originRequest.getMetrics();
        Intrinsics.checkNotNullExpressionValue(metrics, "originRequest.metrics");
        this.LJIIJJI = metrics;
    }

    public final void LIZIZ(Class type, Object obj) {
        Intrinsics.checkNotNullParameter(type, "type");
        ((Map) this.LJIIJ.getValue()).put(type, obj);
    }
}
