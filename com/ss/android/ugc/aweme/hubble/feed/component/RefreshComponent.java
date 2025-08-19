package com.ss.android.ugc.aweme.hubble.feed.component;

import X.C1231750i38;
import X.C1B8J;
import X.C618680O8h;
import X.InterfaceC2287851Ea4;
import X.InterfaceC618670O8g;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class RefreshComponent extends C1B8J {
    public final C1231750i38 b = new InterfaceC618670O8g() { // from class: X.0i38
        @Override // X.InterfaceC618670O8g
        public final void LIZ(RefreshLayout refreshLayout, RefreshState oldState, RefreshState newState) {
            RecyclerView recyclerView;
            RecyclerView.LayoutManager layoutManager;
            RecyclerView recyclerView2;
            Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
            Intrinsics.checkNotNullParameter(oldState, "oldState");
            Intrinsics.checkNotNullParameter(newState, "newState");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("oadState = ");
            sb.append(oldState);
            sb.append(" newState = ");
            sb.append(newState);
            C1230240i0h.LJ(StringBuilderCache.release(sb));
            if (oldState == RefreshState.LoadFinish && newState == RefreshState.None) {
                C2VariableStore c2VariableStore = C2VariableStore.INSTANCE;
                String eventType = this.LIZ.LJIILIIL().getScene().getValue();
                c2VariableStore.getClass();
                Intrinsics.checkNotNullParameter(eventType, "eventType");
                if (C2VariableStore.LJIIIZ(eventType).LIZ) {
                    refreshLayout.setEnableRefresh(true);
                    SmartRefreshLayout smartRefreshLayout = this.LIZ.LJIILIIL().getViewContext().LIZIZ;
                    if (smartRefreshLayout != null && smartRefreshLayout.LJIIJJI(0.0f, 0, 300, false)) {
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
            }
            if (newState == RefreshState.None) {
                C2VariableStore c2VariableStore2 = C2VariableStore.INSTANCE;
                String value = this.LIZ.LJIILIIL().getScene().getValue();
                c2VariableStore2.getClass();
                C2VariableStore.LJIJI(value, false);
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
            c618680O8h.LJIJI(this.b);
        }
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        C618680O8h c618680O8h;
        Intrinsics.checkNotNullParameter(view, "view");
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cy0);
        SmartRefreshLayout smartRefreshLayout2 = LJIILIIL().getViewContext().LIZIZ;
        InterfaceC2287851Ea4 refreshFooter = null;
        if (smartRefreshLayout2 != null) {
            refreshFooter = smartRefreshLayout2.getRefreshFooter();
        }
        if ((refreshFooter instanceof C618680O8h) && (c618680O8h = (C618680O8h) refreshFooter) != null) {
            c618680O8h.LJIIZILJ(this.b);
        }
        if (smartRefreshLayout != null) {
            smartRefreshLayout.setEnableRefresh(false);
        }
    }
}
