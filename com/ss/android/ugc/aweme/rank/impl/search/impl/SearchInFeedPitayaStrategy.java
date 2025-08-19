package com.ss.android.ugc.aweme.rank.impl.search.impl;

import X.C13GV;
import X.C13GW;
import X.C13H0;
import X.C13H3;
import android.util.LruCache;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.pitaya.api.IPitayaCore;
import com.bytedance.pitaya.api.PTYPackageCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.rank.api.search.ISearchInFeedDelegate;
import com.ss.android.ugc.aweme.rank.api.search.ab.AdSearchPitayaReRankClientAB;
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
public final class SearchInFeedPitayaStrategy implements ISearchInFeedDelegate {
    public final LruCache<String, C13GW<C13H0>> LIZ = new LruCache<>(AdSearchPitayaReRankClientAB.LIZ().LJIIJ());
    public final TransmitHandler LIZIZ;
    public boolean LIZJ;

    @Override // com.ss.android.ugc.aweme.rank.api.search.ISearchMixFeedRankDelegate
    public final void beforeFeedFetch(int i) {
    }

    @Override // com.ss.android.ugc.aweme.rank.api.search.ISearchMixFeedRankDelegate
    public final void onCompletedPlay(String str) {
    }

    @Override // com.ss.android.ugc.aweme.rank.api.search.ISearchMixFeedRankDelegate
    public final void onDestroy() {
        LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.rank.api.search.ISearchMixFeedRankDelegate
    public final void onPause() {
        LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.rank.api.search.ISearchMixFeedRankDelegate
    public final void onFetchNewData() {
        this.LIZIZ.post(new Runnable() { // from class: X.13H7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZJ();
                this.a.LJ(3);
                this.a.LIZLLL();
            }
        });
    }

    public final void LIZLLL() {
        QmiHandler.removeCallbacksAndMessages2(this.LIZIZ, null);
        this.LIZIZ.postDelayed(new Runnable() { // from class: X.13H8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZJ();
                this.a.LJ(2);
                this.a.LIZLLL();
            }
        }, AdSearchPitayaReRankClientAB.LIZ().LJIIIIZZ() * 1000);
    }

    public SearchInFeedPitayaStrategy() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SearchInFeedPitayaStrategy_<init>_mainHandler");
        this.LIZIZ = transmitHandler;
    }

    public final void LIZJ() {
        if (Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread())) {
            Map<String, C13GW<C13H0>> mapSnapshot = this.LIZ.snapshot();
            Intrinsics.checkNotNullExpressionValue(mapSnapshot, "snapshot(...)");
            Iterator<Map.Entry<String, C13GW<C13H0>>> it = mapSnapshot.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().LIZ.LJIIJ = true;
            }
            QmiHandler.removeCallbacksAndMessages2(this.LIZIZ, null);
            return;
        }
        EnsureManager.ensureNotReachHere("search in feed cancel all task not main Thread");
    }

    @Override // com.ss.android.ugc.aweme.rank.api.search.ISearchInFeedDelegate
    public final void onViewHolderSelected(int i) {
        LIZJ();
        LJ(0);
        LIZLLL();
    }

    public final void LJ(int i) {
        Lazy lazy = RankTaskFactory.LIZ;
        C13GV c13gv = new C13GV(new C13H0(i, true, System.currentTimeMillis(), AdSearchPitayaReRankClientAB.LIZIZ()));
        c13gv.LIZ(RankTaskFactory.LIZLLL);
        final C13GW<C13H0> c13gwLIZIZ = c13gv.LIZIZ();
        if (!this.LIZJ) {
            IPitayaCore core = PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
            String strLIZIZ = AdSearchPitayaReRankClientAB.LIZ().LIZIZ();
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            core.queryPackage(strLIZIZ, new PTYPackageCallback() { // from class: com.ss.android.ugc.aweme.rank.impl.search.impl.SearchInFeedPitayaStrategy$startPipeline$1
                @Override // com.bytedance.pitaya.api.PTYPackageCallback
                public void onResult(boolean z, PTYError pTYError, PTYPackageInfo pTYPackageInfo) {
                    if (z) {
                        SearchInFeedPitayaStrategy searchInFeedPitayaStrategy = this.this$0;
                        searchInFeedPitayaStrategy.LIZJ = true;
                        C13GW<C13H0> c13gw = c13gwLIZIZ;
                        searchInFeedPitayaStrategy.LIZ.put(String.valueOf(c13gw.LIZ.LIZJ), c13gw);
                        c13gw.LIZIZ(new C13H3());
                        return;
                    }
                    Lazy lazy2 = SearchTraceUtils.LIZ;
                    SearchTraceUtils.LIZ("start_request_failed", c13gwLIZIZ.LIZ, "package not ready", null);
                }
            });
            return;
        }
        this.LIZ.put(String.valueOf(c13gwLIZIZ.LIZ.LIZJ), c13gwLIZIZ);
        c13gwLIZIZ.LIZIZ(new C13H3());
    }
}
