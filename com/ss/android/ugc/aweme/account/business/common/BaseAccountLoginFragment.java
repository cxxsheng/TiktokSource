package com.ss.android.ugc.aweme.account.business.common;

import X.C0V2S;
import X.C0V8G;
import X.C0VCT;
import X.C0VD1;
import X.C0VD2;
import X.C0VD5;
import X.C0VLE;
import X.C1EHZ;
import X.C793650Uy0;
import X.C798300VDd;
import X.C798360VDj;
import X.C799900VJh;
import X.C799930VJk;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.platform.onekey.NetworkTypeHelper;
import com.ss.android.ugc.aweme.account.business.login.BaseDYLoginActivity;
import com.ss.android.ugc.aweme.account.business.login.loginpriority.DowngradeType;
import com.ss.android.ugc.aweme.account.business.login.loginpriority.LoginMethodController;
import com.ss.android.ugc.aweme.account.business.login.loginpriority.PriorityBaseLoginMethod;
import com.ss.android.ugc.aweme.account.business.qrcode.paddialog.QrCodeLoginPadFragment;
import com.ss.android.ugc.aweme.account.business.ui.AccountRootComponent;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.business.ui.KeyBoardAnimation;
import com.ss.android.ugc.aweme.account.experiment.AccountLoginPanelAccessPanelManagerExperiment;
import com.ss.android.ugc.aweme.account.experiment.AccountLoginRemoveAnimationOptExp;
import com.ss.android.ugc.aweme.account.model.LoginPageInteractionAction;
import com.ss.android.ugc.aweme.account.model.LoginPageInteractionTiming;
import com.ss.android.ugc.aweme.account.saas.impl.arch.di.DIContainer;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS34S0001000_19;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public abstract class BaseAccountLoginFragment extends BaseAccountFlowFragment implements C0V2S {
    public static final /* synthetic */ KProperty<Object>[] Q;
    public DIContainer L;
    public final C0VCT M = new C0VCT(this);
    public final Lazy N = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 264));

    /* renamed from: O, reason: collision with root package name */
    public int f8386O;
    public LoginMethodController P;

    public void YV() {
    }

    public abstract Step aW();

    public boolean eW() {
        return false;
    }

    public DuxAccountActionButton gW() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/common/BaseAccountLoginFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseAccountLoginFragment";
    }

    public boolean kW(JSONObject extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        return false;
    }

    @Override // X.C0V2S
    public final DIContainer BH() {
        return this.L;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public boolean KV() {
        if (eW()) {
            return IPadCommonServiceDelegate.INSTANCE.isPad();
        }
        return this instanceof QrCodeLoginPadFragment;
    }

    public final LoginMethodController cW() {
        LoginMethodController loginMethodController = this.P;
        if (loginMethodController != null) {
            return loginMethodController;
        }
        Intrinsics.throwUninitializedPropertyAccessException("loginMethodController");
        return null;
    }

    public final AccountRootComponent dW() {
        return (AccountRootComponent) this.M.getValue(this, Q[0]);
    }

    public boolean fW() {
        return ((Boolean) this.N.getValue()).booleanValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(BaseAccountLoginFragment.class, "rootViewComponent", "getRootViewComponent()Lcom/ss/android/ugc/aweme/account/business/ui/AccountRootComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        Q = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public int OV() {
        if (eW() && !Intrinsics.areEqual(getPanelType(), "fullscreen")) {
            return 0;
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public String getPanelType() {
        if (!eW() || !fW()) {
            return "fullscreen";
        }
        if (KV()) {
            return "window";
        }
        return "halfscreen";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        DIContainer dIContainer;
        super.onDestroyView();
        if (eW() && (dIContainer = this.L) != null) {
            dIContainer.LIZJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (eW()) {
            onOrientationChange(getResources().getConfiguration().orientation);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        FragmentActivity activity;
        Window window;
        super.onStop();
        if (eW() && (activity = getActivity()) != null && (window = activity.getWindow()) != null) {
            window.setSoftInputMode(this.f8386O);
        }
    }

    public void hW() {
        LoginMethodController loginMethodControllerCW = cW();
        Step step = aW();
        loginMethodControllerCW.getClass();
        Intrinsics.checkNotNullParameter(step, "step");
        PriorityBaseLoginMethod priorityBaseLoginMethod = (PriorityBaseLoginMethod) ((LinkedHashMap) loginMethodControllerCW.LJII).get(step);
        if (priorityBaseLoginMethod != null) {
            PriorityBaseLoginMethod priorityBaseLoginMethod2 = (PriorityBaseLoginMethod) ((LinkedHashMap) priorityBaseLoginMethod.LIZ.B4().LJII).get(priorityBaseLoginMethod.LIZJ);
            if (priorityBaseLoginMethod2 != null) {
                priorityBaseLoginMethod2.LJ(this, false, DowngradeType.MANUAL_DOWNGRADE, null);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, X.C0VDD
    public void HF() {
        KeyBoardAnimation keyBoardAnimation;
        C0VLE c0vle;
        if (eW()) {
            if (BV().LIZ()) {
                if (this.u == 2 && (c0vle = this.G) != null) {
                    c0vle.LJ();
                    return;
                }
                return;
            }
            if (!C0V8G.LIZJ(this) || (keyBoardAnimation = this.F) == null || keyBoardAnimation.LIZ.isRunning()) {
                return;
            }
            if (keyBoardAnimation.LIZIZ.isRunning()) {
                keyBoardAnimation.LIZJ = true;
                return;
            } else {
                keyBoardAnimation.LIZ.start();
                return;
            }
        }
        super.HF();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public void onPause() {
        String value;
        FragmentActivity activity;
        Intent intent;
        Intent intent2;
        if (AccountLoginPanelAccessPanelManagerExperiment.LIZ()) {
            FragmentActivity activity2 = getActivity();
            if (activity2 == null || (intent2 = activity2.getIntent()) == null || (value = intent2.getStringExtra("extra_close_type")) == null) {
                value = LoginPageInteractionAction.NONE.getValue();
            }
            if (Intrinsics.areEqual(value, LoginPageInteractionAction.NONE.getValue()) && (activity = getActivity()) != null && (intent = activity.getIntent()) != null) {
                intent.putExtra("close_timing", LoginPageInteractionTiming.OTHER.getValue());
            }
        }
        super.onPause();
    }

    public void nW(int i) {
        if (fW()) {
            mW(i);
        } else {
            lW(i);
        }
    }

    public void mW(int i) {
        C1EHZ<C799900VJh> c1ehz;
        AccountRootComponent accountRootComponentDW = dW();
        if (accountRootComponentDW != null && (c1ehz = accountRootComponentDW.g) != null) {
            c1ehz.LIZLLL(AFLambdaS377S0000000_19.get$arr$(134));
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public boolean onInterceptError(JSONObject extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (kW(extra)) {
            cW().LIZ(aW(), this);
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public void onOrientationChange(final int i) {
        View view;
        ViewTreeObserver viewTreeObserver;
        super.onOrientationChange(i);
        if (eW() && (view = getView()) != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0VCU
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    ViewTreeObserver viewTreeObserver2;
                    this.a.nW(i);
                    View view2 = this.a.getView();
                    if (view2 != null && (viewTreeObserver2 = view2.getViewTreeObserver()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, this);
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public void uV(C793650Uy0 builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        AccountMobHelper.LIZ(this, builder);
        Context context = getContext();
        if (context != null) {
            builder.LIZLLL("network_type_detail", NetworkTypeHelper.LIZJ(NetworkTypeHelper.LJ(context)));
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        BaseDYLoginActivity baseDYLoginActivity;
        if (getActivity() instanceof BaseDYLoginActivity) {
            FragmentActivity activity = getActivity();
            if ((activity instanceof BaseDYLoginActivity) && (baseDYLoginActivity = (BaseDYLoginActivity) activity) != null) {
                LoginMethodController loginMethodControllerB4 = baseDYLoginActivity.B4();
                Intrinsics.checkNotNullParameter(loginMethodControllerB4, "<set-?>");
                this.P = loginMethodControllerB4;
            }
        } else {
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                activity2.onBackPressed();
            }
        }
        super.onCreate(bundle);
    }

    public void lW(int i) {
        C1EHZ<C799900VJh> c1ehz;
        C1EHZ<C799900VJh> c1ehz2;
        C1EHZ<C799900VJh> c1ehz3;
        if (BV().LIZ()) {
            C0VLE c0vle = this.G;
            if (c0vle != null) {
                c0vle.LJIIJ = false;
                c0vle.LIZJ(0, 0);
                c0vle.LJFF();
                c0vle.LJI();
            }
            SmartImageView smartImageViewLIZIZ = BV().LIZIZ();
            if (smartImageViewLIZIZ != null && smartImageViewLIZIZ.getVisibility() == 0) {
                AccountRootComponent accountRootComponentDW = dW();
                if (accountRootComponentDW != null && (c1ehz3 = accountRootComponentDW.g) != null) {
                    c1ehz3.LIZLLL(new ALambdaS903S0100000_19(this, 85));
                    return;
                }
                return;
            }
            AccountRootComponent accountRootComponentDW2 = dW();
            if (accountRootComponentDW2 == null || (c1ehz2 = accountRootComponentDW2.g) == null) {
                return;
            }
            c1ehz2.LIZLLL(new ALambdaS34S0001000_19(i, 2));
            return;
        }
        AccountRootComponent accountRootComponentDW3 = dW();
        if (accountRootComponentDW3 == null || (c1ehz = accountRootComponentDW3.g) == null) {
            return;
        }
        c1ehz.LIZLLL(new ALambdaS34S0001000_19(i, 2));
    }

    public void ZV(Step nextStep, Bundle bundle) {
        Intrinsics.checkNotNullParameter(nextStep, "nextStep");
        Bundle arguments = getArguments();
        if (arguments != null) {
            arguments.remove("switch_from_method");
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            arguments2.remove("switch_from_method_next_step");
        }
    }

    public void jW(Step nextStep, Bundle bundle) {
        Intrinsics.checkNotNullParameter(nextStep, "nextStep");
        Bundle arguments = getArguments();
        if (arguments != null) {
            arguments.putString("switch_from_method", getSuggestMethod());
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            arguments2.putInt("switch_from_method_next_step", nextStep.getValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        int i;
        Window window;
        Window window2;
        WindowManager.LayoutParams attributes;
        Intrinsics.checkNotNullParameter(view, "view");
        if (eW()) {
            FragmentActivity activity = getActivity();
            if (activity != null && (window2 = activity.getWindow()) != null && (attributes = window2.getAttributes()) != null) {
                i = attributes.softInputMode;
            } else {
                i = 16;
            }
            this.f8386O = i;
            FragmentActivity activity2 = getActivity();
            if (activity2 != null && (window = activity2.getWindow()) != null) {
                window.setSoftInputMode(16);
            }
            DIContainer dIContainer = new DIContainer(view);
            this.L = dIContainer;
            Map<Class<C0VD5>, C0VD5> mapLIZLLL = dIContainer.LIZLLL();
            Object first = TuplesKt.to(C0VD1.class, new C0VD1() { // from class: X.0VCY
                @Override // X.C0VDD
                public final void onKeyboardHeightChanged(int i2, int i3) {
                }

                @Override // X.C0VDD
                public final void HF() {
                    this.a.HF();
                }

                @Override // X.C0VD1
                public final boolean LLLII() {
                    return this.a.isKeyBoardOpen();
                }

                @Override // X.C0VDD
                public final void Rz() {
                    this.a.Rz();
                }
            }).getFirst();
            Intrinsics.checkNotNull(first, "null cannot be cast to non-null type java.lang.Class<com.ss.android.ugc.aweme.account.saas.impl.arch.di.IAccountComponentApi>");
            Object second = TuplesKt.to(C0VD1.class, new C0VD1() { // from class: X.0VCY
                @Override // X.C0VDD
                public final void onKeyboardHeightChanged(int i2, int i3) {
                }

                @Override // X.C0VDD
                public final void HF() {
                    this.a.HF();
                }

                @Override // X.C0VD1
                public final boolean LLLII() {
                    return this.a.isKeyBoardOpen();
                }

                @Override // X.C0VDD
                public final void Rz() {
                    this.a.Rz();
                }
            }).getSecond();
            Intrinsics.checkNotNull(second, "null cannot be cast to non-null type com.ss.android.ugc.aweme.account.saas.impl.arch.di.IAccountComponentApi");
            mapLIZLLL.put(first, second);
            DIContainer dIContainer2 = this.L;
            if (dIContainer2 != null) {
                Map<Class<C0VD5>, C0VD5> mapLIZLLL2 = dIContainer2.LIZLLL();
                Object first2 = TuplesKt.to(C0VD2.class, new C0VD2() { // from class: X.0VCi
                    @Override // X.C0VD2
                    public final int LIZIZ() {
                        return this.a.u;
                    }
                }).getFirst();
                Intrinsics.checkNotNull(first2, "null cannot be cast to non-null type java.lang.Class<com.ss.android.ugc.aweme.account.saas.impl.arch.di.IAccountComponentApi>");
                Object second2 = TuplesKt.to(C0VD2.class, new C0VD2() { // from class: X.0VCi
                    @Override // X.C0VD2
                    public final int LIZIZ() {
                        return this.a.u;
                    }
                }).getSecond();
                Intrinsics.checkNotNull(second2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.account.saas.impl.arch.di.IAccountComponentApi");
                mapLIZLLL2.put(first2, second2);
            }
            JV(view);
            YV();
        }
        super.onViewCreated(view, bundle);
        C799930VJk.LIZ.getClass();
        C799930VJk.LJI(view);
    }

    @Override // androidx.fragment.app.Fragment
    public final Animation onCreateAnimation(int i, boolean z, int i2) throws Resources.NotFoundException {
        if (z && i2 != 0) {
            try {
                Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), i2);
                animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.0VCZ
                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationStart(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationEnd(Animation animation) {
                        C798360VDj.LIZ.LIZJ();
                    }
                });
                return animationLoadAnimation;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.com.bas216", "ocani", "java/lang/Exception", ProfileManager.VERSION);
                return super.onCreateAnimation(i, z, i2);
            }
        }
        if (z && i2 == 0 && ((Boolean) AccountLoginRemoveAnimationOptExp.LIZ.getValue()).booleanValue()) {
            C798300VDd c798300VDd = C798360VDj.LIZ;
            if (c798300VDd.LIZIZ) {
                c798300VDd.LIZJ = true;
                c798300VDd.LIZJ();
            }
        }
        return super.onCreateAnimation(i, z, i2);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public boolean onInterceptError(int i, String errorMsg, Scene scene, Step step, JSONObject extra) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (kW(extra)) {
            cW().LIZ(aW(), this);
            return true;
        }
        super.onInterceptError(i, errorMsg, scene, step, extra);
        return false;
    }
}
