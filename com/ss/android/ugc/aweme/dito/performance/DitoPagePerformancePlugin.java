package com.ss.android.ugc.aweme.dito.performance;

import X.C1906790zbu;
import X.C1911400zjL;
import X.C1915790zqQ;
import X.C1916030zqo;
import X.C1916050zqq;
import X.C1916160zr1;
import X.C1916240zr9;
import X.C508900Jqn;
import Y.AObjectS174S0100000_37;
import com.bytedance.ies.ugc.aweme.dito.core.page.PageStage;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS510S0200000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DitoPagePerformancePlugin extends AbsPerformancePlugin implements Observer<C1906790zbu> {
    public static final /* synthetic */ int e = 0;
    public Long b;
    public final C1916160zr1 c = new C1916160zr1(null, null, null, null, null, null, null, null, null);
    public final C1916240zr9 d = new C1916240zr9();

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        LJII((C1906790zbu) obj);
    }

    public final void LJII(C1906790zbu c1906790zbu) {
        boolean z;
        DitoComponentPerformancePlugin ditoComponentPerformancePlugin;
        if (c1906790zbu != null) {
            if (c1906790zbu.LIZJ) {
                return;
            }
            C1916160zr1 c1916160zr1 = this.c;
            String strName = c1906790zbu.LIZ.name();
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = strName.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            c1916160zr1.LIZLLL(lowerCase);
            long j = c1906790zbu.LIZIZ;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (j > 0) {
                jCurrentTimeMillis = C1915790zqQ.LIZJ(j, jCurrentTimeMillis, 2);
            }
            this.c.LJII(Long.valueOf(jCurrentTimeMillis));
            DitoViewModel ditoViewModelLJFF = LJFF();
            PageStage pageStage = PageStage.STABLE;
            ditoViewModelLJFF.getClass();
            Intrinsics.checkNotNullParameter(pageStage, "<set-?>");
            ditoViewModelLJFF.E = pageStage;
        }
        C1916050zqq c1916050zqq = (C1916050zqq) CollectionsKt___CollectionsKt.lastOrNull(this.d.LIZIZ);
        String strLIZ = this.c.LIZ();
        if (strLIZ != null && strLIZ.length() != 0 && c1906790zbu == null) {
            z = false;
        } else {
            z = true;
        }
        if (c1916050zqq != null) {
            Map<String, C1916030zqo> mapLIZ = c1916050zqq.LIZ();
            if ((mapLIZ == null || mapLIZ.isEmpty() || z) && this.a != null) {
                C1911400zjL c1911400zjL = LJFF().f7658m;
                Intrinsics.checkNotNullParameter(c1911400zjL, "<this>");
                Object obj = ((LinkedHashMap) c1911400zjL.LIZIZ).get(DitoComponentPerformancePlugin.class.getName());
                if ((obj instanceof DitoComponentPerformancePlugin) && (ditoComponentPerformancePlugin = (DitoComponentPerformancePlugin) obj) != null) {
                    Map<String, C1916030zqo> mapLIZ2 = c1916050zqq.LIZ();
                    if (mapLIZ2 != null) {
                        mapLIZ2.putAll(ditoComponentPerformancePlugin.c);
                    }
                    ditoComponentPerformancePlugin.c.clear();
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.dito.performance.AbsPerformancePlugin
    public final void LJI(DitoViewModel ditoViewMode) {
        Intrinsics.checkNotNullParameter(ditoViewMode, "ditoViewMode");
        this.c.LJIIJ(Long.valueOf(LJ().d));
        LIZLLL().LJJJZ().observe(LJ(), new C508900Jqn(new ALambdaS510S0200000_37(this, ditoViewMode, 57)));
        LIZLLL().LJJIJIL().observe(LJ(), new C508900Jqn(new ALambdaS921S0100000_37(this, 337)));
        LIZLLL().LJJIJIIJI().observeForever(new AObjectS174S0100000_37(this, 49));
        LIZLLL().LJJLIL(0, "http_request_info").observeForever(new AObjectS174S0100000_37(this, 50));
        LIZLLL().LJIL().observe(LJ(), new C508900Jqn(new ALambdaS921S0100000_37(this, 338)));
        LIZLLL().LJJIIJZLJL().observe(LJ(), new C508900Jqn(new ALambdaS921S0100000_37(this, 339)));
        LIZLLL().LJJIIZI().observe(LJ(), new C508900Jqn(new ALambdaS921S0100000_37(this, 340)));
        LIZLLL().LJJIIZ().observe(LJ(), new C508900Jqn(new ALambdaS921S0100000_37(this, 341)));
        AObjectS174S0100000_37 aObjectS174S0100000_37 = new AObjectS174S0100000_37(this, 52);
        LIZLLL().LJJ().observe(LJ(), aObjectS174S0100000_37);
        LIZLLL().LJJI().observe(LJ(), aObjectS174S0100000_37);
        LIZLLL().LJJLIIIJILLIZJL().observe(LJ(), this);
        LIZLLL().LJJLI().observeForever(new AObjectS174S0100000_37(this, 51));
    }
}
