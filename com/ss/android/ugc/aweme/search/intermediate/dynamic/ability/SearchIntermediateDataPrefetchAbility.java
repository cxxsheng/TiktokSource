package com.ss.android.ugc.aweme.search.intermediate.dynamic.ability;

import X.AbstractC892640YtH;
import X.C1166630gM6;
import X.C1166800gMN;
import X.C1169080gQ3;
import X.C1169100gQ5;
import X.C1169560gQp;
import X.C1169580gQr;
import X.C777000UTf;
import Y.ACallableS16S1100000_26;
import Y.ACallableS6S2100000_26;
import Y.AObjectS164S0100000_26;
import Y.AObjectS82S0200000_26;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.lynx.tasm.base.TraceEvent;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchTransferFeedPrefetchConfigExp;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.prefetch.SearchIntermediatePrefetcher;
import com.ss.android.ugc.aweme.search.utils.DynamicTool;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;

/* loaded from: classes20.dex */
public final class SearchIntermediateDataPrefetchAbility extends AbstractC892640YtH {
    public final String c = "SearchIntermediateDataPrefetchAbility";
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 919));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 920));
    public final AObjectS164S0100000_26 f = new AObjectS164S0100000_26(this, 166);
    public final AObjectS164S0100000_26 g = new AObjectS164S0100000_26(this, 167);
    public AObjectS82S0200000_26 h;

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final String getName() {
        return this.c;
    }

    @Override // X.AbstractC892640YtH
    public final void LJIILIIL() {
        super.LJIILIIL();
        if (SearchTransferFeedPrefetchConfigExp.INSTANCE.enable()) {
            C1169080gQ3 c1169080gQ3 = C1169080gQ3.LIZ;
            C1169080gQ3.LIZIZ.removeObserver(this.f);
            c1169080gQ3.resetGold();
            C1169100gQ5.LIZ.removeObserver(this.g);
            AObjectS82S0200000_26 aObjectS82S0200000_26 = this.h;
            if (aObjectS82S0200000_26 != null) {
                SearchIntermediatePrefetcher.LJ.removeObserver(aObjectS82S0200000_26);
                this.h = null;
            }
            C1169100gQ5.LIZ();
        }
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void LJIIIZ(AnnieXLynxView annieXLynxView) {
        ComponentActivity componentActivity;
        if (annieXLynxView != null && (componentActivity = (ComponentActivity) this.d.getValue()) != null) {
            SearchEnterParam searchEnterParam = (SearchEnterParam) this.e.getValue();
            if (searchEnterParam != null && searchEnterParam.getCoinTouchPrefetch()) {
                if (!C1169080gQ3.LIZ.notPrefetchCoinData()) {
                    NextLiveData<C1166800gMN> nextLiveData = C1169080gQ3.LIZIZ;
                    C1166800gMN value = nextLiveData.getValue();
                    if (value == null) {
                        nextLiveData.observe(componentActivity, this.f);
                    } else {
                        LJIILL(value, annieXLynxView);
                    }
                }
                SearchEnterParam searchEnterParam2 = (SearchEnterParam) this.e.getValue();
                if (searchEnterParam2 != null) {
                    searchEnterParam2.setCoinTouchPrefetch(false);
                }
            }
            SearchEnterParam searchEnterParam3 = (SearchEnterParam) this.e.getValue();
            if (searchEnterParam3 != null && searchEnterParam3.getHotTouchPrefetch()) {
                if (!C1169080gQ3.LIZ.notPrefetchHotData()) {
                    NextLiveData<C777000UTf> nextLiveData2 = C1169100gQ5.LIZ;
                    C777000UTf value2 = nextLiveData2.getValue();
                    if (value2 == null) {
                        nextLiveData2.observe(componentActivity, this.g);
                    } else {
                        LJIILLIIL(value2, annieXLynxView);
                    }
                }
                SearchEnterParam searchEnterParam4 = (SearchEnterParam) this.e.getValue();
                if (searchEnterParam4 != null) {
                    searchEnterParam4.setHotTouchPrefetch(false);
                }
            }
            SearchEnterParam searchEnterParam5 = (SearchEnterParam) this.e.getValue();
            if (searchEnterParam5 != null && searchEnterParam5.getIntermediatePrefetch()) {
                LJIJ(annieXLynxView);
                SearchIntermediatePrefetcher searchIntermediatePrefetcher = SearchIntermediatePrefetcher.LIZIZ;
                MutableLiveData mutableLiveData = SearchIntermediatePrefetcher.LJ;
                if (!SearchIntermediatePrefetcher.LIZJ((Map) mutableLiveData.getValue())) {
                    AObjectS82S0200000_26 aObjectS82S0200000_26 = new AObjectS82S0200000_26(annieXLynxView, this, 17);
                    AObjectS82S0200000_26 aObjectS82S0200000_262 = this.h;
                    if (aObjectS82S0200000_262 != null) {
                        mutableLiveData.removeObserver(aObjectS82S0200000_262);
                    }
                    mutableLiveData.observe(componentActivity, aObjectS82S0200000_26);
                    this.h = aObjectS82S0200000_26;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [com.bytedance.android.anniex.ui.AnnieXLynxView, com.lynx.tasm.LynxView] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.HashMap, java.util.LinkedHashMap] */
    public static void LJIJ(AnnieXLynxView annieXLynxView) {
        ?? EmptyMap;
        String enterSearchFrom;
        long jLongValue;
        long jLongValue2;
        Map map = (Map) SearchIntermediatePrefetcher.LJ.getValue();
        if (map != null) {
            EmptyMap = new LinkedHashMap();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                C1169560gQp c1169560gQp = (C1169560gQp) entry.getValue();
                if (!c1169560gQp.LIZLLL) {
                    SearchIntermediatePrefetcher searchIntermediatePrefetcher = SearchIntermediatePrefetcher.LIZIZ;
                    C1169580gQr c1169580gQr = (C1169580gQr) ((Map) SearchIntermediatePrefetcher.LJIIJ.getValue()).get(key);
                    if (c1169580gQr != null) {
                        String str = c1169580gQr.LJ;
                        Pair[] pairArr = new Pair[2];
                        String str2 = c1169560gQp.LIZIZ;
                        if (str2 == null) {
                            str2 = "";
                        }
                        pairArr[0] = TuplesKt.to("response", str2);
                        Pair[] pairArr2 = new Pair[3];
                        Long l = SearchIntermediatePrefetcher.LJIIIIZZ.get(key);
                        if (l != null) {
                            jLongValue = l.longValue();
                        } else {
                            jLongValue = -1;
                        }
                        pairArr2[0] = TuplesKt.to("requestTime", Long.valueOf(jLongValue));
                        Long l2 = SearchIntermediatePrefetcher.LJIIIZ.get(key);
                        if (l2 != null) {
                            jLongValue2 = l2.longValue();
                        } else {
                            jLongValue2 = -1;
                        }
                        pairArr2[1] = TuplesKt.to("responseTime", Long.valueOf(jLongValue2));
                        pairArr2[2] = TuplesKt.to("updateDataTime", Long.valueOf(System.currentTimeMillis()));
                        pairArr[1] = TuplesKt.to("performance", MapsKt__MapsKt.mapOf(pairArr2));
                        EmptyMap.put(str, MapsKt__MapsKt.mapOf(pairArr));
                        linkedHashMap.put(c1169580gQr, c1169560gQp);
                    }
                    c1169560gQp.LIZLLL = true;
                }
            }
            String enterSearchFrom2 = null;
            if (SearchIntermediatePrefetcher.LJIIJJI != null) {
                SearchEnterParam searchEnterParam = SearchIntermediatePrefetcher.LJIIL;
                if (searchEnterParam != null) {
                    enterSearchFrom = searchEnterParam.getEnterSearchFrom();
                } else {
                    enterSearchFrom = null;
                }
                Task.callInBackground(new ACallableS16S1100000_26(linkedHashMap, enterSearchFrom, 4));
            }
            String str3 = SearchIntermediatePrefetcher.LJIIJJI;
            SearchEnterParam searchEnterParam2 = SearchIntermediatePrefetcher.LJIIL;
            if (searchEnterParam2 != null) {
                enterSearchFrom2 = searchEnterParam2.getEnterSearchFrom();
            }
            if (str3 != null) {
                Task.callInBackground(new ACallableS6S2100000_26(map, enterSearchFrom2, str3, 1));
            }
        } else {
            EmptyMap = MapsKt__MapsKt.emptyMap();
        }
        if (EmptyMap.isEmpty()) {
            return;
        }
        if (DynamicTool.LIZIZ()) {
            TraceEvent.beginSection(0L, "qqq#updateHotListData");
        }
        try {
            annieXLynxView.updateData(EmptyMap);
        } finally {
            if (DynamicTool.LIZIZ()) {
                TraceEvent.endSection(0L, "qqq#updateHotListData");
            }
        }
    }

    public final void LJIILLIIL(C777000UTf c777000UTf, AnnieXLynxView annieXLynxView) {
        if (C1169080gQ3.LIZ.notPrefetchHotData()) {
            return;
        }
        if (DynamicTool.LIZIZ()) {
            TraceEvent.beginSection(0L, "qqq:updateHotDataToKit");
        }
        try {
            C1169080gQ3.LJII(c777000UTf, this.g, "annieX", null, annieXLynxView, 8);
        } finally {
            if (DynamicTool.LIZIZ()) {
                TraceEvent.endSection(0L, "qqq:updateHotDataToKit");
            }
        }
    }

    public final void LJIILL(C1166800gMN c1166800gMN, AnnieXLynxView annieXLynxView) {
        C1166630gM6 c1166630gM6;
        FragmentActivity fragmentActivity;
        if (c1166800gMN == null || (c1166630gM6 = c1166800gMN.LIZIZ) == null || (fragmentActivity = (FragmentActivity) this.d.getValue()) == null) {
            return;
        }
        if (DynamicTool.LIZIZ()) {
            TraceEvent.beginSection(0L, "qqq:updateCoinDataToKit");
        }
        try {
            C1169080gQ3 c1169080gQ3 = C1169080gQ3.LIZ;
            C1169080gQ3.LJI(c1166630gM6, fragmentActivity, this.f, "annieX", annieXLynxView, null, 32);
        } finally {
            if (DynamicTool.LIZIZ()) {
                TraceEvent.endSection(0L, "qqq:updateCoinDataToKit");
            }
        }
    }
}
