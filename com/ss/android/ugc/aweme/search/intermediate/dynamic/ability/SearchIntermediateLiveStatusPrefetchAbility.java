package com.ss.android.ugc.aweme.search.intermediate.dynamic.ability;

import X.AbstractC892640YtH;
import X.C1167280gN9;
import X.C1167880gO7;
import X.C1169230gQI;
import X.C1169240gQJ;
import X.C1181120gjT;
import Y.AObjectS164S0100000_26;
import androidx.core.app.ComponentActivity;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.base.TraceEvent;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchLiveStatusTouchPrefetch;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.utils.DynamicTool;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchIntermediateLiveStatusPrefetchAbility extends AbstractC892640YtH {
    public AnnieXLynxView g;
    public final String c = "SearchIntermediateLiveStatusPrefetchAbility";
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 925));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 927));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 926));
    public final AObjectS164S0100000_26 h = new AObjectS164S0100000_26(this, 168);

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final String getName() {
        return this.c;
    }

    @Override // X.AbstractC892640YtH
    public final void LJIILIIL() {
        super.LJIILIIL();
        LJIILL("onDestroy");
        if (SearchLiveStatusTouchPrefetch.LIZ()) {
            C1167280gN9.LIZLLL.removeObserver(this.h);
        }
        this.g = null;
    }

    public final void LJIILL(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("msg: ");
        sb.append(str);
        C1181120gjT.LIZLLL("LiveStatusPrefetch", StringBuilderCache.release(sb));
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void LJIIIZ(AnnieXLynxView annieXLynxView) {
        SearchEnterParam searchEnterParam;
        LJIILL("onLynxViewCreated");
        if (annieXLynxView != null) {
            LJIILL("sendOrObserveData");
            ComponentActivity componentActivity = (ComponentActivity) this.d.getValue();
            if (componentActivity != null && (searchEnterParam = (SearchEnterParam) this.e.getValue()) != null && searchEnterParam.getLiveStatusTouchPrefetch()) {
                LJIILL("liveStatusDataLoadUriSuccess");
                if (SearchLiveStatusTouchPrefetch.LIZ()) {
                    C1167880gO7 value = C1167280gN9.LIZLLL.getValue();
                    if (value == null) {
                        C1167280gN9.LIZLLL.observe(componentActivity, this.h);
                    } else {
                        LJIJ(value, annieXLynxView);
                    }
                }
                SearchEnterParam searchEnterParam2 = (SearchEnterParam) this.e.getValue();
                if (searchEnterParam2 != null) {
                    searchEnterParam2.setLiveStatusTouchPrefetch(false);
                }
            }
            this.g = annieXLynxView;
        }
    }

    public final void LJIJ(C1167880gO7 c1167880gO7, AnnieXLynxView annieXLynxView) {
        C1169230gQI c1169230gQILIZIZ;
        C1169230gQI c1169230gQILIZIZ2;
        LJIILL("updateLiveStatusDataToKit");
        if (!SearchLiveStatusTouchPrefetch.LIZ()) {
            return;
        }
        if (DynamicTool.LIZIZ()) {
            TraceEvent.beginSection(0L, "qqq:updateLiveStatusDataToKit");
        }
        try {
            C1169240gQJ c1169240gQJ = (C1169240gQJ) this.f.getValue();
            if (c1169240gQJ != null && (c1169230gQILIZIZ2 = c1169240gQJ.LIZIZ()) != null) {
                c1169230gQILIZIZ2.LJIILJJIL(Long.valueOf(System.currentTimeMillis()));
            }
            LJIILLIIL(c1167880gO7, this.h, annieXLynxView);
            C1169240gQJ c1169240gQJ2 = (C1169240gQJ) this.f.getValue();
            if (c1169240gQJ2 != null && (c1169230gQILIZIZ = c1169240gQJ2.LIZIZ()) != null) {
                c1169230gQILIZIZ.LJIILL(Long.valueOf(System.currentTimeMillis()));
            }
        } finally {
            if (DynamicTool.LIZIZ()) {
                TraceEvent.endSection(0L, "qqq:updateLiveStatusDataToKit");
            }
        }
    }

    public final void LJIILLIIL(C1167880gO7 c1167880gO7, AObjectS164S0100000_26 aObjectS164S0100000_26, AnnieXLynxView annieXLynxView) {
        String str;
        LJIILL("realUpdateLiveStatusDataToKit");
        if (!SearchLiveStatusTouchPrefetch.LIZ()) {
            return;
        }
        LJIILL("realUpdateLiveStatusDataToKit: start");
        if (c1167880gO7 != null && (str = c1167880gO7.LIZIZ) != null) {
            HashMap map = new HashMap();
            map.put("search_history_living_data", str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("realUpdateLiveStatusDataToKit: updateData, type = ");
            sb.append("annieX");
            sb.append(", lynxView = ");
            sb.append(annieXLynxView);
            sb.append(", realData = ");
            sb.append(str);
            LJIILL(StringBuilderCache.release(sb));
            if (Intrinsics.areEqual("annieX", "annieX") && annieXLynxView != null) {
                annieXLynxView.updateData(map);
            }
            C1167280gN9.LIZLLL.removeObserver(aObjectS164S0100000_26);
        }
    }
}
