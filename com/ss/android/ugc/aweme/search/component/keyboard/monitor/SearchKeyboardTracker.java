package com.ss.android.ugc.aweme.search.component.keyboard.monitor;

import X.C0ZDI;
import X.C1162890gG4;
import X.C1163250gGe;
import X.C1163810gHY;
import X.InterfaceC1163310gGk;
import com.ss.android.ugc.aweme.search.component.SearchComponentContext;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchKeyboardTracker {
    public final SearchComponentContext LIZ;
    public final InterfaceC1163310gGk LIZIZ;
    public final Lazy LIZJ;
    public boolean LIZLLL;

    public final SearchKeyboardInfoMobEvent LIZ() {
        return (SearchKeyboardInfoMobEvent) this.LIZJ.getValue();
    }

    public final boolean LIZIZ() {
        SearchEnterParam searchEnterParam = this.LIZ.LIZIZ().a;
        if (searchEnterParam == null || !searchEnterParam.isPassiveSearch()) {
            return false;
        }
        return true;
    }

    public final void LIZJ() {
        if (!LIZIZ()) {
            SearchKeyboardInfoMobEvent searchKeyboardInfoMobEventLIZ = LIZ();
            searchKeyboardInfoMobEventLIZ.getClass();
            searchKeyboardInfoMobEventLIZ.LJJI("keyboard_show_scene", "init_page");
            SearchKeyboardInfoMobEvent searchKeyboardInfoMobEventLIZ2 = LIZ();
            long j = this.LIZ.LIZLLL().a;
            searchKeyboardInfoMobEventLIZ2.LJJIIJ = j;
            searchKeyboardInfoMobEventLIZ2.LJJI("startTime", String.valueOf(j));
        }
    }

    public final void LIZLLL() {
        if (!this.LIZLLL) {
            LIZ().LJJI("search_style", this.LIZ.LJ());
            SearchKeyboardInfoMobEvent searchKeyboardInfoMobEventLIZ = LIZ();
            SearchComponentContext searchComponentContext = this.LIZ;
            searchComponentContext.getClass();
            Map<String, C0ZDI> map = C1163810gHY.LIZ;
            searchKeyboardInfoMobEventLIZ.LJJI("search_middle_tab", C1162890gG4.LIZIZ(searchComponentContext.LIZ));
            LIZ().LJJI("keyboard_info_name", this.LIZIZ.BQ0());
            SearchKeyboardInfoMobEvent searchKeyboardInfoMobEventLIZ2 = LIZ();
            int i = !LIZIZ() ? 1 : 0;
            searchKeyboardInfoMobEventLIZ2.getClass();
            searchKeyboardInfoMobEventLIZ2.LJJI("keyboard_show_type", String.valueOf(i));
            SearchKeyboardInfoMobEvent searchKeyboardInfoMobEventLIZ3 = LIZ();
            long j = ((C1163250gGe) this.LIZ.LJ.getValue()).a;
            searchKeyboardInfoMobEventLIZ3.LJJIFFI = j;
            searchKeyboardInfoMobEventLIZ3.LJJI("clickTime", String.valueOf(j));
            SearchKeyboardInfoMobEvent searchKeyboardInfoMobEventLIZ4 = LIZ();
            long j2 = ((C1163250gGe) this.LIZ.LJ.getValue()).b;
            searchKeyboardInfoMobEventLIZ4.LJJII = j2;
            searchKeyboardInfoMobEventLIZ4.LJJI("routerTime", String.valueOf(j2));
            SearchKeyboardInfoMobEvent searchKeyboardInfoMobEventLIZ5 = LIZ();
            long j3 = ((C1163250gGe) this.LIZ.LJ.getValue()).d;
            searchKeyboardInfoMobEventLIZ5.LJJIII = j3;
            searchKeyboardInfoMobEventLIZ5.LJJI("initTime", String.valueOf(j3));
            if (!LIZIZ() || ((C1163250gGe) this.LIZ.LJ.getValue()).d > 0) {
                LIZ().post();
            }
            this.LIZLLL = true;
        }
    }

    public SearchKeyboardTracker(SearchComponentContext context, InterfaceC1163310gGk component) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(component, "component");
        this.LIZ = context;
        this.LIZIZ = component;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(694));
    }
}
