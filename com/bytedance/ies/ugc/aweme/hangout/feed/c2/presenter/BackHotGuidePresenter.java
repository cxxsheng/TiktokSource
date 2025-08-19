package com.bytedance.ies.ugc.aweme.hangout.feed.c2.presenter;

import X.C02TX;
import X.C0ME3;
import X.C1001400c3b;
import X.C105Y;
import X.C1251604oJ;
import X.C1317804yz;
import X.C1317904z0;
import X.C14HE;
import X.C14L5;
import X.C14M0;
import X.C20292414Ln;
import X.C20293114Lu;
import X.C20293314Lw;
import X.C920003bv;
import X.C979103lS;
import Y.ACListenerS33S0200000_20;
import Y.AObjectS177S0100000_40;
import Y.AObserverS270S0100000_40;
import Y.ASListenerS28S0100000_40;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.hangout.feed.context.PageContext;
import com.bytedance.ies.ugc.aweme.hangout.feed.vm.PageHeaderVM;
import com.bytedance.ies.ugc.aweme.hangout.utils.HangoutUtilsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.ALambdaS63S0001000_4;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class BackHotGuidePresenter extends C14M0 {
    public final C0ME3 g;
    public final Lazy h;
    public final Lazy i;
    public final BaseDataFlowViewModel<Aweme, C02TX>.a j;
    public View k;
    public RecyclerView l;

    /* renamed from: m, reason: collision with root package name */
    public long f7680m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public AObjectS177S0100000_40 r;
    public ASListenerS28S0100000_40 s;

    /* renamed from: t, reason: collision with root package name */
    public AObjectS177S0100000_40 f7681t;
    public Disposable u;

    @Override // com.bytedance.ies.ugc.aweme.hangout.feed.fragment.presenter.BaseFragmentPresenter
    public final void LLJJL() {
        ((C1251604oJ) ViewModelProviders.of(getQContext().activity()).get(C1251604oJ.class)).a.observe(getFragment(), new AObserverS270S0100000_40(this, 0));
    }

    public final void LLL() {
        final View view = this.k;
        if (view == null || this.q) {
            return;
        }
        C105Y.LIZIZ(this, AFLambdaS338S0000000_40.get$arr$(54));
        this.q = true;
        Disposable disposable = this.u;
        if (disposable != null) {
            C105Y.LIZIZ(disposable, AFLambdaS338S0000000_40.get$arr$(59));
            disposable.dispose();
            this.u = null;
        }
        LLLI();
        LLLFFI(false, view, new Runnable() { // from class: X.14Mo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ViewExtensionsKt.makeGone(view);
            }
        });
    }

    public final void LLLFZ() {
        if (!this.n) {
            C105Y.LIZIZ(this, AFLambdaS338S0000000_40.get$arr$(57));
            return;
        }
        if (this.p) {
            return;
        }
        C105Y.LIZIZ(this, AFLambdaS305S0000000_9.get$arr$(34));
        this.p = true;
        LLLI();
        Observable<Long> observableTimer = Observable.timer(3L, TimeUnit.SECONDS);
        Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(...)");
        Disposable disposableLJIIIIZZ = CommonUtilsKt.LJIIIIZZ(CommonUtilsKt.LJIJ(observableTimer), new ALambdaS924S0100000_40(this, 13));
        this.u = disposableLJIIIIZZ;
        this.a.LIZ(disposableLJIIIIZZ);
    }

    public final void LLLI() {
        RecyclerView recyclerView;
        if (!this.o) {
            return;
        }
        C105Y.LIZIZ(this, AFLambdaS338S0000000_40.get$arr$(58));
        this.o = false;
        AObjectS177S0100000_40 aObjectS177S0100000_40 = this.f7681t;
        if (aObjectS177S0100000_40 != null) {
            C20293114Lu c20293114Lu = (C20293114Lu) this.h.getValue();
            c20293114Lu.getClass();
            c20293114Lu.e.removeObserver(aObjectS177S0100000_40);
        }
        AObjectS177S0100000_40 aObjectS177S0100000_402 = this.r;
        if (aObjectS177S0100000_402 != null) {
            PageHeaderVM pageHeaderVM = (PageHeaderVM) this.i.getValue();
            pageHeaderVM.getClass();
            pageHeaderVM.a.removeObserver(aObjectS177S0100000_402);
        }
        ASListenerS28S0100000_40 aSListenerS28S0100000_40 = this.s;
        if (aSListenerS28S0100000_40 != null && (recyclerView = this.l) != null) {
            recyclerView.removeOnScrollListener(aSListenerS28S0100000_40);
        }
    }

    public final void LLLFF() {
        ViewGroup viewGroup;
        if (this.k != null) {
            return;
        }
        View view = getView();
        if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from((Context) this.b.getValue()), R.layout.__res_0x7f0d150d, viewGroup, false);
            ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-2, -2);
            layoutParams.bottomToBottom = 0;
            layoutParams.startToStart = 0;
            layoutParams.endToEnd = 0;
            viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
                if (layoutParams2 != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                    int i = C14HE.LJIIL;
                    C14HE c14he = C920003bv.LIZ;
                    Context context = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext();
                    c14he.getClass();
                    marginLayoutParams.bottomMargin = C14HE.LJFF(context) + DuxUnitExtensionKt.dp2px(14);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, marginLayoutParams);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.bj8);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        C1317904z0 c1317904z0LIZ = C1317804yz.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                        Integer numValueOf = Integer.valueOf(R.color.BGReverse);
                        boolean z = this.e;
                        Integer numValueOf2 = Integer.valueOf(R.color.__res_0x7f0601d2);
                        if (z) {
                            numValueOf = numValueOf2;
                        }
                        c1317904z0LIZ.LIZ(numValueOf.intValue());
                        c1317904z0LIZ.LIZJ.setCornerRadius(DuxUnitExtensionKt.dp2px(24.0f));
                        c1317904z0LIZ.LIZJ();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS33S0200000_20(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 22));
                    }
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1q9_res_0x7f0ab476);
                    if (textView != null) {
                        textView.getPaint().setFakeBoldText(true);
                        textView.setText(textView.getContext().getString(R.string.__res_0x7f113859, C1001400c3b.LIZIZ));
                    }
                    LLLFFI(true, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, null);
                    this.f7680m = System.currentTimeMillis();
                    HangoutUtilsKt.LIZ().storeInt("guide_show_times", HangoutUtilsKt.LIZ().getInt("guide_show_times", 0) + 1);
                    HangoutUtilsKt.LIZ().storeLong("guide_last_time", System.currentTimeMillis());
                    this.o = true;
                    AObjectS177S0100000_40 aObjectS177S0100000_40 = new AObjectS177S0100000_40(this, 19);
                    ((C20293114Lu) this.h.getValue()).al1(getFragment(), aObjectS177S0100000_40);
                    this.f7681t = aObjectS177S0100000_40;
                    PageHeaderVM pageHeaderVM = (PageHeaderVM) this.i.getValue();
                    Fragment fragment = getFragment();
                    AObjectS177S0100000_40 aObjectS177S0100000_402 = new AObjectS177S0100000_40(this, 18);
                    this.r = aObjectS177S0100000_402;
                    pageHeaderVM.Yk1(fragment, aObjectS177S0100000_402);
                    RecyclerView recyclerView = (RecyclerView) LLJL(R.id.cyz);
                    this.l = recyclerView;
                    if (recyclerView != null) {
                        ASListenerS28S0100000_40 aSListenerS28S0100000_40 = new ASListenerS28S0100000_40(this, 2);
                        recyclerView.addOnScrollListener(aSListenerS28S0100000_40);
                        this.s = aSListenerS28S0100000_40;
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", this.f);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("hangout_return_icon_show", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.hangout.feed.c2.presenter.BackHotGuidePresenter", "com.bytedance.ies.ugc.aweme.hangout.feed.c2.presenter.BackHotGuidePresenter", "mobGuideShow", "()V", "0");
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BackHotGuidePresenter(PageContext pageContext, C0ME3 c2Context) {
        BaseDataFlowViewModel baseDataFlowViewModel;
        super(pageContext);
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        Intrinsics.checkNotNullParameter(c2Context, "c2Context");
        this.g = c2Context;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS871S0100000_40(this, 27));
        this.i = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS871S0100000_40(this, 26));
        Object objVl0 = c2Context.vl0();
        BaseDataFlowViewModel<T, K>.a aVar = (BaseDataFlowViewModel<T, K>.a) null;
        if ((objVl0 instanceof C20292414Ln) && (baseDataFlowViewModel = (BaseDataFlowViewModel) objVl0) != null) {
            aVar = baseDataFlowViewModel.f10126t;
        }
        this.j = aVar;
        this.f7680m = -1L;
    }

    @Override // X.C14M0
    public final boolean LLJZ(boolean z, C20293314Lw params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!z || !Intrinsics.areEqual("true", params.LIZIZ("back_hot_btn", ""))) {
            return false;
        }
        if (C14L5.LIZ.LIZJ(1, HangoutUtilsKt.LIZ().getLong("guide_last_time", 0L))) {
            int i = HangoutUtilsKt.LIZ().getInt("guide_show_times", 0);
            C105Y.LIZIZ(this, new ALambdaS63S0001000_4(i, 10));
            if (i >= 3) {
                return false;
            }
            return true;
        }
        C105Y.LIZIZ(this, AFLambdaS338S0000000_40.get$arr$(55));
        HangoutUtilsKt.LIZ().storeInt("guide_show_times", 0);
        return true;
    }

    @Override // X.C14M0
    public final void LLJZIJLIL(boolean z, C20293314Lw params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!z) {
            return;
        }
        C105Y.LIZIZ(this, AFLambdaS338S0000000_40.get$arr$(56));
        ((C20293114Lu) this.h.getValue()).bl1(getFragment(), new AObjectS177S0100000_40(this, 12));
        BaseDataFlowViewModel<Aweme, C02TX>.a aVar = this.j;
        if (aVar != null) {
            if (!CommonUtilsKt.LJIILL(BaseDataFlowViewModel.this.h.getValue()) && !CommonUtilsKt.LJIILL(BaseDataFlowViewModel.this.j.getValue()) && !CommonUtilsKt.LJIILL(BaseDataFlowViewModel.this.i.getValue())) {
                C979103lS.LIZ(BaseDataFlowViewModel.this.h, getFragment(), new AObjectS177S0100000_40(this, 15));
                C979103lS.LIZ(BaseDataFlowViewModel.this.j, getFragment(), new AObjectS177S0100000_40(this, 16));
                C979103lS.LIZ(BaseDataFlowViewModel.this.i, getFragment(), new AObjectS177S0100000_40(this, 17));
                return;
            }
            LLLFF();
        }
    }

    public static void LLLFFI(boolean z, View view, Runnable runnable) {
        float f;
        float f2 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
            f2 = 0.5f;
        }
        ViewPropertyAnimator viewPropertyAnimatorScaleY = view.animate().setDuration(350L).alpha(f).scaleX(f2).scaleY(f2);
        Intrinsics.checkNotNullExpressionValue(viewPropertyAnimatorScaleY, "scaleY(...)");
        if (runnable != null) {
            viewPropertyAnimatorScaleY.withEndAction(runnable);
        }
        viewPropertyAnimatorScaleY.start();
    }
}
