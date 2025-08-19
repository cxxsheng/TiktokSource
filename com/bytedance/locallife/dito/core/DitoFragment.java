package com.bytedance.locallife.dito.core;

import X.AbstractC1913470zmg;
import X.C16WL;
import X.C1908380zeT;
import X.C1908940zfN;
import X.C1909660zgX;
import X.C1909880zgt;
import X.C1909960zh1;
import X.C1910300zhZ;
import X.C1910330zhc;
import X.C1910400zhj;
import X.C1910470zhq;
import X.C1910960zid;
import X.C1911000zih;
import X.C1911080zip;
import X.C1911110zis;
import X.C1911120zit;
import X.C1911180ziz;
import X.C1911320zjD;
import X.C1911330zjE;
import X.C1911500zjV;
import X.C1912220zkf;
import X.C1912680zlP;
import X.C1915940zqf;
import X.C1916040zqp;
import X.C1916390zrO;
import X.C979500bUH;
import X.DialogInterfaceOnCancelListenerC1334380kif;
import X.InterfaceC1911290zjA;
import X.InterfaceC1913200zmF;
import X.RunnableC1911220zj3;
import Y.ACListenerS42S0100000_4;
import Y.AObserverS249S0100000_19;
import Y.AObserverS252S0100000_22;
import Y.AObserverS267S0100000_37;
import Y.AObserverS398S0200000_37;
import Y.ASListenerS25S0100000_37;
import android.content.Context;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.dito.Dito;
import com.bytedance.locallife.dito.baseview.DitoStickLayout;
import com.bytedance.locallife.dito.baseview.RoundFrameLayout;
import com.bytedance.locallife.dito.baseview.RoundLinearLayout;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.dito.core.manager.DitoUpdateData;
import com.bytedance.locallife.dito.core.viewmodel.DitoDataCenter;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.data.DitoNode;
import com.bytedance.locallife.dito.data.DitoPage;
import com.bytedance.locallife.dito.data.LayoutTypology;
import com.bytedance.locallife.dito.interact.AbstractInteractBehavior;
import com.bytedance.locallife.dito.interact.BounceBehavior;
import com.bytedance.locallife.dito.interact.BounceExpandBehavior;
import com.bytedance.locallife.dito.interact.CustomBottomBehavior;
import com.bytedance.locallife.dito.log.error.ILLEGAL_ARGUMENT_EXCEPTION;
import com.bytedance.locallife.dito.log.error.REFRESH_BACKGROUND_EMPTY;
import com.bytedance.locallife.dito.log.error.REFRESH_BODY_EMPTY;
import com.bytedance.locallife.dito.log.error.REFRESH_FLOAT_EMPTY;
import com.bytedance.locallife.dito.log.error.REFRESH_FOOTER_EMPTY;
import com.bytedance.locallife.dito.log.error.REFRESH_HEADER_EMPTY;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import com.bytedance.locallife.dito.view.DitoFloatLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS18S0401000_37;
import kotlin.jvm.internal.ALambdaS39S0300100_37;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes32.dex */
public class DitoFragment extends Fragment implements InterfaceC1913200zmF, SceneInterface {
    public FrameLayout A;
    public FrameLayout B;
    public DitoStickLayout C;
    public int I;
    public DialogInterfaceOnCancelListenerC1334380kif M;
    public AbstractInteractBehavior<View> N;
    public int P;
    public int Q;
    public C1909880zgt c;
    public boolean h;
    public RoundLinearLayout j;
    public RoundLinearLayout k;
    public RecyclerView l;
    public int o;
    public FrameLayout s;

    /* renamed from: t, reason: collision with root package name */
    public CoordinatorLayout f7975t;
    public FrameLayout u;
    public FrameLayout v;
    public FrameLayout w;
    public RoundFrameLayout x;
    public FrameLayout y;
    public FrameLayout z;
    public final long d = System.currentTimeMillis();
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 171));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 168));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 167));

    /* renamed from: m, reason: collision with root package name */
    public final Rect f7974m = new Rect();
    public final Rect n = new Rect();
    public boolean p = true;
    public long q = -1;
    public final List<Disposable> r = new ArrayList();
    public final int[] D = new int[3];
    public final int[] E = new int[3];
    public final C1909960zh1 F = new C1909960zh1(this);
    public final Lazy G = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 172));
    public final Lazy H = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 169));

    /* renamed from: J, reason: collision with root package name */
    public final Map<String, C1915940zqf<C1910300zhZ>> f7972J = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("header", PV().LJLLLLLL()), TuplesKt.to("body", PV().LJLJLLL()), TuplesKt.to("footer", PV().LJLLL()), TuplesKt.to("float", PV().LJLLILLLL()), TuplesKt.to("background", PV().LJLJL()));
    public int K = -1;
    public int L = -1;

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f7973O = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 170));
    public final Lazy R = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 174));
    public final Lazy S = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 175));
    public final Map<String, Function1<Map<String, ? extends Object>, Fragment>> T = new LinkedHashMap();

    public boolean FV(String apiPath) {
        Intrinsics.checkNotNullParameter(apiPath, "apiPath");
        return false;
    }

    public boolean IV() {
        return false;
    }

    @Override // X.InterfaceC1913200zmF
    public final void LLJJL() {
    }

    public DitoPage RV() {
        return null;
    }

    @Override // X.InterfaceC1913200zmF
    public final void Z0() {
    }

    public String getSceneFullName() {
        return "com/bytedance/locallife/dito/core/DitoFragment";
    }

    public String getSceneSimpleName() {
        return "DitoFragment";
    }

    public void mW(Map<String, Function1<Map<String, ? extends Object>, Fragment>> pageProvider) {
        Intrinsics.checkNotNullParameter(pageProvider, "pageProvider");
    }

    public boolean oW(BaseDitoView<?> ditoView, BaseDitoModel<?> baseDitoModel) {
        Intrinsics.checkNotNullParameter(ditoView, "ditoView");
        return true;
    }

    public LoadingOrderStrategy pW() {
        return null;
    }

    public void tW(Bundle bundle) {
    }

    public void uV(List ids, DitoViewModel viewModel, BaseDitoView ditoView) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(ditoView, "ditoView");
    }

    public void wW(C1910330zhc ditoTreeNode) {
        Intrinsics.checkNotNullParameter(ditoTreeNode, "ditoTreeNode");
    }

    public List<AbsDitoPlugin> jW() {
        return new ArrayList();
    }

    /* renamed from: com.bytedance.locallife.dito.core.DitoFragment$initView$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Integer> {
        public AnonymousClass1(Object obj) {
            super(0, obj, DitoFragment.class, "getFirstItemTopOffset", "getFirstItemTopOffset()I", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(((DitoFragment) this.receiver).fW());
        }
    }

    public void BV() {
        eW().LIZJ(RV());
    }

    public final C1910400zhj KV() {
        return (C1910400zhj) this.g.getValue();
    }

    public final DitoDataCenter PV() {
        return (DitoDataCenter) this.f.getValue();
    }

    public final Map<String, View> UV() {
        return (Map) this.H.getValue();
    }

    public final RoundLinearLayout WV() {
        RoundLinearLayout roundLinearLayout = this.k;
        if (roundLinearLayout != null) {
            return roundLinearLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ditoFooterContainer");
        return null;
    }

    public final RoundLinearLayout YV() {
        RoundLinearLayout roundLinearLayout = this.j;
        if (roundLinearLayout != null) {
            return roundLinearLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ditoHeaderContainer");
        return null;
    }

    public final C1909880zgt cW() {
        C1909880zgt c1909880zgt = this.c;
        if (c1909880zgt != null) {
            return c1909880zgt;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ditoParams");
        return null;
    }

    public final DitoViewModel eW() {
        return (DitoViewModel) this.e.getValue();
    }

    public final int fW() {
        AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW = gW();
        if (abstractInteractBehaviorGW != null) {
            return abstractInteractBehaviorGW.LJIIIIZZ();
        }
        return 0;
    }

    public void sW() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public void yW() {
        DitoViewModel.LJIJJ(eW(), null, null, null, null, 31);
    }

    public final boolean GV() {
        AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW;
        if (PV().LJJJJLI().getValue() != LayoutTypology.FULL_PAGE_AS_POPUP || (abstractInteractBehaviorGW = gW()) == null || !abstractInteractBehaviorGW.LJII()) {
            return false;
        }
        return true;
    }

    public boolean HV() {
        C1911080zip c1911080zip = cW().LJ;
        if (c1911080zip.LIZ == 1 && c1911080zip.LIZIZ.LJIIIZ) {
            return true;
        }
        return false;
    }

    public final FrameLayout SV() {
        FrameLayout frameLayout;
        if (this.v == null) {
            View view = getView();
            if (view != null) {
                frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f9s);
            } else {
                frameLayout = null;
            }
            this.v = frameLayout;
        }
        return this.v;
    }

    public final FrameLayout TV() {
        FrameLayout frameLayout;
        if (this.w == null) {
            View view = getView();
            if (view != null) {
                frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f9t);
            } else {
                frameLayout = null;
            }
            this.w = frameLayout;
        }
        return this.w;
    }

    public final FrameLayout VV() {
        FrameLayout frameLayout;
        if (this.u == null) {
            View view = getView();
            if (view != null) {
                frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f9y);
            } else {
                frameLayout = null;
            }
            this.u = frameLayout;
        }
        return this.u;
    }

    public final FrameLayout XV() {
        FrameLayout frameLayout;
        if (this.z == null) {
            View view = getView();
            if (view != null) {
                frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f9z);
            } else {
                frameLayout = null;
            }
            this.z = frameLayout;
        }
        return this.z;
    }

    public final FrameLayout ZV() {
        FrameLayout frameLayout;
        if (this.y == null) {
            View view = getView();
            if (view != null) {
                frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f90);
            } else {
                frameLayout = null;
            }
            this.y = frameLayout;
        }
        return this.y;
    }

    public final RoundFrameLayout aW() {
        RoundFrameLayout roundFrameLayout;
        if (this.x == null) {
            View view = getView();
            if (view != null) {
                roundFrameLayout = (RoundFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f92);
            } else {
                roundFrameLayout = null;
            }
            this.x = roundFrameLayout;
        }
        return this.x;
    }

    public final DitoStickLayout dW() {
        DitoStickLayout ditoStickLayout;
        if (this.C == null) {
            View view = getView();
            if (view != null) {
                ditoStickLayout = (DitoStickLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f96);
            } else {
                ditoStickLayout = null;
            }
            this.C = ditoStickLayout;
        }
        return this.C;
    }

    public final Window getWindow() {
        Window window;
        DialogInterfaceOnCancelListenerC1334380kif dialogInterfaceOnCancelListenerC1334380kif = this.M;
        if (dialogInterfaceOnCancelListenerC1334380kif != null && (window = dialogInterfaceOnCancelListenerC1334380kif.getWindow()) != null) {
            return window;
        }
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return null;
        }
        return activity.getWindow();
    }

    public final FrameLayout kW() {
        FrameLayout frameLayout;
        if (this.B == null) {
            View view = getView();
            if (view != null) {
                frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.root);
            } else {
                frameLayout = null;
            }
            this.B = frameLayout;
        }
        return this.B;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        C1912220zkf.LJIJI(PV(), PV().LJJLIIIJILLIZJL(), null);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        C1912220zkf.LJIJI(PV(), PV().LJJLIIIJL(), null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        C1912220zkf.LJIJI(PV(), PV().LJJLIIIJLJLI(), getArguments());
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        C1912220zkf.LJIJI(PV(), PV().LJJLIIIJLLLLLLLZ(), null);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        C1912220zkf.LJIJI(PV(), PV().LJJLIIJ(), null);
    }

    public C1909880zgt wV() throws Exception {
        if (this.c != null) {
            return cW();
        }
        throw new Exception("ditoParams不能为空");
    }

    public static boolean JV() {
        InterfaceC1911290zjA interfaceC1911290zjA;
        Dito dito = Dito.LIZ;
        if (!C1912680zlP.LJIIJ().getTryRepeatAnchorPageSwitch() || (interfaceC1911290zjA = (InterfaceC1911290zjA) Dito.LIZ().LIZ(InterfaceC1911290zjA.class)) == null || !interfaceC1911290zjA.LIZ()) {
            return false;
        }
        return true;
    }

    public final void HW() {
        DitoStickLayout ditoStickLayoutDW;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (this.h && this.j != null && (ditoStickLayoutDW = dW()) != null) {
            DitoStickLayout ditoStickLayoutDW2 = dW();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = null;
            if (ditoStickLayoutDW2 != null) {
                layoutParams = ditoStickLayoutDW2.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.topMargin = YV().getHeight();
                marginLayoutParams2 = marginLayoutParams;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(ditoStickLayoutDW, marginLayoutParams2);
        }
    }

    public int MV() {
        LayoutTypology layoutTypology;
        if (eW().LJIIJ()) {
            C1915940zqf<LayoutTypology> c1915940zqfLJJJJLI = PV().LJJJJLI();
            if (HV()) {
                layoutTypology = LayoutTypology.FULL_PAGE_AS_POPUP;
            } else {
                layoutTypology = LayoutTypology.BODY_AS_POPUP;
            }
            c1915940zqfLJJJJLI.setValue(layoutTypology);
            return R.layout.__res_0x7f0d0c50;
        }
        if (HV()) {
            return R.layout.__res_0x7f0d0c4e;
        }
        return R.layout.__res_0x7f0d0c4c;
    }

    public final boolean isFragmentFinishing() {
        FragmentActivity activity = getActivity();
        if ((activity != null && activity.isFinishing()) || isRemoving() || isDetached()) {
            return true;
        }
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null) {
            while (!parentFragment.isRemoving() && !parentFragment.isDetached()) {
                parentFragment = parentFragment.getParentFragment();
                if (parentFragment == null) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        C1912220zkf.LJIJI(PV(), PV().LJJLIIIJ(), null);
        if (this.j != null) {
            YV().removeOnLayoutChangeListener((View.OnLayoutChangeListener) this.G.getValue());
        }
    }

    public final void xV() {
        List<Disposable> list = this.r;
        Iterator<Disposable> it = list.iterator();
        while (it.hasNext()) {
            it.next().dispose();
            C1916390zrO.LIZ.i("Dito", "cancelCheckTaskForScroll");
        }
        ((ArrayList) list).clear();
    }

    public final void IW() {
        DitoNode ditoNode;
        DitoViewModel ditoViewModelEW = eW();
        if (C1912220zkf.LJIIIIZZ(ditoViewModelEW)) {
            Map<String, C1910330zhc> map = ditoViewModelEW.p;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                DitoNode ditoNode2 = ((C1910330zhc) entry.getValue()).LIZ;
                if (ditoNode2 != null && ditoNode2.isViewStubAndNotInflated(true) && (ditoNode = ((C1910330zhc) entry.getValue()).LIZ) != null && ditoNode.isInflateViewStubAfterFmp()) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                ditoViewModelEW.LJJII(null, (String) ((Map.Entry) it.next()).getKey());
            }
        }
    }

    public final FrameLayout NV() {
        if (this.s == null) {
            FrameLayout frameLayout = null;
            if (!eW().LJIIJ()) {
                View view = getView();
                if (view != null) {
                    frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f9x);
                }
            } else if (PV().LJJJJLI().getValue() == LayoutTypology.FULL_PAGE_AS_POPUP) {
                View view2 = getView();
                if (view2 != null) {
                    frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.f94);
                }
            } else {
                View view3 = getView();
                if (view3 != null) {
                    frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.f9u);
                }
            }
            this.s = frameLayout;
        }
        return this.s;
    }

    public final CoordinatorLayout OV() {
        if (this.f7975t == null) {
            CoordinatorLayout coordinatorLayout = null;
            if (!eW().LJIIJ()) {
                View view = getView();
                if (view != null) {
                    coordinatorLayout = (CoordinatorLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f9_);
                }
            } else if (PV().LJJJJLI().getValue() == LayoutTypology.FULL_PAGE_AS_POPUP) {
                View view2 = getView();
                if (view2 != null) {
                    coordinatorLayout = (CoordinatorLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.f95);
                }
            } else {
                View view3 = getView();
                if (view3 != null) {
                    coordinatorLayout = (CoordinatorLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.f9v);
                }
            }
            this.f7975t = coordinatorLayout;
        }
        return this.f7975t;
    }

    public void initView() {
        C16WL c16wl;
        lW();
        mW(this.T);
        RecyclerView recyclerView = this.l;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
        RecyclerView recyclerView2 = this.l;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(KV());
        }
        RecyclerView recyclerView3 = this.l;
        if (recyclerView3 != null) {
            recyclerView3.setItemAnimator(null);
        }
        boolean zGV = GV();
        RecyclerView recyclerView4 = this.l;
        if (recyclerView4 != null) {
            recyclerView4.addItemDecoration(new DitoItemDecoration(eW(), zGV, new AnonymousClass1(this)));
        }
        if (zGV && cW().LJ.LIZIZ.LJIILJJIL) {
            RecyclerView recyclerView5 = this.l;
            if ((recyclerView5 instanceof C16WL) && (c16wl = (C16WL) recyclerView5) != null) {
                c16wl.setOnTouchEventCallback(new ALambdaS921S0100000_37(this, 248));
            }
        }
        AV(null);
        zV(null);
        C1909960zh1 c1909960zh1 = this.F;
        C1909880zgt ditoParams = cW();
        c1909960zh1.getClass();
        Intrinsics.checkNotNullParameter(ditoParams, "ditoParams");
        c1909960zh1.LJ = ditoParams;
        RecyclerView recyclerView6 = this.l;
        if (recyclerView6 != null) {
            recyclerView6.addOnScrollListener(c1909960zh1.LJFF);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void nW() {
        C16WL c16wl;
        AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW = gW();
        if (abstractInteractBehaviorGW != null) {
            abstractInteractBehaviorGW.LJFF(new C1910960zid(this));
        }
        RecyclerView recyclerView = this.l;
        if (recyclerView != null) {
            recyclerView.addOnScrollListener((RecyclerView.OnScrollListener) this.S.getValue());
        }
        RecyclerView recyclerView2 = this.l;
        if ((recyclerView2 instanceof C16WL) && (c16wl = (C16WL) recyclerView2) != null) {
            Object recycleViewNestedChildScrollListener = this.R.getValue();
            Intrinsics.checkNotNullParameter(recycleViewNestedChildScrollListener, "recycleViewNestedChildScrollListener");
            if (!c16wl.getNestedChildScrollListeners().contains(recycleViewNestedChildScrollListener)) {
                c16wl.getNestedChildScrollListeners().add(recycleViewNestedChildScrollListener);
            }
        }
        RecyclerView recyclerView3 = this.l;
        if (recyclerView3 != null) {
            recyclerView3.addOnScrollListener(new ASListenerS25S0100000_37(this, 10));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        C979500bUH c979500bUH = (C979500bUH) ViewModelProviders.of(requireActivity()).get(C979500bUH.class);
        c979500bUH.getClass();
        DitoViewModel ditoViewModel = (DitoViewModel) ((LinkedHashMap) c979500bUH.a).get(this);
        if (ditoViewModel != null) {
            ditoViewModel.LJIJI();
        }
        c979500bUH.a.remove(this);
        super.onDestroy();
        C1912220zkf.LJIJI(PV(), PV().LJJLIIIIJ(), null);
        xV();
        if (this.c != null) {
            Dito dito = Dito.LIZ;
            AbstractC1913470zmg abstractC1913470zmg = (AbstractC1913470zmg) Dito.LIZ().LIZ(AbstractC1913470zmg.class);
            if (abstractC1913470zmg != null) {
                abstractC1913470zmg.LIZJ(this, cW());
            }
        }
    }

    public final AbstractInteractBehavior<? extends View> gW() {
        AbstractInteractBehavior<View> abstractInteractBehavior = this.N;
        if (abstractInteractBehavior != null) {
            return abstractInteractBehavior;
        }
        FrameLayout frameLayoutNV = NV();
        if (frameLayoutNV == null) {
            return null;
        }
        C1911080zip c1911080zip = cW().LJ;
        int i = c1911080zip.LIZ;
        if (i == 1) {
            ViewGroup.LayoutParams layoutParams = frameLayoutNV.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
                CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) layoutParams).getBehavior();
                if (behavior instanceof CustomBottomBehavior) {
                    return (AbstractInteractBehavior) behavior;
                }
                throw new IllegalArgumentException("The view is not associated with CustomBottomBehavior");
            }
            throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
        }
        if (i != 2) {
            return null;
        }
        if (c1911080zip.LIZJ.LJFF) {
            ViewGroup.LayoutParams layoutParams2 = frameLayoutNV.getLayoutParams();
            if (layoutParams2 instanceof CoordinatorLayout.LayoutParams) {
                CoordinatorLayout.Behavior behavior2 = ((CoordinatorLayout.LayoutParams) layoutParams2).getBehavior();
                if (behavior2 instanceof BounceExpandBehavior) {
                    return (AbstractInteractBehavior) behavior2;
                }
                throw new IllegalArgumentException("The view is not associated with BounceExpandBehavior");
            }
            throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
        }
        ViewGroup.LayoutParams layoutParams3 = frameLayoutNV.getLayoutParams();
        if (layoutParams3 instanceof CoordinatorLayout.LayoutParams) {
            CoordinatorLayout.Behavior behavior3 = ((CoordinatorLayout.LayoutParams) layoutParams3).getBehavior();
            if (behavior3 instanceof BounceBehavior) {
                return (AbstractInteractBehavior) behavior3;
            }
            throw new IllegalArgumentException("The view is not associated with BounceBehavior");
        }
        throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
    }

    public void initDataCenter() {
        PV().LJJZZIII().observe(this, new AObserverS249S0100000_19(this, 4));
        PV().LJJIJ().observeForever(new AObserverS267S0100000_37(this, 51));
        PV().LJJIJIIJIL().observe(this, new AObserverS267S0100000_37(this, 52));
        PV().LJLLLL().observe(this, new AObserverS267S0100000_37(this, 31));
        PV().LJLLI().observe(this, new AObserverS267S0100000_37(this, 32));
        PV().LJLLJ().observe(this, new AObserverS267S0100000_37(this, 33));
        PV().LJLJJLL().observe(this, new AObserverS267S0100000_37(this, 34));
        PV().LJLJLJ().observe(this, new AObserverS267S0100000_37(this, 35));
        PV().LJJJJJL().observe(this, new AObserverS267S0100000_37(this, 37));
        PV().LJLJJL().observe(this, new AObserverS267S0100000_37(this, 36));
        PV().LJLIL().observe(this, new AObserverS267S0100000_37(this, 38));
        PV().LIZLLL().observe(this, new AObserverS267S0100000_37(this, 39));
        PV().LJLZ().observe(this, new AObserverS267S0100000_37(this, 40));
        PV().LJFF().observe(this, new AObserverS249S0100000_19(this, 3));
        PV().LJJIZ().observe(this, new AObserverS267S0100000_37(this, 42));
        PV().LJJJ().observe(this, new AObserverS267S0100000_37(this, 43));
        PV().LJJJJ().observe(this, new AObserverS267S0100000_37(this, 44));
        PV().LJZ().observe(this, new AObserverS252S0100000_22(this, 15));
        PV().LJLLLLLL().observe(this, new AObserverS267S0100000_37(this, 45));
        PV().LJLLL().observe(this, new AObserverS267S0100000_37(this, 46));
        PV().LJLJLLL().observe(this, new AObserverS267S0100000_37(this, 47));
        PV().LJLLILLLL().observe(this, new AObserverS267S0100000_37(this, 48));
        PV().LJLJL().observe(this, new AObserverS267S0100000_37(this, 49));
        PV().LJL().observeForever(new AObserverS267S0100000_37(this, 50));
        PV().LJJJJL().observe(this, new AObserverS249S0100000_19(this, 5));
        ALambdaS868S0100000_37 aLambdaS868S0100000_37 = new ALambdaS868S0100000_37(this, 173);
        PV().LJJIJIIJI().observe(this, new AObserverS398S0200000_37(this, aLambdaS868S0100000_37, 1));
        PV().LJJLIIIJJI().observe(this, new AObserverS249S0100000_19(this, 6));
        PV().LJJLIIIIJ().observe(this, new AObserverS398S0200000_37(this, aLambdaS868S0100000_37, 2));
    }

    public final void lW() {
        CoordinatorLayout coordinatorLayoutOV;
        FrameLayout frameLayoutNV;
        CoordinatorLayout.LayoutParams layoutParams;
        CustomBottomBehavior<View> customBottomBehaviorLIZ;
        DitoFloatLayout ditoFloatLayout;
        C1911080zip c1911080zip = cW().LJ;
        if (c1911080zip.LIZ != 0 && (frameLayoutNV = NV()) != null) {
            ViewGroup.LayoutParams layoutParams2 = frameLayoutNV.getLayoutParams();
            if ((layoutParams2 instanceof CoordinatorLayout.LayoutParams) && (layoutParams = (CoordinatorLayout.LayoutParams) layoutParams2) != null) {
                C1911080zip c1911080zip2 = cW().LJ;
                int i = c1911080zip2.LIZ;
                if (i == 1) {
                    C1911000zih c1911000zih = c1911080zip2.LIZIZ;
                    if (c1911000zih.LJIIIZ && c1911000zih.LJIIJ) {
                        Context context = frameLayoutNV.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "container.context");
                        C1911330zjE c1911330zjE = new C1911330zjE(context);
                        c1911330zjE.LIZIZ = c1911000zih.LIZ;
                        c1911330zjE.LIZJ = true;
                        c1911330zjE.LJI = c1911000zih.LIZLLL;
                        c1911330zjE.LJII = c1911000zih.LJ;
                        c1911330zjE.LJFF = true;
                        customBottomBehaviorLIZ = c1911330zjE.LIZ();
                        C1911320zjD.LIZ((C1911320zjD) this.f7973O.getValue(), c1911000zih.LJI, customBottomBehaviorLIZ, PV());
                    } else {
                        Context context2 = frameLayoutNV.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "container.context");
                        C1911330zjE c1911330zjE2 = new C1911330zjE(context2);
                        c1911330zjE2.LIZIZ = c1911000zih.LIZ;
                        c1911330zjE2.LIZJ = c1911000zih.LIZIZ;
                        c1911330zjE2.LIZLLL = c1911000zih.LIZJ;
                        c1911330zjE2.LJI = c1911000zih.LIZLLL;
                        c1911330zjE2.LJII = c1911000zih.LJ;
                        c1911330zjE2.LJFF = c1911000zih.LJFF;
                        c1911330zjE2.LJIIIIZZ = c1911000zih.LJIIL;
                        c1911330zjE2.LJIIIZ = c1911000zih.LJIILIIL;
                        customBottomBehaviorLIZ = c1911330zjE2.LIZ();
                        customBottomBehaviorLIZ.LJIJ(c1911000zih.LJI, false);
                    }
                    customBottomBehaviorLIZ.LJIIZILJ(c1911000zih.LJII);
                    customBottomBehaviorLIZ.k = c1911000zih.LJIIIIZZ;
                    if (c1911000zih.LJIIJJI) {
                        customBottomBehaviorLIZ.f7986Y = true;
                    }
                    layoutParams.setBehavior(customBottomBehaviorLIZ);
                    this.N = customBottomBehaviorLIZ;
                    FrameLayout frameLayoutVV = VV();
                    if ((frameLayoutVV instanceof DitoFloatLayout) && (ditoFloatLayout = (DitoFloatLayout) frameLayoutVV) != null) {
                        ditoFloatLayout.LIZIZ(customBottomBehaviorLIZ, PV().LJJJJLI().getValue());
                    }
                } else if (i == 2) {
                    C1911180ziz c1911180ziz = c1911080zip2.LIZJ;
                    if (c1911180ziz.LJFF) {
                        Context context3 = frameLayoutNV.getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "container.context");
                        C1911120zit c1911120zit = new C1911120zit(context3);
                        c1911120zit.LJFF = c1911180ziz.LIZ;
                        c1911120zit.LIZIZ = c1911180ziz.LIZJ;
                        c1911120zit.LIZJ = c1911180ziz.LJ;
                        c1911120zit.LIZLLL = c1911180ziz.LIZIZ;
                        c1911120zit.LJ = false;
                        BounceExpandBehavior bounceExpandBehavior = new BounceExpandBehavior(c1911120zit.LIZ, null);
                        bounceExpandBehavior.j = c1911120zit.LIZIZ;
                        bounceExpandBehavior.k = c1911120zit.LIZJ;
                        bounceExpandBehavior.l = c1911120zit.LIZLLL;
                        bounceExpandBehavior.f7981m = c1911120zit.LJ;
                        bounceExpandBehavior.o = c1911120zit.LJFF;
                        layoutParams.setBehavior(bounceExpandBehavior);
                        this.N = bounceExpandBehavior;
                    } else {
                        Context context4 = frameLayoutNV.getContext();
                        Intrinsics.checkNotNullExpressionValue(context4, "container.context");
                        C1911110zis c1911110zis = new C1911110zis(context4);
                        c1911110zis.LJFF = c1911180ziz.LIZ;
                        c1911110zis.LIZIZ = c1911180ziz.LIZJ;
                        c1911110zis.LIZJ = c1911180ziz.LJ;
                        c1911110zis.LIZLLL = c1911180ziz.LIZIZ;
                        c1911110zis.LJ = false;
                        BounceBehavior bounceBehavior = new BounceBehavior(c1911110zis.LIZ, null);
                        bounceBehavior.j = c1911110zis.LIZIZ;
                        bounceBehavior.k = c1911110zis.LIZJ;
                        bounceBehavior.l = c1911110zis.LIZLLL;
                        bounceBehavior.f7978m = c1911110zis.LJ;
                        bounceBehavior.o = c1911110zis.LJFF;
                        layoutParams.setBehavior(bounceBehavior);
                        this.N = bounceBehavior;
                    }
                }
                if (c1911080zip.LIZ == 1) {
                    final AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW = gW();
                    RecyclerView recyclerView = this.l;
                    if (recyclerView != null) {
                        TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0zix
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                AbstractInteractBehavior<? extends View> abstractInteractBehavior = abstractInteractBehaviorGW;
                                if (abstractInteractBehavior != null) {
                                    abstractInteractBehavior.setState(4);
                                }
                            }
                        });
                    }
                }
            }
        }
        if (c1911080zip.LIZ != 2 && (coordinatorLayoutOV = OV()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(coordinatorLayoutOV, new ACListenerS42S0100000_4(this, 94));
        }
    }

    public final View hW(int i) {
        View childAt;
        RecyclerView recyclerView;
        int i2 = i + 1;
        for (int i3 = 0; i3 < i2; i3++) {
            RecyclerView recyclerView2 = this.l;
            if (recyclerView2 != null && (childAt = recyclerView2.getChildAt(i3)) != null && (recyclerView = this.l) != null && recyclerView.getChildAdapterPosition(childAt) == i) {
                return childAt;
            }
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        C1912220zkf.LJIJI(PV(), PV().LJJJLL(), bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        tW(bundle);
        C1912220zkf.LJIJI(PV(), PV().LJJL(), bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        PV().LJJLIIIJJIZ().setValue(Boolean.valueOf(z));
    }

    public void vV(C1909880zgt ditoParams) {
        Intrinsics.checkNotNullParameter(ditoParams, "ditoParams");
        Dito dito = Dito.LIZ;
        AbstractC1913470zmg abstractC1913470zmg = (AbstractC1913470zmg) Dito.LIZ().LIZ(AbstractC1913470zmg.class);
        if (abstractC1913470zmg != null) {
            abstractC1913470zmg.LIZIZ(eW(), ditoParams);
        }
    }

    public final void CW(Map<String, CopyOnWriteArrayList<BaseDitoModel<?>>> map) {
        CopyOnWriteArrayList<BaseDitoModel<?>> copyOnWriteArrayList = map.get("body");
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            C1912220zkf.LJIIJ(eW(), REFRESH_BODY_EMPTY.LIZ, null, new LinkedHashMap(), null, null);
        }
        PV().LJLJLJ().setValue(new Pair<>(copyOnWriteArrayList, null));
    }

    public final void EW(Function0<Unit> function0) {
        if (!cW().LJIILL) {
            function0.invoke();
            return;
        }
        Dito dito = Dito.LIZ;
        if (C1912680zlP.LJIIJ().getOptimizeRootPostRunnable()) {
            eW().c.post(new RunnableC1911220zj3(function0));
            return;
        }
        FrameLayout frameLayoutKW = kW();
        if (frameLayoutKW == null) {
            return;
        }
        TimonTransmit.android_view_View_post(frameLayoutKW, new RunnableC1911220zj3(function0));
    }

    public final void FW(Map<String, CopyOnWriteArrayList<BaseDitoModel<?>>> map) {
        CopyOnWriteArrayList<BaseDitoModel<?>> copyOnWriteArrayList = map.get("footer");
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            C1912220zkf.LJIIJ(eW(), REFRESH_FOOTER_EMPTY.LIZ, null, new LinkedHashMap(), null, null);
        }
        PV().LJLLJ().setValue(copyOnWriteArrayList);
    }

    public void GW(C1909660zgX requestBean) {
        RecyclerView recyclerView;
        StaggeredGridLayoutManager staggeredGridLayoutManager;
        Intrinsics.checkNotNullParameter(requestBean, "requestBean");
        RecyclerView recyclerView2 = this.l;
        RecyclerView.LayoutManager layoutManager = null;
        if (recyclerView2 != null) {
            layoutManager = recyclerView2.getLayoutManager();
        }
        if ((!(layoutManager instanceof StaggeredGridLayoutManager) || (staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager) == null || staggeredGridLayoutManager.getSpanCount() != requestBean.LIZJ) && (recyclerView = this.l) != null) {
            DitoLayoutManager ditoLayoutManager = new DitoLayoutManager(eW(), requestBean.LIZJ);
            ditoLayoutManager.setGapStrategy(0);
            recyclerView.setLayoutManager(ditoLayoutManager);
        }
    }

    public final void rW(C1916040zqp fmpData) {
        Intrinsics.checkNotNullParameter(fmpData, "fmpData");
        if (eW().g.LJJLIIIJJI().getValue() == null) {
            eW().g.LJJLIIIJJI().setValue(fmpData);
        }
    }

    public void AW(LayoutTypology layoutTypology) {
        ViewGroup.LayoutParams layoutParams;
        CoordinatorLayout.LayoutParams layoutParams2;
        FrameLayout frameLayoutNV = NV();
        if (frameLayoutNV != null) {
            FrameLayout frameLayoutNV2 = NV();
            if (frameLayoutNV2 != null) {
                layoutParams = frameLayoutNV2.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if ((layoutParams instanceof CoordinatorLayout.LayoutParams) && (layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams) != null) {
                layoutParams2.setBehavior(null);
            } else {
                layoutParams2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayoutNV, layoutParams2);
        }
        this.N = null;
        CoordinatorLayout coordinatorLayoutOV = OV();
        if (coordinatorLayoutOV != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(coordinatorLayoutOV, null);
        }
        this.f7975t = null;
        this.s = null;
        PV().LJJJJLI().setValue(layoutTypology);
        lW();
        AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW = gW();
        if (abstractInteractBehaviorGW != null) {
            abstractInteractBehaviorGW.LJFF(new C1910960zid(this));
        }
        FrameLayout frameLayoutNV3 = NV();
        if (frameLayoutNV3 != null) {
            frameLayoutNV3.requestLayout();
        }
    }

    public final void AV(Map<String, C1910330zhc> map) {
        boolean zBooleanValue;
        C1910330zhc c1910330zhc;
        DitoNode ditoNode;
        ViewGroup viewGroup;
        C1910330zhc c1910330zhc2;
        DitoNode ditoNode2;
        Boolean boolValueOf;
        if (YV().getParent() != null && map == null) {
            return;
        }
        if (map != null && (c1910330zhc2 = map.get("header")) != null && (ditoNode2 = c1910330zhc2.LIZ) != null && (boolValueOf = Boolean.valueOf(ditoNode2.isFloat())) != null) {
            zBooleanValue = boolValueOf.booleanValue();
        } else {
            zBooleanValue = cW().LJIJ.LJI;
        }
        ViewParent parent = YV().getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, YV());
        }
        if (cW().LJIJ.LJIIIIZZ || ((c1910330zhc = (C1910330zhc) ((LinkedHashMap) eW().p).get("header")) != null && (ditoNode = c1910330zhc.LIZ) != null && ditoNode.isComponentStickNode())) {
            boolean z = C1910470zhq.LIZ;
            ViewGroup viewGroupLIZLLL = C1910470zhq.LIZLLL(kW());
            if (viewGroupLIZLLL != null) {
                viewGroupLIZLLL.addView(YV());
            }
            if (!zBooleanValue) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(YV().getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0zim
                    public int a;

                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        ViewGroup.LayoutParams layoutParams;
                        if (this.b.YV().getHeight() == this.a) {
                            return;
                        }
                        DitoFragment ditoFragment = this.b;
                        ditoFragment.h = false;
                        this.a = ditoFragment.YV().getHeight();
                        FrameLayout frameLayoutZV = this.b.ZV();
                        if (frameLayoutZV != null && (layoutParams = frameLayoutZV.getLayoutParams()) != null) {
                            layoutParams.height = this.a;
                        }
                        FrameLayout frameLayoutZV2 = this.b.ZV();
                        if (frameLayoutZV2 != null) {
                            frameLayoutZV2.requestLayout();
                        }
                    }
                });
            } else {
                this.h = true;
            }
        } else if (zBooleanValue) {
            this.h = true;
            FrameLayout frameLayoutSV = SV();
            if (frameLayoutSV != null) {
                frameLayoutSV.addView(YV());
            }
        } else {
            this.h = false;
            FrameLayout frameLayoutZV = ZV();
            if (frameLayoutZV != null) {
                frameLayoutZV.addView(YV());
            }
        }
        YV().addOnLayoutChangeListener((View.OnLayoutChangeListener) this.G.getValue());
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        DitoViewModel ditoViewModelEW = eW();
        boolean z = C1910470zhq.LIZ;
        DitoViewModel ditoViewModelEW2 = eW();
        if (C1910470zhq.LJ == -1) {
            C1910470zhq.LJIIIZ(ditoViewModelEW2);
        }
        ditoViewModelEW.getClass();
        initDataCenter();
        C979500bUH c979500bUH = (C979500bUH) ViewModelProviders.of(requireActivity()).get(C979500bUH.class);
        DitoViewModel ditoViewModel = eW();
        c979500bUH.getClass();
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        c979500bUH.a.put(this, ditoViewModel);
        eW().l.LIZIZ(jW());
        AttributeSet attributeSet = null;
        int i = 6;
        int i2 = 0;
        this.k = new RoundLinearLayout(context, attributeSet, i, i2);
        WV().setOrientation(1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(WV(), new ViewGroup.LayoutParams(-1, -2));
        this.j = new RoundLinearLayout(context, attributeSet, i, i2);
        YV().setOrientation(1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(YV(), new ViewGroup.LayoutParams(-1, -2));
        C1912220zkf.LJIJI(PV(), PV().LJJJZ(), null);
    }

    public final void zV(Map<String, C1910330zhc> map) {
        boolean zBooleanValue;
        C1910330zhc c1910330zhc;
        DitoNode ditoNode;
        ViewGroup viewGroup;
        C1910330zhc c1910330zhc2;
        DitoNode ditoNode2;
        Boolean boolValueOf;
        if (WV().getParent() != null && map == null) {
            return;
        }
        if (map != null && (c1910330zhc2 = map.get("footer")) != null && (ditoNode2 = c1910330zhc2.LIZ) != null && (boolValueOf = Boolean.valueOf(ditoNode2.isFloat())) != null) {
            zBooleanValue = boolValueOf.booleanValue();
        } else {
            zBooleanValue = cW().LJIJ.LJFF;
        }
        ViewParent parent = WV().getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, WV());
        }
        if (cW().LJIJ.LJII || ((c1910330zhc = (C1910330zhc) ((LinkedHashMap) eW().p).get("footer")) != null && (ditoNode = c1910330zhc.LIZ) != null && ditoNode.isComponentStickNode())) {
            boolean z = C1910470zhq.LIZ;
            ViewGroup viewGroupLIZLLL = C1910470zhq.LIZLLL(kW());
            if (viewGroupLIZLLL != null) {
                viewGroupLIZLLL.addView(WV());
            }
            if (!zBooleanValue) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(WV().getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0lTS
                    public int a;

                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        ViewGroup.LayoutParams layoutParams;
                        if (this.b.WV().getHeight() == this.a) {
                            return;
                        }
                        this.b.getClass();
                        this.a = this.b.WV().getHeight();
                        FrameLayout frameLayoutXV = this.b.XV();
                        if (frameLayoutXV != null && (layoutParams = frameLayoutXV.getLayoutParams()) != null) {
                            layoutParams.height = this.a;
                        }
                        FrameLayout frameLayoutXV2 = this.b.XV();
                        if (frameLayoutXV2 != null) {
                            frameLayoutXV2.requestLayout();
                        }
                    }
                });
            }
        } else if (zBooleanValue) {
            FrameLayout frameLayoutSV = SV();
            if (frameLayoutSV != null) {
                frameLayoutSV.addView(WV());
            }
        } else {
            FrameLayout frameLayoutXV = XV();
            if (frameLayoutXV != null) {
                frameLayoutXV.addView(WV());
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(WV(), new FrameLayout.LayoutParams(-1, -2, 80));
    }

    public String zW(String recoveryH5Url) {
        Map<String, Object> map;
        Intrinsics.checkNotNullParameter(recoveryH5Url, "recoveryH5Url");
        try {
            Uri uri = Uri.parse(recoveryH5Url);
            Uri uri2 = Uri.parse(uri.getQueryParameter("url"));
            Uri.Builder builderBuildUpon = uri.buildUpon();
            Uri.Builder builderBuildUpon2 = uri2.buildUpon();
            C1908380zeT value = eW().g.LJL().getValue();
            if (value != null && (map = value.LIZIZ) != null) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    builderBuildUpon2.appendQueryParameter(entry.getKey(), entry.getValue().toString());
                }
            }
            builderBuildUpon.clearQuery();
            builderBuildUpon.appendQueryParameter("url", builderBuildUpon2.toString());
            String string = builderBuildUpon.toString();
            Intrinsics.checkNotNullExpressionValue(string, "{\n            val uri = …   }.toString()\n        }");
            return string;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.dit.co.dit19", "set3dow2h5ur", "java/lang/Throwable", ProfileManager.VERSION);
            C1916390zrO c1916390zrO = C1916390zrO.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("failed to setup h5 url ");
            sb.append(th);
            c1916390zrO.e("DynamicFragment", StringBuilderCache.release(sb));
            DitoViewModel ditoViewModelEW = eW();
            ILLEGAL_ARGUMENT_EXCEPTION illegal_argument_exception = ILLEGAL_ARGUMENT_EXCEPTION.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("failed to setup h5 url ");
            sb2.append(th);
            C1912220zkf.LJIIJ(ditoViewModelEW, illegal_argument_exception, StringBuilderCache.release(sb2), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("url", recoveryH5Url)), th, null);
            return recoveryH5Url;
        }
    }

    public void CV(C1909660zgX requestBean) {
        Intrinsics.checkNotNullParameter(requestBean, "requestBean");
        PV().LJJ().setValue(new C1908940zfN(requestBean.LIZIZ));
        Map<String, CopyOnWriteArrayList<BaseDitoModel<?>>> map = eW().q;
        Map<String, C1910330zhc> map2 = eW().p;
        Map<String, List<String>> mapLIZ = eW().LIZ();
        boolean z = C1910470zhq.LIZ;
        LinkedHashMap linkedHashMap = (LinkedHashMap) map2;
        C1910470zhq.LIZIZ(YV(), (C1910330zhc) linkedHashMap.get("header"), mapLIZ, eW(), new ALambdaS921S0100000_37(this, 244));
        C1910470zhq.LIZIZ(WV(), (C1910330zhc) linkedHashMap.get("footer"), mapLIZ, eW(), new ALambdaS921S0100000_37(this, 245));
        C1910470zhq.LIZIZ(TV(), (C1910330zhc) linkedHashMap.get("background"), mapLIZ, eW(), new ALambdaS921S0100000_37(this, 246));
        C1910470zhq.LIZIZ(aW(), (C1910330zhc) linkedHashMap.get("body"), mapLIZ, eW(), new ALambdaS921S0100000_37(this, 247));
        AV(linkedHashMap);
        zV(linkedHashMap);
        GW(requestBean);
        LoadingOrderStrategy loadingOrderStrategyPW = pW();
        if (loadingOrderStrategyPW == null) {
            loadingOrderStrategyPW = LoadingOrderStrategy.BODYLAST;
        }
        LoadingOrderStrategy loadingOrderStrategy = LoadingOrderStrategy.FOOTERBODYFIRST;
        if (loadingOrderStrategyPW == loadingOrderStrategy) {
            FW(map);
        }
        if (loadingOrderStrategyPW == LoadingOrderStrategy.BODYFIRST || loadingOrderStrategyPW == loadingOrderStrategy) {
            CW(map);
        }
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) map;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) linkedHashMap2.get("header");
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            C1912220zkf.LJIIJ(eW(), REFRESH_HEADER_EMPTY.LIZ, null, new LinkedHashMap(), null, null);
        }
        PV().LJLLLL().setValue(copyOnWriteArrayList);
        CopyOnWriteArrayList copyOnWriteArrayList2 = (CopyOnWriteArrayList) linkedHashMap2.get("float");
        PV().LJLLI().setValue(copyOnWriteArrayList2);
        if (copyOnWriteArrayList2 == null || copyOnWriteArrayList2.isEmpty()) {
            C1912220zkf.LJIIJ(eW(), REFRESH_FLOAT_EMPTY.LIZ, null, new LinkedHashMap(), null, null);
        }
        if (loadingOrderStrategyPW != loadingOrderStrategy) {
            FW(linkedHashMap2);
        }
        CopyOnWriteArrayList copyOnWriteArrayList3 = (CopyOnWriteArrayList) linkedHashMap2.get("background");
        if (copyOnWriteArrayList3 == null || copyOnWriteArrayList3.isEmpty()) {
            C1912220zkf.LJIIJ(eW(), REFRESH_BACKGROUND_EMPTY.LIZ, null, new LinkedHashMap(), null, null);
        }
        PV().LJLJJLL().setValue(copyOnWriteArrayList3);
        if (loadingOrderStrategyPW == LoadingOrderStrategy.BODYLAST) {
            CW(linkedHashMap2);
        }
        PV().LJJ().setValue(new C1908940zfN(false, requestBean.LIZIZ));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void EV(C1909660zgX requestBean) {
        Intrinsics.checkNotNullParameter(requestBean, "requestBean");
        PV().LJJI().setValue(new C1908940zfN(true, requestBean.LIZIZ));
        List<BaseDitoModel<?>> arrayList = (CopyOnWriteArrayList) ((LinkedHashMap) eW().q).get("body");
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        KV().LLLLIL(arrayList);
        PV().LJLL().setValue(arrayList);
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        for (DitoUpdateData ditoUpdateData : requestBean.LIZLLL) {
            String str = ditoUpdateData.LIZ;
            if (str != null) {
                switch (str.hashCode()) {
                    case -1332194002:
                        if (str.equals("background")) {
                            z4 = true;
                            break;
                        } else {
                            break;
                        }
                    case -1268861541:
                        if (str.equals("footer")) {
                            z2 = true;
                            break;
                        } else {
                            break;
                        }
                    case -1221270899:
                        if (str.equals("header")) {
                            z = true;
                            break;
                        } else {
                            break;
                        }
                    case 3029410:
                        if (str.equals("body")) {
                            ditoUpdateData.LIZ(KV(), eW());
                            break;
                        } else {
                            break;
                        }
                    case 97526364:
                        if (str.equals("float")) {
                            z3 = true;
                            break;
                        } else {
                            break;
                        }
                }
            }
        }
        if (z) {
            PV().LJLLLL().setValue(PV().LJLLLL().getValue());
        }
        if (z2) {
            PV().LJLLJ().setValue(PV().LJLLJ().getValue());
        }
        if (z3) {
            PV().LJLLI().setValue(PV().LJLLI().getValue());
        }
        if (z4) {
            PV().LJLJJLL().setValue(PV().LJLJJLL().getValue());
        }
        PV().LJJI().setValue(new C1908940zfN(false, requestBean.LIZIZ));
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        PV().LJJIJIL().setValue(new C1908940zfN());
        initView();
        nW();
        BV();
        PV().LJJIJIL().setValue(new C1908940zfN(null, null, false));
        yW();
        PV().LJJLJLI().observe(this, new AObserverS267S0100000_37(this, 41));
        C1912220zkf.LJIJI(PV(), PV().LJJLIL(), bundle);
    }

    public final void uW(RecyclerView recyclerView, int i) {
        if (i == 0) {
            Dito dito = Dito.LIZ;
            if (C1912680zlP.LJIIJ().getEnableFixResetTotalScrollY() && Intrinsics.areEqual(recyclerView, this.l) && !recyclerView.canScrollVertically(-1)) {
                this.P = 0;
            }
            PV().LJZL().setValue(PV().LJZL().getValue());
        }
        PV().LJJJJZ().setValue(Integer.valueOf(i));
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0174  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void vW(int r14, int r15) {
        /*
            Method dump skipped, instructions count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.dito.core.DitoFragment.vW(int, int):void");
    }

    public final void BW(C1911500zjV c1911500zjV, long j, Function4<? super RecyclerView, ? super C1911500zjV, ? super Integer, ? super Function1<? super Long, Unit>, Unit> function4) {
        C1916390zrO.LIZ.i("Dito", "tryTopModel");
        xV();
        RecyclerView recyclerView = this.l;
        int iIndexOf = c1911500zjV.LJ;
        if (iIndexOf == -1) {
            iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends BaseDitoModel<?>>) KV().c, c1911500zjV.LIZ);
        }
        if (recyclerView != null && iIndexOf != -1) {
            function4.invoke(recyclerView, c1911500zjV, Integer.valueOf(iIndexOf), new ALambdaS18S0401000_37(this, (DitoFragment) function4, (Function4<? super RecyclerView, ? super C1911500zjV, ? super Integer, ? super Function1<? super Long, Unit>, Unit>) recyclerView, (RecyclerView) c1911500zjV, (C1911500zjV) iIndexOf, 1));
            return;
        }
        if (j <= 0) {
            return;
        }
        final ALambdaS39S0300100_37 aLambdaS39S0300100_37 = new ALambdaS39S0300100_37(this, (DitoFragment) c1911500zjV, (C1911500zjV) j, (long) function4, (Function4<? super RecyclerView, ? super C1911500zjV, ? super Integer, ? super Function1<? super Long, Unit>, Unit>) 2);
        if ((this.q != -1 && System.currentTimeMillis() - this.q > PageSessionHandleDelay.DEFAULT) || !JV()) {
            return;
        }
        Disposable disposableSubscribe = Observable.timer(500L, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: X.01lm
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                aLambdaS39S0300100_37.invoke();
            }
        }, new Consumer() { // from class: X.01c0
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
            }
        });
        List<Disposable> list = this.r;
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "this");
        ((ArrayList) list).add(disposableSubscribe);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x01f8  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View onCreateView(android.view.LayoutInflater r9, android.view.ViewGroup r10, android.os.Bundle r11) {
        /*
            Method dump skipped, instructions count: 506
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.dito.core.DitoFragment.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }
}
