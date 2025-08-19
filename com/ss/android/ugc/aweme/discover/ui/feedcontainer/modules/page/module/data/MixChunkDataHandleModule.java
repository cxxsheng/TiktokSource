package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data;

import X.C0YSH;
import X.C0Z14;
import X.C0Z6Z;
import X.C0ZHL;
import X.C1165780gKj;
import X.C1169910gRO;
import X.C1170860gSv;
import X.C1182980gmT;
import X.C1184950gpe;
import X.C1184960gpf;
import X.C1HCZ;
import X.C2358071HCg;
import X.C883470YeU;
import X.C883480YeV;
import X.C895490Yxs;
import X.C898070Z4w;
import X.C898510Z6o;
import X.C898540Z6r;
import X.InterfaceC898320Z5v;
import android.graphics.Bitmap;
import android.os.Looper;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.chunkstreamprediction.network.ChunkReadingReport;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.frameworks.baselib.network.http.NetworkParams;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.discover.absettings.Chunk2MsgRecordExperiment;
import com.ss.android.ugc.aweme.discover.metrics.ChunkMetrics;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.experiment.ChunkInterrupterBindExp;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.experiment.ForecastRequestIdOpt;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.experiment.PatchRequestIdOpt;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data.MixChunkDataHandleModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import com.ss.android.ugc.aweme.search.components.absettings.OpenMixPerformanceOptExperiment;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.feed.SearchBackToFeedManager;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.monitor.SearchFluencyMonitor;
import com.ss.android.ugc.aweme.search.monitor.looper.SearchLooperMsgRecordExperiment;
import com.ss.android.ugc.aweme.search.performance.JatoSearchTool;
import com.ss.android.ugc.aweme.search.performance.JatoTrigger;
import com.ss.android.ugc.aweme.search.utils.SearchDynamicTools;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedModelPatchOp;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS434S0000000_21;
import kotlin.jvm.internal.ALambdaS494S0200000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes15.dex */
public class MixChunkDataHandleModule extends MixDataHandleModule implements InterfaceC898320Z5v {
    public final MixDataHandleModuleConfig o;
    public C898510Z6o p;
    public SearchResultParam q;

    @Override // X.InterfaceC898320Z5v
    public final void LLLI(RequestType requestType, ResponseType responseType, C898510Z6o data) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data.MixDataHandleModule
    public final MixDataHandleModuleConfig P0() {
        return this.o;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C898510Z6o a1() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data.MixChunkDataHandleModule.a1():X.0Z6o");
    }

    @Override // X.InterfaceC898320Z5v
    public final void onComplete() {
        ChunkReadingReport chunkReadingReport;
        List<ChunkReadingReport.Snapshot> listLIZ;
        CachalotALog.LJ("MixChunkDataHandleModule", "handleOnComplete");
        C898510Z6o c898510Z6oA1 = a1();
        if (c898510Z6oA1 != null && (chunkReadingReport = c898510Z6oA1.getChunkReadingReport()) != null && (listLIZ = chunkReadingReport.LIZ()) != null && !listLIZ.isEmpty()) {
            ChunkReadingReport.Snapshot snapshot = listLIZ.get(listLIZ.size() - 1);
            BaseHttpRequestInfo<?> baseHttpRequestInfo = c898510Z6oA1.g;
            C898540Z6r c898540Z6r = c898510Z6oA1.u;
            if (baseHttpRequestInfo != null && c898540Z6r != null) {
                long j = snapshot.LJFF;
                long j2 = baseHttpRequestInfo.requestStart;
                NetworkParams.monitorApiSample(j - j2, j2, c898540Z6r.LIZ, c898540Z6r.LIZIZ, baseHttpRequestInfo);
            }
        }
    }

    @Override // X.InterfaceC898320Z5v
    public final void LJJJJLL(SearchResultParam searchResultParam) {
        this.q = searchResultParam;
    }

    public MixChunkDataHandleModule(MixDataHandleModuleConfig mixDataHandleModuleConfig) {
        super(mixDataHandleModuleConfig);
        this.o = mixDataHandleModuleConfig;
    }

    public final void b1(C898510Z6o c898510Z6o) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleRealDataAtFirstChunk, feedModel: ");
        sb.append(System.identityHashCode(c898510Z6o));
        CachalotALog.LJ("MixChunkDataHandleModule", StringBuilderCache.release(sb));
        T0(c898510Z6o);
        V0(c898510Z6o);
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
            CachalotALog.LJ("MixChunkDataHandleModule", "onChunkRequestFailed");
            C1182980gmT c1182980gmT = C1182980gmT.LIZ;
            SearchResultShowEvent searchResultShowEventLJIIIZ = C1182980gmT.LJIIIZ(D0());
            searchResultShowEventLJIIIZ.LJIJ();
            searchResultShowEventLJIIIZ.LJIILLIIL(th);
            searchResultShowEventLJIIIZ.LJI();
            boolean z = C1170860gSv.LIZ;
            C1170860gSv.LIZ(C1165780gKj.LIZIZ);
            C1184960gpf c1184960gpfLIZIZ = C1184950gpe.LIZIZ(searchResultParam);
            c1184960gpfLIZIZ.LIZLLL();
            c1184960gpfLIZIZ.LIZIZ(R0());
            c1184960gpfLIZIZ.LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data.SearchDataHandleModule
    public final void M0(boolean z, FeedModel feedModel) {
        if (((Boolean) ForecastRequestIdOpt.LIZ.getValue()).booleanValue() && z) {
            Intrinsics.checkNotNull(feedModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchFeedModel");
            if (((C898510Z6o) feedModel).LJIIJJI() && Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
                return;
            }
        }
        super.M0(false, feedModel);
    }

    @Override // X.InterfaceC898320Z5v
    public final void H(RequestType requestType, ResponseType responseType, C898510Z6o data) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        Intrinsics.checkNotNullParameter(data, "data");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRealDataReceivedAfterHit, feedModel: ");
        sb.append(System.identityHashCode(data));
        CachalotALog.LJ("MixChunkDataHandleModule", StringBuilderCache.release(sb));
        K0(requestType, responseType, data);
        b1(data);
    }

    @Override // X.InterfaceC898320Z5v
    public final void LLJJ(RequestType requestType, ResponseType responseType, C898510Z6o data) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        Intrinsics.checkNotNullParameter(data, "data");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSequentialRealDataReceived, feedModel: ");
        sb.append(System.identityHashCode(data));
        CachalotALog.LJ("MixChunkDataHandleModule", StringBuilderCache.release(sb));
        K0(requestType, responseType, data);
    }

    @Override // X.InterfaceC898320Z5v
    public final void W(RequestType requestType, ResponseType responseType, C898510Z6o data) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        Intrinsics.checkNotNullParameter(data, "data");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMissSignalReceived, feedModel: ");
        sb.append(System.identityHashCode(data));
        CachalotALog.LJ("MixChunkDataHandleModule", StringBuilderCache.release(sb));
        this.g = 0;
        this.h = null;
        C1182980gmT c1182980gmT = C1182980gmT.LIZ;
        C1182980gmT.LJIIIZ(D0()).LJIIZILJ();
    }

    @Override // X.InterfaceC898320Z5v
    public final void LJJLIIIIJ(RequestType requestType, ResponseType responseType, C898510Z6o data) {
        Fragment fragment;
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        Intrinsics.checkNotNullParameter(data, "data");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRealDataReceivedAfterMiss, feedModel: ");
        sb.append(System.identityHashCode(data));
        CachalotALog.LJ("MixChunkDataHandleModule", StringBuilderCache.release(sb));
        this.g = 0;
        SearchResultParam searchResultParam = null;
        this.h = null;
        K0(requestType, responseType, data);
        if (data.getBusinessData() != null) {
            b1(data);
            C0ZHL c0zhlB0 = B0();
            if (c0zhlB0 != null) {
                fragment = c0zhlB0.LIZIZ;
            } else {
                fragment = null;
            }
            C0Z14 c0z14LIZ = C0YSH.LIZ(fragment);
            if (c0z14LIZ != null) {
                searchResultParam = c0z14LIZ.a;
            }
            c1(data, searchResultParam, false);
        }
    }

    @Override // X.InterfaceC898320Z5v
    public final void LLJILLL(RequestType requestType, ResponseType responseType, final C898510Z6o data) throws JSONException {
        Fragment fragment;
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.LJIIJ()) {
            C883480YeV.LIZIZ(data.LJIIJ());
            C883470YeU.LIZ = data.LJIIJ();
            C883470YeU.LIZIZ = false;
        }
        data.l = true;
        SearchBackToFeedManager.LIZ(data.a);
        if (!C895490Yxs.LIZ) {
            try {
                SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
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
                SearchDynamicTools.LIZLLL(data, searchResultParam, "general", AFLambdaS434S0000000_21.get$arr$(7));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.dat.mix17", "ochudrec3as", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        C1169910gRO.LIZ.post(new Runnable() { // from class: X.0YqM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Fragment fragment2;
                MixChunkDataHandleModule mixChunkDataHandleModule = this.a;
                C898510Z6o c898510Z6o = data;
                mixChunkDataHandleModule.getClass();
                CopyOnWriteArrayList<BusinessDataItem> businessData = c898510Z6o.getBusinessData();
                if (businessData != null) {
                    Iterator<BusinessDataItem> it = businessData.iterator();
                    while (it.hasNext()) {
                        Object data2 = it.next().getData();
                        if (data2 instanceof SearchMixFeed) {
                            ((SearchMixFeed) data2).fromChunk = c898510Z6o.l;
                        } else if (data2 instanceof DynamicCardData) {
                            ((DynamicCardData) data2).setFromChunk(c898510Z6o.l);
                        }
                    }
                }
                MixChunkDataHandleModule mixChunkDataHandleModule2 = this.a;
                C898510Z6o c898510Z6o2 = data;
                mixChunkDataHandleModule2.getClass();
                JsonObject jsonObjectLIZJ = c898510Z6o2.LIZJ();
                if (jsonObjectLIZJ != null) {
                    C0ZHL c0zhlB02 = mixChunkDataHandleModule2.B0();
                    if (c0zhlB02 != null) {
                        fragment2 = c0zhlB02.LIZIZ;
                    } else {
                        fragment2 = null;
                    }
                    SearchFluencyMonitor searchFluencyMonitorLIZ = C890840YqN.LIZ(fragment2);
                    if (searchFluencyMonitorLIZ != null) {
                        searchFluencyMonitorLIZ.h = jsonObjectLIZJ;
                    }
                    C1182980gmT c1182980gmT = C1182980gmT.LIZ;
                    C1182980gmT.LJIIIZ(mixChunkDataHandleModule2.D0()).LJJLIIIJ = jsonObjectLIZJ;
                }
            }
        });
    }

    public final void c1(C898510Z6o c898510Z6o, SearchResultParam searchResultParam, boolean z) {
        C898510Z6o c898510Z6oA1;
        int size;
        List<FeedStructModel> flatList;
        if (z) {
            c898510Z6oA1 = a1();
        } else {
            c898510Z6oA1 = c898510Z6o;
        }
        long j = c898510Z6o.k;
        C1182980gmT c1182980gmT = C1182980gmT.LIZ;
        SearchResultShowEvent searchResultShowEventLJIIIZ = C1182980gmT.LJIIIZ(D0());
        searchResultShowEventLJIIIZ.LJIJI(j);
        int size2 = 0;
        if (c898510Z6oA1 != null && (flatList = c898510Z6oA1.getFlatList()) != null) {
            size = flatList.size();
        } else {
            size = 0;
        }
        searchResultShowEventLJIIIZ.LIZLLL(size);
        searchResultShowEventLJIIIZ.LJIIJJI(c898510Z6o.a);
        searchResultShowEventLJIIIZ.LJJIJIL(c898510Z6o);
        searchResultShowEventLJIIIZ.LJJJ();
        searchResultShowEventLJIIIZ.LIZJ(c898510Z6o.getChunkReadingReport());
        boolean z2 = C1170860gSv.LIZ;
        C1170860gSv.LIZ(C1165780gKj.LIZIZ);
        C1184960gpf c1184960gpfLIZIZ = C1184950gpe.LIZIZ(searchResultParam);
        c1184960gpfLIZIZ.LJ();
        c1184960gpfLIZIZ.LIZIZ(R0());
        if (c898510Z6oA1 != null && c898510Z6oA1.getFlatList() != null) {
            size2 = c898510Z6oA1.getFlatList().size();
        }
        c1184960gpfLIZIZ.LIZJ(size2);
        c1184960gpfLIZIZ.LIZ();
    }

    @Override // X.InterfaceC898320Z5v
    public final void LLIIIZ(RequestType requestType, ResponseType responseType, C898510Z6o feedModel) throws JSONException {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        Intrinsics.checkNotNullParameter(feedModel, "feedModel");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onForecastReceived, feedModel: ");
        sb.append(System.identityHashCode(feedModel));
        CachalotALog.LJ("MixChunkDataHandleModule", StringBuilderCache.release(sb));
        C883480YeV.LIZIZ(feedModel.LJIIJ());
        C883470YeU.LIZ = feedModel.LJIIJ();
        C883470YeU.LIZIZ = false;
        C1182980gmT c1182980gmT = C1182980gmT.LIZ;
        C1182980gmT.LJIIIZ(D0()).LJJIIJ();
        this.p = feedModel;
        K0(requestType, responseType, feedModel);
        if (OpenMixPerformanceOptExperiment.LIZIZ) {
            TransmitHandler transmitHandler = JatoSearchTool.LIZ;
            JatoSearchTool.LIZ(new int[]{2, 8, 16, 1, -1}, 2000L, JatoTrigger.ON_REFRESH_FORECAST_START);
        }
        if (Chunk2MsgRecordExperiment.LIZ()) {
            String traceId = String.valueOf(System.currentTimeMillis());
            Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
            Intrinsics.checkNotNullExpressionValue(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "getMainLooper(...)");
            Long lValueOf = Long.valueOf(C1182980gmT.LJIIIIZZ(this.q).LIZIZ);
            Intrinsics.checkNotNullParameter(traceId, "traceId");
            if (((Boolean) SearchLooperMsgRecordExperiment.LIZJ.getValue()).booleanValue() && !C1HCZ.LIZJ) {
                if (lValueOf != null) {
                    C2358071HCg.LIZ().LJ = lValueOf.longValue();
                }
                C1HCZ.LIZLLL = false;
                C1HCZ.LIZJ = true;
                C1HCZ.LJ = traceId;
                if (!Intrinsics.areEqual(C1HCZ.LJFF, C1HCZ.LIZ())) {
                    C1HCZ.LJFF = C1HCZ.LIZ();
                }
                synchronized (C1HCZ.LIZIZ) {
                    C1HCZ.LIZ = looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper;
                }
                Looper looper = C1HCZ.LIZ;
                if (looper != null) {
                    looper.setMessageLogging(C1HCZ.LJII);
                }
            }
        }
    }

    @Override // X.InterfaceC898320Z5v
    public final void LLILZLL(RequestType requestType, ResponseType responseType, C898510Z6o data) {
        Fragment fragment;
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        Intrinsics.checkNotNullParameter(data, "data");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onHitSignalReceived, feedModel: ");
        sb.append(System.identityHashCode(data));
        CachalotALog.LJ("MixChunkDataHandleModule", StringBuilderCache.release(sb));
        if (((Boolean) PatchRequestIdOpt.LIZ.getValue()).booleanValue()) {
            M0(false, this.p);
        }
        C898510Z6o c898510Z6o = this.p;
        if (c898510Z6o != null) {
            Intrinsics.checkNotNull(c898510Z6o);
            if (c898510Z6o.LIZLLL() >= 2 || data.LIZLLL() >= 2) {
                CachalotALog.LJ("MixChunkDataHandleModule", "call responseReducer from onHitSignalReceived, chunkVer >= 2");
                C898510Z6o c898510Z6o2 = this.p;
                Intrinsics.checkNotNull(c898510Z6o2);
                Y0(c898510Z6o2);
            }
        }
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
        c1(data, searchResultParam, true);
        C1182980gmT c1182980gmT = C1182980gmT.LIZ;
        C1182980gmT.LJIIIZ(D0()).LJIIIIZZ();
        if (Chunk2MsgRecordExperiment.LIZ()) {
            C1HCZ.LIZIZ();
        }
    }

    @Override // X.InterfaceC898320Z5v
    public final C898510Z6o LLJZ(RequestType requestType, ResponseType responseType, C898510Z6o feedModel, Function0<Unit> cb, Function1<? super String, Unit> delete) {
        C898510Z6o c898510Z6o;
        JsonElement jsonElement;
        C898510Z6o c898510Z6o2;
        ChunkMetrics chunkMetricsLIZIZ;
        int size;
        List<FeedStructModel> flatList;
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        Intrinsics.checkNotNullParameter(feedModel, "feedModel");
        Intrinsics.checkNotNullParameter(cb, "cb");
        Intrinsics.checkNotNullParameter(delete, "delete");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onForecastPatchReceived, feedModel: ");
        sb.append(System.identityHashCode(feedModel));
        CachalotALog.LJ("MixChunkDataHandleModule", StringBuilderCache.release(sb));
        C898510Z6o c898510Z6o3 = this.p;
        if (c898510Z6o3 != null && c898510Z6o3.getFlatList() != null && ((c898510Z6o = this.p) == null || (flatList = c898510Z6o.getFlatList()) == null || flatList.size() != 0)) {
            Lazy lazy = ChunkInterrupterBindExp.LIZ;
            if (((Boolean) lazy.getValue()).booleanValue()) {
                cb.invoke();
            }
            C898510Z6o c898510Z6o4 = this.p;
            if (c898510Z6o4 != null && (chunkMetricsLIZIZ = c898510Z6o4.LIZIZ()) != null) {
                List<FeedModelPatchOp> listLJIIIIZZ = feedModel.LJIIIIZZ();
                if (listLJIIIIZZ != null) {
                    size = listLJIIIIZZ.size();
                } else {
                    size = 0;
                }
                chunkMetricsLIZIZ.LJIJJLI = size;
            }
            List<FeedModelPatchOp> listLJIIIIZZ2 = feedModel.LJIIIIZZ();
            if (listLJIIIIZZ2 != null && (c898510Z6o2 = this.p) != null) {
                if (!((Boolean) lazy.getValue()).booleanValue()) {
                    cb.invoke();
                }
                C0Z6Z.LIZ(c898510Z6o2, listLJIIIIZZ2, new ALambdaS494S0200000_21(this, c898510Z6o2, 36), new ALambdaS905S0100000_21(delete, (Function1<? super Bitmap, Unit>) 92));
            }
            for (FeedStructModel feedStructModel : feedModel.getFlatList()) {
                if (feedStructModel != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("handlePatch after patch, fp:");
                    sb2.append(feedStructModel.getFp());
                    CachalotALog.LJ("MixChunkDataHandleModule", StringBuilderCache.release(sb2));
                }
            }
            feedModel.LIZIZ().LJI = System.currentTimeMillis();
            C898510Z6o c898510Z6o5 = this.p;
            if (c898510Z6o5 != null) {
                Gson gson = C898070Z4w.LIZ;
                try {
                    JsonObject businessConfigJson = c898510Z6o5.getBusinessConfigJson();
                    if (businessConfigJson != null && (jsonElement = businessConfigJson.get("general_search_update")) != null) {
                        Object objFromJson = C898070Z4w.LIZ.fromJson(jsonElement, (Class<Object>) Boolean.TYPE);
                        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                        if (((Boolean) objFromJson).booleanValue()) {
                            Z0(c898510Z6o5);
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.fee10", "genseau", "java/lang/Exception", ProfileManager.VERSION);
                }
                String str = feedModel.e;
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                c898510Z6o5.e = str;
                c898510Z6o5.LJIILIIL(feedModel.LJIIIZ());
            }
        }
        return this.p;
    }
}
