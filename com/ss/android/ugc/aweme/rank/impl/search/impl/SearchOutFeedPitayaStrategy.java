package com.ss.android.ugc.aweme.rank.impl.search.impl;

import X.C13GV;
import X.C13GW;
import X.C13GY;
import X.C13H0;
import X.C13H6;
import android.util.LruCache;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.IPitayaCore;
import com.bytedance.pitaya.api.PTYPackageCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYErrorCode;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.rank.api.search.ISearchOutFeedDelegate;
import com.ss.android.ugc.aweme.rank.api.search.ab.AdSearchPitayaReRankClientAB;
import com.ss.android.ugc.aweme.rank.api.search.model.SearchAdOutFeedRankStatusEnum;
import com.ss.android.ugc.aweme.rank.api.search.model.SearchAdOutFeedRankStatusLiveData;
import com.ss.android.ugc.aweme.rank.impl.search.utils.RankTaskFactory;
import com.ss.android.ugc.aweme.rank.impl.search.utils.SearchTraceUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class SearchOutFeedPitayaStrategy implements ISearchOutFeedDelegate {
    public final C13H6 LIZ;
    public boolean LIZIZ;
    public final TransmitHandler LIZJ;

    @Override // com.ss.android.ugc.aweme.rank.api.search.ISearchMixFeedRankDelegate
    public final void beforeFeedFetch(int i) {
    }

    @Override // com.ss.android.ugc.aweme.rank.api.search.ISearchMixFeedRankDelegate
    public final void onCompletedPlay(String str) {
    }

    @Override // com.ss.android.ugc.aweme.rank.api.search.ISearchOutFeedDelegate
    public final void LIZ() {
        LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.rank.api.search.ISearchMixFeedRankDelegate
    public final void onDestroy() {
        LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.rank.api.search.ISearchMixFeedRankDelegate
    public final void onPause() {
        LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.rank.api.search.ISearchOutFeedDelegate
    public final void LIZIZ() {
        LIZJ();
        LJFF(0);
        LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.rank.api.search.ISearchMixFeedRankDelegate
    public final void onFetchNewData() {
        this.LIZJ.post(new Runnable() { // from class: X.13H9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZJ();
                this.a.LJFF(3);
                this.a.LIZLLL();
            }
        });
    }

    public final void LIZLLL() {
        QmiHandler.removeCallbacksAndMessages2(this.LIZJ, null);
        this.LIZJ.postDelayed(new Runnable() { // from class: X.13HA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZJ();
                this.a.LJFF(2);
                this.a.LIZLLL();
            }
        }, AdSearchPitayaReRankClientAB.LIZ().LJIIIIZZ() * 1000);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.13H6] */
    public SearchOutFeedPitayaStrategy() {
        final int iLJIIJ = AdSearchPitayaReRankClientAB.LIZ().LJIIJ();
        this.LIZ = new LruCache<String, C13GW<C13H0>>(iLJIIJ) { // from class: X.13H6
            @Override // android.util.LruCache
            public final void entryRemoved(boolean z, String str, C13GW<C13H0> c13gw, C13GW<C13H0> c13gw2) {
                super.entryRemoved(z, str, c13gw, c13gw2);
            }
        };
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SearchOutFeedPitayaStrategy_<init>_mainHandler");
        this.LIZJ = transmitHandler;
    }

    public final void LIZJ() {
        if (Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread())) {
            Map<String, C13GW<C13H0>> mapSnapshot = snapshot();
            Intrinsics.checkNotNullExpressionValue(mapSnapshot, "snapshot(...)");
            Iterator<Map.Entry<String, C13GW<C13H0>>> it = mapSnapshot.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().LIZ.LJIIJ = true;
            }
            QmiHandler.removeCallbacksAndMessages2(this.LIZJ, null);
            return;
        }
        EnsureManager.ensureNotReachHere("search out feed cancel all task not main Thread");
    }

    public final void LJ(C13GW<C13H0> c13gw) {
        put(String.valueOf(c13gw.LIZ.LIZJ), c13gw);
        SearchAdOutFeedRankStatusLiveData searchAdOutFeedRankStatusLiveData = SearchAdOutFeedRankStatusLiveData.INSTANCE;
        SearchAdOutFeedRankStatusEnum searchAdOutFeedRankStatusEnum = SearchAdOutFeedRankStatusEnum.RUNNING;
        searchAdOutFeedRankStatusLiveData.getClass();
        SearchAdOutFeedRankStatusLiveData.LIZ(searchAdOutFeedRankStatusEnum);
        c13gw.LIZIZ(new C13GY<C13GW<C13H0>>() { // from class: X.13H1
            @Override // X.C13GY
            public final void onSuccess(C13GW<C13H0> c13gw2) {
                C13GW<C13H0> result = c13gw2;
                Intrinsics.checkNotNullParameter(result, "result");
                Lazy lazy = SearchTraceUtils.LIZ;
                C13H0 c13h0 = result.LIZ;
                SearchTraceUtils.LJ(c13h0, c13h0.LJIIIZ);
                SearchAdOutFeedRankStatusLiveData searchAdOutFeedRankStatusLiveData2 = SearchAdOutFeedRankStatusLiveData.INSTANCE;
                SearchAdOutFeedRankStatusEnum searchAdOutFeedRankStatusEnum2 = SearchAdOutFeedRankStatusEnum.SUCCESS;
                searchAdOutFeedRankStatusLiveData2.getClass();
                SearchAdOutFeedRankStatusLiveData.LIZ(searchAdOutFeedRankStatusEnum2);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C13GY
            public final void LIZ(Object obj, Throwable e) {
                C13GW chain = (C13GW) obj;
                Intrinsics.checkNotNullParameter(e, "e");
                Intrinsics.checkNotNullParameter(chain, "chain");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                Lazy lazy = SearchTraceUtils.LIZ;
                C13H0 c13h0 = (C13H0) chain.LIZ;
                String message = e.getMessage();
                if (message == null) {
                    message = String.valueOf(e.getClass());
                }
                SearchTraceUtils.LIZJ(c13h0, message);
                e.getMessage();
                SearchAdOutFeedRankStatusLiveData searchAdOutFeedRankStatusLiveData2 = SearchAdOutFeedRankStatusLiveData.INSTANCE;
                SearchAdOutFeedRankStatusEnum searchAdOutFeedRankStatusEnum2 = SearchAdOutFeedRankStatusEnum.FAILED;
                searchAdOutFeedRankStatusLiveData2.getClass();
                SearchAdOutFeedRankStatusLiveData.LIZ(searchAdOutFeedRankStatusEnum2);
            }
        });
    }

    public final void LJFF(int i) {
        Lazy lazy = RankTaskFactory.LIZ;
        C13GV c13gv = new C13GV(new C13H0(i, false, System.currentTimeMillis(), AdSearchPitayaReRankClientAB.LIZIZ()));
        c13gv.LIZ(RankTaskFactory.LIZJ);
        final C13GW<C13H0> c13gwLIZIZ = c13gv.LIZIZ();
        if (!this.LIZIZ) {
            IPitayaCore core = PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
            String strLIZIZ = AdSearchPitayaReRankClientAB.LIZ().LIZIZ();
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            core.queryPackage(strLIZIZ, new PTYPackageCallback() { // from class: com.ss.android.ugc.aweme.rank.impl.search.impl.SearchOutFeedPitayaStrategy$startPipeline$1
                @Override // com.bytedance.pitaya.api.PTYPackageCallback
                public void onResult(boolean z, PTYError pTYError, PTYPackageInfo pTYPackageInfo) {
                    String string;
                    boolean z2 = true;
                    if (z) {
                        SearchOutFeedPitayaStrategy searchOutFeedPitayaStrategy = this.this$0;
                        searchOutFeedPitayaStrategy.LIZIZ = true;
                        searchOutFeedPitayaStrategy.LJ(c13gwLIZIZ);
                        return;
                    }
                    boolean zLJIIIZ = AdSearchPitayaReRankClientAB.LIZ().LJIIIZ();
                    int code = PTYErrorCode.PACKAGE_NOT_FOUND.getCode();
                    if (zLJIIIZ) {
                        code = PTYErrorCode.PACKAGE_NOT_READY.getCode();
                    }
                    if (pTYError == null || pTYError.getCode() != code) {
                        z2 = false;
                    }
                    String str = "";
                    if (z2) {
                        IPitayaCore core2 = PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
                        String strLIZIZ2 = AdSearchPitayaReRankClientAB.LIZ().LIZIZ();
                        if (strLIZIZ2 != null) {
                            str = strLIZIZ2;
                        }
                        core2.downloadPackage(str, new PTYPackageCallback() { // from class: com.ss.android.ugc.aweme.rank.impl.search.impl.SearchOutFeedPitayaStrategy$startPipeline$1$onResult$1
                            @Override // com.bytedance.pitaya.api.PTYPackageCallback
                            public void onResult(boolean z3, PTYError pTYError2, PTYPackageInfo pTYPackageInfo2) {
                            }
                        });
                        Lazy lazy2 = SearchTraceUtils.LIZ;
                        SearchTraceUtils.LIZ("start_request_failed", c13gwLIZIZ.LIZ, "package not ready", null);
                        return;
                    }
                    Lazy lazy3 = SearchTraceUtils.LIZ;
                    C13H0 c13h0 = c13gwLIZIZ.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("pitaya error: ");
                    if (pTYError != null && (string = Integer.valueOf(pTYError.getCode()).toString()) != null) {
                        str = string;
                    }
                    sb.append(str);
                    SearchTraceUtils.LIZ("start_request_failed", c13h0, StringBuilderCache.release(sb), null);
                }
            });
            return;
        }
        LJ(c13gwLIZIZ);
    }
}
