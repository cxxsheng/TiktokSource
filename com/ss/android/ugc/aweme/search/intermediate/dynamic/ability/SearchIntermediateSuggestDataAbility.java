package com.ss.android.ugc.aweme.search.intermediate.dynamic.ability;

import X.AbstractC892640YtH;
import X.C1167880gO7;
import X.C1168500gP7;
import X.C1168620gPJ;
import X.C1169230gQI;
import X.C1169240gQJ;
import X.C1189510gx0;
import X.C896070Yyo;
import Y.ACallableS121S0200000_26;
import android.content.Context;
import android.net.Uri;
import bolts.Task;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.lynx.tasm.base.TraceEvent;
import com.ss.android.ugc.aweme.discover.presenter.SearchAdvanceNetRequestPresenter;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.utils.DynamicTool;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class SearchIntermediateSuggestDataAbility extends AbstractC892640YtH {
    public final String c = "SearchIntermediateSuggestDataAbility";
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 934));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 935));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 938));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 937));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 936));

    public void LJIILL(Map<String, Object> performanceMap, C1167880gO7 result) {
        Intrinsics.checkNotNullParameter(performanceMap, "performanceMap");
        Intrinsics.checkNotNullParameter(result, "result");
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public String getName() {
        return this.c;
    }

    @Override // X.AbstractC892640YtH
    public final void LJIILIIL() {
        super.LJIILIIL();
        SearchAdvanceNetRequestPresenter.LIZ.setValue(null);
    }

    public final SearchEnterParam LJIILLIIL() {
        return (SearchEnterParam) this.e.getValue();
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void LJIIIZ(AnnieXLynxView annieXLynxView) {
        if (((C896070Yyo) this.g.getValue()).LIZLLL && annieXLynxView != null) {
            LJIJJ(annieXLynxView);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJ(com.bytedance.android.anniex.ui.AnnieXLynxView r9) {
        /*
            r8 = this;
            com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext r0 = r8.LJIIJJI()
            if (r0 == 0) goto L4b
            com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument r0 = r0.c
            if (r0 == 0) goto L4b
            X.0YuU r0 = r0.c
            if (r0 == 0) goto L4b
            androidx.fragment.app.Fragment r3 = r0.LJIIIZ
            if (r3 == 0) goto L4b
            boolean r0 = X.C1167890gO8.LIZ
            if (r0 == 0) goto L4b
            kotlin.Lazy r0 = r8.g
            java.lang.Object r0 = r0.getValue()
            X.0Yyo r0 = (X.C896070Yyo) r0
            boolean r0 = r0.LJFF
            r1 = 0
            if (r0 == 0) goto L4c
            X.0gx0 r0 = X.C1189510gx0.LIZ
            com.ss.android.ugc.aweme.search.model.SearchEnterParam r0 = r8.LJIILLIIL()
            if (r0 == 0) goto L2f
            java.lang.String r1 = r0.getEnterSearchFrom()
        L2f:
            java.lang.String r2 = X.C1189510gx0.LIZ(r1)
            if (r2 == 0) goto L4c
            int r0 = r2.length()
            if (r0 == 0) goto L4c
            X.0gO7 r0 = new X.0gO7
            r1 = 1
            java.lang.String r3 = "sse"
            r4 = 0
            r5 = 0
            r7 = 56
            r6 = r4
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
        L48:
            r8.LJIJI(r0, r9)
        L4b:
            return
        L4c:
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<X.0gO7> r0 = com.ss.android.ugc.aweme.discover.presenter.SearchAdvanceNetRequestPresenter.LIZ
            java.lang.Object r0 = r0.getValue()
            X.0gO7 r0 = (X.C1167880gO7) r0
            if (r0 != 0) goto L48
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<X.0gO7> r2 = com.ss.android.ugc.aweme.discover.presenter.SearchAdvanceNetRequestPresenter.LIZ
            kotlin.jvm.internal.ALambdaS499S0200000_26 r1 = new kotlin.jvm.internal.ALambdaS499S0200000_26
            r0 = 89
            r1.<init>(r8, r9, r0)
            X.0K2b r0 = new X.0K2b
            r0.<init>(r1)
            r2.observe(r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.intermediate.dynamic.ability.SearchIntermediateSuggestDataAbility.LJIJJ(com.bytedance.android.anniex.ui.AnnieXLynxView):void");
    }

    public final Map<String, Object> LJIJ(C1167880gO7 c1167880gO7) {
        String str;
        String strValueOf;
        String strValueOf2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str2 = c1167880gO7.LIZIZ;
        if (str2 == null) {
            str2 = "";
        }
        linkedHashMap.put("response", str2);
        linkedHashMap.put("data_source", c1167880gO7.LIZJ);
        linkedHashMap.put("code", Integer.valueOf(c1167880gO7.LIZ));
        if (c1167880gO7.LIZ == 1) {
            str = "success";
        } else {
            str = "fail";
        }
        linkedHashMap.put("msg", str);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("clickMagnifyingGlassTime", C1168500gP7.LIZIZ(LJIILLIIL()));
        if (Intrinsics.areEqual(c1167880gO7.LIZJ, "sse")) {
            strValueOf = String.valueOf(C1189510gx0.LJIIIZ);
        } else {
            strValueOf = String.valueOf(SearchAdvanceNetRequestPresenter.LIZIZ);
        }
        linkedHashMap2.put("requestGSTime", strValueOf);
        if (Intrinsics.areEqual(c1167880gO7.LIZJ, "sse")) {
            strValueOf2 = String.valueOf(C1189510gx0.LJIIL);
        } else {
            strValueOf2 = String.valueOf(SearchAdvanceNetRequestPresenter.LJ);
        }
        linkedHashMap2.put("responseGSTime", strValueOf2);
        linkedHashMap2.put("postDataGSTime", String.valueOf(System.currentTimeMillis()));
        linkedHashMap2.put("placeholderUpdateTime", Long.valueOf(SearchAdvanceNetRequestPresenter.LJIIIZ));
        LJIILL(linkedHashMap2, c1167880gO7);
        linkedHashMap.put("performance", linkedHashMap2);
        return linkedHashMap;
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView) {
        if (!((C896070Yyo) this.g.getValue()).LIZLLL && annieXLynxView != null) {
            LJIJJ(annieXLynxView);
        }
    }

    public final void LJIJI(C1167880gO7 c1167880gO7, AnnieXLynxView annieXLynxView) {
        C1169230gQI c1169230gQILIZIZ;
        C1169230gQI c1169230gQILIZIZ2;
        if (c1167880gO7 == null) {
            return;
        }
        if (!C1168620gPJ.LIZ((Context) this.d.getValue())) {
            if (DynamicTool.LIZIZ()) {
                TraceEvent.beginSection(0L, "qqq:sendGuessDataToKit");
            }
            try {
                C1169240gQJ c1169240gQJ = (C1169240gQJ) this.h.getValue();
                if (c1169240gQJ != null && (c1169230gQILIZIZ2 = c1169240gQJ.LIZIZ()) != null) {
                    c1169230gQILIZIZ2.LJIIIIZZ(Long.valueOf(System.currentTimeMillis()));
                }
                annieXLynxView.updateData(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("gsDataObject", LJIJ(c1167880gO7))));
                C1169240gQJ c1169240gQJ2 = (C1169240gQJ) this.h.getValue();
                if (c1169240gQJ2 != null && (c1169230gQILIZIZ = c1169240gQJ2.LIZIZ()) != null) {
                    c1169230gQILIZIZ.LJIIIZ(Long.valueOf(System.currentTimeMillis()));
                }
            } finally {
                if (DynamicTool.LIZIZ()) {
                    TraceEvent.endSection(0L, "qqq:sendGuessDataToKit");
                }
            }
        }
        Task.callInBackground(new ACallableS121S0200000_26(c1167880gO7, this, 8));
    }
}
