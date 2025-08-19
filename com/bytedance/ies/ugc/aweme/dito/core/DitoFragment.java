package com.bytedance.ies.ugc.aweme.dito.core;

import X.AbstractC1913480zmh;
import X.C16WM;
import X.C1906790zbu;
import X.C1908480zed;
import X.C1908960zfP;
import X.C1909670zgY;
import X.C1909870zgs;
import X.C1909940zgz;
import X.C1910210zhQ;
import X.C1910280zhX;
import X.C1910320zhb;
import X.C1910970zie;
import X.C1910990zig;
import X.C1911010zii;
import X.C1911070zio;
import X.C1911090ziq;
import X.C1911100zir;
import X.C1911170ziy;
import X.C1911310zjC;
import X.C1911340zjF;
import X.C1911490zjU;
import X.C1915910zqc;
import X.C1916670zrq;
import X.C2220671Bp0;
import X.C856003Fz;
import X.C979510bUI;
import X.DialogInterfaceOnCancelListenerC1334350kic;
import X.InterfaceC1911280zj9;
import X.InterfaceC1913270zmM;
import X.InterfaceC2262508my;
import X.RunnableC1911210zj2;
import Y.ACListenerS42S0100000_4;
import Y.AConsumerS124S0100000_37;
import Y.ASListenerS25S0100000_37;
import android.content.Context;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.Dito;
import com.bytedance.ies.ugc.aweme.dito.baseview.DitoStickLayout;
import com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.ies.ugc.aweme.dito.core.manager.DitoUpdateData;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoDataCenter;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPage;
import com.bytedance.ies.ugc.aweme.dito.data.LayoutTypology;
import com.bytedance.ies.ugc.aweme.dito.interact.AbstractInteractBehavior;
import com.bytedance.ies.ugc.aweme.dito.interact.BounceBehavior;
import com.bytedance.ies.ugc.aweme.dito.interact.BounceExpandBehavior;
import com.bytedance.ies.ugc.aweme.dito.interact.CustomBottomBehavior;
import com.bytedance.ies.ugc.aweme.dito.log.error.ILLEGAL_ARGUMENT_EXCEPTION;
import com.bytedance.ies.ugc.aweme.dito.log.error.REFRESH_BACKGROUND_EMPTY;
import com.bytedance.ies.ugc.aweme.dito.log.error.REFRESH_BODY_EMPTY;
import com.bytedance.ies.ugc.aweme.dito.log.error.REFRESH_FLOAT_EMPTY;
import com.bytedance.ies.ugc.aweme.dito.log.error.REFRESH_FOOTER_EMPTY;
import com.bytedance.ies.ugc.aweme.dito.log.error.REFRESH_HEADER_EMPTY;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoExtUtilsKt;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoUIUtils;
import com.bytedance.ies.ugc.aweme.dito.view.DitoFloatLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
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
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS18S0401000_37;
import kotlin.jvm.internal.ALambdaS39S0300100_37;
import kotlin.jvm.internal.ALambdaS510S0200000_37;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes32.dex */
public class DitoFragment extends Fragment implements InterfaceC1913270zmM, SceneInterface {
    public LinearLayout A;
    public FrameLayout B;
    public FrameLayout C;
    public DitoStickLayout D;

    /* renamed from: J, reason: collision with root package name */
    public int f7654J;
    public DialogInterfaceOnCancelListenerC1334350kic N;

    /* renamed from: O, reason: collision with root package name */
    public AbstractInteractBehavior<View> f7655O;
    public int Q;
    public int R;
    public C1909870zgs c;
    public boolean h;
    public C2220671Bp0 j;
    public C2220671Bp0 k;
    public RecyclerView l;
    public int o;
    public FrameLayout s;

    /* renamed from: t, reason: collision with root package name */
    public CoordinatorLayout f7657t;
    public FrameLayout u;
    public FrameLayout v;
    public FrameLayout w;
    public RoundFrameLayout x;
    public FrameLayout y;
    public FrameLayout z;
    public final long d = System.currentTimeMillis();
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 88));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 85));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 84));

    /* renamed from: m, reason: collision with root package name */
    public final Rect f7656m = new Rect();
    public final Rect n = new Rect();
    public boolean p = true;
    public long q = -1;
    public final List<Disposable> r = new ArrayList();
    public final int[] E = new int[3];
    public final int[] F = new int[3];
    public final C1909940zgz G = new C1909940zgz(this);
    public final Lazy H = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 89));
    public final Lazy I = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 86));
    public final Map<String, C1915910zqc<C1910280zhX>> K = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("header", OV().LJLLLL()), TuplesKt.to("body", OV().LJLJLJ()), TuplesKt.to("footer", OV().LJLLJ()), TuplesKt.to("float", OV().LJLLI()), TuplesKt.to("background", OV().LJLJJLL()));
    public int L = -1;
    public int M = -1;
    public final Lazy P = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 87));
    public final Lazy S = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 91));
    public final Lazy T = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 92));
    public final Map<String, Function1<Map<String, ? extends Object>, Fragment>> U = new LinkedHashMap();

    public boolean EV(String apiPath) {
        Intrinsics.checkNotNullParameter(apiPath, "apiPath");
        return false;
    }

    public boolean HV() {
        return false;
    }

    @Override // X.InterfaceC1913270zmM
    public final void LLJJL() {
    }

    public DitoPage PV() {
        return null;
    }

    @Override // X.InterfaceC1913270zmM
    public final void Z0() {
    }

    public String getSceneFullName() {
        return "com/bytedance/ies/ugc/aweme/dito/core/DitoFragment";
    }

    public String getSceneSimpleName() {
        return "DitoFragment";
    }

    public void jW(Map<String, Function1<Map<String, ? extends Object>, Fragment>> pageProvider) {
        Intrinsics.checkNotNullParameter(pageProvider, "pageProvider");
    }

    public LoadingOrderStrategy lW() {
        return null;
    }

    public void oW(Bundle bundle) {
    }

    public List<AbsDitoPlugin> fW() {
        return new ArrayList();
    }

    public void AV() {
        cW().LIZLLL(PV());
    }

    public C1910210zhQ JV() {
        return (C1910210zhQ) this.g.getValue();
    }

    public final DitoDataCenter OV() {
        return (DitoDataCenter) this.f.getValue();
    }

    public final C2220671Bp0 UV() {
        C2220671Bp0 c2220671Bp0 = this.k;
        if (c2220671Bp0 != null) {
            return c2220671Bp0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ditoFooterContainer");
        return null;
    }

    public final C2220671Bp0 WV() {
        C2220671Bp0 c2220671Bp0 = this.j;
        if (c2220671Bp0 != null) {
            return c2220671Bp0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ditoHeaderContainer");
        return null;
    }

    public final C1909870zgs ZV() {
        C1909870zgs c1909870zgs = this.c;
        if (c1909870zgs != null) {
            return c1909870zgs;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ditoParams");
        return null;
    }

    public final DitoViewModel cW() {
        return (DitoViewModel) this.e.getValue();
    }

    public void nW() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public void sW() {
        DitoViewModel.LJIJ(cW(), null, null, null, null, null, 31);
    }

    /* renamed from: com.bytedance.ies.ugc.aweme.dito.core.DitoFragment$initView$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Integer> {
        public AnonymousClass1(Object obj) {
            super(0, obj, DitoFragment.class, "getFirstItemTopOffset", "getFirstItemTopOffset()I", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            int iLJIIIIZZ;
            AbstractInteractBehavior<? extends View> abstractInteractBehaviorDW = ((DitoFragment) this.receiver).dW();
            if (abstractInteractBehaviorDW != null) {
                iLJIIIIZZ = abstractInteractBehaviorDW.LJIIIIZZ();
            } else {
                iLJIIIIZZ = 0;
            }
            return Integer.valueOf(iLJIIIIZZ);
        }
    }

    private final boolean FV() {
        AbstractInteractBehavior<? extends View> abstractInteractBehaviorDW;
        if (OV().LJJJJL().getValue() != LayoutTypology.FULL_PAGE_AS_POPUP || (abstractInteractBehaviorDW = dW()) == null || !abstractInteractBehaviorDW.LJII()) {
            return false;
        }
        return true;
    }

    public boolean EW() {
        Dito dito = Dito.LIZ;
        InterfaceC2262508my interfaceC2262508my = (InterfaceC2262508my) Dito.LIZ().LIZ(InterfaceC2262508my.class);
        if (interfaceC2262508my != null && interfaceC2262508my.LIZ(this)) {
            return true;
        }
        return false;
    }

    public boolean GV() {
        C1911070zio c1911070zio = ZV().LJ;
        if (c1911070zio.LIZ == 1 && c1911070zio.LIZIZ.LJIIIZ) {
            return true;
        }
        return false;
    }

    public final FrameLayout RV() {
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

    public final FrameLayout SV() {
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

    public final FrameLayout TV() {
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

    public final FrameLayout VV() {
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

    public final FrameLayout XV() {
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

    public final RoundFrameLayout YV() {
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

    public final DitoStickLayout aW() {
        DitoStickLayout ditoStickLayout;
        if (this.D == null) {
            View view = getView();
            if (view != null) {
                ditoStickLayout = (DitoStickLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f96);
            } else {
                ditoStickLayout = null;
            }
            this.D = ditoStickLayout;
        }
        return this.D;
    }

    public final FrameLayout gW() {
        FrameLayout frameLayout;
        if (this.C == null) {
            View view = getView();
            if (view != null) {
                frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.root);
            } else {
                frameLayout = null;
            }
            this.C = frameLayout;
        }
        return this.C;
    }

    public final Window getWindow() {
        Window window;
        DialogInterfaceOnCancelListenerC1334350kic dialogInterfaceOnCancelListenerC1334350kic = this.N;
        if (dialogInterfaceOnCancelListenerC1334350kic != null && (window = dialogInterfaceOnCancelListenerC1334350kic.getWindow()) != null) {
            return window;
        }
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return null;
        }
        return activity.getWindow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        DitoExtUtilsKt.LJIJJ(OV(), OV().LJJLIIIJ(), null);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        DitoExtUtilsKt.LJIJJ(OV(), OV().LJJLIIIJJIZ(), null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        DitoExtUtilsKt.LJIJJ(OV(), OV().LJJLIIIJL(), getArguments());
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        DitoExtUtilsKt.LJIJJ(OV(), OV().LJJLIIIJLJLI(), null);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        DitoExtUtilsKt.LJIJJ(OV(), OV().LJJLIIIJLLLLLLLZ(), null);
    }

    public C1909870zgs vV() throws Exception {
        if (this.c != null) {
            return ZV();
        }
        throw new Exception("ditoParams不能为空");
    }

    public static boolean IV() {
        InterfaceC1911280zj9 interfaceC1911280zj9;
        Dito dito = Dito.LIZ;
        if (!Dito.LIZJ().getTryRepeatAnchorPageSwitch() || (interfaceC1911280zj9 = (InterfaceC1911280zj9) Dito.LIZ().LIZ(InterfaceC1911280zj9.class)) == null || !interfaceC1911280zj9.LIZ()) {
            return false;
        }
        return true;
    }

    public final void CW() {
        DitoStickLayout ditoStickLayoutAW;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (this.h && this.j != null && (ditoStickLayoutAW = aW()) != null) {
            DitoStickLayout ditoStickLayoutAW2 = aW();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = null;
            if (ditoStickLayoutAW2 != null) {
                layoutParams = ditoStickLayoutAW2.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.topMargin = WV().getHeight();
                marginLayoutParams2 = marginLayoutParams;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(ditoStickLayoutAW, marginLayoutParams2);
        }
    }

    public int KV() {
        LayoutTypology layoutTypology;
        if (cW().LJIIIIZZ()) {
            C1915910zqc<LayoutTypology> c1915910zqcLJJJJL = OV().LJJJJL();
            if (GV()) {
                layoutTypology = LayoutTypology.FULL_PAGE_AS_POPUP;
            } else {
                layoutTypology = LayoutTypology.BODY_AS_POPUP;
            }
            c1915910zqcLJJJJL.setValue(layoutTypology);
            return R.layout.__res_0x7f0d0c4f;
        }
        if (GV()) {
            return R.layout.__res_0x7f0d0c4d;
        }
        return R.layout.__res_0x7f0d0c48;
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
        DitoExtUtilsKt.LJIJJ(OV(), OV().LJJLIIIIJ(), null);
        if (this.j != null) {
            WV().removeOnLayoutChangeListener((View.OnLayoutChangeListener) this.H.getValue());
        }
    }

    public final void wV() {
        List<Disposable> list = this.r;
        Iterator<Disposable> it = list.iterator();
        while (it.hasNext()) {
            it.next().dispose();
            C1916670zrq.LIZ.i("Dito", "cancelCheckTaskForScroll");
        }
        ((ArrayList) list).clear();
    }

    public final void FW() {
        DitoNode ditoNode;
        DitoViewModel ditoViewModelCW = cW();
        if (DitoExtUtilsKt.LJIIIZ(ditoViewModelCW)) {
            Map<String, C1910320zhb> map = ditoViewModelCW.q;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                DitoNode ditoNode2 = ((C1910320zhb) entry.getValue()).LIZ;
                if (ditoNode2 != null && ditoNode2.isViewStubAndNotInflated(true) && (ditoNode = ((C1910320zhb) entry.getValue()).LIZ) != null && ditoNode.isInflateViewStubAfterFmp()) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                ditoViewModelCW.LJJ(null, (String) ((Map.Entry) it.next()).getKey());
            }
        }
    }

    public final FrameLayout MV() {
        if (this.s == null) {
            FrameLayout frameLayout = null;
            if (!cW().LJIIIIZZ()) {
                View view = getView();
                if (view != null) {
                    frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f9x);
                }
            } else if (OV().LJJJJL().getValue() == LayoutTypology.FULL_PAGE_AS_POPUP) {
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

    public final CoordinatorLayout NV() {
        if (this.f7657t == null) {
            CoordinatorLayout coordinatorLayout = null;
            if (!cW().LJIIIIZZ()) {
                View view = getView();
                if (view != null) {
                    coordinatorLayout = (CoordinatorLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f9_);
                }
            } else if (OV().LJJJJL().getValue() == LayoutTypology.FULL_PAGE_AS_POPUP) {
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
            this.f7657t = coordinatorLayout;
        }
        return this.f7657t;
    }

    public final AbstractInteractBehavior<? extends View> dW() {
        AbstractInteractBehavior<View> abstractInteractBehavior = this.f7655O;
        if (abstractInteractBehavior != null) {
            return abstractInteractBehavior;
        }
        FrameLayout frameLayoutMV = MV();
        if (frameLayoutMV == null) {
            return null;
        }
        C1911070zio c1911070zio = ZV().LJ;
        int i = c1911070zio.LIZ;
        if (i == 1) {
            return C1911010zii.LIZ(frameLayoutMV);
        }
        if (i != 2) {
            return null;
        }
        if (c1911070zio.LIZJ.LJFF) {
            ViewGroup.LayoutParams layoutParams = frameLayoutMV.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
                CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) layoutParams).getBehavior();
                if (behavior instanceof BounceExpandBehavior) {
                    return (AbstractInteractBehavior) behavior;
                }
                throw new IllegalArgumentException("The view is not associated with BounceExpandBehavior");
            }
            throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
        }
        ViewGroup.LayoutParams layoutParams2 = frameLayoutMV.getLayoutParams();
        if (layoutParams2 instanceof CoordinatorLayout.LayoutParams) {
            CoordinatorLayout.Behavior behavior2 = ((CoordinatorLayout.LayoutParams) layoutParams2).getBehavior();
            if (behavior2 instanceof BounceBehavior) {
                return (AbstractInteractBehavior) behavior2;
            }
            throw new IllegalArgumentException("The view is not associated with BounceBehavior");
        }
        throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
    }

    public void initView() {
        C16WM c16wm;
        hW();
        jW(this.U);
        RecyclerView recyclerView = this.l;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
        RecyclerView recyclerView2 = this.l;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(JV());
        }
        RecyclerView recyclerView3 = this.l;
        if (recyclerView3 != null) {
            recyclerView3.setItemAnimator(null);
        }
        boolean zFV = FV();
        RecyclerView recyclerView4 = this.l;
        if (recyclerView4 != null) {
            recyclerView4.addItemDecoration(new DitoItemDecoration(cW(), zFV, new AnonymousClass1(this)));
        }
        if (zFV && ZV().LJ.LIZIZ.LJIILJJIL) {
            RecyclerView recyclerView5 = this.l;
            if ((recyclerView5 instanceof C16WM) && (c16wm = (C16WM) recyclerView5) != null) {
                c16wm.setOnTouchEventCallback(new ALambdaS921S0100000_37(this, 129));
            }
        }
        zV(null);
        xV(null);
        C1909940zgz c1909940zgz = this.G;
        C1909870zgs ditoParams = ZV();
        c1909940zgz.getClass();
        Intrinsics.checkNotNullParameter(ditoParams, "ditoParams");
        c1909940zgz.LJ = ditoParams;
        RecyclerView recyclerView6 = this.l;
        if (recyclerView6 != null) {
            recyclerView6.addOnScrollListener(c1909940zgz.LJFF);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void kW() {
        C16WM c16wm;
        AbstractInteractBehavior<? extends View> abstractInteractBehaviorDW = dW();
        if (abstractInteractBehaviorDW != null) {
            abstractInteractBehaviorDW.LJFF(new C1910970zie(this));
        }
        RecyclerView recyclerView = this.l;
        if (recyclerView != null) {
            recyclerView.addOnScrollListener((RecyclerView.OnScrollListener) this.T.getValue());
        }
        RecyclerView recyclerView2 = this.l;
        if ((recyclerView2 instanceof C16WM) && (c16wm = (C16WM) recyclerView2) != null) {
            Object recycleViewNestedChildScrollListener = this.S.getValue();
            Intrinsics.checkNotNullParameter(recycleViewNestedChildScrollListener, "recycleViewNestedChildScrollListener");
            if (!c16wm.getNestedChildScrollListeners().contains(recycleViewNestedChildScrollListener)) {
                c16wm.getNestedChildScrollListeners().add(recycleViewNestedChildScrollListener);
            }
        }
        RecyclerView recyclerView3 = this.l;
        if (recyclerView3 != null) {
            recyclerView3.addOnScrollListener(new ASListenerS25S0100000_37(this, 2));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        C979510bUI c979510bUI = (C979510bUI) ViewModelProviders.of(requireActivity()).get(C979510bUI.class);
        c979510bUI.getClass();
        DitoViewModel ditoViewModel = (DitoViewModel) ((LinkedHashMap) c979510bUI.a).get(this);
        if (ditoViewModel != null) {
            ditoViewModel.LJIIZILJ();
        }
        c979510bUI.a.remove(this);
        super.onDestroy();
        DitoExtUtilsKt.LJIJJ(OV(), OV().LJJLI(), null);
        wV();
        if (this.c != null) {
            Dito dito = Dito.LIZ;
            AbstractC1913480zmh abstractC1913480zmh = (AbstractC1913480zmh) Dito.LIZ().LIZ(AbstractC1913480zmh.class);
            if (abstractC1913480zmh != null) {
                abstractC1913480zmh.LIZJ(this, ZV());
            }
        }
    }

    private final void hW() {
        CoordinatorLayout coordinatorLayoutNV;
        FrameLayout frameLayoutMV;
        CoordinatorLayout.LayoutParams layoutParams;
        CustomBottomBehavior<View> customBottomBehaviorLIZ;
        DitoFloatLayout ditoFloatLayout;
        C1911070zio c1911070zio = ZV().LJ;
        if (c1911070zio.LIZ != 0 && (frameLayoutMV = MV()) != null) {
            ViewGroup.LayoutParams layoutParams2 = frameLayoutMV.getLayoutParams();
            if ((layoutParams2 instanceof CoordinatorLayout.LayoutParams) && (layoutParams = (CoordinatorLayout.LayoutParams) layoutParams2) != null) {
                C1911070zio c1911070zio2 = ZV().LJ;
                int i = c1911070zio2.LIZ;
                if (i == 1) {
                    C1910990zig c1910990zig = c1911070zio2.LIZIZ;
                    if (c1910990zig.LJIIIZ && c1910990zig.LJIIJ) {
                        Context context = frameLayoutMV.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        C1911340zjF c1911340zjF = new C1911340zjF(context);
                        c1911340zjF.LIZIZ = c1910990zig.LIZ;
                        c1911340zjF.LIZJ = true;
                        c1911340zjF.LJI = c1910990zig.LIZLLL;
                        c1911340zjF.LJII = c1910990zig.LJ;
                        c1911340zjF.LJFF = true;
                        customBottomBehaviorLIZ = c1911340zjF.LIZ();
                        C1911310zjC.LIZ((C1911310zjC) this.P.getValue(), c1910990zig.LJI, customBottomBehaviorLIZ, OV());
                    } else {
                        Context context2 = frameLayoutMV.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        C1911340zjF c1911340zjF2 = new C1911340zjF(context2);
                        c1911340zjF2.LIZIZ = c1910990zig.LIZ;
                        c1911340zjF2.LIZJ = c1910990zig.LIZIZ;
                        c1911340zjF2.LIZLLL = c1910990zig.LIZJ;
                        c1911340zjF2.LJI = c1910990zig.LIZLLL;
                        c1911340zjF2.LJII = c1910990zig.LJ;
                        c1911340zjF2.LJFF = c1910990zig.LJFF;
                        c1911340zjF2.LJIIIIZZ = c1910990zig.LJIIL;
                        c1911340zjF2.LJIIIZ = c1910990zig.LJIILIIL;
                        customBottomBehaviorLIZ = c1911340zjF2.LIZ();
                        customBottomBehaviorLIZ.LJIIZILJ(c1910990zig.LJI, false);
                    }
                    customBottomBehaviorLIZ.LJIILLIIL(c1910990zig.LJII);
                    customBottomBehaviorLIZ.k = c1910990zig.LJIIIIZZ;
                    if (c1910990zig.LJIIJJI) {
                        customBottomBehaviorLIZ.T = true;
                    }
                    layoutParams.setBehavior(customBottomBehaviorLIZ);
                    this.f7655O = customBottomBehaviorLIZ;
                    FrameLayout frameLayoutTV = TV();
                    if ((frameLayoutTV instanceof DitoFloatLayout) && (ditoFloatLayout = (DitoFloatLayout) frameLayoutTV) != null) {
                        ditoFloatLayout.LIZIZ(customBottomBehaviorLIZ, OV().LJJJJL().getValue());
                    }
                } else if (i == 2) {
                    C1911170ziy c1911170ziy = c1911070zio2.LIZJ;
                    if (c1911170ziy.LJFF) {
                        Context context3 = frameLayoutMV.getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        C1911100zir c1911100zir = new C1911100zir(context3);
                        c1911100zir.LJFF = c1911170ziy.LIZ;
                        c1911100zir.LIZIZ = c1911170ziy.LIZJ;
                        c1911100zir.LIZJ = c1911170ziy.LJ;
                        c1911100zir.LIZLLL = c1911170ziy.LIZIZ;
                        c1911100zir.LJ = false;
                        BounceExpandBehavior bounceExpandBehavior = new BounceExpandBehavior(c1911100zir.LIZ, null);
                        bounceExpandBehavior.j = c1911100zir.LIZIZ;
                        bounceExpandBehavior.k = c1911100zir.LIZJ;
                        bounceExpandBehavior.l = c1911100zir.LIZLLL;
                        bounceExpandBehavior.f7662m = c1911100zir.LJ;
                        bounceExpandBehavior.o = c1911100zir.LJFF;
                        layoutParams.setBehavior(bounceExpandBehavior);
                        this.f7655O = bounceExpandBehavior;
                    } else {
                        Context context4 = frameLayoutMV.getContext();
                        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                        C1911090ziq c1911090ziq = new C1911090ziq(context4);
                        c1911090ziq.LJFF = c1911170ziy.LIZ;
                        c1911090ziq.LIZIZ = c1911170ziy.LIZJ;
                        c1911090ziq.LIZJ = c1911170ziy.LJ;
                        c1911090ziq.LIZLLL = c1911170ziy.LIZIZ;
                        c1911090ziq.LJ = false;
                        BounceBehavior bounceBehavior = new BounceBehavior(c1911090ziq.LIZ, null);
                        bounceBehavior.j = c1911090ziq.LIZIZ;
                        bounceBehavior.k = c1911090ziq.LIZJ;
                        bounceBehavior.l = c1911090ziq.LIZLLL;
                        bounceBehavior.f7660m = c1911090ziq.LJ;
                        bounceBehavior.o = c1911090ziq.LJFF;
                        layoutParams.setBehavior(bounceBehavior);
                        this.f7655O = bounceBehavior;
                    }
                }
                if (c1911070zio.LIZ == 1) {
                    final AbstractInteractBehavior<? extends View> abstractInteractBehaviorDW = dW();
                    RecyclerView recyclerView = this.l;
                    if (recyclerView != null) {
                        TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0ziw
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                AbstractInteractBehavior<? extends View> abstractInteractBehavior = abstractInteractBehaviorDW;
                                if (abstractInteractBehavior != null) {
                                    abstractInteractBehavior.setState(4);
                                }
                            }
                        });
                    }
                }
            }
        }
        if (c1911070zio.LIZ != 2 && (coordinatorLayoutNV = NV()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(coordinatorLayoutNV, new ACListenerS42S0100000_4(this, 71));
        }
    }

    public void initDataCenter() {
        OV().LJJZZI().observe(this, new C856003Fz(new ALambdaS921S0100000_37(this, 113)));
        OV().LJJIJ().observeForever(new C856003Fz(new ALambdaS921S0100000_37(this, BuildConfig.VERSION_CODE)));
        OV().LJJIJIIJIL().observe(this, new C856003Fz(new ALambdaS921S0100000_37(this, 122)));
        OV().LJLLL().observe(this, new C856003Fz(new ALambdaS921S0100000_37(this, 123)));
        OV().LJLL().observe(this, new C856003Fz(new ALambdaS921S0100000_37(this, 124)));
        OV().LJLLILLLL().observe(this, new C856003Fz(new ALambdaS921S0100000_37(this, 125)));
        OV().LJLJJL().observe(this, new C856003Fz(new ALambdaS921S0100000_37(this, 126)));
        OV().LJLJL().observe(this, new C856003Fz(new ALambdaS921S0100000_37(this, NitaOptAB.OPEN_ALL)));
        OV().LJJJJJ().observe(this, new C856003Fz(new ALambdaS921S0100000_37(this, 128)));
        OV().LJLJJI().observe(this, new C856003Fz(new ALambdaS921S0100000_37(this, 104)));
        OV().LJLIIL().observe(this, new C856003Fz(new ALambdaS921S0100000_37(this, 105)));
        OV().LIZLLL().observe(this, new C856003Fz(new ALambdaS921S0100000_37(this, 106)));
        OV().LJLLLLLL().observe(this, new C856003Fz(new ALambdaS921S0100000_37(this, 107)));
        OV().LJFF().observe(this, new C856003Fz(new ALambdaS921S0100000_37(this, 108)));
        OV().LJJIL().observe(this, new C856003Fz(new ALambdaS921S0100000_37(this, 109)));
        OV().LJJIZ().observe(this, new C856003Fz(new ALambdaS921S0100000_37(this, 110)));
        OV().LJJJIL().observe(this, new C856003Fz(new ALambdaS921S0100000_37(this, 111)));
        OV().LJLZ().observe(this, new C856003Fz(new ALambdaS900S0100000_16(this, 28)));
        OV().LJLLLL().observe(this, new C856003Fz(new ALambdaS921S0100000_37(this, 112)));
        OV().LJLLJ().observe(this, new C856003Fz(new ALambdaS921S0100000_37(this, 114)));
        OV().LJLJLJ().observe(this, new C856003Fz(new ALambdaS921S0100000_37(this, 115)));
        OV().LJLLI().observe(this, new C856003Fz(new ALambdaS921S0100000_37(this, 116)));
        OV().LJLJJLL().observe(this, new C856003Fz(new ALambdaS921S0100000_37(this, 117)));
        OV().LJJZZIII().observeForever(new C856003Fz(new ALambdaS921S0100000_37(this, 118)));
        OV().LJJJJJL().observe(this, new C856003Fz(new ALambdaS921S0100000_37(this, 119)));
        ALambdaS868S0100000_37 aLambdaS868S0100000_37 = new ALambdaS868S0100000_37(this, 90);
        OV().LJJIJIIJI().observe(this, new C856003Fz(new ALambdaS510S0200000_37(this, (DitoFragment) aLambdaS868S0100000_37, (Function0<Unit>) 18)));
        OV().LJJLIIIJILLIZJL().observe(this, new C856003Fz(new ALambdaS921S0100000_37(this, 120)));
        OV().LJJLI().observe(this, new C856003Fz(new ALambdaS510S0200000_37(this, (DitoFragment) aLambdaS868S0100000_37, (Function0<Unit>) 19)));
    }

    private final View eW(int i) {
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
        DitoExtUtilsKt.LJIJJ(OV(), OV().LJJJLIIL(), bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        oW(bundle);
        DitoExtUtilsKt.LJIJJ(OV(), OV().LJJJZ(), bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        OV().LJJLIIIJJI().setValue(Boolean.valueOf(z));
    }

    public void uV(C1909870zgs ditoParams) {
        Intrinsics.checkNotNullParameter(ditoParams, "ditoParams");
        Dito dito = Dito.LIZ;
        AbstractC1913480zmh abstractC1913480zmh = (AbstractC1913480zmh) Dito.LIZ().LIZ(AbstractC1913480zmh.class);
        if (abstractC1913480zmh != null) {
            abstractC1913480zmh.LIZIZ(cW(), ditoParams);
        }
    }

    private final void AW(Map<String, CopyOnWriteArrayList<BaseDitoModel<?>>> map) {
        CopyOnWriteArrayList<BaseDitoModel<?>> copyOnWriteArrayList = map.get("footer");
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            DitoExtUtilsKt.LJIIJ(cW(), REFRESH_FOOTER_EMPTY.LIZ, null, new LinkedHashMap(), null, null);
        }
        OV().LJLLILLLL().setValue(copyOnWriteArrayList);
    }

    private final void yW(Map<String, CopyOnWriteArrayList<BaseDitoModel<?>>> map) {
        CopyOnWriteArrayList<BaseDitoModel<?>> copyOnWriteArrayList = map.get("body");
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            DitoExtUtilsKt.LJIIJ(cW(), REFRESH_BODY_EMPTY.LIZ, null, new LinkedHashMap(), null, null);
        }
        OV().LJLJL().setValue(new Pair<>(copyOnWriteArrayList, null));
    }

    public void BW(C1909670zgY requestBean) {
        RecyclerView recyclerView;
        StaggeredGridLayoutManager staggeredGridLayoutManager;
        Intrinsics.checkNotNullParameter(requestBean, "requestBean");
        RecyclerView recyclerView2 = this.l;
        RecyclerView.LayoutManager layoutManager = null;
        if (recyclerView2 != null) {
            layoutManager = recyclerView2.getLayoutManager();
        }
        if ((!(layoutManager instanceof StaggeredGridLayoutManager) || (staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager) == null || staggeredGridLayoutManager.getSpanCount() != requestBean.LIZJ) && (recyclerView = this.l) != null) {
            DitoLayoutManager ditoLayoutManager = new DitoLayoutManager(cW(), requestBean.LIZJ);
            ditoLayoutManager.setGapStrategy(0);
            recyclerView.setLayoutManager(ditoLayoutManager);
        }
    }

    public final void mW(C1906790zbu fmpData) {
        Intrinsics.checkNotNullParameter(fmpData, "fmpData");
        if (cW().g.LJJLIIIJILLIZJL().getValue() == null) {
            cW().g.LJJLIIIJILLIZJL().setValue(fmpData);
        }
    }

    public final void zW(Function0<Unit> function0) {
        if (!ZV().LJIILL) {
            function0.invoke();
            return;
        }
        Dito dito = Dito.LIZ;
        if (Dito.LIZJ().getOptimizeRootPostRunnable()) {
            cW().c.post(new RunnableC1911210zj2(function0));
            return;
        }
        FrameLayout frameLayoutGW = gW();
        if (frameLayoutGW == null) {
            return;
        }
        TimonTransmit.android_view_View_post(frameLayoutGW, new RunnableC1911210zj2(function0));
    }

    public void vW(LayoutTypology layoutTypology) {
        ViewGroup.LayoutParams layoutParams;
        CoordinatorLayout.LayoutParams layoutParams2;
        FrameLayout frameLayoutMV = MV();
        if (frameLayoutMV != null) {
            FrameLayout frameLayoutMV2 = MV();
            if (frameLayoutMV2 != null) {
                layoutParams = frameLayoutMV2.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if ((layoutParams instanceof CoordinatorLayout.LayoutParams) && (layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams) != null) {
                layoutParams2.setBehavior(null);
            } else {
                layoutParams2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayoutMV, layoutParams2);
        }
        this.f7655O = null;
        CoordinatorLayout coordinatorLayoutNV = NV();
        if (coordinatorLayoutNV != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(coordinatorLayoutNV, null);
        }
        this.f7657t = null;
        this.s = null;
        OV().LJJJJL().setValue(layoutTypology);
        hW();
        AbstractInteractBehavior<? extends View> abstractInteractBehaviorDW = dW();
        if (abstractInteractBehaviorDW != null) {
            abstractInteractBehaviorDW.LJFF(new C1910970zie(this));
        }
        FrameLayout frameLayoutMV3 = MV();
        if (frameLayoutMV3 != null) {
            frameLayoutMV3.requestLayout();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        DitoViewModel ditoViewModelCW = cW();
        DitoUIUtils ditoUIUtils = DitoUIUtils.INSTANCE;
        DitoViewModel ditoViewModelCW2 = cW();
        if (DitoUIUtils.LIZIZ == -1) {
            ditoUIUtils.getClass();
            DitoUIUtils.LJII(ditoViewModelCW2);
        } else {
            ditoUIUtils.getClass();
        }
        ditoViewModelCW.getClass();
        initDataCenter();
        C979510bUI c979510bUI = (C979510bUI) ViewModelProviders.of(requireActivity()).get(C979510bUI.class);
        DitoViewModel ditoViewModel = cW();
        c979510bUI.getClass();
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        c979510bUI.a.put(this, ditoViewModel);
        cW().f7658m.LIZIZ(fW());
        this.k = new C2220671Bp0(context);
        UV().setOrientation(1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(UV(), new ViewGroup.LayoutParams(-1, -2));
        this.j = new C2220671Bp0(context);
        WV().setOrientation(1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(WV(), new ViewGroup.LayoutParams(-1, -2));
        DitoExtUtilsKt.LJIJJ(OV(), OV().LJJJLZIJ(), null);
    }

    public String tW(String recoveryH5Url) {
        Map<String, Object> map;
        Intrinsics.checkNotNullParameter(recoveryH5Url, "recoveryH5Url");
        try {
            Uri uri = Uri.parse(recoveryH5Url);
            Uri uri2 = Uri.parse(uri.getQueryParameter("url"));
            Uri.Builder builderBuildUpon = uri.buildUpon();
            Uri.Builder builderBuildUpon2 = uri2.buildUpon();
            C1908480zed value = cW().g.LJJZZIII().getValue();
            if (value != null && (map = value.LIZIZ) != null) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    builderBuildUpon2.appendQueryParameter(entry.getKey(), entry.getValue().toString());
                }
            }
            builderBuildUpon.clearQuery();
            builderBuildUpon.appendQueryParameter("url", builderBuildUpon2.toString());
            String string = builderBuildUpon.toString();
            Intrinsics.checkNotNull(string);
            return string;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.dit.co.dit19", "set3dow2h5ur", "java/lang/Throwable", ProfileManager.VERSION);
            C1916670zrq c1916670zrq = C1916670zrq.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("failed to setup h5 url ");
            sb.append(th);
            c1916670zrq.e("DynamicFragment", StringBuilderCache.release(sb));
            DitoViewModel ditoViewModelCW = cW();
            ILLEGAL_ARGUMENT_EXCEPTION illegal_argument_exception = ILLEGAL_ARGUMENT_EXCEPTION.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("failed to setup h5 url ");
            sb2.append(th);
            DitoExtUtilsKt.LJIIJ(ditoViewModelCW, illegal_argument_exception, StringBuilderCache.release(sb2), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("url", recoveryH5Url)), th, null);
            return recoveryH5Url;
        }
    }

    public final void xV(Map<String, C1910320zhb> map) {
        boolean zBooleanValue;
        C1910320zhb c1910320zhb;
        DitoNode ditoNode;
        ViewGroup viewGroup;
        C1910320zhb c1910320zhb2;
        DitoNode ditoNode2;
        Boolean boolValueOf;
        if (UV().getParent() != null && map == null) {
            return;
        }
        if (map != null && (c1910320zhb2 = map.get("footer")) != null && (ditoNode2 = c1910320zhb2.LIZ) != null && (boolValueOf = Boolean.valueOf(ditoNode2.isFloat())) != null) {
            zBooleanValue = boolValueOf.booleanValue();
        } else {
            zBooleanValue = ZV().LJIJ.LJFF;
        }
        ViewParent parent = UV().getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, UV());
        }
        if (ZV().LJIJ.LJII || ((c1910320zhb = (C1910320zhb) ((LinkedHashMap) cW().q).get("footer")) != null && (ditoNode = c1910320zhb.LIZ) != null && ditoNode.isComponentStickNode())) {
            DitoUIUtils ditoUIUtils = DitoUIUtils.INSTANCE;
            FrameLayout frameLayoutGW = gW();
            ditoUIUtils.getClass();
            ViewGroup viewGroupLIZLLL = DitoUIUtils.LIZLLL(frameLayoutGW);
            if (viewGroupLIZLLL != null) {
                viewGroupLIZLLL.addView(UV());
            }
            if (!zBooleanValue) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(UV().getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0zin
                    public int a;

                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        ViewGroup.LayoutParams layoutParams;
                        if (this.b.UV().getHeight() == this.a) {
                            return;
                        }
                        this.b.getClass();
                        this.a = this.b.UV().getHeight();
                        FrameLayout frameLayoutVV = this.b.VV();
                        if (frameLayoutVV != null && (layoutParams = frameLayoutVV.getLayoutParams()) != null) {
                            layoutParams.height = this.a;
                        }
                        FrameLayout frameLayoutVV2 = this.b.VV();
                        if (frameLayoutVV2 != null) {
                            frameLayoutVV2.requestLayout();
                        }
                    }
                });
            }
        } else if (zBooleanValue) {
            FrameLayout frameLayoutRV = RV();
            if (frameLayoutRV != null) {
                frameLayoutRV.addView(UV());
            }
        } else {
            FrameLayout frameLayoutVV = VV();
            if (frameLayoutVV != null) {
                frameLayoutVV.addView(UV());
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(UV(), new FrameLayout.LayoutParams(-1, -2, 80));
    }

    public final void zV(Map<String, C1910320zhb> map) {
        boolean zBooleanValue;
        C1910320zhb c1910320zhb;
        DitoNode ditoNode;
        ViewGroup viewGroup;
        C1910320zhb c1910320zhb2;
        DitoNode ditoNode2;
        Boolean boolValueOf;
        if (WV().getParent() != null && map == null) {
            return;
        }
        if (map != null && (c1910320zhb2 = map.get("header")) != null && (ditoNode2 = c1910320zhb2.LIZ) != null && (boolValueOf = Boolean.valueOf(ditoNode2.isFloat())) != null) {
            zBooleanValue = boolValueOf.booleanValue();
        } else {
            zBooleanValue = ZV().LJIJ.LJI;
        }
        ViewParent parent = WV().getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, WV());
        }
        if (ZV().LJIJ.LJIIIIZZ || ((c1910320zhb = (C1910320zhb) ((LinkedHashMap) cW().q).get("header")) != null && (ditoNode = c1910320zhb.LIZ) != null && ditoNode.isComponentStickNode())) {
            DitoUIUtils ditoUIUtils = DitoUIUtils.INSTANCE;
            FrameLayout frameLayoutGW = gW();
            ditoUIUtils.getClass();
            ViewGroup viewGroupLIZLLL = DitoUIUtils.LIZLLL(frameLayoutGW);
            if (viewGroupLIZLLL != null) {
                viewGroupLIZLLL.addView(WV());
            }
            if (!zBooleanValue) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(WV().getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0zil
                    public int a;

                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        ViewGroup.LayoutParams layoutParams;
                        if (this.b.WV().getHeight() == this.a) {
                            return;
                        }
                        DitoFragment ditoFragment = this.b;
                        ditoFragment.h = false;
                        this.a = ditoFragment.WV().getHeight();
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
            } else {
                this.h = true;
            }
        } else if (zBooleanValue) {
            this.h = true;
            FrameLayout frameLayoutRV = RV();
            if (frameLayoutRV != null) {
                frameLayoutRV.addView(WV());
            }
        } else {
            this.h = false;
            FrameLayout frameLayoutXV = XV();
            if (frameLayoutXV != null) {
                frameLayoutXV.addView(WV());
            }
        }
        WV().addOnLayoutChangeListener((View.OnLayoutChangeListener) this.H.getValue());
    }

    public void BV(C1909670zgY requestBean) {
        Intrinsics.checkNotNullParameter(requestBean, "requestBean");
        OV().LJJ().setValue(new C1908960zfP(requestBean.LIZIZ));
        Map<String, CopyOnWriteArrayList<BaseDitoModel<?>>> map = cW().r;
        Map<String, C1910320zhb> map2 = cW().q;
        Map<String, List<String>> mapLIZIZ = cW().LIZIZ();
        DitoUIUtils ditoUIUtils = DitoUIUtils.INSTANCE;
        C2220671Bp0 c2220671Bp0WV = WV();
        LinkedHashMap linkedHashMap = (LinkedHashMap) map2;
        C1910320zhb c1910320zhb = (C1910320zhb) linkedHashMap.get("header");
        DitoViewModel ditoViewModelCW = cW();
        ALambdaS921S0100000_37 aLambdaS921S0100000_37 = new ALambdaS921S0100000_37(this, 100);
        ditoUIUtils.getClass();
        DitoUIUtils.LIZIZ(c2220671Bp0WV, c1910320zhb, mapLIZIZ, ditoViewModelCW, aLambdaS921S0100000_37);
        DitoUIUtils.LIZIZ(UV(), (C1910320zhb) linkedHashMap.get("footer"), mapLIZIZ, cW(), new ALambdaS921S0100000_37(this, 101));
        DitoUIUtils.LIZIZ(SV(), (C1910320zhb) linkedHashMap.get("background"), mapLIZIZ, cW(), new ALambdaS921S0100000_37(this, 102));
        DitoUIUtils.LIZIZ(YV(), (C1910320zhb) linkedHashMap.get("body"), mapLIZIZ, cW(), new ALambdaS921S0100000_37(this, 103));
        zV(linkedHashMap);
        xV(linkedHashMap);
        BW(requestBean);
        LoadingOrderStrategy loadingOrderStrategyLW = lW();
        if (loadingOrderStrategyLW == null) {
            loadingOrderStrategyLW = LoadingOrderStrategy.BODYLAST;
        }
        LoadingOrderStrategy loadingOrderStrategy = LoadingOrderStrategy.FOOTERBODYFIRST;
        if (loadingOrderStrategyLW == loadingOrderStrategy) {
            AW(map);
        }
        if (loadingOrderStrategyLW == LoadingOrderStrategy.BODYFIRST || loadingOrderStrategyLW == loadingOrderStrategy) {
            yW(map);
        }
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) map;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) linkedHashMap2.get("header");
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            DitoExtUtilsKt.LJIIJ(cW(), REFRESH_HEADER_EMPTY.LIZ, null, new LinkedHashMap(), null, null);
        }
        OV().LJLLL().setValue(copyOnWriteArrayList);
        CopyOnWriteArrayList copyOnWriteArrayList2 = (CopyOnWriteArrayList) linkedHashMap2.get("float");
        OV().LJLL().setValue(copyOnWriteArrayList2);
        if (copyOnWriteArrayList2 == null || copyOnWriteArrayList2.isEmpty()) {
            DitoExtUtilsKt.LJIIJ(cW(), REFRESH_FLOAT_EMPTY.LIZ, null, new LinkedHashMap(), null, null);
        }
        if (loadingOrderStrategyLW != loadingOrderStrategy) {
            AW(linkedHashMap2);
        }
        CopyOnWriteArrayList copyOnWriteArrayList3 = (CopyOnWriteArrayList) linkedHashMap2.get("background");
        if (copyOnWriteArrayList3 == null || copyOnWriteArrayList3.isEmpty()) {
            DitoExtUtilsKt.LJIIJ(cW(), REFRESH_BACKGROUND_EMPTY.LIZ, null, new LinkedHashMap(), null, null);
        }
        OV().LJLJJL().setValue(copyOnWriteArrayList3);
        if (loadingOrderStrategyLW == LoadingOrderStrategy.BODYLAST) {
            yW(linkedHashMap2);
        }
        OV().LJJ().setValue(new C1908960zfP(false, requestBean.LIZIZ));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void CV(C1909670zgY requestBean) {
        Intrinsics.checkNotNullParameter(requestBean, "requestBean");
        OV().LJJI().setValue(new C1908960zfP(true, requestBean.LIZIZ));
        List<BaseDitoModel<?>> arrayList = (CopyOnWriteArrayList) ((LinkedHashMap) cW().r).get("body");
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        JV().LLLLIL(arrayList);
        OV().LJLJLLL().setValue(arrayList);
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
                            ditoUpdateData.LIZ(JV(), cW());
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
            OV().LJLLL().setValue(OV().LJLLL().getValue());
        }
        if (z2) {
            OV().LJLLILLLL().setValue(OV().LJLLILLLL().getValue());
        }
        if (z3) {
            OV().LJLL().setValue(OV().LJLL().getValue());
        }
        if (z4) {
            OV().LJLJJL().setValue(OV().LJLJJL().getValue());
        }
        OV().LJJI().setValue(new C1908960zfP(false, requestBean.LIZIZ));
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        OV().LJJIJIL().setValue(new C1908960zfP());
        initView();
        kW();
        AV();
        OV().LJJIJIL().setValue(new C1908960zfP(null, null, false));
        sW();
        OV().LJJLJ().observe(this, new C856003Fz(new ALambdaS921S0100000_37(this, 130)));
        DitoExtUtilsKt.LJIJJ(OV(), OV().LJJLIIJ(), bundle);
    }

    public final void pW(RecyclerView recyclerView, int i) {
        if (i == 0) {
            Dito dito = Dito.LIZ;
            if (Dito.LIZJ().getEnableFixResetTotalScrollY() && Intrinsics.areEqual(recyclerView, this.l) && !recyclerView.canScrollVertically(-1)) {
                this.Q = 0;
            }
            OV().LJZI().setValue(OV().LJZI().getValue());
        }
        OV().LJJJJLL().setValue(Integer.valueOf(i));
    }

    public final void uW(long j, Function0<Unit> function0) {
        if ((this.q != -1 && System.currentTimeMillis() - this.q > PageSessionHandleDelay.DEFAULT) || !IV()) {
            return;
        }
        Disposable disposableSubscribe = Observable.interval(j, 500L, TimeUnit.MILLISECONDS).take(6L).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS921S0100000_37(function0, (Function0<Unit>) 131), 25), new AConsumerS124S0100000_37((Function1) AFLambdaS356S0000000_4.get$arr$(142), 25));
        List<Disposable> list = this.r;
        Intrinsics.checkNotNull(disposableSubscribe);
        ((ArrayList) list).add(disposableSubscribe);
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0185  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void rW(int r14, int r15) {
        /*
            Method dump skipped, instructions count: 392
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.dito.core.DitoFragment.rW(int, int):void");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        getLifecycle().addObserver(cW());
        OV().LJJIIJ().setValue(new C1908960zfP());
        this.c = vV();
        OV().LJJIII().setValue(ZV());
        uV(ZV());
        cW().LJIILLIIL(ZV());
        OV().LJJIIJ().setValue(new C1908960zfP(null, null, false));
        OV().LJJII().setValue(new C1908960zfP());
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, KV(), viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.f91);
        if (recyclerView == null) {
            ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._44w_res_0x7f0ac987);
            if (EW()) {
                C1916670zrq.LIZ.i("Dito", "useBodyRecycleViewV2");
                viewStub.setLayoutResource(R.layout.__res_0x7f0d0bcd);
            } else {
                viewStub.setLayoutResource(R.layout.__res_0x7f0d0bcb);
                C1916670zrq.LIZ.i("Dito", "useBodyRecycleViewV1");
            }
            recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewStub.inflate(), R.id.f91);
        }
        this.l = recyclerView;
        getContext();
        OV().LJJII().setValue(new C1908960zfP(null, null, false));
        DitoExtUtilsKt.LJIJJ(OV(), OV().LJJL(), bundle);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void wW(C1911490zjU c1911490zjU, long j, Function4<? super RecyclerView, ? super C1911490zjU, ? super Integer, ? super Function1<? super Long, Unit>, Unit> function4) {
        C1916670zrq.LIZ.i("Dito", "tryTopModel");
        wV();
        RecyclerView recyclerView = this.l;
        int iIndexOf = c1911490zjU.LJ;
        if (iIndexOf == -1) {
            iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends BaseDitoModel<?>>) JV().c, c1911490zjU.LIZ);
        }
        if (recyclerView != null && iIndexOf != -1) {
            function4.invoke(recyclerView, c1911490zjU, Integer.valueOf(iIndexOf), new ALambdaS18S0401000_37(this, (DitoFragment) function4, (Function4<? super RecyclerView, ? super C1911490zjU, ? super Integer, ? super Function1<? super Long, Unit>, Unit>) recyclerView, (RecyclerView) c1911490zjU, (C1911490zjU) iIndexOf, 0));
            return;
        }
        if (j <= 0) {
            return;
        }
        ALambdaS39S0300100_37 aLambdaS39S0300100_37 = new ALambdaS39S0300100_37(this, (DitoFragment) c1911490zjU, (C1911490zjU) j, (long) function4, (Function4<? super RecyclerView, ? super C1911490zjU, ? super Integer, ? super Function1<? super Long, Unit>, Unit>) 1);
        if ((this.q != -1 && System.currentTimeMillis() - this.q > PageSessionHandleDelay.DEFAULT) || !IV()) {
            return;
        }
        Disposable disposableSubscribe = Observable.timer(500L, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS888S0100000_4(aLambdaS39S0300100_37, (Function0<Unit>) 92), 25), new AConsumerS124S0100000_37((Function1) AFLambdaS356S0000000_4.get$arr$(143), 25));
        List<Disposable> list = this.r;
        Intrinsics.checkNotNull(disposableSubscribe);
        ((ArrayList) list).add(disposableSubscribe);
    }
}
