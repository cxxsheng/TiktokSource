package com.ss.android.ugc.aweme.account.business.ui;

import X.AbstractC797860VBl;
import X.C0VJR;
import X.C0VJS;
import X.C0VJT;
import X.C0VJU;
import X.C0VJV;
import X.C0VJZ;
import X.C1EHZ;
import X.C798480VDv;
import X.C799930VJk;
import android.util.TypedValue;
import android.view.View;
import androidx.constraintlayout.widget.Guideline;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.indicator.IndicatorExternalsKt;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.ss.android.ugc.aweme.account.saas.impl.arch.di.DIContainer;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;

/* loaded from: classes13.dex */
public final class AccountPadKeyboardComponent extends C0VJZ<C0VJV, AbstractC797860VBl> {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final DIContainer a;
    public final C0VJU b;
    public final C798480VDv c;
    public final C0VJT d;
    public final C0VJR e;

    @Override // X.C0V2S
    public final DIContainer BH() {
        return this.a;
    }

    public final AccountFloatingKeyboardComponent LIZ() {
        return (AccountFloatingKeyboardComponent) this.c.getValue(this, f[1]);
    }

    public final AccountRootComponent LIZIZ() {
        return (AccountRootComponent) this.b.getValue(this, f[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AccountPadKeyboardComponent.class, "rootViewComponent", "getRootViewComponent()Lcom/ss/android/ugc/aweme/account/business/ui/AccountRootComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AccountPadKeyboardComponent.class, "keyboardFloatingComponent", "getKeyboardFloatingComponent()Lcom/ss/android/ugc/aweme/account/business/ui/AccountFloatingKeyboardComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AccountPadKeyboardComponent.class, "keyboardBarrier", "getKeyboardBarrier()Lcom/ss/android/ugc/aweme/account/business/ui/AccountKeyboardBarrierComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AccountPadKeyboardComponent.class, "headerView", "getHeaderView()Lcom/ss/android/ugc/aweme/account/business/ui/AccountHeaderView;", 0);
        Reflection.property1(propertyReference1Impl4);
        f = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    public AccountPadKeyboardComponent(DIContainer dIContainer) {
        super(dIContainer);
        this.a = dIContainer;
        this.b = new C0VJU(this);
        this.c = new C798480VDv(this);
        this.d = new C0VJT(this);
        this.e = new C0VJR(this);
    }

    public final void LJFF(Guideline guideline) {
        if (guideline == null) {
            return;
        }
        AccountFloatingKeyboardComponent accountFloatingKeyboardComponentLIZ = LIZ();
        if (accountFloatingKeyboardComponentLIZ != null) {
            accountFloatingKeyboardComponentLIZ.e = C0VJS.LIZ(guideline);
        }
        AccountFloatingKeyboardComponent accountFloatingKeyboardComponentLIZ2 = LIZ();
        if (accountFloatingKeyboardComponentLIZ2 != null) {
            accountFloatingKeyboardComponentLIZ2.d = C0VJS.LIZIZ(guideline);
        }
        AccountFloatingKeyboardComponent accountFloatingKeyboardComponentLIZ3 = LIZ();
        if (accountFloatingKeyboardComponentLIZ3 != null) {
            accountFloatingKeyboardComponentLIZ3.c = C0VJS.LIZJ(guideline);
        }
    }

    public final void LJ(int i) {
        C1EHZ<C0VJV> c1ehz;
        AccountFloatingKeyboardComponent accountFloatingKeyboardComponentLIZ;
        C1EHZ<C0VJV> c1ehz2;
        View view = (View) this.d.getValue(this, f[2]);
        if (view != null) {
            C799930VJk.LIZ.getClass();
            DuxWindowAdaptManager.INSTANCE.getClass();
            ViewExtensionFunctionsKt.setMargin(view, -1, -1, -1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 73200 / DuxWindowAdaptManager.LJI(null).getHeight(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        if (i != 1) {
            if (i == 2 && (accountFloatingKeyboardComponentLIZ = LIZ()) != null && (c1ehz2 = accountFloatingKeyboardComponentLIZ.b) != null) {
                c1ehz2.LIZLLL(new ALambdaS903S0100000_19(this, 349));
            }
        } else {
            AccountFloatingKeyboardComponent accountFloatingKeyboardComponentLIZ2 = LIZ();
            if (accountFloatingKeyboardComponentLIZ2 != null && (c1ehz = accountFloatingKeyboardComponentLIZ2.b) != null) {
                c1ehz.LIZLLL(new ALambdaS903S0100000_19(this, 350));
            }
        }
        AccountFloatingKeyboardComponent accountFloatingKeyboardComponentLIZ3 = LIZ();
        if (accountFloatingKeyboardComponentLIZ3 != null) {
            accountFloatingKeyboardComponentLIZ3.LIZIZ(i);
        }
    }

    public final void LIZLLL(int i, boolean z) {
        View viewLIZ;
        AccountRootComponent accountRootComponentLIZIZ;
        View viewLIZ2;
        C1EHZ<C0VJV> c1ehz;
        Guideline guidelineLIZIZ;
        Guideline guidelineLIZIZ2;
        if (z) {
            AccountRootComponent accountRootComponentLIZIZ2 = LIZIZ();
            if (accountRootComponentLIZIZ2 != null && (guidelineLIZIZ2 = accountRootComponentLIZIZ2.LIZIZ()) != null) {
                C799930VJk c799930VJk = C799930VJk.LIZ;
                AccountHeaderView accountHeaderView = (AccountHeaderView) this.e.getValue(this, f[3]);
                c799930VJk.getClass();
                C799930VJk.LIZ(guidelineLIZIZ2, accountHeaderView);
            }
            AccountRootComponent accountRootComponentLIZIZ3 = LIZIZ();
            if (accountRootComponentLIZIZ3 != null) {
                guidelineLIZIZ = accountRootComponentLIZIZ3.LIZIZ();
            } else {
                guidelineLIZIZ = null;
            }
            LJFF(guidelineLIZIZ);
        }
        AccountFloatingKeyboardComponent accountFloatingKeyboardComponentLIZ = LIZ();
        if (accountFloatingKeyboardComponentLIZ != null && (c1ehz = accountFloatingKeyboardComponentLIZ.b) != null) {
            c1ehz.LIZLLL(new ALambdaS903S0100000_19(this, 348));
        }
        if (i != 1) {
            if (i == 2 && (accountRootComponentLIZIZ = LIZIZ()) != null && (viewLIZ2 = accountRootComponentLIZIZ.LIZ()) != null) {
                IndicatorExternalsKt.LIZ(viewLIZ2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, LivePhotoEditExperiments.DEFAULT, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
        } else {
            AccountRootComponent accountRootComponentLIZIZ4 = LIZIZ();
            if (accountRootComponentLIZIZ4 != null && (viewLIZ = accountRootComponentLIZIZ4.LIZ()) != null) {
                IndicatorExternalsKt.LIZ(viewLIZ, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 420, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
        }
        AccountFloatingKeyboardComponent accountFloatingKeyboardComponentLIZ2 = LIZ();
        if (accountFloatingKeyboardComponentLIZ2 != null) {
            accountFloatingKeyboardComponentLIZ2.LIZIZ(i);
        }
    }

    public final void LIZJ(Fragment fragment, C0VJV uiState, Function1<? super AbstractC797860VBl, Unit> intentHandler) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        Intrinsics.checkNotNullParameter(intentHandler, "intentHandler");
        AccountFloatingKeyboardComponent accountFloatingKeyboardComponentLIZ = LIZ();
        if (accountFloatingKeyboardComponentLIZ != null) {
            accountFloatingKeyboardComponentLIZ.LIZ(fragment, uiState, intentHandler);
        }
        if (this.d.getValue(this, f[2]) != null) {
            Intrinsics.checkNotNullParameter(AFLambdaS377S0000000_19.get$arr$(243), "intentHandler");
        }
    }
}
