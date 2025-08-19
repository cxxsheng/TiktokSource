package com.ss.android.ugc.aweme.profile.tab3.core;

import X.C039G;
import X.C0O4K;
import X.C10UV;
import X.C1DZ2;
import X.C1DZ4;
import X.C1DZM;
import X.C1DZZ;
import X.C2262231DZq;
import X.InterfaceC2262671DaY;
import X.InterfaceC2262731Dae;
import X.InterfaceC2262881Dat;
import X.InterfaceC2263061DbB;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.profile.tab.AbsTabComponent;
import com.ss.android.ugc.aweme.profile.tab.TabPageState;
import com.ss.android.ugc.aweme.profile.tab2.item_show.ItemVisibleObserver;
import com.ss.android.ugc.aweme.profile.tab2.item_show.OtherEventObserver;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class FireFoxScrollRecorderComponent extends AbsTabComponent {
    public static final /* synthetic */ Collection i;
    public C1DZ2 e;
    public final Set<String> f = new LinkedHashSet();
    public final C1DZM g = new C1DZ4() { // from class: X.1DZM
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:22:0x006a  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0078  */
        /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
        @Override // X.C1DZ4
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LIZ(final androidx.recyclerview.widget.RecyclerView.ViewHolder r14, com.ss.android.ugc.aweme.profile.tab2.item_show.ItemVisibleObserver.VisibleReason r15) {
            /*
                r13 = this;
                java.lang.String r0 = "holder"
                r4 = r14
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                java.lang.String r0 = "reason"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
                com.ss.android.ugc.aweme.profile.tab3.core.FireFoxScrollRecorderComponent r0 = r13.LIZ
                X.1DZ2 r0 = r0.e
                r5 = 0
                if (r0 == 0) goto L97
                androidx.recyclerview.widget.RecyclerView r0 = r0.LIZLLL
                androidx.recyclerview.widget.RecyclerView$Adapter r9 = r0.getAdapter()
                boolean r0 = r9 instanceof X.AbstractC1331840keZ
                if (r0 == 0) goto L95
                X.0keZ r9 = (X.AbstractC1331840keZ) r9
            L1e:
                com.ss.android.ugc.aweme.profile.tab3.core.FireFoxScrollRecorderComponent r1 = r13.LIZ
                java.util.Set<java.lang.String> r12 = r1.f
                androidx.fragment.app.FragmentActivity r11 = r1.LIZLLL()
                java.lang.String r0 = "alreadyReportAid"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                int r0 = r4.getItemViewType()
                if (r0 != 0) goto L82
                boolean r0 = r4 instanceof X.AbstractC874340YBp
                if (r0 == 0) goto L8b
                r0 = r4
                X.0kds r0 = (X.AbstractC1331410kds) r0
                T r6 = r0.a
                com.ss.android.ugc.aweme.feed.model.Aweme r6 = (com.ss.android.ugc.aweme.feed.model.Aweme) r6
            L3c:
                if (r6 == 0) goto L82
                java.lang.Class<X.1DbQ> r0 = X.InterfaceC2263211DbQ.class
                com.ss.android.ugc.aweme.ability.interf.IAbility r0 = r1.LIZJ(r0)
                X.1DbQ r0 = (X.InterfaceC2263211DbQ) r0
                if (r0 == 0) goto L83
                X.1DZN r10 = r0.jq()
                if (r10 == 0) goto L84
                java.lang.Boolean r0 = r10.isMyProfile()
                if (r0 == 0) goto L84
                boolean r2 = r0.booleanValue()
            L58:
                X.0jk8 r5 = r10.Ld()
                java.lang.String r7 = r10.getTabName()
                java.lang.String r8 = r10.getUserId()
                java.lang.Integer r0 = r10.LJJJ()
                if (r0 == 0) goto L89
                int r3 = r0.intValue()
            L6e:
                java.lang.String r0 = r6.getAid()
                boolean r0 = kotlin.collections.CollectionsKt.contains(r12, r0)
                if (r0 != 0) goto L82
                X.1DZd r1 = new X.1DZd
                r1.<init>()
                r0 = 300(0x12c, float:4.2E-43)
                com.ss.android.cloudcontrol.library.utils.Worker.postMain(r1, r0)
            L82:
                return
            L83:
                r10 = r5
            L84:
                r2 = 0
                if (r10 != 0) goto L58
                r7 = r5
                r8 = r5
            L89:
                r3 = 2
                goto L6e
            L8b:
                boolean r0 = r4 instanceof com.ss.android.ugc.aweme.profile.tab2.vh.holders.ProfileAwemeHolder
                if (r0 == 0) goto L82
                r0 = r4
                com.ss.android.ugc.aweme.profile.tab2.vh.holders.ProfileAwemeHolder r0 = (com.ss.android.ugc.aweme.profile.tab2.vh.holders.ProfileAwemeHolder) r0
                com.ss.android.ugc.aweme.feed.model.Aweme r6 = r0.e
                goto L3c
            L95:
                r9 = r5
                goto L1e
            L97:
                r9 = r5
                goto L1e
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C1DZM.LIZ(androidx.recyclerview.widget.RecyclerView$ViewHolder, com.ss.android.ugc.aweme.profile.tab2.item_show.ItemVisibleObserver$VisibleReason):void");
        }
    };
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 478));

    static {
        ArrayList arrayList = new ArrayList(6);
        i = arrayList;
        arrayList.add(new C0O4K(101, 0, TabPageState.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(102, 0, TabPageState.ON_VISIBLE_CHANGE, false, "onUserVisibleHint"));
        arrayList.add(new C0O4K(103, 0, TabPageState.CLEAR_DATA, false, "onClearData"));
        arrayList.add(new C0O4K(104, 0, TabPageState.ON_LOAD_MORE_RESULT, false, "onLoadMoreResult"));
        arrayList.add(new C0O4K(105, 0, TabPageState.ON_REFRESH_RESULT, false, "onRefreshResult"));
        arrayList.add(new C0O4K(106, 0, TabPageState.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final Collection<C0O4K<TabPageState>> getComponentMessages() {
        return i;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final String key() {
        return "FireFoxScrollRecorderComponent";
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent
    public final void LJI(Fragment fragment, Fragment root, InterfaceC2262671DaY interfaceC2262671DaY) {
        InterfaceC2262881Dat interfaceC2262881Dat;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(root, "root");
        super.LJI(fragment, root, interfaceC2262671DaY);
        if (C1DZZ.LIZ(this) && (interfaceC2262881Dat = (InterfaceC2262881Dat) LIZJ(InterfaceC2262881Dat.class)) != null) {
            interfaceC2262881Dat.Ci1((InterfaceC2263061DbB) this.h.getValue());
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent
    /* renamed from: LJIIIIZZ */
    public final void run(int i2, TabPageState tabPageState, Bundle bundle, C039G c039g, boolean z) {
        C1DZ2 c1dz2;
        C1DZ2 c1dz22;
        C2262231DZq c2262231DZq;
        C1DZ2 c1dz23;
        OtherEventObserver otherEventObserver;
        FireFoxAwemeListFragment fragment;
        RecyclerView recyclerView;
        InterfaceC2262731Dae interfaceC2262731DaeLJJJJ;
        InterfaceC2262731Dae interfaceC2262731DaeLJJJJ2;
        boolean zIsMyProfile = false;
        C1DZ2 c1dz24 = null;
        if (i2 == 101) {
            InterfaceC2262671DaY interfaceC2262671DaY = this.d;
            if (interfaceC2262671DaY != null && (interfaceC2262731DaeLJJJJ2 = interfaceC2262671DaY.LJJJJ()) != null) {
                fragment = interfaceC2262731DaeLJJJJ2.getFragment();
            } else {
                fragment = null;
            }
            if (!(fragment instanceof FireFoxAwemeListFragment)) {
                fragment = null;
            }
            InterfaceC2262671DaY interfaceC2262671DaY2 = this.d;
            if (interfaceC2262671DaY2 != null && (interfaceC2262731DaeLJJJJ = interfaceC2262671DaY2.LJJJJ()) != null) {
                zIsMyProfile = interfaceC2262731DaeLJJJJ.isMyProfile();
            }
            if (fragment != null) {
                recyclerView = fragment.o;
            } else {
                recyclerView = null;
            }
            if (!(recyclerView instanceof RecyclerView)) {
                recyclerView = null;
            }
            if (fragment != null) {
                C10UV c10uv = fragment.A;
                if (recyclerView != null && c10uv != null) {
                    c1dz24 = new C1DZ2(fragment, zIsMyProfile, c10uv, recyclerView);
                    c1dz24.LJI = this.g;
                }
            }
            this.e = c1dz24;
            return;
        }
        if (i2 == 102) {
            if ((c039g instanceof C2262231DZq) && (c2262231DZq = (C2262231DZq) c039g) != null && (c1dz23 = this.e) != null) {
                if (c2262231DZq.LIZIZ) {
                    zIsMyProfile = true;
                }
                ItemVisibleObserver itemVisibleObserver = c1dz23.LJ;
                itemVisibleObserver.LJI = zIsMyProfile;
                if (zIsMyProfile && (otherEventObserver = itemVisibleObserver.LIZLLL) != null) {
                    otherEventObserver.LIZ(ItemVisibleObserver.VisibleReason.PAGE_SELECTED);
                    return;
                }
                return;
            }
            return;
        }
        if (i2 == 103) {
            C1DZ2 c1dz25 = this.e;
            if (c1dz25 != null) {
                c1dz25.LJ.LIZIZ();
            }
            this.f.clear();
            return;
        }
        if (i2 == 104) {
            if (!C1DZZ.LIZ(this) && (c1dz22 = this.e) != null) {
                c1dz22.LIZ();
                return;
            }
            return;
        }
        if (i2 == 105) {
            if (!C1DZZ.LIZ(this) && (c1dz2 = this.e) != null) {
                c1dz2.LIZ();
                return;
            }
            return;
        }
        if (i2 == 106) {
            C1DZ2 c1dz26 = this.e;
            if (c1dz26 != null) {
                c1dz26.LJ.LIZIZ();
            }
            this.f.clear();
        }
    }
}
