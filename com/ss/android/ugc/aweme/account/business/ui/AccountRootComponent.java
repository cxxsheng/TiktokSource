package com.ss.android.ugc.aweme.account.business.ui;

import X.AbstractC797250V9c;
import X.C0VJZ;
import X.C1EHZ;
import X.C507370JoK;
import X.C564520LyJ;
import X.C799860VJd;
import X.C799870VJe;
import X.C799880VJf;
import X.C799890VJg;
import X.C799900VJh;
import X.C799910VJi;
import Y.ACListenerS40S0100000_2;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.account.saas.impl.arch.di.DIContainer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public final class AccountRootComponent extends C0VJZ<C799900VJh, AbstractC797250V9c> {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final DIContainer a;
    public final C799860VJd b;
    public final C799870VJe c;
    public final C799890VJg d;
    public final C799880VJf e;
    public final C799910VJi f;
    public final C1EHZ<C799900VJh> g;

    @Override // X.C0V2S
    public final DIContainer BH() {
        return this.a;
    }

    public final View LIZ() {
        return (View) this.d.getValue(this, h[2]);
    }

    public final Guideline LIZIZ() {
        return (Guideline) this.c.getValue(this, h[1]);
    }

    public final Guideline LIZJ() {
        return (Guideline) this.e.getValue(this, h[3]);
    }

    public final ConstraintLayout LIZLLL() {
        return (ConstraintLayout) this.b.getValue(this, h[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AccountRootComponent.class, "rootView", "getRootView()Landroidx/constraintlayout/widget/ConstraintLayout;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AccountRootComponent.class, "contentViewGuideline", "getContentViewGuideline()Landroidx/constraintlayout/widget/Guideline;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AccountRootComponent.class, "contentView", "getContentView()Landroid/view/View;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AccountRootComponent.class, "otherLoginSectionGuideline", "getOtherLoginSectionGuideline()Landroidx/constraintlayout/widget/Guideline;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(AccountRootComponent.class, "keyboardFloatingComponent", "getKeyboardFloatingComponent()Lcom/ss/android/ugc/aweme/account/business/ui/AccountPadKeyboardComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    public AccountRootComponent(DIContainer dIContainer) {
        super(dIContainer);
        this.a = dIContainer;
        this.b = new C799860VJd(this);
        this.c = new C799870VJe(this);
        this.d = new C799890VJg(this);
        this.e = new C799880VJf(this);
        this.f = new C799910VJi(this);
        this.g = new C1EHZ<>(new C799900VJh(null, 63));
    }

    public final void LJFF(long j, final Function0 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        ConstraintLayout constraintLayoutLIZLLL = LIZLLL();
        if (constraintLayoutLIZLLL != null) {
            TimonTransmit.android_view_View_postDelayed(constraintLayoutLIZLLL, new Runnable(action) { // from class: X.0K42
                public CallbackRunnable _d_p;
                public final /* synthetic */ Function0 a;

                {
                    Intrinsics.checkNotNullParameter(action, "function");
                    this.a = action;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.a.invoke();
                }
            }, j);
        }
    }

    public final void LJ(Fragment fragment, C799900VJh uiState, Function1<? super AbstractC797250V9c, Unit> intentHandler) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        Intrinsics.checkNotNullParameter(intentHandler, "intentHandler");
        this.g.LIZLLL(new ALambdaS903S0100000_19(uiState, 366));
        ConstraintLayout constraintLayoutLIZLLL = LIZLLL();
        if (constraintLayoutLIZLLL != null) {
            constraintLayoutLIZLLL.setContentDescription(uiState.LIZ);
        }
        C564520LyJ.LIZ(LIZLLL());
        ConstraintLayout constraintLayoutLIZLLL2 = LIZLLL();
        if (constraintLayoutLIZLLL2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constraintLayoutLIZLLL2, new ACListenerS40S0100000_2(intentHandler, (Function1<? super View, Unit>) 1337));
        }
        View viewLIZ = LIZ();
        if (viewLIZ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ, new ACListenerS40S0100000_2(intentHandler, (Function1<? super View, Unit>) 1338));
        }
        this.g.LIZIZ(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountRootComponent$init$4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C799900VJh) obj).LIZJ;
            }
        }).observe(fragment, new C507370JoK(new ALambdaS903S0100000_19(this, 367)));
        this.g.LIZJ(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountRootComponent$init$6
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C799900VJh) obj).LIZIZ;
            }
        }).observe(fragment, new C507370JoK(new ALambdaS903S0100000_19(this, 368)));
        this.g.LIZJ(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountRootComponent$init$8
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C799900VJh) obj).LJ;
            }
        }).observe(fragment, new C507370JoK(new ALambdaS903S0100000_19(this, 369)));
        this.g.LIZIZ(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountRootComponent$init$10
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C799900VJh) obj).LIZLLL;
            }
        }).observe(fragment, new C507370JoK(new ALambdaS903S0100000_19(this, 365)));
    }
}
