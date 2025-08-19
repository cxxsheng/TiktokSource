package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data;

import X.C0YSH;
import X.C0Z14;
import X.C0Z2H;
import X.C0ZHL;
import X.C1165780gKj;
import X.C1169910gRO;
import X.C1170860gSv;
import X.C1176270gbe;
import X.C1182980gmT;
import X.C1184950gpe;
import X.C1184960gpf;
import X.C898510Z6o;
import X.C898540Z6r;
import X.InterfaceC898320Z5v;
import androidx.fragment.app.Fragment;
import com.bytedance.android.chunkstreamprediction.network.ChunkReadingReport;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.frameworks.baselib.network.http.NetworkParams;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data.CachalotChunkDataHandleModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import com.ss.android.ugc.aweme.search.feed.SearchBackToFeedManager;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.monitor.SearchFluencyMonitor;
import com.ss.android.ugc.aweme.search.utils.SearchDynamicTools;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS434S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class CachalotChunkDataHandleModule extends CachalotDataHandleModule implements InterfaceC898320Z5v {
    public long g;

    @Override // X.InterfaceC898320Z5v
    public final void LJJJJLL(SearchResultParam searchResultParam) {
    }

    @Override // X.InterfaceC898320Z5v
    public final C898510Z6o LLJZ(RequestType requestType, ResponseType responseType, C898510Z6o feedModel, Function0<Unit> cb, Function1<? super String, Unit> delete) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        Intrinsics.checkNotNullParameter(feedModel, "feedModel");
        Intrinsics.checkNotNullParameter(cb, "cb");
        Intrinsics.checkNotNullParameter(delete, "delete");
        return null;
    }

    @Override // X.InterfaceC898320Z5v
    public final void LLLI(RequestType requestType, ResponseType responseType, C898510Z6o feedModel) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        Intrinsics.checkNotNullParameter(feedModel, "feedModel");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C898510Z6o Q0() {
        /*
            r4 = this;
            X.0ZHL r0 = r4.B0()
            r3 = 0
            if (r0 == 0) goto L35
            X.0YAt r0 = r0.LIZLLL
            if (r0 == 0) goto L35
            java.util.List r0 = r0.LIZIZ()
            java.util.Iterator r2 = r0.iterator()
        L13:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L33
            java.lang.Object r1 = r2.next()
            boolean r0 = r1 instanceof X.InterfaceC887880Ylb
            if (r0 == 0) goto L13
        L21:
            boolean r0 = r1 instanceof X.InterfaceC887880Ylb
            if (r0 != 0) goto L26
            r1 = r3
        L26:
            X.0Ylb r1 = (X.InterfaceC887880Ylb) r1
            if (r1 == 0) goto L35
            X.0Z6o r1 = r1.h()
        L2e:
            boolean r0 = r1 instanceof X.C898510Z6o
            if (r0 == 0) goto L37
            return r1
        L33:
            r1 = r3
            goto L21
        L35:
            r1 = r3
            goto L2e
        L37:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data.CachalotChunkDataHandleModule.Q0():X.0Z6o");
    }

    @Override // X.InterfaceC898320Z5v
    public final void onComplete() {
        ChunkReadingReport chunkReadingReport;
        List<ChunkReadingReport.Snapshot> listLIZ;
        C898510Z6o c898510Z6oQ0 = Q0();
        if (c898510Z6oQ0 != null && (chunkReadingReport = c898510Z6oQ0.getChunkReadingReport()) != null && (listLIZ = chunkReadingReport.LIZ()) != null && !listLIZ.isEmpty()) {
            ChunkReadingReport.Snapshot snapshot = listLIZ.get(listLIZ.size() - 1);
            BaseHttpRequestInfo<?> baseHttpRequestInfo = c898510Z6oQ0.g;
            C898540Z6r c898540Z6r = c898510Z6oQ0.u;
            if (baseHttpRequestInfo != null && c898540Z6r != null) {
                long j = snapshot.LJFF;
                long j2 = baseHttpRequestInfo.requestStart;
                NetworkParams.monitorApiSample(j - j2, j2, c898540Z6r.LIZ, c898540Z6r.LIZIZ, baseHttpRequestInfo);
            }
        }
    }

    public static final class PoiDataHandleFactory implements IModule.IFactory {
        public static volatile PoiDataHandleFactory LIZ;

        public static PoiDataHandleFactory LIZ() {
            if (LIZ == null) {
                synchronized (PoiDataHandleFactory.class) {
                    if (LIZ == null) {
                        LIZ = new PoiDataHandleFactory();
                    }
                }
            }
            return LIZ;
        }

        @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
        public final String getId() {
            return "chunk";
        }

        @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
        public final String getType() {
            return "dataHandleModule";
        }

        @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
        public final IModule create(Object obj) {
            return new CachalotChunkDataHandleModule();
        }
    }

    @Override // X.InterfaceC898320Z5v
    public final void onFailed(Throwable th) {
        Fragment fragment;
        if (th instanceof Exception) {
            C0ZHL c0zhlB0 = B0();
            SearchResultParam searchResultParam = null;
            if (c0zhlB0 != null) {
                fragment = c0zhlB0.LIZIZ;
            } else {
                fragment = null;
            }
            C0Z14 c0z14LIZ = C0YSH.LIZ(fragment);
            if (c0z14LIZ != null) {
                searchResultParam = c0z14LIZ.a;
            }
            C1182980gmT c1182980gmT = C1182980gmT.LIZ;
            SearchResultShowEvent searchResultShowEventLJIIIZ = C1182980gmT.LJIIIZ(D0());
            searchResultShowEventLJIIIZ.LJIJ();
            searchResultShowEventLJIIIZ.LJIILLIIL(th);
            searchResultShowEventLJIIIZ.LJI();
            boolean z = C1170860gSv.LIZ;
            C1170860gSv.LIZ(C1165780gKj.LJ);
            C1184960gpf c1184960gpfLIZIZ = C1184950gpe.LIZIZ(searchResultParam);
            c1184960gpfLIZIZ.LIZLLL();
            c1184960gpfLIZIZ.LIZIZ(O0());
            c1184960gpfLIZIZ.LIZ();
        }
    }

    public final void R0(C898510Z6o c898510Z6o, SearchResultParam searchResultParam) {
        int size;
        C898510Z6o c898510Z6oQ0 = Q0();
        C1182980gmT c1182980gmT = C1182980gmT.LIZ;
        SearchResultShowEvent searchResultShowEventLJIIIZ = C1182980gmT.LJIIIZ(D0());
        searchResultShowEventLJIIIZ.LJIJI(this.g);
        int size2 = 0;
        if (c898510Z6oQ0 == null) {
            size = 0;
        } else {
            size = c898510Z6oQ0.getFlatList().size();
        }
        searchResultShowEventLJIIIZ.LIZLLL(size);
        searchResultShowEventLJIIIZ.LJIIJJI(c898510Z6o.a);
        searchResultShowEventLJIIIZ.LJJIJIL(c898510Z6oQ0);
        searchResultShowEventLJIIIZ.LJJJ();
        searchResultShowEventLJIIIZ.LIZJ(c898510Z6o.getChunkReadingReport());
        boolean z = C1170860gSv.LIZ;
        C1170860gSv.LIZ(C1165780gKj.LJ);
        C1184960gpf c1184960gpfLIZIZ = C1184950gpe.LIZIZ(searchResultParam);
        c1184960gpfLIZIZ.LJ();
        c1184960gpfLIZIZ.LIZIZ(O0());
        if (c898510Z6oQ0 != null && c898510Z6oQ0.getFlatList() != null) {
            size2 = c898510Z6oQ0.getFlatList().size();
        }
        c1184960gpfLIZIZ.LIZJ(size2);
        c1184960gpfLIZIZ.LIZ();
    }

    @Override // X.InterfaceC898320Z5v
    public final void H(RequestType requestType, ResponseType responseType, C898510Z6o feedModel) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        Intrinsics.checkNotNullParameter(feedModel, "feedModel");
        K0(requestType, responseType, feedModel);
        String strO0 = O0();
        Intrinsics.checkNotNullParameter(strO0, "<set-?>");
        C1176270gbe.LJIILL = strO0;
    }

    @Override // X.InterfaceC898320Z5v
    public final void LLIIIZ(RequestType requestType, ResponseType responseType, C898510Z6o feedModel) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        Intrinsics.checkNotNullParameter(feedModel, "feedModel");
        C1182980gmT c1182980gmT = C1182980gmT.LIZ;
        C1182980gmT.LJIIIZ(D0()).LJJIIJ();
        K0(requestType, responseType, feedModel);
    }

    @Override // X.InterfaceC898320Z5v
    public final void LLJJ(RequestType requestType, ResponseType responseType, C898510Z6o feedModel) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        Intrinsics.checkNotNullParameter(feedModel, "feedModel");
        K0(requestType, responseType, feedModel);
    }

    @Override // X.InterfaceC898320Z5v
    public final void W(RequestType requestType, ResponseType responseType, C898510Z6o feedModel) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        Intrinsics.checkNotNullParameter(feedModel, "feedModel");
        C1182980gmT c1182980gmT = C1182980gmT.LIZ;
        C1182980gmT.LJIIIZ(D0()).LJIIZILJ();
    }

    @Override // X.InterfaceC898320Z5v
    public final void LJJLIIIIJ(RequestType requestType, ResponseType responseType, C898510Z6o feedModel) {
        Fragment fragment;
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        Intrinsics.checkNotNullParameter(feedModel, "feedModel");
        K0(requestType, responseType, feedModel);
        if (feedModel.getBusinessData() != null) {
            String strO0 = O0();
            Intrinsics.checkNotNullParameter(strO0, "<set-?>");
            C1176270gbe.LJIILL = strO0;
            C0ZHL c0zhlB0 = B0();
            SearchResultParam searchResultParam = null;
            if (c0zhlB0 != null) {
                fragment = c0zhlB0.LIZIZ;
            } else {
                fragment = null;
            }
            C0Z14 c0z14LIZ = C0YSH.LIZ(fragment);
            if (c0z14LIZ != null) {
                searchResultParam = c0z14LIZ.a;
            }
            R0(feedModel, searchResultParam);
        }
    }

    @Override // X.InterfaceC898320Z5v
    public final void LLILZLL(RequestType requestType, ResponseType responseType, C898510Z6o feedModel) {
        Fragment fragment;
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        Intrinsics.checkNotNullParameter(feedModel, "feedModel");
        C0ZHL c0zhlB0 = B0();
        SearchResultParam searchResultParam = null;
        if (c0zhlB0 != null) {
            fragment = c0zhlB0.LIZIZ;
        } else {
            fragment = null;
        }
        C0Z14 c0z14LIZ = C0YSH.LIZ(fragment);
        if (c0z14LIZ != null) {
            searchResultParam = c0z14LIZ.a;
        }
        R0(feedModel, searchResultParam);
        C1182980gmT c1182980gmT = C1182980gmT.LIZ;
        C1182980gmT.LJIIIZ(D0()).LJIIIIZZ();
    }

    @Override // X.InterfaceC898320Z5v
    public final void LLJILLL(RequestType requestType, ResponseType responseType, final C898510Z6o data) {
        Fragment fragment;
        SearchResultParam searchResultParam;
        String str;
        C0Z2H c0z2h;
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        Intrinsics.checkNotNullParameter(data, "data");
        this.g = System.currentTimeMillis();
        data.l = true;
        SearchBackToFeedManager.LIZ(data.a);
        try {
            SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
            C0ZHL c0zhlB0 = B0();
            PageConfig pageConfig = null;
            if (c0zhlB0 != null) {
                fragment = c0zhlB0.LIZIZ;
            } else {
                fragment = null;
            }
            C0Z14 c0z14LIZ = C0YSH.LIZ(fragment);
            if (c0z14LIZ != null) {
                searchResultParam = c0z14LIZ.a;
            } else {
                searchResultParam = null;
            }
            C0ZHL c0zhlB02 = B0();
            if (c0zhlB02 != null) {
                pageConfig = c0zhlB02.LJ;
            }
            if (!(pageConfig instanceof C0Z2H) || (c0z2h = (C0Z2H) pageConfig) == null || (str = c0z2h.LIZLLL) == null) {
                str = "";
            }
            SearchDynamicTools.LIZLLL(data, searchResultParam, str, AFLambdaS434S0000000_21.get$arr$(5));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.dat.cac20", "ochudrec3as", "java/lang/Exception", ProfileManager.VERSION);
        }
        C1169910gRO.LIZ.post(new Runnable() { // from class: X.0YqP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Fragment fragment2;
                CachalotChunkDataHandleModule cachalotChunkDataHandleModule = this.a;
                C898510Z6o c898510Z6o = data;
                cachalotChunkDataHandleModule.getClass();
                JsonObject jsonObjectLIZJ = c898510Z6o.LIZJ();
                if (jsonObjectLIZJ != null) {
                    C0ZHL c0zhlB03 = cachalotChunkDataHandleModule.B0();
                    if (c0zhlB03 != null) {
                        fragment2 = c0zhlB03.LIZIZ;
                    } else {
                        fragment2 = null;
                    }
                    SearchFluencyMonitor searchFluencyMonitorLIZ = C890840YqN.LIZ(fragment2);
                    if (searchFluencyMonitorLIZ != null) {
                        searchFluencyMonitorLIZ.h = jsonObjectLIZJ;
                    }
                    C1182980gmT c1182980gmT = C1182980gmT.LIZ;
                    C1182980gmT.LJIIIZ(cachalotChunkDataHandleModule.D0()).LJJLIIIJ = jsonObjectLIZJ;
                }
            }
        });
    }
}
