package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component;

import X.C1231760i39;
import X.C1B83;
import X.C1B8J;
import X.C618680O8h;
import X.InterfaceC2287851Ea4;
import X.InterfaceC618670O8g;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes20.dex */
public final class PullRefreshComponent extends C1B8J {
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(39));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 30));
    public final C1231760i39 d = new InterfaceC618670O8g() { // from class: X.0i39
        @Override // X.InterfaceC618670O8g
        public final void LIZ(RefreshLayout refreshLayout, RefreshState oldState, RefreshState newState) {
            IHomeBottomTabAbility bottomTabAbility;
            SmartRefreshLayout smartRefreshLayout;
            RecyclerView recyclerView;
            RecyclerView.LayoutManager layoutManager;
            RecyclerView recyclerView2;
            Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
            Intrinsics.checkNotNullParameter(oldState, "oldState");
            Intrinsics.checkNotNullParameter(newState, "newState");
            if (oldState == RefreshState.LoadFinish && newState == RefreshState.None) {
                C2VariableStore c2VariableStore = C2VariableStore.INSTANCE;
                String eventType = this.LIZ.LJIILIIL().getScene().getValue();
                c2VariableStore.getClass();
                Intrinsics.checkNotNullParameter(eventType, "eventType");
                if (C2VariableStore.LJIIIZ(eventType).LIZ && (smartRefreshLayout = this.LIZ.LJIILIIL().getViewContext().LIZIZ) != null && smartRefreshLayout.LJIIJ()) {
                    C1B63 c1b63 = this.LIZ.LJIILIIL().getViewContext().LIZ;
                    if (c1b63 != null && (recyclerView2 = c1b63.getRecyclerView()) != null) {
                        recyclerView2.stopScroll();
                    }
                    C1B63 c1b632 = this.LIZ.LJIILIIL().getViewContext().LIZ;
                    if (c1b632 != null && (recyclerView = c1b632.getRecyclerView()) != null && (layoutManager = recyclerView.getLayoutManager()) != null) {
                        layoutManager.scrollToPosition(0);
                    }
                }
            }
            if (newState == RefreshState.None) {
                C2VariableStore c2VariableStore2 = C2VariableStore.INSTANCE;
                String value = this.LIZ.LJIILIIL().getScene().getValue();
                c2VariableStore2.getClass();
                C2VariableStore.LJIJI(value, false);
                if (StringsKt__StringsKt.contains$default((CharSequence) this.LIZ.LJIILIIL().getScene().getValue(), (CharSequence) "homepage", false, 2, (Object) null) && (bottomTabAbility = EzHomePage.getBottomTabAbility()) != null) {
                    bottomTabAbility.p40("HOME", false);
                }
            }
        }
    };

    @Override // X.C1B8J
    public final void onDestroy() {
        C618680O8h c618680O8h;
        SmartRefreshLayout smartRefreshLayout = LJIILIIL().getViewContext().LIZIZ;
        InterfaceC2287851Ea4 refreshFooter = null;
        if (smartRefreshLayout != null) {
            refreshFooter = smartRefreshLayout.getRefreshFooter();
        }
        if ((refreshFooter instanceof C618680O8h) && (c618680O8h = (C618680O8h) refreshFooter) != null) {
            c618680O8h.LJIJI(this.d);
        }
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        C618680O8h c618680O8h;
        Intrinsics.checkNotNullParameter(view, "view");
        if (((C1B83) this.c.getValue()).getEnable()) {
            SmartRefreshLayout smartRefreshLayout = LJIILIIL().getViewContext().LIZIZ;
            InterfaceC2287851Ea4 refreshFooter = null;
            if (smartRefreshLayout != null) {
                refreshFooter = smartRefreshLayout.getRefreshFooter();
            }
            if ((refreshFooter instanceof C618680O8h) && (c618680O8h = (C618680O8h) refreshFooter) != null) {
                c618680O8h.LJIIZILJ(this.d);
            }
        }
    }
}
