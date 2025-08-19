package com.ss.android.ugc.aweme.feed.ui.comps;

import X.C03HC;
import X.C1317300kH7;
import X.C1655810t56;
import X.C1690660tzJ;
import X.C1861630yR4;
import X.C1D5H;
import X.C1IJ9;
import X.C1IJB;
import X.C2183751ARu;
import X.C788130Up6;
import X.InterfaceC1659530tB6;
import X.InterfaceC1861810yRM;
import X.InterfaceC2183761ARv;
import Y.AObjectS177S0100000_40;
import Y.AObjectS187S0100000_52;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.SkylightControlDebugExp;
import com.ss.android.ugc.aweme.feed.widget.skylight.AbsSkylightComponent;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.skylight.SkylightTopService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes49.dex */
public final class FamiliarCompSkylight extends AbsSkylightComponent {
    public View u;
    public final String v;
    public final String w;
    public final Lazy x;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJIIIZ() {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FamiliarCompSkylight";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.skylight.AbsSkylightComponent
    public final String LJJZ() {
        return this.v;
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.skylight.AbsSkylightComponent
    public final String LJL() {
        return this.w;
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.skylight.AbsSkylightComponent, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        this.u = null;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        C1IJ9 c1ij9 = this.j;
        if (c1ij9 != null) {
            c1ij9.onPause();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FamiliarCompSkylight(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.v = "homepage_left_airplane";
        this.w = "homepage_familiar";
        this.x = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS864S0100000_33(this, 438));
    }

    @Override // X.InterfaceC1861810yRM
    public final void hide(String from) {
        QArchLiveData<Boolean> qArchLiveData;
        Animator animatorLIZIZ;
        Intrinsics.checkNotNullParameter(from, "from");
        C1IJ9 c1ij9 = this.j;
        if (c1ij9 != null && (animatorLIZIZ = C1861630yR4.LIZIZ(c1ij9, from, null)) != null) {
            animatorLIZIZ.setDuration(200L);
            animatorLIZIZ.start();
        }
        C1655810t56 c1655810t56 = (C1655810t56) this.x.getValue();
        if (c1655810t56 != null && (qArchLiveData = c1655810t56.R) != null) {
            qArchLiveData.setValue(Boolean.FALSE);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        Fragment fragment;
        super.onCreate(bundle);
        String simpleName = null;
        if (((Boolean) SkylightControlDebugExp.LIZ.getValue()).booleanValue() && (fragment = getFragment()) != null && fragment.isAdded()) {
            C788130Up6.LIZ.getClass();
            C788130Up6.LIZ(InterfaceC1861810yRM.class, this, fragment);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate, fragment = ");
        Fragment fragment2 = getFragment();
        if (fragment2 != null) {
            simpleName = fragment2.getClass().getSimpleName();
        }
        sb.append(simpleName);
        StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Fragment fragment;
        Context context;
        C1IJ9 c1ij9;
        C1IJ9 c1ij92;
        C1IJ9 c1ij93;
        InterfaceC2183761ARv interfaceC2183761ARv;
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        C1IJ9 c1ij94 = this.j;
        if (c1ij94 != null) {
            c1ij94.onResume();
            return;
        }
        View view = this.u;
        if (view != null) {
            C1D5H c1d5h = C1D5H.LIZIZ;
            Context context2 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            Object objLJ = c1d5h.LJ(context2);
            InterfaceC2183761ARv interfaceC2183761ARv2 = null;
            if ((objLJ instanceof InterfaceC2183761ARv) && (interfaceC2183761ARv = (InterfaceC2183761ARv) objLJ) != null) {
                interfaceC2183761ARv.LJ(this);
                interfaceC2183761ARv2 = interfaceC2183761ARv;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.h__);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s73);
            if (this.j == null && (fragment = getFragment()) != null && (context = fragment.getContext()) != null) {
                SkylightTopService skylightTopService = SkylightTopService.INSTANCE;
                String str = this.w;
                C1IJB c1ijb = new C1IJB(this.v, context);
                c1ijb.LIZJ = c1d5h.LJFF();
                C1IJ9 c1ij9LIZ = skylightTopService.LIZ(str, new C2183751ARu(c1ijb.LIZ, c1ijb.LIZIZ, c1ijb.LIZJ, fragment));
                this.j = c1ij9LIZ;
                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ViewGroup) && c1ij9LIZ != null) {
                    c1ij9LIZ.LIZIZ((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null && (c1ij93 = this.j) != null) {
                    c1ij93.LJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                }
                if (interfaceC2183761ARv2 != null && (c1ij92 = this.j) != null) {
                    c1ij92.LJII(interfaceC2183761ARv2);
                }
                if (this.o == null) {
                    this.o = new AObjectS187S0100000_52(this, 12);
                }
                AObjectS187S0100000_52 aObjectS187S0100000_52 = this.o;
                if (aObjectS187S0100000_52 != null) {
                    Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
                    C03HC.LIZ().LIZIZ.observe(fragment, aObjectS187S0100000_52, false);
                }
                if (this.n == null) {
                    this.n = new AObjectS187S0100000_52(this, 13);
                }
                AObjectS187S0100000_52 aObjectS187S0100000_522 = this.n;
                if (aObjectS187S0100000_522 != null) {
                    Lazy<SplashPublicLifecycleVM> lazy2 = SplashPublicLifecycleVM.LJFF;
                    C03HC.LIZ().LIZJ.observe(fragment, aObjectS187S0100000_522, false);
                }
                if (this.f10198m == null) {
                    this.f10198m = new AObjectS187S0100000_52(this, 11);
                }
                AObjectS187S0100000_52 aObjectS187S0100000_523 = this.f10198m;
                if (aObjectS187S0100000_523 != null) {
                    C1317300kH7.LIZ.getClass();
                    C1317300kH7.LIZIZ.observe(fragment, aObjectS187S0100000_523);
                }
                if (this.p == null) {
                    this.p = new AObjectS177S0100000_40(this, 51);
                }
                AObjectS177S0100000_40 aObjectS177S0100000_40 = this.p;
                if (aObjectS177S0100000_40 != null && (c1ij9 = this.j) != null) {
                    c1ij9.LIZJ(fragment, aObjectS177S0100000_40);
                }
            }
            C1IJ9 c1ij95 = this.j;
            if (c1ij95 != null) {
                c1ij95.onResume();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        this.u = view;
    }

    @Override // X.InterfaceC1861810yRM
    public final void show(final String from, int i) {
        QArchLiveData<Boolean> qArchLiveData;
        Animator animatorLIZ;
        Intrinsics.checkNotNullParameter(from, "from");
        if (canShow()) {
            final C1IJ9 c1ij9 = this.j;
            if (c1ij9 != null) {
                if ((c1ij9.isShowing() && i <= 0) || (animatorLIZ = C1861630yR4.LIZ(c1ij9, 0, i)) == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("show failed: create anim failed, toHeight = ");
                    sb.append(i);
                    sb.append(", isShow = ");
                    sb.append(isShowing());
                    ALog.i("Familiar_Airplane", StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("create anim failed, toHeight = ");
                    sb2.append(i);
                    sb2.append(", isShow = ");
                    sb2.append(isShowing());
                    LJLIL(from, StringBuilderCache.release(sb2));
                } else {
                    TimonTransmit.android_animation_Animator_addListener(animatorLIZ, new AnimatorListenerAdapter() { // from class: X.1I7f
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            c1ij9.updateContentHeight(1);
                            c1ij9.show(from);
                        }
                    });
                    animatorLIZ.start();
                }
            }
            C1655810t56 c1655810t56 = (C1655810t56) this.x.getValue();
            if (c1655810t56 != null && (qArchLiveData = c1655810t56.R) != null) {
                qArchLiveData.setValue(Boolean.TRUE);
                return;
            }
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("show failed: ");
        sb3.append(this.k);
        ALog.i("Familiar_Airplane", StringBuilderCache.release(sb3));
        LJLIL(from, this.k);
        this.k = "";
    }
}
