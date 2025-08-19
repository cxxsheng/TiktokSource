package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net;

import X.AbstractC1184630gp8;
import X.C0Z0P;
import X.C0Z16;
import X.C0ZCZ;
import X.C0ZHL;
import X.C0ZHU;
import X.C0ZHZ;
import X.C1172020gUn;
import X.C1172030gUo;
import X.C1183690gnc;
import X.C1183890gnw;
import X.C1184670gpC;
import X.C1184720gpH;
import X.C1894850zIe;
import X.C898510Z6o;
import X.InterfaceC896750Yzu;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.paramsprovider.SearchParamsRefactorHelper;
import com.ss.android.ugc.aweme.search.components.absettings.MonitorSearchEventExperiment;
import com.ss.android.ugc.aweme.search.components.event.VerticalSearchMonitorEvent;
import com.ss.android.ugc.aweme.search.op.standard.SearchNiceRequestTools;
import com.ss.android.ugc.aweme.search.op.standard.SearchToken;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS244S0300000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class CachalotApiNetworkModule extends AbstractC1184630gp8<C898510Z6o> {
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public final String f9526m;
    public final ResponseType n;
    public final C1184670gpC o;
    public final ChunkStreamNetworkCore p;

    @Override // X.AbstractC1184630gp8, X.C0Z10
    public final String LLLLIIIILLL() {
        return this.f9526m;
    }

    @Override // X.AbstractC1184630gp8, X.C0Z10
    public final String m0() {
        return this.l;
    }

    @Override // X.C0Z4H
    public final void cancelAll() {
        this.p.LIZLLL();
        this.o.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        if (C0ZCZ.LIZ(moduleContext.LJ.LIZ)) {
            SearchParamsRefactorHelper.LIZIZ(this.k);
        }
        this.k.LIZIZ();
    }

    @Override // X.C0Z4H
    public final void LJJIIZI(LifecycleOwner lifecycleOwner, Observer<C0Z16> observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        ResponseType responseType = this.n;
        if (responseType == ResponseType.COMMON) {
            this.o.LIZJ(lifecycleOwner, observer);
        } else {
            if (responseType != ResponseType.CHUNK_STREAM) {
                return;
            }
            this.o.LIZJ(lifecycleOwner, observer);
            this.p.LIZJ(lifecycleOwner, observer);
        }
    }

    @Override // X.C0Z4H
    public final void LJJJJJ(LifecycleOwner lifecycleOwner, Observer<C1184720gpH<C898510Z6o>> observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        ResponseType responseType = this.n;
        if (responseType == ResponseType.COMMON) {
            this.o.LJJJJJ(lifecycleOwner, observer);
        } else {
            if (responseType != ResponseType.CHUNK_STREAM) {
                return;
            }
            this.o.LJJJJJ(lifecycleOwner, observer);
            this.p.LJJJJJ(lifecycleOwner, observer);
        }
    }

    @Override // X.AbstractC1184630gp8, X.C0Z4H
    public final Pair<Task<?>, C1894850zIe> LLLZLZ(RequestType requestType, Map<String, Object> params, C1172020gUn requestEnv0) {
        String str;
        C0Z0P c0z0p;
        PageConfig pageConfig;
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(requestEnv0, "requestEnv0");
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 == null || (pageConfig = c0zhlB0.LJ) == null || (str = pageConfig.LIZ) == null) {
            str = "";
        }
        if (C0ZCZ.LIZ(str)) {
            C1172030gUo c1172030gUoLIZIZ = requestEnv0.LIZIZ(requestEnv0.LIZ);
            c1172030gUoLIZIZ.LJJ = Boolean.valueOf(this.d);
            SearchParamsRefactorHelper.LIZ(c1172030gUoLIZIZ, requestType, B0());
            C1172020gUn c1172020gUnLIZIZ = c1172030gUoLIZIZ.LIZIZ();
            c0z0p = new C0Z0P(c1172020gUnLIZIZ, this.k.LIZ(c1172020gUnLIZIZ));
        } else {
            c0z0p = null;
        }
        return this.o.LJFF(requestType, params, c0z0p, this.j, this.h, this.i);
    }

    public CachalotApiNetworkModule(String path, String streamPath, ResponseType responseType, boolean z) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(streamPath, "streamPath");
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        this.l = path;
        this.f9526m = streamPath;
        this.n = responseType;
        this.o = new C1184670gpC(new InterfaceC896750Yzu() { // from class: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.CachalotApiNetworkModule$networkCore$1
            @Override // X.InterfaceC896750Yzu
            public final Pair<Task<Object>, C1183890gnw> LIZ(RequestType requestType, Map<String, Object> params, C0Z0P c0z0p) {
                FragmentActivity fragmentActivity;
                VerticalSearchMonitorEvent verticalSearchMonitorEvent;
                String str;
                String str2;
                PageConfig pageConfig;
                Intrinsics.checkNotNullParameter(requestType, "requestType");
                Intrinsics.checkNotNullParameter(params, "params");
                C1183690gnc c1183690gnc = new C1183690gnc();
                String str3 = this.LIZ.l;
                Intrinsics.checkNotNullParameter(str3, "<set-?>");
                c1183690gnc.LIZLLL = str3;
                Map<String, String> map = c1183690gnc.LJFF;
                for (Map.Entry<String, Object> entry : params.entrySet()) {
                    map.put(entry.getKey(), entry.getValue().toString());
                }
                if (MonitorSearchEventExperiment.LIZIZ) {
                    C0ZHL c0zhlB0 = this.LIZ.B0();
                    if (c0zhlB0 != null) {
                        fragmentActivity = c0zhlB0.LIZJ;
                    } else {
                        fragmentActivity = null;
                    }
                    C0ZHZ c0zhzLIZ = C0ZHU.LIZ(fragmentActivity);
                    if (c0zhzLIZ != null && (verticalSearchMonitorEvent = c0zhzLIZ.a) != null) {
                        verticalSearchMonitorEvent.LJJJJI("start_request");
                        C0ZHL c0zhlB02 = this.LIZ.B0();
                        if (c0zhlB02 == null || (pageConfig = c0zhlB02.LJ) == null || (str = pageConfig.LIZ) == null) {
                            str = "";
                        }
                        verticalSearchMonitorEvent.LJJJJJ(str);
                        String path2 = this.LIZ.l;
                        Intrinsics.checkNotNullParameter(path2, "path");
                        verticalSearchMonitorEvent.LJJI("network_path", path2);
                        if (requestType == RequestType.REFRESH) {
                            str2 = "refresh";
                        } else {
                            str2 = "load_more";
                        }
                        verticalSearchMonitorEvent.LJJJJIZL(str2);
                        verticalSearchMonitorEvent.post();
                    }
                }
                C1183890gnw c1183890gnw = new C1183890gnw();
                c1183890gnw.LIZ = System.currentTimeMillis();
                Task taskLJ = SearchNiceRequestTools.LJ(SearchToken.LIZJ, c1183690gnc, null, new ALambdaS244S0300000_21(c1183890gnw, c0z0p, this.LIZ, 4));
                Intrinsics.checkNotNull(taskLJ, "null cannot be cast to non-null type bolts.Task<kotlin.Any>");
                return new Pair<>(taskLJ, c1183890gnw);
            }
        }, z);
        this.p = new ChunkStreamNetworkCore(new InterfaceC896750Yzu() { // from class: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.CachalotApiNetworkModule$chunkStreamNetworkCore$1
            @Override // X.InterfaceC896750Yzu
            public final Pair<Task<Object>, C1183890gnw> LIZ(RequestType requestType, Map<String, Object> params, C0Z0P c0z0p) {
                FragmentActivity fragmentActivity;
                VerticalSearchMonitorEvent verticalSearchMonitorEvent;
                String str;
                String str2;
                PageConfig pageConfig;
                Intrinsics.checkNotNullParameter(requestType, "requestType");
                Intrinsics.checkNotNullParameter(params, "params");
                C1183690gnc c1183690gnc = new C1183690gnc();
                String str3 = this.LIZ.f9526m;
                Intrinsics.checkNotNullParameter(str3, "<set-?>");
                c1183690gnc.LIZLLL = str3;
                ResponseType responseType2 = this.LIZ.n;
                Intrinsics.checkNotNullParameter(responseType2, "<set-?>");
                c1183690gnc.LJ = responseType2;
                Map<String, String> map = c1183690gnc.LJFF;
                for (Map.Entry<String, Object> entry : params.entrySet()) {
                    map.put(entry.getKey(), entry.getValue().toString());
                }
                if (MonitorSearchEventExperiment.LIZIZ) {
                    C0ZHL c0zhlB0 = this.LIZ.B0();
                    if (c0zhlB0 != null) {
                        fragmentActivity = c0zhlB0.LIZJ;
                    } else {
                        fragmentActivity = null;
                    }
                    C0ZHZ c0zhzLIZ = C0ZHU.LIZ(fragmentActivity);
                    if (c0zhzLIZ != null && (verticalSearchMonitorEvent = c0zhzLIZ.a) != null) {
                        verticalSearchMonitorEvent.LJJJJI("start_request");
                        C0ZHL c0zhlB02 = this.LIZ.B0();
                        if (c0zhlB02 == null || (pageConfig = c0zhlB02.LJ) == null || (str = pageConfig.LIZ) == null) {
                            str = "";
                        }
                        verticalSearchMonitorEvent.LJJJJJ(str);
                        String path2 = this.LIZ.f9526m;
                        Intrinsics.checkNotNullParameter(path2, "path");
                        verticalSearchMonitorEvent.LJJI("network_path", path2);
                        if (requestType == RequestType.REFRESH) {
                            str2 = "refresh";
                        } else {
                            str2 = "load_more";
                        }
                        verticalSearchMonitorEvent.LJJJJIZL(str2);
                        verticalSearchMonitorEvent.post();
                    }
                }
                C1183890gnw c1183890gnw = new C1183890gnw();
                c1183890gnw.LIZ = System.currentTimeMillis();
                Task taskLJ = SearchNiceRequestTools.LJ(SearchToken.LIZJ, c1183690gnc, null, new ALambdaS244S0300000_21(c1183890gnw, c0z0p, this.LIZ, 3));
                Intrinsics.checkNotNull(taskLJ, "null cannot be cast to non-null type bolts.Task<kotlin.Any>");
                return new Pair<>(taskLJ, c1183890gnw);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0131  */
    @Override // X.AbstractC1184630gp8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final bolts.Task<?> J0(com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType r21, java.util.Map<java.lang.String, java.lang.Object> r22, X.C1172020gUn r23, com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent r24) {
        /*
            Method dump skipped, instructions count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.CachalotApiNetworkModule.J0(com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType, java.util.Map, X.0gUn, com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent):bolts.Task");
    }
}
