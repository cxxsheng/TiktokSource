package com.bytedance.locallife.dito.performance;

import X.C1911390zjK;
import X.C1915800zqR;
import X.C1916020zqn;
import X.C1916040zqp;
import X.C1916060zqr;
import X.C1916150zr0;
import X.C1916230zr8;
import Y.AObjectS174S0100000_37;
import Y.AObserverS267S0100000_37;
import Y.AObserverS398S0200000_37;
import com.bytedance.locallife.dito.core.page.PageStage;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DitoPagePerformancePlugin extends AbsPerformancePlugin implements Observer<C1916040zqp> {
    public static final /* synthetic */ int e = 0;
    public Long b;
    public final C1916150zr0 c = new C1916150zr0(null, null, null, null, null, null, null, null, null);
    public final C1916230zr8 d = new C1916230zr8();

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        LJII((C1916040zqp) obj);
    }

    public final void LJII(C1916040zqp c1916040zqp) {
        boolean z;
        DitoComponentPerformancePlugin ditoComponentPerformancePlugin;
        if (c1916040zqp != null) {
            if (c1916040zqp.LIZJ) {
                return;
            }
            C1916150zr0 c1916150zr0 = this.c;
            String strName = c1916040zqp.LIZ.name();
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
            String lowerCase = strName.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            c1916150zr0.LIZLLL(lowerCase);
            long j = c1916040zqp.LIZIZ;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (j > 0) {
                jCurrentTimeMillis = C1915800zqR.LIZJ(j, jCurrentTimeMillis, 2);
            }
            this.c.LJII(Long.valueOf(jCurrentTimeMillis));
            DitoViewModel ditoViewModelLJFF = LJFF();
            PageStage pageStage = PageStage.STABLE;
            ditoViewModelLJFF.getClass();
            Intrinsics.checkNotNullParameter(pageStage, "<set-?>");
            ditoViewModelLJFF.G = pageStage;
        }
        C1916060zqr c1916060zqr = (C1916060zqr) CollectionsKt___CollectionsKt.lastOrNull(this.d.LIZIZ);
        String strLIZ = this.c.LIZ();
        if (strLIZ != null && strLIZ.length() != 0 && c1916040zqp == null) {
            z = false;
        } else {
            z = true;
        }
        if (c1916060zqr != null) {
            Map<String, C1916020zqn> mapLIZ = c1916060zqr.LIZ();
            if ((mapLIZ == null || mapLIZ.isEmpty() || z) && this.a != null) {
                C1911390zjK c1911390zjK = LJFF().l;
                Intrinsics.checkNotNullParameter(c1911390zjK, "<this>");
                Object obj = ((LinkedHashMap) c1911390zjK.LIZIZ).get(DitoComponentPerformancePlugin.class.getName());
                if ((obj instanceof DitoComponentPerformancePlugin) && (ditoComponentPerformancePlugin = (DitoComponentPerformancePlugin) obj) != null) {
                    Map<String, C1916020zqn> mapLIZ2 = c1916060zqr.LIZ();
                    if (mapLIZ2 != null) {
                        mapLIZ2.putAll(ditoComponentPerformancePlugin.c);
                    }
                    ditoComponentPerformancePlugin.c.clear();
                }
            }
        }
    }

    @Override // com.bytedance.locallife.dito.performance.AbsPerformancePlugin
    public final void LJI(DitoViewModel ditoViewMode) {
        Intrinsics.checkNotNullParameter(ditoViewMode, "ditoViewMode");
        this.c.LJIIJ(Long.valueOf(LJ().d));
        LIZLLL().LJJL().observe(LJ(), new AObserverS398S0200000_37(this, ditoViewMode, 3));
        LIZLLL().LJJIJIL().observe(LJ(), new AObserverS267S0100000_37(this, 65));
        LIZLLL().LJJIJIIJI().observeForever(new AObjectS174S0100000_37(this, 26));
        LIZLLL().LJJLJ(0, "http_request_info").observeForever(new AObjectS174S0100000_37(this, 27));
        LIZLLL().LJIL().observe(LJ(), new AObserverS267S0100000_37(this, 66));
        LIZLLL().LJJIIJZLJL().observe(LJ(), new AObserverS267S0100000_37(this, 67));
        LIZLLL().LJJIIZI().observe(LJ(), new AObserverS267S0100000_37(this, 68));
        LIZLLL().LJJIIZ().observe(LJ(), new AObserverS267S0100000_37(this, 69));
        AObjectS174S0100000_37 aObjectS174S0100000_37 = new AObjectS174S0100000_37(this, 29);
        LIZLLL().LJJ().observe(LJ(), aObjectS174S0100000_37);
        LIZLLL().LJJI().observe(LJ(), aObjectS174S0100000_37);
        LIZLLL().LJJLIIIJJI().observe(LJ(), this);
        LIZLLL().LJJLIIIIJ().observeForever(new AObjectS174S0100000_37(this, 28));
    }
}
