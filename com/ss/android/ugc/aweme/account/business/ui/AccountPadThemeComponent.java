package com.ss.android.ugc.aweme.account.business.ui;

import X.AnonymousClass0181;
import X.C0V8H;
import X.C0V8I;
import X.C0VD0;
import X.C0VD1;
import X.C0VD2;
import X.C0VJZ;
import X.C0VLE;
import X.C1EHZ;
import X.C798180VCr;
import X.C798190VCs;
import X.C798200VCt;
import X.C798210VCu;
import X.C798220VCv;
import X.C798230VCw;
import X.C798240VCx;
import X.C798250VCy;
import X.C798260VCz;
import X.C799900VJh;
import X.InterfaceC797910VBq;
import X.InterfaceC798150VCo;
import android.animation.ValueAnimator;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.saas.impl.arch.di.DIContainer;
import com.ss.android.ugc.aweme.account.ui.button.CloseButton;
import com.ss.android.ugc.aweme.account.ui.dialog.LoginGuideThemeUiManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;

/* loaded from: classes13.dex */
public final class AccountPadThemeComponent extends C0VJZ implements InterfaceC798150VCo {
    public static final /* synthetic */ KProperty<Object>[] o;
    public final DIContainer a;
    public final C798240VCx b;
    public final C0V8I c;
    public final C798180VCr d;
    public final C798250VCy e;
    public final C798260VCz f;
    public final C798190VCs g;
    public final C798200VCt h;
    public final C798210VCu i;
    public final C798220VCv j;
    public final C798230VCw k;
    public final C1EHZ<C0V8H> l;

    /* renamed from: m, reason: collision with root package name */
    public Long f8450m;
    public final Lazy n;

    @Override // X.InterfaceC798150VCo
    public final boolean lb() {
        return false;
    }

    @Override // X.C0V2S
    public final DIContainer BH() {
        return this.a;
    }

    public final SmartImageView LIZIZ() {
        return (SmartImageView) this.h.getValue(this, o[6]);
    }

    @Override // X.InterfaceC798150VCo
    public final C0VD0 AC() {
        int i;
        C0V8H c0v8h = (C0V8H) this.l.LIZ();
        boolean z = true;
        if (c0v8h != null && c0v8h.LIZ) {
            return new C0VD0(-1, -1, -1, -1, -1, 96);
        }
        C0V8H c0v8h2 = (C0V8H) this.l.LIZ();
        if (c0v8h2 == null || !c0v8h2.LIZJ) {
            z = false;
        }
        if (z) {
            i = R.id.title;
        } else {
            i = -1;
        }
        return new C0VD0(R.id.theme_background_image, R.id._0f5_res_0x7f0aac5a, R.id.login, i, R.id.e88, 96);
    }

    public final boolean LJ() {
        C0VD1 c0vd1;
        C798260VCz c798260VCz = this.f;
        KProperty<Object>[] kPropertyArr = o;
        C0VD2 c0vd2 = (C0VD2) c798260VCz.getValue(this, kPropertyArr[4]);
        if (c0vd2 != null && c0vd2.LIZIZ() == 2 && (c0vd1 = (C0VD1) this.e.getValue(this, kPropertyArr[3])) != null && c0vd1.LLLII()) {
            return false;
        }
        DuxWindowAdaptManager.INSTANCE.getClass();
        if (DuxWindowAdaptManager.LJI(null).LIZLLL >= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, AnonymousClass0181.LIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
            return true;
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AccountPadThemeComponent.class, "headerView", "getHeaderView()Lcom/ss/android/ugc/aweme/account/business/ui/AccountHeaderView;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AccountPadThemeComponent.class, "loginView", "getLoginView()Lcom/ss/android/ugc/aweme/account/business/ui/DuxAccountActionButton;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AccountPadThemeComponent.class, "rootViewComponent", "getRootViewComponent()Lcom/ss/android/ugc/aweme/account/business/ui/AccountRootComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AccountPadThemeComponent.class, "keyboardApi", "getKeyboardApi()Lcom/ss/android/ugc/aweme/account/business/apicomponent/IAccountKeyboardStateApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(AccountPadThemeComponent.class, "orientationApi", "getOrientationApi()Lcom/ss/android/ugc/aweme/account/business/apicomponent/IAccountOrientationApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(AccountPadThemeComponent.class, "contentView", "getContentView()Landroidx/constraintlayout/widget/ConstraintLayout;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(AccountPadThemeComponent.class, "themeHeaderImage", "getThemeHeaderImage()Lcom/bytedance/lighten/loader/SmartImageView;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(AccountPadThemeComponent.class, "themeBackgroundImage", "getThemeBackgroundImage()Lcom/bytedance/lighten/loader/SmartImageView;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(AccountPadThemeComponent.class, "titleView", "getTitleView()Landroid/widget/TextView;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(AccountPadThemeComponent.class, "cornerMark", "getCornerMark()Landroid/widget/TextView;", 0);
        Reflection.property1(propertyReference1Impl10);
        o = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10};
    }

    public AccountPadThemeComponent(DIContainer dIContainer) {
        super(dIContainer);
        this.a = dIContainer;
        this.b = new C798240VCx(this);
        this.c = new C0V8I(this);
        this.d = new C798180VCr(this);
        this.e = new C798250VCy(this);
        this.f = new C798260VCz(this);
        this.g = new C798190VCs(this);
        this.h = new C798200VCt(this);
        this.i = new C798210VCu(this);
        this.j = new C798220VCv(this);
        this.k = new C798230VCw(this);
        this.l = new C1EHZ<>(new C0V8H(false, (Bundle) null, 7));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 365));
    }

    public final void LIZ(boolean z) {
        Object value = this.n.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (!((ValueAnimator) value).isRunning()) {
            Long l = this.f8450m;
            if (l != null) {
                if (System.currentTimeMillis() - l.longValue() < 200) {
                    return;
                }
            }
            this.f8450m = Long.valueOf(System.currentTimeMillis());
            Float fValueOf = null;
            if (z) {
                Object value2 = this.n.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                AccountPadThemeComponent$applyThemeHeaderAnim$2 accountPadThemeComponent$applyThemeHeaderAnim$2 = new AccountPadThemeComponent$applyThemeHeaderAnim$2(value2);
                SmartImageView smartImageViewLIZIZ = LIZIZ();
                if (smartImageViewLIZIZ != null) {
                    fValueOf = Float.valueOf(smartImageViewLIZIZ.getAlpha());
                }
                if (!Intrinsics.areEqual(fValueOf, 1.0f)) {
                    return;
                }
                accountPadThemeComponent$applyThemeHeaderAnim$2.invoke();
                return;
            }
            Object value3 = this.n.getValue();
            Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
            AccountPadThemeComponent$applyThemeHeaderAnim$3 accountPadThemeComponent$applyThemeHeaderAnim$3 = new AccountPadThemeComponent$applyThemeHeaderAnim$3(value3);
            SmartImageView smartImageViewLIZIZ2 = LIZIZ();
            if (smartImageViewLIZIZ2 != null) {
                fValueOf = Float.valueOf(smartImageViewLIZIZ2.getAlpha());
            }
            if (!Intrinsics.areEqual(fValueOf, 0.0f)) {
                return;
            }
            accountPadThemeComponent$applyThemeHeaderAnim$3.invoke();
        }
    }

    public final void LIZLLL(int i, InterfaceC797910VBq loginThemeManager, C0VLE c0vle) {
        C1EHZ<C799900VJh> c1ehz;
        Intrinsics.checkNotNullParameter(loginThemeManager, "loginThemeManager");
        if (loginThemeManager.LIZ()) {
            if (c0vle != null) {
                c0vle.LJIIJ = false;
                c0vle.LIZJ(0, 0);
                c0vle.LJFF();
                c0vle.LJI();
            }
            AccountRootComponent accountRootComponent = (AccountRootComponent) this.d.getValue(this, o[2]);
            if (accountRootComponent != null && (c1ehz = accountRootComponent.g) != null) {
                c1ehz.LIZLLL(new ALambdaS903S0100000_19(this, 352));
            }
        }
    }

    public final void LIZJ(Fragment fragment, C0V8H uiState, Function1<?, Unit> intentHandler) {
        CloseButton closeView;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        Intrinsics.checkNotNullParameter(intentHandler, "intentHandler");
        this.l.LIZLLL(new ALambdaS903S0100000_19(uiState, 351));
        if (uiState.LIZ) {
            LoginGuideThemeUiManager loginGuideThemeUiManager = LoginGuideThemeUiManager.LIZ;
            C798190VCs c798190VCs = this.g;
            KProperty<Object>[] kPropertyArr = o;
            View view = (View) c798190VCs.getValue(this, kPropertyArr[5]);
            Intrinsics.checkNotNull(view);
            SmartImageView smartImageViewLIZIZ = LIZIZ();
            Intrinsics.checkNotNull(smartImageViewLIZIZ);
            SmartImageView smartImageView = (SmartImageView) this.i.getValue(this, kPropertyArr[7]);
            Intrinsics.checkNotNull(smartImageView);
            AccountHeaderView accountHeaderView = (AccountHeaderView) this.b.getValue(this, kPropertyArr[0]);
            TextView textView = null;
            if (accountHeaderView != null) {
                closeView = accountHeaderView.getCloseView();
            } else {
                closeView = null;
            }
            TextView textView2 = (TextView) this.j.getValue(this, kPropertyArr[8]);
            if (uiState.LIZJ) {
                textView = textView2;
            }
            TextView textView3 = (TextView) this.k.getValue(this, kPropertyArr[9]);
            DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) this.c.getValue(this, kPropertyArr[1]);
            Bundle bundle = uiState.LIZIZ;
            if (bundle == null) {
                bundle = new Bundle();
            }
            loginGuideThemeUiManager.LIZIZ(view, smartImageViewLIZIZ, smartImageView, closeView, textView, textView3, duxAccountActionButton, bundle, false, (AccountHeaderView) this.b.getValue(this, kPropertyArr[0]));
        }
    }
}
