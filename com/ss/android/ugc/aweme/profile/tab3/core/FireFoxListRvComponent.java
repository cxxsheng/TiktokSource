package com.ss.android.ugc.aweme.profile.tab3.core;

import X.C012Y;
import X.C039G;
import X.C098S;
import X.C0LQG;
import X.C0O4K;
import X.C0XZ2;
import X.C10N4;
import X.C10UV;
import X.C10Z4;
import X.C1332540kfh;
import X.C1332570kfk;
import X.C1352070lBC;
import X.C14HE;
import X.C1DYJ;
import X.C1DZN;
import X.C21635919f8;
import X.C2261671DXm;
import X.C2261911DYk;
import X.C2262231DZq;
import X.C2263011Db6;
import X.C2263291DbY;
import X.C464000I1j;
import X.C920003bv;
import X.InterfaceC1017920cUF;
import X.InterfaceC1334200kiN;
import X.InterfaceC1477705jg;
import X.InterfaceC19450710wY;
import X.InterfaceC2262541DaL;
import X.InterfaceC2262671DaY;
import X.InterfaceC2262731Dae;
import X.InterfaceC2263211DbQ;
import X.InterfaceC2263371Dbg;
import X.InterfaceC869940Xxl;
import Y.ASListenerS4S0110000_48;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.api.GlobalApiKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.ss.android.ugc.aweme.profile.tab.AbsTabComponent;
import com.ss.android.ugc.aweme.profile.tab.TabPageState;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.views.WrapGridLayoutManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.ALambdaS949S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public final class FireFoxListRvComponent extends AbsTabComponent implements C10N4, InterfaceC2262541DaL {
    public static final /* synthetic */ Collection r;
    public RecyclerView e;
    public C2261671DXm f;
    public C1332540kfh g;
    public final Lazy h = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(599));
    public int i = -1;
    public int j = -1;
    public final Lazy k = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS869S0100000_38(this, 620));
    public final List<InterfaceC2263371Dbg> l = new ArrayList();

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11882m = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(515));
    public InterfaceC1477705jg n = new InterfaceC1477705jg() { // from class: X.1Dbw
        @Override // X.InterfaceC1477705jg
        public final void onClick(View view, Aweme aweme, String str) {
        }

        @Override // X.InterfaceC1477705jg
        public final void onClickDiggItem(View view, Aweme aweme, int i) {
        }

        @Override // X.InterfaceC1477705jg
        public final /* synthetic */ void onClickWithType(View view, Aweme aweme, String str, int i) {
        }
    };
    public InterfaceC1334200kiN o = new InterfaceC1334200kiN() { // from class: X.1Dc3
        @Override // X.InterfaceC1512505pI
        public final void loadMore() {
        }

        @Override // X.InterfaceC1334200kiN
        public final void loadMore(int i) {
        }

        @Override // X.InterfaceC1334200kiN
        public final void ow(int i) {
        }
    };
    public InterfaceC1017920cUF p = new InterfaceC1017920cUF() { // from class: X.1Dc0
        @Override // X.InterfaceC1017920cUF
        public final void handleHasMore(boolean z) {
        }

        @Override // X.InterfaceC1017920cUF
        public final boolean hasMore() {
            return false;
        }

        @Override // X.InterfaceC1017920cUF
        public final void preload() {
        }
    };
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 476));

    static {
        ArrayList arrayList = new ArrayList(6);
        r = arrayList;
        arrayList.add(new C0O4K(101, 100, TabPageState.ON_CREATE_VIEW, false, "onCreateView"));
        arrayList.add(new C0O4K(102, 0, TabPageState.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(103, 0, TabPageState.ON_VISIBLE_CHANGE, false, "onVisibleChange"));
        arrayList.add(new C0O4K(104, 0, TabPageState.ON_DESTROY_VIEW, false, "onDestroyView"));
        arrayList.add(new C0O4K(105, 0, TabPageState.ON_DESTROY, false, "onDestroy"));
        arrayList.add(new C0O4K(106, 0, TabPageState.CLEAR_DATA, false, "onClearData"));
    }

    @Override // X.InterfaceC565670M0k
    public final void eC() {
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final Collection<C0O4K<TabPageState>> getComponentMessages() {
        return r;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final String key() {
        return "FireFoxListRvComponent";
    }

    @Override // X.InterfaceC2262541DaL
    public final RecyclerView LJIJI() {
        return this.e;
    }

    @Override // X.InterfaceC2262541DaL
    public final C1332540kfh LJJJJ() {
        return this.g;
    }

    @Override // X.InterfaceC2262541DaL
    public final C2261671DXm getAdapter() {
        return this.f;
    }

    @Override // X.InterfaceC2262541DaL
    public final void notifyDataSetChanged() {
        C2261671DXm c2261671DXm = this.f;
        if (c2261671DXm != null) {
            c2261671DXm.notifyDataSetChanged();
        }
    }

    @Override // X.InterfaceC2262541DaL
    public final void wm0() {
        C2261671DXm c2261671DXm = this.f;
        if (c2261671DXm != null) {
            c2261671DXm.LLLLLLZZ();
        }
    }

    @Override // X.InterfaceC2262541DaL
    public final int Cr() {
        C2261671DXm c2261671DXm = this.f;
        if (c2261671DXm != null) {
            return c2261671DXm.LLZ();
        }
        return 0;
    }

    @Override // X.InterfaceC2262541DaL
    public final C1DYJ Iy() {
        C2261671DXm c2261671DXm = this.f;
        if (c2261671DXm != null) {
            return c2261671DXm.f4725Y;
        }
        return null;
    }

    @Override // X.C10N4
    public final int LJJJ() {
        InterfaceC2262671DaY interfaceC2262671DaY = this.d;
        if (interfaceC2262671DaY != null) {
            return interfaceC2262671DaY.LJJJ();
        }
        return 0;
    }

    @Override // X.InterfaceC2262541DaL
    public final boolean Mt() {
        C2261671DXm c2261671DXm = this.f;
        if (c2261671DXm == null || c2261671DXm.getBasicItemCount() != 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC2262541DaL
    public final boolean hY() {
        C2261671DXm c2261671DXm = this.f;
        if (c2261671DXm == null || c2261671DXm.getItemCount() != 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC2262541DaL
    public final List<Aweme> kK() {
        C2261671DXm c2261671DXm = this.f;
        if (c2261671DXm != null) {
            return c2261671DXm.mItems;
        }
        return null;
    }

    public final boolean LJIIL() {
        InterfaceC2262731Dae interfaceC2262731DaeLJJJJ;
        InterfaceC2262671DaY interfaceC2262671DaY = this.d;
        if (interfaceC2262671DaY != null && (interfaceC2262731DaeLJJJJ = interfaceC2262671DaY.LJJJJ()) != null) {
            return interfaceC2262731DaeLJJJJ.isMyProfile();
        }
        return false;
    }

    public final C2263011Db6 xj() {
        C1DZN c1dznJq;
        InterfaceC2263211DbQ interfaceC2263211DbQ = (InterfaceC2263211DbQ) LIZJ(InterfaceC2263211DbQ.class);
        if (interfaceC2263211DbQ != null && (c1dznJq = interfaceC2263211DbQ.jq()) != null) {
            return c1dznJq.xj();
        }
        return null;
    }

    @Override // X.InterfaceC2262541DaL
    public final void k50() {
        Boolean boolValueOf;
        C0LQG c0lqgLJJJJJL;
        if (this.f != null) {
            InterfaceC2262671DaY interfaceC2262671DaY = this.d;
            if (interfaceC2262671DaY != null && (c0lqgLJJJJJL = interfaceC2262671DaY.LJJJJJL()) != null) {
                boolValueOf = Boolean.valueOf(c0lqgLJJJJJL.LIZLLL);
            } else {
                boolValueOf = null;
            }
            if (C098S.LIZIZ(boolValueOf)) {
                C2261671DXm c2261671DXm = this.f;
                Intrinsics.checkNotNull(c2261671DXm);
                c2261671DXm.LLZIL();
            }
        }
    }

    @Override // X.InterfaceC2262541DaL
    public final void showLoadMoreLoading() {
        Boolean boolValueOf;
        C2261671DXm c2261671DXm;
        InterfaceC2262731Dae interfaceC2262731DaeLJJJJ;
        InterfaceC2262671DaY interfaceC2262671DaY = this.d;
        if (interfaceC2262671DaY != null && (interfaceC2262731DaeLJJJJ = interfaceC2262671DaY.LJJJJ()) != null) {
            boolValueOf = Boolean.valueOf(interfaceC2262731DaeLJJJJ.isViewValid());
        } else {
            boolValueOf = null;
        }
        if (C098S.LIZIZ(boolValueOf) && (c2261671DXm = this.f) != null) {
            c2261671DXm.showLoadMoreLoading();
        }
    }

    @Override // X.InterfaceC2262541DaL
    public final void IB0(InterfaceC1334200kiN listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.o = listener;
    }

    @Override // X.InterfaceC2262541DaL
    public final void LJIJJ(Aweme aweme) {
        C2261671DXm c2261671DXm = this.f;
        if (c2261671DXm != null) {
            c2261671DXm.N = aweme;
        }
    }

    @Override // X.InterfaceC2262541DaL
    public final void QV(InterfaceC1477705jg listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.n = listener;
    }

    @Override // X.InterfaceC2262541DaL
    public final void Wk(InterfaceC1017920cUF listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.p = listener;
    }

    @Override // X.InterfaceC2262541DaL
    public final void LJJJJJL(boolean z) {
        C2261671DXm c2261671DXm = this.f;
        if (c2261671DXm != null) {
            c2261671DXm.setShowFooter(true);
        }
    }

    @Override // X.InterfaceC2262541DaL
    public final RecyclerView.ViewHolder Rh1(int i) {
        RecyclerView recyclerView = this.e;
        if (recyclerView != null) {
            return recyclerView.findViewHolderForAdapterPosition(i);
        }
        return null;
    }

    @Override // X.InterfaceC2262541DaL
    public final Integer getAwemePosition(String str) {
        C2261671DXm c2261671DXm = this.f;
        if (c2261671DXm != null) {
            return Integer.valueOf(c2261671DXm.LJIJ(str));
        }
        return null;
    }

    @Override // X.InterfaceC2262541DaL
    public final void sE0(InterfaceC2263371Dbg listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.l).add(listener);
    }

    @Override // X.InterfaceC2262541DaL
    public final boolean onItemDeleted(int i) {
        C2261671DXm c2261671DXm = this.f;
        if (c2261671DXm == null) {
            return false;
        }
        if (i > c2261671DXm.getItemCount() && i != 0) {
            return false;
        }
        c2261671DXm.notifyItemRemoved(i);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001f  */
    @Override // X.InterfaceC2262541DaL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Tp0(java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme> r3) {
        /*
            r2 = this;
            X.1DXm r0 = r2.f
            if (r0 == 0) goto L1f
            java.util.List<T> r0 = r0.mItems
            if (r0 == 0) goto L1f
            java.util.List r1 = kotlin.collections.CollectionsKt.toMutableList(r0)
            if (r1 == 0) goto L1f
            if (r3 == 0) goto L3b
            r0 = r3
        L11:
            r1.addAll(r0)
            X.1DXm r0 = r2.f
            if (r0 == 0) goto L1f
            r0.LLLLZI(r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L33
        L1f:
            X.1DXm r0 = r2.f
            if (r0 == 0) goto L26
            r0.setData(r3)
        L26:
            java.lang.Class<X.0Lty> r0 = X.InterfaceC561830Lty.class
            com.ss.android.ugc.aweme.ability.interf.IAbility r0 = r2.LIZJ(r0)
            X.0Lty r0 = (X.InterfaceC561830Lty) r0
            if (r0 == 0) goto L33
            r0.SS0()
        L33:
            X.1DXm r0 = r2.f
            if (r0 == 0) goto L3a
            r0.resetLoadMoreState()
        L3a:
            return
        L3b:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab3.core.FireFoxListRvComponent.Tp0(java.util.List):void");
    }

    @Override // X.InterfaceC2262541DaL
    public final void handleHasMore(boolean z) {
        C2263291DbY c2263291DbY;
        int iLLZ;
        if (!z) {
            C2261671DXm c2261671DXm = this.f;
            if (c2261671DXm != null) {
                c2261671DXm.o = null;
                c2261671DXm.setShowFooter(true);
            }
            C2261671DXm c2261671DXm2 = this.f;
            if (c2261671DXm2 != null) {
                c2261671DXm2.LLLLLLLLLL();
            }
        } else {
            C2261671DXm c2261671DXm3 = this.f;
            if (c2261671DXm3 != null) {
                c2261671DXm3.o = this.o;
            }
        }
        C2263011Db6 c2263011Db6Xj = xj();
        if (c2263011Db6Xj != null && (c2263291DbY = c2263011Db6Xj.LJII) != null) {
            C2261671DXm c2261671DXm4 = this.f;
            if (c2261671DXm4 != null) {
                iLLZ = c2261671DXm4.LLZ();
            } else {
                iLLZ = 0;
            }
            c2263291DbY.LIZIZ = iLLZ;
        }
    }

    @Override // X.InterfaceC2262541DaL
    public final void ov(String text) {
        Boolean boolValueOf;
        C2261671DXm c2261671DXm;
        boolean z;
        InterfaceC2262731Dae interfaceC2262731DaeLJJJJ;
        Intrinsics.checkNotNullParameter(text, "text");
        InterfaceC2262671DaY interfaceC2262671DaY = this.d;
        if (interfaceC2262671DaY != null && (interfaceC2262731DaeLJJJJ = interfaceC2262671DaY.LJJJJ()) != null) {
            boolValueOf = Boolean.valueOf(interfaceC2262731DaeLJJJJ.isViewValid());
        } else {
            boolValueOf = null;
        }
        if (C098S.LIZIZ(boolValueOf) && (c2261671DXm = this.f) != null) {
            c2261671DXm.f4724X = text;
            if (c2261671DXm.P != null) {
                c2261671DXm.LLLZL(text);
                z = false;
            } else {
                z = true;
            }
            c2261671DXm.W = z;
            c2261671DXm.showLoadMoreLoading();
        }
    }

    /* JADX WARN: Type inference failed for: r0v37, types: [T, java.lang.Boolean] */
    public final void LJIIJ(View view) {
        Fragment fragment;
        C1332570kfk c1332570kfk;
        String strLIZJ;
        String strLJ;
        C10UV c10uv;
        int iLJ;
        RecyclerView.RecycledViewPool recycledViewPool;
        InterfaceC2262731Dae interfaceC2262731DaeLJJJJ;
        InterfaceC2262731Dae interfaceC2262731DaeLJJJJ2;
        if (view == null || (fragment = this.b) == null) {
            return;
        }
        final Context context = null;
        if (!C464000I1j.LIZIZ()) {
            c1332570kfk = new C1332570kfk();
            RecyclerView recyclerView = this.e;
            if (recyclerView != null) {
                recyclerView.addOnScrollListener(c1332570kfk);
            }
        } else {
            c1332570kfk = null;
        }
        this.g = new C1332540kfh(this.e, c1332570kfk);
        this.e = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p7);
        C1352070lBC.LIZ(fragment).b = this;
        FragmentActivity fragmentActivityLIZLLL = LIZLLL();
        boolean zLJIIL = LJIIL();
        InterfaceC1477705jg interfaceC1477705jg = this.n;
        InterfaceC869940Xxl interfaceC869940Xxl = (InterfaceC869940Xxl) this.q.getValue();
        InterfaceC2262671DaY interfaceC2262671DaY = this.d;
        if (interfaceC2262671DaY != null && (interfaceC2262731DaeLJJJJ2 = interfaceC2262671DaY.LJJJJ()) != null) {
            strLIZJ = interfaceC2262731DaeLJJJJ2.LIZJ();
        } else {
            strLIZJ = null;
        }
        InterfaceC2262671DaY interfaceC2262671DaY2 = this.d;
        if (interfaceC2262671DaY2 != null && (interfaceC2262731DaeLJJJJ = interfaceC2262671DaY2.LJJJJ()) != null) {
            strLJ = interfaceC2262731DaeLJJJJ.LJ();
        } else {
            strLJ = null;
        }
        C2261671DXm c2261671DXm = new C2261671DXm(fragment, fragmentActivityLIZLLL, interfaceC1477705jg, interfaceC869940Xxl, strLIZJ, strLJ, zLJIIL);
        this.f = c2261671DXm;
        C2263011Db6 c2263011Db6Xj = xj();
        if (c2263011Db6Xj != null) {
            c10uv = c2263011Db6Xj.LIZJ;
        } else {
            c10uv = null;
        }
        c2261671DXm.f4723O = c10uv;
        C2261671DXm c2261671DXm2 = this.f;
        if (c2261671DXm2 != null) {
            c2261671DXm2.o = this.o;
            c2261671DXm2.f4722J = true;
        }
        xj();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        callScope.getCallResult();
        RecyclerView recyclerView2 = this.e;
        if (recyclerView2 != null) {
            recyclerView2.setOverScrollMode(2);
        }
        RecyclerView recyclerView3 = this.e;
        if (recyclerView3 != null) {
            recyclerView3.setItemAnimator(null);
        }
        RecyclerView recyclerView4 = this.e;
        if (recyclerView4 != null) {
            if (C012Y.LIZ) {
                C21635919f8.LIZIZ(recyclerView4, this.p);
            } else {
                C21635919f8.LIZ(recyclerView4, this.p);
            }
            this.e = recyclerView4;
            recyclerView4.setItemViewCacheSize(6);
            RecyclerView recyclerView5 = this.e;
            if (recyclerView5 != null && (recycledViewPool = recyclerView5.getRecycledViewPool()) != null) {
                recycledViewPool.setMaxRecycledViews(0, 20);
            }
        }
        RecyclerView recyclerView6 = this.e;
        if (recyclerView6 != null) {
            context = recyclerView6.getContext();
        }
        WrapGridLayoutManager wrapGridLayoutManager = new WrapGridLayoutManager(context) { // from class: com.ss.android.ugc.aweme.profile.tab3.core.FireFoxListRvComponent$createLayoutManager$1
            @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final void onLayoutCompleted(RecyclerView.State state) {
                Boolean boolValueOf;
                C2261671DXm c2261671DXm3;
                C0LQG c0lqgLJJJJJL;
                Intrinsics.checkNotNullParameter(state, "state");
                super.onLayoutCompleted(state);
                FireFoxListRvComponent fireFoxListRvComponent = this.c;
                C2261671DXm c2261671DXm4 = fireFoxListRvComponent.f;
                if (c2261671DXm4 != null && c2261671DXm4.LLZ() > 0) {
                    InterfaceC2262671DaY interfaceC2262671DaY3 = fireFoxListRvComponent.d;
                    if (interfaceC2262671DaY3 != null && (c0lqgLJJJJJL = interfaceC2262671DaY3.LJJJJJL()) != null) {
                        boolValueOf = Boolean.valueOf(c0lqgLJJJJJL.LIZLLL);
                    } else {
                        boolValueOf = null;
                    }
                    if (C098S.LIZIZ(boolValueOf) && (c2261671DXm3 = fireFoxListRvComponent.f) != null) {
                        c2261671DXm3.LLZIL();
                    }
                }
                Iterator it = ((ArrayList) fireFoxListRvComponent.l).iterator();
                while (it.hasNext()) {
                    ((InterfaceC2263371Dbg) it.next()).LLJILJILJ();
                }
            }
        };
        RecyclerView recyclerView7 = this.e;
        if (recyclerView7 != null) {
            recyclerView7.setLayoutManager(wrapGridLayoutManager);
        }
        C2261671DXm c2261671DXm3 = this.f;
        if (c2261671DXm3 != null) {
            wrapGridLayoutManager.setSpanSizeLookup(new C2261911DYk(c2261671DXm3, wrapGridLayoutManager));
        }
        RecyclerView recyclerView8 = this.e;
        if (recyclerView8 != null) {
            recyclerView8.addItemDecoration((RecyclerView.ItemDecoration) this.f11882m.getValue());
        }
        RecyclerView recyclerView9 = this.e;
        if (recyclerView9 != null) {
            recyclerView9.setAdapter(this.f);
        }
        if (LJIIL()) {
            int i = C14HE.LJIIL;
            C14HE c14he = C920003bv.LIZ;
            FragmentActivity fragmentActivityLIZLLL2 = LIZLLL();
            c14he.getClass();
            iLJ = C14HE.LJ(fragmentActivityLIZLLL2);
        } else {
            iLJ = 0;
        }
        RecyclerView recyclerView10 = this.e;
        if (recyclerView10 != null) {
            recyclerView10.setPadding(0, 0, 0, iLJ);
        }
        FpsMonitorFactory.Companion.create((String) this.k.getValue()).startRecyclerView(this.e);
        RecyclerView recyclerView11 = this.e;
        if (recyclerView11 != null) {
            recyclerView11.addOnScrollListener(new ASListenerS4S0110000_48(this, 1));
        }
    }

    @Override // X.InterfaceC2262541DaL
    public final void jR(InterfaceC1017920cUF listener, int i) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        RecyclerView recyclerView = this.e;
        if (recyclerView == null) {
            return;
        }
        this.p = listener;
        C21635919f8.LIZJ(recyclerView, listener, i);
    }

    @Override // X.InterfaceC2262541DaL
    public final void DW0(List<Aweme> list, boolean z) {
        C2261671DXm c2261671DXm = this.f;
        if (c2261671DXm != null) {
            c2261671DXm.resetLoadMoreState();
        }
        C2261671DXm c2261671DXm2 = this.f;
        if (c2261671DXm2 != null) {
            c2261671DXm2.V = true;
            if (!z || !c2261671DXm2.M) {
                c2261671DXm2.M = z;
            } else {
                c2261671DXm2.M = z;
            }
            c2261671DXm2.setData(list);
        }
    }

    public final void LJIIIZ(int i, boolean z) {
        if (i > 0 && i != this.j && IPadMultiScreenDelegate.INSTANCE.LJI(this.b)) {
            this.j = i;
            this.i = UnitUtils.px2dp(i);
            IPadUIService.LIZ.getInstance().LJIJ(this.e, z, Integer.valueOf(this.i));
        }
    }

    @Override // X.InterfaceC2262541DaL
    public final void onItemInserted(List<Aweme> list, int i) {
        C2261671DXm c2261671DXm = this.f;
        if (c2261671DXm != null && c2261671DXm.LLZ() == 0) {
            C2261671DXm c2261671DXm2 = this.f;
            if (c2261671DXm2 != null) {
                c2261671DXm2.setData(list);
                return;
            }
            return;
        }
        C2261671DXm c2261671DXm3 = this.f;
        if (c2261671DXm3 != null) {
            c2261671DXm3.notifyItemInserted(0);
        }
        RecyclerView recyclerView = this.e;
        if (recyclerView == null) {
            return;
        }
        TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.1DbF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RecyclerView recyclerView2 = this.a.e;
                if (recyclerView2 != null) {
                    recyclerView2.scrollToPosition(0);
                }
                C1332540kfh c1332540kfh = this.a.g;
                if (c1332540kfh != null) {
                    c1332540kfh.LIZ(false, false);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent
    /* renamed from: LJIIIIZZ */
    public final void run(int i, TabPageState tabPageState, Bundle bundle, C039G c039g, boolean z) {
        RecyclerView recyclerView;
        C2262231DZq c2262231DZq;
        InterfaceC19450710wY interfaceC19450710wY;
        LiveData<C0XZ2> liveDataLJJI;
        C0XZ2 value;
        InterfaceC19450710wY interfaceC19450710wY2;
        Fragment fragment = null;
        if (i == 101) {
            if ((c039g instanceof C10Z4) && c039g != null) {
                LJIIJ(((C10Z4) c039g).LIZ);
                IPadUIService.Companion companion = IPadUIService.LIZ;
                if (companion.getInstance().LJIILJJIL()) {
                    GlobalApiKt.ifNotNull(LIZLLL(), this.b, new ALambdaS949S0100000_12(this, 47));
                    DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
                    Fragment fragment2 = this.b;
                    if (fragment2 instanceof LifecycleOwner) {
                        fragment = fragment2;
                    }
                    BreakPointConfig breakPointConfig = new BreakPointConfig((LifecycleOwner) fragment);
                    OnBreakPointChangeListener onBreakPointChangeListener = new OnBreakPointChangeListener() { // from class: X.10xp
                        @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
                        public final void onChange(BreakPointUpdate windowSizeWithPageSize) {
                            Intrinsics.checkNotNullParameter(windowSizeWithPageSize, "windowSizeWithPageSize");
                            if (this.a.i != windowSizeWithPageSize.getHorizontalBreakPoint().LIZ) {
                                this.a.i = windowSizeWithPageSize.getHorizontalBreakPoint().LIZ;
                                IPadUIService.LIZ.getInstance().LIZLLL(this.a.e, true);
                            }
                        }
                    };
                    duxWindowAdaptManager.getClass();
                    DuxWindowAdaptManager.LIZ(breakPointConfig, onBreakPointChangeListener);
                    RecyclerView recyclerView2 = this.e;
                    if (recyclerView2 != null && (interfaceC19450710wY2 = (InterfaceC19450710wY) this.h.getValue()) != null) {
                        interfaceC19450710wY2.LIZ(recyclerView2, new ALambdaS922S0100000_38(this, 757));
                    }
                    FragmentActivity fragmentActivityLIZLLL = LIZLLL();
                    if (fragmentActivityLIZLLL != null && (liveDataLJJI = IPadMultiScreenDelegate.INSTANCE.LJJI(fragmentActivityLIZLLL)) != null && (value = liveDataLJJI.getValue()) != null) {
                        LJIIIZ(value.LIZ, false);
                    }
                    if (this.j <= 0) {
                        companion.getInstance().LIZLLL(this.e, false);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (i == 102) {
            return;
        }
        if (i == 103) {
            if ((c039g instanceof C2262231DZq) && (c2262231DZq = (C2262231DZq) c039g) != null && (interfaceC19450710wY = (InterfaceC19450710wY) this.h.getValue()) != null) {
                interfaceC19450710wY.LJ(c2262231DZq.LIZIZ);
                return;
            }
            return;
        }
        if (i == 104) {
            ((ArrayList) this.l).clear();
            return;
        }
        if (i == 105) {
            if (C012Y.LIZ && (recyclerView = this.e) != null) {
                C21635919f8.LIZ.remove(Integer.valueOf(recyclerView.hashCode()));
            }
            InterfaceC19450710wY interfaceC19450710wY3 = (InterfaceC19450710wY) this.h.getValue();
            if (interfaceC19450710wY3 != null) {
                interfaceC19450710wY3.clear();
                return;
            }
            return;
        }
        if (i == 106) {
            C2261671DXm c2261671DXm = this.f;
            if (c2261671DXm != null) {
                c2261671DXm.resetLoadMoreState();
            }
            C2261671DXm c2261671DXm2 = this.f;
            if (c2261671DXm2 != null) {
                c2261671DXm2.clearData();
            }
            RecyclerView recyclerView3 = this.e;
            if (recyclerView3 != null) {
                recyclerView3.scrollToPosition(-1);
            }
            ((ArrayList) this.l).clear();
        }
    }
}
