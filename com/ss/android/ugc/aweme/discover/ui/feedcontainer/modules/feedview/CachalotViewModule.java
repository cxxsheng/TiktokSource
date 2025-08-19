package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.feedview;

import X.C0YI3;
import X.C0YI4;
import X.C0YI7;
import X.C0Z68;
import X.C0Z6A;
import X.C0Z7G;
import X.C0Z7H;
import X.C0ZET;
import X.C0ZF3;
import X.C0ZHJ;
import X.C0ZHQ;
import X.C1182980gmT;
import X.C2380391I0c;
import X.C886140Yin;
import X.C890840YqN;
import X.C898510Z6o;
import X.C900620ZEr;
import X.C901330ZHk;
import X.InterfaceC884600YgJ;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.flowfeed.utils.w;
import com.ss.android.ugc.aweme.keyword.SearchKeywordViewModel;
import com.ss.android.ugc.aweme.search.api.business.OnScrollListenerOnce;
import com.ss.android.ugc.aweme.search.monitor.SearchFluencyMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.common.CachalotExtendsKt;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public class CachalotViewModule extends C0ZHQ implements C0ZHJ {
    public C0ZF3 h;
    public SearchKeywordViewModel i;

    @Override // X.C0ZHJ
    public final void LJ(boolean z) {
    }

    public String LJIL() {
        return "CachalotViewModule";
    }

    @Override // X.C0ZHJ
    public final void onCreate(Bundle bundle) {
    }

    @Override // X.C0ZHJ
    public final void onDestroy() {
    }

    @Override // X.C0ZHJ
    public final void onDestroyView() {
    }

    @Override // X.C0ZHJ
    public final void onStart() {
    }

    @Override // X.C0ZHJ
    public final void onStop() {
    }

    @Override // X.C0ZHJ
    public void setUserVisibleHint(boolean z) {
    }

    public CachalotViewModule() {
        super(null, null);
    }

    @Override // X.InterfaceC901380ZHp
    public final void LJJIL() {
        C0ZF3 c0zf3 = this.h;
        if (c0zf3 != null) {
            c0zf3.LJJJJJL(true);
        }
        C0ZF3 c0zf32 = this.h;
        if (c0zf32 != null) {
            c0zf32.LJJJJLI();
        }
    }

    @Override // X.InterfaceC901380ZHp
    public final void LJJJJL() {
        C0ZF3 c0zf3 = this.h;
        if (c0zf3 != null) {
            c0zf3.LJJJJJL(true);
        }
        C0ZF3 c0zf32 = this.h;
        if (c0zf32 != null) {
            c0zf32.LJJJJL();
        }
    }

    @Override // X.InterfaceC901380ZHp
    public final void clearData() {
        C0ZF3 c0zf3 = this.h;
        if (c0zf3 != null) {
            c0zf3.clearData();
        }
        C0ZF3 c0zf32 = this.h;
        if (c0zf32 != null) {
            c0zf32.LJJJJJL(false);
        }
    }

    @Override // X.InterfaceC901380ZHp
    public final void showLoadMoreLoading() {
        C0ZF3 c0zf3 = this.h;
        if (c0zf3 != null) {
            c0zf3.LJJJJJL(true);
        }
        C0ZF3 c0zf32 = this.h;
        if (c0zf32 != null) {
            c0zf32.showLoadMoreLoading();
        }
    }

    public C0ZF3 LJJI() {
        C0ZET c0zet = C900620ZEr.LIZ;
        return CachalotExtendsKt.LIZIZ(C900620ZEr.LIZ, LJIL(), LJIILLIIL().LIZ);
    }

    @Override // X.InterfaceC901380ZHp
    public final View LJJIJL() {
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C0ZF3 c0zf3 = this.h;
        if (c0zf3 == null || (view = c0zf3.b) == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cj)) == null) {
            return new View(LJIILLIIL().LIZ);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.InterfaceC901380ZHp
    public View getFeedView() {
        View view;
        C0ZF3 c0zf3 = this.h;
        if (c0zf3 == null || (view = c0zf3.b) == null) {
            return new View(LJIILLIIL().LIZ);
        }
        return view;
    }

    @Override // X.C0ZHJ
    public void onPause() {
        C0ZF3 c0zf3 = this.h;
        if (c0zf3 != null) {
            Iterator it = c0zf3.U(C0Z68.class).iterator();
            while (it.hasNext()) {
                ((C0Z68) it.next()).LJIL();
            }
        }
    }

    @Override // X.C0ZHJ
    public void onResume() {
        C0ZF3 c0zf3 = this.h;
        if (c0zf3 != null) {
            Iterator it = c0zf3.U(C0Z68.class).iterator();
            while (it.hasNext()) {
                ((C0Z68) it.next()).LJIJJLI();
            }
        }
    }

    @Override // X.C0ZHQ, X.C901390ZHq, X.C0ZHN
    public void LJFF() {
        super.LJFF();
        C0ZF3 c0zf3 = this.h;
        if (c0zf3 != null) {
            Iterator it = ((ArrayList) c0zf3.U(C0Z68.class)).iterator();
            while (it.hasNext()) {
                ((C0Z68) it.next()).LJJIJIL();
            }
        }
        C0ZF3 c0zf32 = this.h;
        if (c0zf32 != null) {
            c0zf32.detach();
        }
    }

    public void LJJ() {
        C0ZF3 c0zf3LJJI = LJJI();
        this.h = c0zf3LJJI;
        if (c0zf3LJJI != null) {
            CachalotContext cachalotContext = c0zf3LJJI.k;
            Intrinsics.checkNotNull(cachalotContext);
            if (cachalotContext != null) {
                cachalotContext.LJFF = new C0Z7H() { // from class: X.0ZEw
                    @Override // X.C0Z7H
                    public final boolean isViewValid() {
                        return this.a.c;
                    }
                };
            }
        }
        C0ZF3 c0zf3 = this.h;
        if (c0zf3 != null) {
            c0zf3.N(new C0Z6A() { // from class: X.0ZEu
                @Override // X.C0Z6A, X.C0Z51
                public final void showLoadEmpty() {
                    this.a.LJJJJL();
                }
            });
        }
        C0ZF3 c0zf32 = this.h;
        if (c0zf32 != null) {
            c0zf32.j = new C0Z7G() { // from class: X.0ZHo
                @Override // X.C0Z7G
                public final boolean d0() {
                    return true;
                }

                @Override // X.C0Z7G
                public final void loadMore() {
                    C776510URi c776510URi = this.a.LJIILLIIL().LJIIJJI;
                    if (c776510URi != null && c776510URi.LIZ) {
                        C1183850gns<?> c1183850gns = this.a.LJIILLIIL().LJI;
                        if (c1183850gns != null) {
                            this.a.LJIILLIIL().LIZLLL.iP(c1183850gns);
                            return;
                        }
                        return;
                    }
                    this.a.LJJJJL();
                }
            };
        }
        C901330ZHk c901330ZHkLJIILLIIL = LJIILLIIL();
        C0ZF3 c0zf33 = this.h;
        c901330ZHkLJIILLIIL.LJIILJJIL = c0zf33;
        if (c0zf33 != null) {
            CachalotContext cachalotContext2 = c0zf33.k;
            Intrinsics.checkNotNull(cachalotContext2);
            if (cachalotContext2 != null) {
                cachalotContext2.LIZ(String.class, "search_keyword", new ALambdaS852S0100000_21(this, 623));
            }
        }
        C0ZF3 c0zf34 = this.h;
        if (c0zf34 != null) {
            CachalotContext cachalotContext3 = c0zf34.k;
            Intrinsics.checkNotNull(cachalotContext3);
            if (cachalotContext3 != null) {
                cachalotContext3.LIZIZ(Fragment.class, new ALambdaS852S0100000_21(this, 624));
            }
        }
    }

    @Override // X.C0ZHQ, X.InterfaceC901380ZHp
    public /* bridge */ /* synthetic */ void LJJIZ(C898510Z6o c898510Z6o) {
        LJJIZ(c898510Z6o);
    }

    public void LJJIFFI(Object any) {
        C0ZF3 c0zf3;
        Intrinsics.checkNotNullParameter(any, "any");
        if ((any instanceof FeedStructModel) && (c0zf3 = this.h) != null) {
            c0zf3.LJJIJIIJI((FeedStructModel) any, 0);
        }
    }

    @Override // X.InterfaceC901380ZHp
    public final void showLoadMoreError(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        C0ZF3 c0zf3 = this.h;
        if (c0zf3 != null) {
            c0zf3.LJJJJJL(true);
        }
        C0ZF3 c0zf32 = this.h;
        if (c0zf32 != null) {
            c0zf32.showLoadMoreError(e);
        }
    }

    @Override // X.C0ZHQ, X.C901390ZHq, X.C0ZHN
    public final void LJIIJJI(C901330ZHk moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LJIIJJI(moduleContext);
        this.i = (SearchKeywordViewModel) ViewModelProviders.of(moduleContext.LIZJ).get(SearchKeywordViewModel.class);
        LJJ();
        LJJII(this.h);
    }

    public void LJJII(C0ZF3 c0zf3) {
        if (c0zf3 == null) {
            return;
        }
        c0zf3.X(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(LJIILLIIL().LIZJ.getResources(), R.color.__res_0x7f060198));
        c0zf3.x(2);
        c0zf3.M();
        c0zf3.C();
        c0zf3.A();
    }

    @Override // X.InterfaceC901380ZHp
    public final void LJJIIJ(C898510Z6o c898510Z6o) {
        C0YI4 c0yi4;
        C0YI3 c0yi3LJIJJ;
        C898510Z6o data = c898510Z6o;
        Intrinsics.checkNotNullParameter(data, "data");
        C0ZF3 c0zf3 = this.h;
        if (c0zf3 != null) {
            c0zf3.K(data);
        }
        C0ZF3 c0zf32 = this.h;
        if (c0zf32 != null) {
            c0zf32.LJJJJJL(true);
        }
        InterfaceC884600YgJ<C898510Z6o> interfaceC884600YgJLJIJJ = LJIJJ();
        if ((interfaceC884600YgJLJIJJ instanceof C0YI4) && (c0yi4 = (C0YI4) interfaceC884600YgJLJIJJ) != null && (c0yi3LJIJJ = c0yi4.LJIJJ(data)) != null) {
            c0yi3LJIJJ.getAwemeList();
        }
    }

    @Override // X.C0ZHQ
    /* renamed from: LJIJJLI */
    public void LJJIZ(C898510Z6o data) {
        C0YI4 c0yi4;
        C0YI3 c0yi3LJIJJ;
        Intrinsics.checkNotNullParameter(data, "data");
        super.LJJIZ(data);
        C1182980gmT c1182980gmT = C1182980gmT.LIZ;
        C1182980gmT.LJIIIZ(LJIJ()).LJ();
        C0ZF3 c0zf3 = this.h;
        if (c0zf3 != null) {
            c0zf3.t(data);
        }
        C0ZF3 c0zf32 = this.h;
        if (c0zf32 != null) {
            c0zf32.scrollToTop();
        }
        C0ZF3 c0zf33 = this.h;
        if (c0zf33 != null) {
            c0zf33.LJJJJJL(true);
        }
        View view = LJIILLIIL().LIZIZ.getView();
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0ZEa
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1182980gmT c1182980gmT2 = C1182980gmT.LIZ;
                    C1182980gmT.LIZIZ(this.a.LJIJ());
                }
            });
        }
        InterfaceC884600YgJ<C898510Z6o> interfaceC884600YgJLJIJJ = LJIJJ();
        if ((interfaceC884600YgJLJIJJ instanceof C0YI4) && (c0yi4 = (C0YI4) interfaceC884600YgJLJIJJ) != null && (c0yi3LJIJJ = c0yi4.LJIJJ(data)) != null) {
            c0yi3LJIJJ.getAwemeList();
        }
    }

    public CachalotViewModule(InterfaceC884600YgJ<C898510Z6o> interfaceC884600YgJ, C0YI7 c0yi7) {
        super(interfaceC884600YgJ, c0yi7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v23, types: [X.0ZEF] */
    @Override // X.C0ZHJ
    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        Intrinsics.checkNotNullParameter(view, "view");
        C0YI7 c0yi7LJIJI = LJIJI();
        if (c0yi7LJIJI != 0) {
            c0yi7LJIJI.LJIIL(new RecyclerViewAbstract() { // from class: X.0ZEF
                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final int LIZIZ() {
                    return -1;
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final int LIZLLL() {
                    return -1;
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final int LJII() {
                    return 0;
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final int LJIIIIZZ(int i) {
                    return 0;
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final int LJIILL() {
                    return 0;
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final int LJIIZILJ(int i) {
                    return 0;
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final boolean LJIJ() {
                    return false;
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final void LJIJI(Runnable runnable) {
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final boolean canScrollVertically() {
                    return false;
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final int computeVerticalScrollOffset() {
                    return 0;
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final int getFirstVisibleItemPosition() {
                    return -1;
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final int getPaddingTop() {
                    return 0;
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final RecyclerView getRecyclerView() {
                    return null;
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final int LJIIJJI() {
                    return RecyclerViewAbstract.DefaultImpls.getLastCompletelyVisibleItemPosition(this);
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final Context getContext() {
                    return RecyclerViewAbstract.DefaultImpls.getContext(this);
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final int getOrientation() {
                    C0ZF3 c0zf3 = this.LIZ.h;
                    if (c0zf3 == null || !c0zf3.a0()) {
                        return 0;
                    }
                    return 1;
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final void LJI(OnScrollListenerOnce onScrollListenerOnce) {
                    RecyclerViewAbstract.DefaultImpls.addOnScrollListenerOnce(this, onScrollListenerOnce);
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final void LJIIL(w listener) {
                    Intrinsics.checkNotNullParameter(listener, "listener");
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final void LJ(Runnable runnable) {
                    Intrinsics.checkNotNullParameter(runnable, "runnable");
                    runnable.run();
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final void LJIIIZ(a0.b runnable) {
                    Intrinsics.checkNotNullParameter(runnable, "runnable");
                    C0ZF3 c0zf3 = this.LIZ.h;
                    if (c0zf3 != null) {
                        c0zf3.LJIIIZ(runnable);
                    }
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final void LJIIJ(View.OnLayoutChangeListener listener) {
                    Intrinsics.checkNotNullParameter(listener, "listener");
                    C0ZF3 c0zf3 = this.LIZ.h;
                    if (c0zf3 != null) {
                        c0zf3.LJIIJ(listener);
                    }
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final void LJIILIIL(C0ZIV listener) {
                    Intrinsics.checkNotNullParameter(listener, "listener");
                    C0ZF3 c0zf3 = this.LIZ.h;
                    if (c0zf3 != null) {
                        c0zf3.E(listener);
                    }
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final void LJIILLIIL(final w listener) {
                    Intrinsics.checkNotNullParameter(listener, "listener");
                    C0ZF3 c0zf3 = this.LIZ.h;
                    if (c0zf3 != null) {
                        c0zf3.J(new C900590ZEo() { // from class: X.0ZEm
                            @Override // X.C900590ZEo, X.C0ZFA
                            public final void onScrollStateChanged(int i) {
                                listener.LIZ(i);
                            }

                            @Override // X.C900590ZEo, X.C0ZFA
                            public final void LIZIZ(int i, int i2) {
                                listener.LIZIZ(i, i2);
                            }
                        });
                    }
                }

                @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
                public final void LJIILJJIL(HashMap<Integer, Integer> map, Function0<Unit> function0) {
                    RecyclerViewAbstract.DefaultImpls.LIZ(map, function0);
                }
            });
        }
        C0ZF3 c0zf3 = this.h;
        if (c0zf3 != null) {
            CachalotContext cachalotContext = c0zf3.k;
            Intrinsics.checkNotNull(cachalotContext);
            if (cachalotContext != null) {
                cachalotContext.LIZJ("CACHALOT_AUTOPLAY_MODULE", LJIJI());
            }
        }
        C0ZF3 c0zf32 = this.h;
        if (c0zf32 != null) {
            CachalotContext cachalotContext2 = c0zf32.k;
            Intrinsics.checkNotNull(cachalotContext2);
            if (cachalotContext2 != null) {
                cachalotContext2.LIZJ("CACHALOT_JUMP_DETAIL", LJIJJ());
            }
        }
        InterfaceC884600YgJ<C898510Z6o> interfaceC884600YgJLJIJJ = LJIJJ();
        if (interfaceC884600YgJLJIJJ != null) {
            interfaceC884600YgJLJIJJ.LJIIIZ(new ALambdaS905S0100000_21(this, 84));
        }
        SearchFluencyMonitor searchFluencyMonitorLIZ = C890840YqN.LIZ(LJIILLIIL().LIZIZ);
        if (searchFluencyMonitorLIZ != null) {
            searchFluencyMonitorLIZ.gl1(LJIILLIIL().LJIILLIIL);
            if (C886140Yin.LIZ) {
                FragmentActivity activity = LJIILLIIL().LIZIZ.getActivity();
                if (activity != null) {
                    window = activity.getWindow();
                } else {
                    window = null;
                }
                searchFluencyMonitorLIZ.k = window;
                searchFluencyMonitorLIZ.l = (C2380391I0c) ViewModelProviders.of(LJIILLIIL().LIZIZ).get(C2380391I0c.class);
            }
            C0ZF3 c0zf33 = this.h;
            if (c0zf33 != null) {
                searchFluencyMonitorLIZ.bl1(c0zf33);
            }
        }
    }

    @Override // X.C0ZHJ
    public final void onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
    }
}
