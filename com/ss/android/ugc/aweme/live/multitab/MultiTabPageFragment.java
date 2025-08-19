package com.ss.android.ugc.aweme.live.multitab;

import X.C04ZS;
import X.C0BFT;
import X.C0ZTI;
import X.C1621630sBy;
import X.C2284211EMe;
import X.C286000B2t;
import X.C302960BnP;
import X.C913410Zlg;
import X.C913420Zlh;
import X.C915890Zpg;
import X.C926750a7C;
import X.C926850a7M;
import X.C926870a7O;
import X.InterfaceC1387005Of;
import X.InterfaceC282640Avj;
import X.InterfaceC926770a7E;
import X.InterfaceC926790a7G;
import X.InterfaceC926890a7Q;
import Y.AObjectS160S0100000_22;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Outline;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.feed.tabviewmodel.LiveInnerMultiTabConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.live.multitab.MultiTabAbnormalView;
import com.ss.android.ugc.aweme.live.multitab.MultiTabPageFragment;
import com.ss.android.ugc.aweme.live.multitab.preload.MultiTabPreloadView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class MultiTabPageFragment extends Fragment implements C0ZTI, SceneInterface {
    public final /* synthetic */ C913420Zlh c;
    public final int d;
    public int e;
    public View f;
    public C2284211EMe g;
    public boolean h;
    public FrameLayout j;
    public C926750a7C k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public MultiTabAbnormalView f11053m;
    public final float n;
    public final int o;
    public boolean p;
    public ValueAnimator q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final C926870a7O f11054t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;

    @Override // X.C0ZTI
    public final Map<String, Object> getLogInfo() {
        return this.c.getLogInfo();
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/live/multitab/MultiTabPageFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MultiTabPageFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
    }

    public MultiTabPageFragment() {
        this(0);
    }

    public final C04ZS xV() {
        return (C04ZS) this.r.getValue();
    }

    public final void FV() throws JSONException {
        C926750a7C c926750a7C;
        InterfaceC926770a7E interfaceC926770a7E;
        C913410Zlg.LIZ(this, "MultiTabPageFragment", "startPreLoad", "");
        LiveInnerMultiTabConfig.LJIIIIZZ.getClass();
        if (LiveInnerMultiTabConfig.Companion.LIZIZ().LJ() == 1 && (c926750a7C = this.k) != null && c926750a7C.LIZ() && (interfaceC926770a7E = c926750a7C.o) != null) {
            interfaceC926770a7E.LIZLLL(new ALambdaS906S0100000_22(c926750a7C, 605));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() throws JSONException {
        C926850a7M c926850a7MLIZ;
        C0BFT c0bft;
        super.onDestroy();
        C926750a7C c926750a7C = this.k;
        if (c926750a7C != null) {
            c926750a7C.j = null;
            c926750a7C.i = null;
            c926750a7C.e.LJ();
            C2284211EMe c2284211EMe = c926750a7C.g;
            if (c2284211EMe != null && (c926850a7MLIZ = C302960BnP.LIZ()) != null && (c0bft = c926850a7MLIZ.i) != null) {
                InterfaceC926770a7E interfaceC926770a7E = (InterfaceC926770a7E) ((LinkedHashMap) c0bft.LIZ).get(Integer.valueOf(c2284211EMe.LJIILIIL()));
                if (interfaceC926770a7E != null) {
                    interfaceC926770a7E.LJ(null);
                }
            }
        }
    }

    public final void onPageSelected() {
        if (!isDetached() && getFragmentManager() != null) {
            this.h = true;
            C926750a7C c926750a7C = this.k;
            if (c926750a7C != null) {
                c926750a7C.a = true;
                if (!c926750a7C.l) {
                    MultiTabPreloadView multiTabPreloadView = c926750a7C.e;
                    if (multiTabPreloadView.c.getVisibility() != 0) {
                        multiTabPreloadView.e.setVisibility(0);
                    }
                }
            }
            if (Intrinsics.areEqual(xV().a.getValue(), Boolean.TRUE)) {
                AV(true);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws JSONException, NoSuchMethodException, SecurityException {
        super.onResume();
        C913410Zlg.LIZ(this, "MultiTabPageFragment", "onResume", "");
        final C926750a7C c926750a7C = this.k;
        if (c926750a7C != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hasStartRoom(");
            sb.append(c926750a7C.l);
            sb.append(')');
            C913410Zlg.LIZ(c926750a7C, "LiveRoomWrapperView", "onResume", StringBuilderCache.release(sb));
            c926750a7C.f2722m = false;
            if (!c926750a7C.l) {
                TimonTransmit.android_view_View_post(c926750a7C, new Runnable() { // from class: X.0a7F
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        c926750a7C.LIZJ();
                        c926750a7C.e.LJ();
                    }
                });
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() throws JSONException {
        super.onStart();
        if (!xV().j && C286000B2t.LIZIZ(this.g)) {
            xV().j = true;
            C913410Zlg.LIZ(this, "MultiTabPageFragment", "onStart", "first enter onStartRoom");
            C926750a7C c926750a7C = this.k;
            if (c926750a7C != null) {
                c926750a7C.LIZJ();
            }
        }
    }

    public final boolean uV() {
        Boolean bool;
        InterfaceC282640Avj realAction;
        MultiTabAbnormalView multiTabAbnormalView = this.f11053m;
        if (multiTabAbnormalView != null && ViewExtensionsKt.isVisibile(multiTabAbnormalView)) {
            return true;
        }
        C926750a7C c926750a7C = this.k;
        if (c926750a7C == null) {
            return false;
        }
        InterfaceC282640Avj interfaceC282640Avj = c926750a7C.i;
        if (interfaceC282640Avj != null && (realAction = interfaceC282640Avj.getRealAction()) != null && realAction.getCurrentPosition() == 0) {
            bool = Boolean.TRUE;
        } else {
            bool = Boolean.FALSE;
        }
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws JSONException, NoSuchMethodException, SecurityException {
        super.onPause();
        C913410Zlg.LIZ(this, "MultiTabPageFragment", "onPause", "");
        final C926750a7C c926750a7C = this.k;
        if (c926750a7C != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isPageSelected(");
            sb.append(c926750a7C.a);
            sb.append(')');
            C913410Zlg.LIZ(c926750a7C, "LiveRoomWrapperView", "onResume", StringBuilderCache.release(sb));
            c926750a7C.f2722m = true;
            if (!c926750a7C.a) {
                if (c926750a7C.n) {
                    TimonTransmit.android_view_View_post(c926750a7C, new Runnable() { // from class: X.0a7P
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws JSONException {
                            c926750a7C.LIZLLL();
                        }
                    });
                } else {
                    c926750a7C.LIZLLL();
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final void setInitialSavedState(Fragment.SavedState savedState) {
        super.setInitialSavedState(null);
    }

    public final void AV(boolean z) {
        if (z == this.p) {
            return;
        }
        this.p = z;
        if (z) {
            FrameLayout frameLayout = this.j;
            if (frameLayout != null) {
                frameLayout.setOutlineProvider(new ViewOutlineProvider() { // from class: X.0XfX
                    @Override // android.view.ViewOutlineProvider
                    public final void getOutline(View view, Outline outline) {
                        int width;
                        int height;
                        if (view != null) {
                            width = view.getWidth();
                            height = view.getHeight();
                        } else {
                            width = 0;
                            height = 0;
                        }
                        Rect rect = new Rect(0, 0, width, height);
                        if (outline != null) {
                            outline.setRoundRect(rect, this.LIZ.o);
                        }
                    }
                });
            }
            FrameLayout frameLayout2 = this.j;
            if (frameLayout2 != null) {
                frameLayout2.setClipToOutline(true);
                return;
            }
            return;
        }
        FrameLayout frameLayout3 = this.j;
        if (frameLayout3 != null) {
            frameLayout3.setOutlineProvider(null);
        }
        FrameLayout frameLayout4 = this.j;
        if (frameLayout4 == null) {
            return;
        }
        frameLayout4.setClipToOutline(false);
    }

    public final void requestDisallowInterceptTouchEvent(boolean z) {
        Unit unit;
        ViewGroup viewGroupLIZJ;
        try {
            C926750a7C c926750a7C = this.k;
            if (c926750a7C != null && (viewGroupLIZJ = C915890Zpg.LIZJ(c926750a7C)) != null) {
                viewGroupLIZJ.requestDisallowInterceptTouchEvent(z);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.mul.mul134", "redis15inttoe", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.0a7O] */
    public MultiTabPageFragment(int i) {
        float fLIZJ;
        this.c = C913410Zlg.LIZJ(i);
        this.d = i;
        if (C302960BnP.LIZ() != null) {
            fLIZJ = C926850a7M.Zk1();
        } else {
            fLIZJ = C1621630sBy.LIZJ(60.0f);
        }
        this.n = fLIZJ;
        this.o = C1621630sBy.LIZJ(6.0f);
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 487));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 762));
        this.f11054t = new InterfaceC1387005Of() { // from class: X.0a7O
            @Override // X.InterfaceC1387005Of
            public final void reloadData() throws JSONException {
                C913410Zlg.LIZ(this, "MultiTabPageFragment", "reloadData", "");
                C926750a7C c926750a7C = this.LIZ.k;
                if (c926750a7C != null) {
                    c926750a7C.LIZJ();
                }
            }
        };
        this.u = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(936));
        this.v = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(937));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 761));
    }

    public final void EV(boolean z) throws JSONException {
        View view;
        View view2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isShow(");
        sb.append(z);
        sb.append(')');
        C913410Zlg.LIZ(this, "MultiTabPageFragment", "showSlideGuideView", StringBuilderCache.release(sb));
        if (!this.h) {
            return;
        }
        if (z) {
            View view3 = this.l;
            if (view3 != null && !ViewExtensionsKt.isVisibile(view3) && (view2 = this.l) != null) {
                wV(this, view2, true);
                return;
            }
            return;
        }
        View view4 = this.l;
        if (view4 == null || !ViewExtensionsKt.isVisibile(view4) || (view = this.l) == null) {
            return;
        }
        wV(this, view, false);
    }

    public final void zV(boolean z) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isExpand(");
        sb.append(z);
        sb.append(')');
        C913410Zlg.LIZ(this, "MultiTabPageFragment", "onStopDragging", StringBuilderCache.release(sb));
        C926750a7C c926750a7C = this.k;
        if (c926750a7C != null && !z) {
            c926750a7C.e.LJ();
        }
        if (!z && !Intrinsics.areEqual(xV().a.getValue(), Boolean.TRUE)) {
            AV(false);
        } else {
            AV(true);
        }
        if (z) {
            if (!Intrinsics.areEqual(xV().a.getValue(), Boolean.TRUE)) {
                GV(true, false, null);
            }
        } else {
            if (Intrinsics.areEqual(xV().a.getValue(), Boolean.TRUE)) {
                return;
            }
            GV(false, false, null);
        }
    }

    public final void BV(boolean z, C926870a7O c926870a7O) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isShow(");
        sb.append(z);
        sb.append(')');
        C913410Zlg.LIZ(this, "MultiTabPageFragment", "showLoginView", StringBuilderCache.release(sb));
        if (z) {
            MultiTabAbnormalView multiTabAbnormalView = this.f11053m;
            if (multiTabAbnormalView != null && !ViewExtensionsKt.isVisibile(multiTabAbnormalView)) {
                MultiTabAbnormalView multiTabAbnormalView2 = this.f11053m;
                if (multiTabAbnormalView2 != null) {
                    multiTabAbnormalView2.LIZ(MultiTabAbnormalView.Abnormal.NOT_LOGIN);
                }
                MultiTabAbnormalView multiTabAbnormalView3 = this.f11053m;
                if (multiTabAbnormalView3 != null) {
                    C915890Zpg.LJFF(multiTabAbnormalView3);
                }
                MultiTabAbnormalView multiTabAbnormalView4 = this.f11053m;
                if (multiTabAbnormalView4 != null) {
                    multiTabAbnormalView4.setCallback(c926870a7O);
                    return;
                }
                return;
            }
            return;
        }
        MultiTabAbnormalView multiTabAbnormalView5 = this.f11053m;
        if (multiTabAbnormalView5 == null || !ViewExtensionsKt.isVisibile(multiTabAbnormalView5)) {
            return;
        }
        MultiTabAbnormalView multiTabAbnormalView6 = this.f11053m;
        if (multiTabAbnormalView6 != null) {
            C915890Zpg.LIZLLL(multiTabAbnormalView6);
        }
        MultiTabAbnormalView multiTabAbnormalView7 = this.f11053m;
        if (multiTabAbnormalView7 == null) {
            return;
        }
        multiTabAbnormalView7.setCallback(null);
    }

    public final void CV(boolean z, C926870a7O c926870a7O) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isShow(");
        sb.append(z);
        sb.append(')');
        C913410Zlg.LIZ(this, "MultiTabPageFragment", "showNetworkErrorView", StringBuilderCache.release(sb));
        if (z) {
            MultiTabAbnormalView multiTabAbnormalView = this.f11053m;
            if (multiTabAbnormalView != null && !ViewExtensionsKt.isVisibile(multiTabAbnormalView)) {
                MultiTabAbnormalView multiTabAbnormalView2 = this.f11053m;
                if (multiTabAbnormalView2 != null) {
                    multiTabAbnormalView2.LIZ(MultiTabAbnormalView.Abnormal.NETWORK_ERROR);
                }
                MultiTabAbnormalView multiTabAbnormalView3 = this.f11053m;
                if (multiTabAbnormalView3 != null) {
                    C915890Zpg.LJFF(multiTabAbnormalView3);
                }
                MultiTabAbnormalView multiTabAbnormalView4 = this.f11053m;
                if (multiTabAbnormalView4 != null) {
                    multiTabAbnormalView4.setCallback(c926870a7O);
                    return;
                }
                return;
            }
            return;
        }
        MultiTabAbnormalView multiTabAbnormalView5 = this.f11053m;
        if (multiTabAbnormalView5 == null || !ViewExtensionsKt.isVisibile(multiTabAbnormalView5)) {
            return;
        }
        MultiTabAbnormalView multiTabAbnormalView6 = this.f11053m;
        if (multiTabAbnormalView6 != null) {
            C915890Zpg.LIZLLL(multiTabAbnormalView6);
        }
        MultiTabAbnormalView multiTabAbnormalView7 = this.f11053m;
        if (multiTabAbnormalView7 == null) {
            return;
        }
        multiTabAbnormalView7.setCallback(null);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws JSONException {
        C926750a7C c926750a7C;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C2284211EMe c2284211EMe = this.g;
        if (c2284211EMe != null && c2284211EMe.LJIILLIIL() && !AccountProxyService.userService().isLogin()) {
            BV(true, this.f11054t);
        }
        C2284211EMe c2284211EMe2 = this.g;
        if (c2284211EMe2 != null && c2284211EMe2.LJIILLIIL()) {
            xV().b.observe(getViewLifecycleOwner(), new AObjectS160S0100000_22(this, 243));
        }
        xV().a.observe(getViewLifecycleOwner(), new AObjectS160S0100000_22(this, 244));
        if (C286000B2t.LIZIZ(this.g) && !xV().j && this.v.getValue() != LiveMode.AUDIO) {
            xV().g.observe(getViewLifecycleOwner(), new AObjectS160S0100000_22(this, 245));
            return;
        }
        Context context = getContext();
        if (context == null || (c926750a7C = this.k) == null) {
            return;
        }
        c926750a7C.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0611f1));
    }

    public static void wV(MultiTabPageFragment multiTabPageFragment, final View view, boolean z) {
        AnimatorListenerAdapter animatorListenerAdapter;
        multiTabPageFragment.getClass();
        float f = 1.0f;
        if (z) {
            view.setAlpha(0.0f);
            animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: X.0ZqC
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    C915890Zpg.LJFF(view);
                }
            };
        } else {
            view.setAlpha(1.0f);
            animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: X.0ZqD
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    C915890Zpg.LIZLLL(view);
                }
            };
            f = 0.0f;
        }
        view.animate().alpha(f).setListener(animatorListenerAdapter).setDuration(200L).start();
    }

    public final void GV(final boolean z, boolean z2, Long l) throws JSONException {
        Boolean boolValueOf;
        View view;
        float translationY;
        long jAbs;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isExpand(");
        sb.append(z);
        sb.append("), isWhole(");
        sb.append(z2);
        sb.append("), duration(");
        sb.append(l);
        sb.append("), isRunning(");
        ValueAnimator valueAnimator = this.q;
        if (valueAnimator != null) {
            boolValueOf = Boolean.valueOf(valueAnimator.isRunning());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(')');
        C913410Zlg.LIZ(this, "MultiTabPageFragment", "startTabExpandOrCloseAnim", StringBuilderCache.release(sb));
        ValueAnimator valueAnimator2 = this.q;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            return;
        }
        if (z2) {
            view = this.f;
        } else {
            view = this.j;
        }
        float f = 0.0f;
        if (z) {
            if (view != null) {
                translationY = view.getTranslationY();
            } else {
                translationY = 0.0f;
            }
            f = this.n;
        } else if (view != null) {
            translationY = view.getTranslationY();
        } else {
            translationY = this.n;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(translationY, f);
        this.q = valueAnimatorOfFloat;
        if (valueAnimatorOfFloat != null) {
            valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        }
        ValueAnimator valueAnimator3 = this.q;
        if (valueAnimator3 != null) {
            if (l != null) {
                jAbs = l.longValue();
            } else {
                jAbs = (long) ((Math.abs(translationY - f) / this.n) * 300);
            }
            valueAnimator3.setDuration(jAbs);
        }
        ValueAnimator valueAnimator4 = this.q;
        if (valueAnimator4 != null) {
            valueAnimator4.addUpdateListener(new AUListenerS189S0100000_1(view, BuildConfig.VERSION_CODE));
        }
        ValueAnimator valueAnimator5 = this.q;
        if (valueAnimator5 != null) {
            TimonTransmit.android_animation_Animator_addListener(valueAnimator5, new AnimatorListenerAdapter() { // from class: X.0a7J
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) throws JSONException {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    C913410Zlg.LIZ(this, "MultiTabPageFragment", "startTabExpandOrCloseAnim", "startTabExpandOrCloseAnim--End");
                    if (z) {
                        MultiTabPageFragment multiTabPageFragment = this;
                        View view2 = multiTabPageFragment.f;
                        if (view2 != null) {
                            view2.setTranslationY(multiTabPageFragment.n);
                        }
                        FrameLayout frameLayout = this.j;
                        if (frameLayout != null) {
                            frameLayout.setTranslationY(0.0f);
                        }
                        this.xV().a.setValue(Boolean.TRUE);
                        return;
                    }
                    this.xV().a.setValue(Boolean.FALSE);
                }
            });
        }
        ValueAnimator valueAnimator6 = this.q;
        if (valueAnimator6 != null) {
            valueAnimator6.start();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        FrameLayout frameLayout;
        C926850a7M c926850a7MLIZ;
        C0BFT c0bft;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2276, viewGroup, false);
        InterfaceC926770a7E interfaceC926770a7E = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof FrameLayout) {
            frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        } else {
            frameLayout = null;
        }
        this.j = frameLayout;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        C2284211EMe c2284211EMe = this.g;
        InterfaceC926790a7G startCallback = (InterfaceC926790a7G) this.w.getValue();
        int i = this.d;
        Intrinsics.checkNotNullParameter(startCallback, "startCallback");
        C926750a7C c926750a7C = new C926750a7C(contextRequireContext, i);
        c926750a7C.k = childFragmentManager;
        c926750a7C.g = c2284211EMe;
        c926750a7C.h = startCallback;
        if (c2284211EMe != null && (c926850a7MLIZ = C302960BnP.LIZ()) != null && (c0bft = c926850a7MLIZ.i) != null) {
            InterfaceC926770a7E interfaceC926770a7E2 = (InterfaceC926770a7E) ((LinkedHashMap) c0bft.LIZ).get(Integer.valueOf(c2284211EMe.LJIILIIL()));
            if (interfaceC926770a7E2 != null) {
                interfaceC926770a7E2.LJ(new ALambdaS853S0100000_22(c926750a7C, 760));
                interfaceC926770a7E = interfaceC926770a7E2;
            }
        }
        c926750a7C.o = interfaceC926770a7E;
        this.k = c926750a7C;
        FrameLayout frameLayout2 = this.j;
        if (frameLayout2 != null) {
            frameLayout2.addView(c926750a7C, 0, new ViewGroup.LayoutParams(-1, -1));
        }
        C926750a7C c926750a7C2 = this.k;
        if (c926750a7C2 != null) {
            c926750a7C2.setTouchEventInterceptor((InterfaceC926890a7Q) this.s.getValue());
        }
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.yi__res_0x7f0aa041);
        this.f11053m = (MultiTabAbnormalView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.py);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    public static void vV(MultiTabPageFragment multiTabPageFragment, boolean z, Long l, boolean z2, int i) throws JSONException {
        boolean z3;
        boolean zBooleanValue;
        String str;
        if ((i & 2) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if ((i & 4) != 0) {
            l = null;
        }
        ?? r9 = z2;
        if ((i & 8) != 0) {
            r9 = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isExpand(");
        sb.append(z);
        sb.append("), isWhole(");
        sb.append(z3);
        sb.append("), duration(");
        sb.append(l);
        sb.append("), isAuto(");
        sb.append((boolean) r9);
        sb.append(')');
        C913410Zlg.LIZ(multiTabPageFragment, "MultiTabPageFragment", "expandOrCloseTab", StringBuilderCache.release(sb));
        Boolean value = multiTabPageFragment.xV().a.getValue();
        if (value != null) {
            zBooleanValue = value.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (z) {
            if (!zBooleanValue) {
                if (z3) {
                    str = "pull";
                } else {
                    str = "slide";
                }
                C926750a7C c926750a7C = multiTabPageFragment.k;
                if (c926750a7C != 0) {
                    c926750a7C.LIZIZ(r9, multiTabPageFragment.e, str);
                }
                multiTabPageFragment.GV(true, z3, l);
                return;
            }
            return;
        }
        if (!zBooleanValue) {
            return;
        }
        multiTabPageFragment.GV(false, z3, l);
    }
}
