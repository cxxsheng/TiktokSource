package com.ss.android.ugc.aweme.profile.tab2.collect_tab.component;

import X.C039G;
import X.C0O4K;
import X.C10UV;
import X.C1296580jjh;
import X.C1296850jk8;
import X.C19279310Nw;
import X.C1DZ2;
import X.C1DZ4;
import X.C1DZI;
import X.InterfaceC2262671DaY;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.profile.tab.AbsTabComponent;
import com.ss.android.ugc.aweme.profile.tab.TabPageState;
import com.ss.android.ugc.aweme.profile.tab2.collect_tab.CollectTabVideoFragment;
import com.ss.android.ugc.aweme.profile.tab2.item_show.ItemVisibleObserver;
import com.ss.android.ugc.aweme.profile.tab2.item_show.OtherEventObserver;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class CollectScrollRecorderComponent extends AbsTabComponent {
    public static final /* synthetic */ Collection i;
    public C1DZ2 e;
    public C1296850jk8 f;
    public final Set<String> g = new LinkedHashSet();
    public final C1DZI h = new C1DZ4() { // from class: X.1DZI
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0064 A[PHI: r8
          0x0064: PHI (r8v4 java.lang.String) = (r8v0 java.lang.String), (r8v5 java.lang.String) binds: [B:24:0x0062, B:22:0x005f] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:27:0x006a A[PHI: r8
          0x006a: PHI (r8v3 java.lang.String) = (r8v0 java.lang.String), (r8v4 java.lang.String) binds: [B:24:0x0062, B:26:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:29:0x006d A[PHI: r8 r9
          0x006d: PHI (r8v1 java.lang.String) = (r8v3 java.lang.String), (r8v4 java.lang.String) binds: [B:28:0x006b, B:26:0x0068] A[DONT_GENERATE, DONT_INLINE]
          0x006d: PHI (r9v0 java.lang.String) = (r9v2 java.lang.String), (r9v3 java.lang.String) binds: [B:28:0x006b, B:26:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // X.C1DZ4
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LIZ(final androidx.recyclerview.widget.RecyclerView.ViewHolder r14, com.ss.android.ugc.aweme.profile.tab2.item_show.ItemVisibleObserver.VisibleReason r15) {
            /*
                r13 = this;
                java.lang.String r0 = "holder"
                r5 = r14
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                java.lang.String r0 = "reason"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
                com.ss.android.ugc.aweme.profile.tab2.collect_tab.component.CollectScrollRecorderComponent r0 = r13.LIZ
                X.1DZ2 r0 = r0.e
                r2 = 0
                if (r0 == 0) goto L9a
                androidx.recyclerview.widget.RecyclerView r0 = r0.LIZLLL
                androidx.recyclerview.widget.RecyclerView$Adapter r10 = r0.getAdapter()
                boolean r0 = r10 instanceof X.AbstractC1331840keZ
                if (r0 == 0) goto L98
                X.0keZ r10 = (X.AbstractC1331840keZ) r10
            L1e:
                com.ss.android.ugc.aweme.profile.tab2.collect_tab.component.CollectScrollRecorderComponent r1 = r13.LIZ
                java.util.Set<java.lang.String> r12 = r1.g
                androidx.fragment.app.FragmentActivity r11 = r1.LIZLLL()
                com.ss.android.ugc.aweme.profile.tab2.collect_tab.component.CollectScrollRecorderComponent r0 = r13.LIZ
                X.0jk8 r6 = r0.f
                java.lang.String r0 = "alreadyReportAid"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                boolean r0 = r5 instanceof X.AbstractC874340YBp
                if (r0 == 0) goto L8e
                r0 = r5
                X.0kds r0 = (X.AbstractC1331410kds) r0
                T r7 = r0.a
                com.ss.android.ugc.aweme.feed.model.Aweme r7 = (com.ss.android.ugc.aweme.feed.model.Aweme) r7
            L3a:
                if (r7 == 0) goto L8b
                java.lang.Class<X.10RM> r0 = X.C10RM.class
                com.ss.android.ugc.aweme.ability.interf.IAbility r0 = r1.LIZJ(r0)
                X.10RM r0 = (X.C10RM) r0
                if (r0 == 0) goto L4a
                X.1DZJ r2 = r0.xn()
            L4a:
                r4 = 0
                if (r2 == 0) goto L8c
                java.lang.Boolean r0 = r2.isMyProfile()
                if (r0 == 0) goto L8c
                boolean r3 = r0.booleanValue()
            L57:
                java.lang.String r0 = ""
                if (r2 == 0) goto L61
                java.lang.String r8 = r2.getTabName()
                if (r8 != 0) goto L64
            L61:
                r8 = r0
                if (r2 == 0) goto L6a
            L64:
                java.lang.String r9 = r2.getUserId()
                if (r9 != 0) goto L6d
            L6a:
                r9 = r0
                if (r2 == 0) goto L77
            L6d:
                java.lang.Integer r0 = r2.LJJJ()
                if (r0 == 0) goto L77
                int r4 = r0.intValue()
            L77:
                java.lang.String r0 = r7.getAid()
                boolean r0 = kotlin.collections.CollectionsKt.contains(r12, r0)
                if (r0 != 0) goto L8b
                X.1DZe r1 = new X.1DZe
                r1.<init>()
                r0 = 300(0x12c, float:4.2E-43)
                com.ss.android.cloudcontrol.library.utils.Worker.postMain(r1, r0)
            L8b:
                return
            L8c:
                r3 = 0
                goto L57
            L8e:
                boolean r0 = r5 instanceof com.ss.android.ugc.aweme.profile.tab2.vh.holders.ProfileAwemeHolder
                if (r0 == 0) goto L8b
                r0 = r5
                com.ss.android.ugc.aweme.profile.tab2.vh.holders.ProfileAwemeHolder r0 = (com.ss.android.ugc.aweme.profile.tab2.vh.holders.ProfileAwemeHolder) r0
                com.ss.android.ugc.aweme.feed.model.Aweme r7 = r0.e
                goto L3a
            L98:
                r10 = r2
                goto L1e
            L9a:
                r10 = r2
                goto L1e
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C1DZI.LIZ(androidx.recyclerview.widget.RecyclerView$ViewHolder, com.ss.android.ugc.aweme.profile.tab2.item_show.ItemVisibleObserver$VisibleReason):void");
        }
    };

    static {
        ArrayList arrayList = new ArrayList(7);
        i = arrayList;
        arrayList.add(new C0O4K(101, 0, TabPageState.ON_CREATE_VIEW, false, "onCreateView"));
        arrayList.add(new C0O4K(102, 0, TabPageState.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(103, 0, TabPageState.ON_SUB_TAB_VISIBLE_CHANGE, false, "onUserVisibleHint"));
        arrayList.add(new C0O4K(104, 0, TabPageState.CLEAR_DATA, false, "onClearData"));
        arrayList.add(new C0O4K(105, 0, TabPageState.ON_LOAD_MORE_RESULT, false, "onLoadMoreResult"));
        arrayList.add(new C0O4K(106, 0, TabPageState.ON_REFRESH_RESULT, false, "onRefreshResult"));
        arrayList.add(new C0O4K(107, 0, TabPageState.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final Collection<C0O4K<TabPageState>> getComponentMessages() {
        return i;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final String key() {
        return "CollectScrollRecorderComponent";
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent
    public final void LJI(Fragment fragment, Fragment root, InterfaceC2262671DaY interfaceC2262671DaY) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(root, "root");
        super.LJI(fragment, root, interfaceC2262671DaY);
        FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.f = C1296580jjh.LIZ(fragmentActivityRequireActivity);
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent
    /* renamed from: LJIIIIZZ */
    public final void run(int i2, TabPageState tabPageState, Bundle bundle, C039G c039g, boolean z) {
        boolean z2;
        OtherEventObserver otherEventObserver;
        C19279310Nw c19279310Nw;
        CollectTabVideoFragment collectTabVideoFragment;
        RecyclerView recyclerView;
        C1DZ2 c1dz2;
        if (i2 == 101) {
            return;
        }
        C1DZ2 c1dz22 = null;
        if (i2 == 102) {
            Fragment fragment = this.b;
            if ((fragment instanceof CollectTabVideoFragment) && (collectTabVideoFragment = (CollectTabVideoFragment) fragment) != null) {
                boolean z3 = collectTabVideoFragment.L;
                View viewLJJI = collectTabVideoFragment.LJJI();
                if (viewLJJI instanceof RecyclerView) {
                    recyclerView = (RecyclerView) viewLJJI;
                } else {
                    recyclerView = null;
                }
                C10UV c10uv = collectTabVideoFragment.g1;
                if (recyclerView != null && c10uv != null) {
                    c1dz22 = new C1DZ2(collectTabVideoFragment, z3, c10uv, recyclerView);
                    c1dz22.LJI = this.h;
                }
                this.e = c1dz22;
                if (collectTabVideoFragment.getUserVisibleHint() && (c1dz2 = this.e) != null) {
                    ItemVisibleObserver itemVisibleObserver = c1dz2.LJ;
                    itemVisibleObserver.LJI = true;
                    OtherEventObserver otherEventObserver2 = itemVisibleObserver.LIZLLL;
                    if (otherEventObserver2 != null) {
                        otherEventObserver2.LIZ(ItemVisibleObserver.VisibleReason.PAGE_SELECTED);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (i2 == 103) {
            if ((c039g instanceof C19279310Nw) && (c19279310Nw = (C19279310Nw) c039g) != null) {
                z2 = c19279310Nw.LIZ;
            } else {
                z2 = false;
            }
            C1DZ2 c1dz23 = this.e;
            if (c1dz23 != null) {
                ItemVisibleObserver itemVisibleObserver2 = c1dz23.LJ;
                itemVisibleObserver2.LJI = z2;
                if (z2 && (otherEventObserver = itemVisibleObserver2.LIZLLL) != null) {
                    otherEventObserver.LIZ(ItemVisibleObserver.VisibleReason.PAGE_SELECTED);
                    return;
                }
                return;
            }
            return;
        }
        if (i2 == 104) {
            C1DZ2 c1dz24 = this.e;
            if (c1dz24 != null) {
                c1dz24.LJ.LIZIZ();
            }
            this.g.clear();
            return;
        }
        if (i2 == 105) {
            C1DZ2 c1dz25 = this.e;
            if (c1dz25 != null) {
                c1dz25.LIZ();
                return;
            }
            return;
        }
        if (i2 == 106) {
            C1DZ2 c1dz26 = this.e;
            if (c1dz26 != null) {
                c1dz26.LIZ();
                return;
            }
            return;
        }
        if (i2 == 107) {
            C1DZ2 c1dz27 = this.e;
            if (c1dz27 != null) {
                c1dz27.LJ.LIZIZ();
            }
            this.g.clear();
        }
    }
}
