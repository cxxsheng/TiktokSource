package com.ss.android.ugc.aweme.account.business.phone.maillogin;

import X.C0V5M;
import X.C0V8H;
import X.C0V9G;
import X.C0V9N;
import X.C0VAG;
import X.C0VAH;
import X.C0VAI;
import X.C0VAZ;
import X.C0VD0;
import X.C0VGH;
import X.C0VGI;
import X.C0VJV;
import X.C1EHZ;
import X.C793650Uy0;
import X.C796710V7a;
import X.C796860V7p;
import X.C797490VAa;
import X.C797530VAe;
import X.C797540VAf;
import X.C797620VAn;
import X.C797630VAo;
import X.C798560VEd;
import X.C799900VJh;
import X.C803430VWw;
import X.InterfaceC798150VCo;
import Y.ACListenerS43S0100000_6;
import android.content.Context;
import android.os.Bundle;
import android.text.Spannable;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.AccountSpannableFactory;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.experiment.AccountPadLoginOtherSectionOptExp;
import com.ss.android.ugc.aweme.account.business.phone.ui.AccountThirdPartyLoginDialog;
import com.ss.android.ugc.aweme.account.business.ui.AccountActionState;
import com.ss.android.ugc.aweme.account.business.ui.AccountEmailInputComponent;
import com.ss.android.ugc.aweme.account.business.ui.AccountErrorComponent;
import com.ss.android.ugc.aweme.account.business.ui.AccountFloatingKeyboardComponent;
import com.ss.android.ugc.aweme.account.business.ui.AccountHeaderView;
import com.ss.android.ugc.aweme.account.business.ui.AccountOtherLoginSectionView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPadThemeComponent;
import com.ss.android.ugc.aweme.account.business.ui.AccountPasswordInputView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyProtocolComponent;
import com.ss.android.ugc.aweme.account.business.ui.AccountRootComponent;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.business.ui.ThirdPartyClickListener;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS18S0120000_19;
import kotlin.jvm.internal.ALambdaS34S0001000_19;
import kotlin.jvm.internal.ALambdaS70S1000000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;

/* loaded from: classes13.dex */
public final class AccountEmailPasswordContainerFragment extends BaseAccountLoginFragment implements InterfaceC798150VCo {
    public static final /* synthetic */ KProperty<Object>[] u1;
    public C0V5M S;
    public AccountThirdPartyLoginDialog b1;
    public boolean g1;
    public final Step R = Step.EMAIL_PASSWORD_LOGIN;
    public final boolean T = true;
    public final C0VAG U = new C0VAG(this);
    public final C797530VAe V = new C797530VAe(this);
    public final C797540VAf W = new C797540VAf(this);

    /* renamed from: X, reason: collision with root package name */
    public final C0V9G f8408X = new C0V9G(this, this);

    /* renamed from: Y, reason: collision with root package name */
    public final C0VAZ f8409Y = new C0VAZ(this);
    public final C796710V7a Z = new C796710V7a(this);
    public final C797490VAa H0 = new C797490VAa(this);
    public final C0V9N L0 = new C0V9N(this);
    public final C0VAH P0 = new C0VAH(this);
    public final C0VAI V0 = new C0VAI(this);
    public final Lazy p1 = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 227));

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "AccountEmailPasswordContainerFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/phone/maillogin/AccountEmailPasswordContainerFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "AccountEmailPasswordContainerFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getSuggestMethod() {
        return "email_password";
    }

    @Override // X.InterfaceC798150VCo
    public final boolean lb() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final Step aW() {
        return this.R;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final boolean eW() {
        return this.T;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final Integer HV() {
        return Integer.valueOf(R.string.__res_0x7f1154a1);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final DuxAccountActionButton gW() {
        return tW();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        oW();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return String.valueOf(Step.EMAIL_PASSWORD_LOGIN.getValue());
    }

    public final AccountFloatingKeyboardComponent pW() {
        return (AccountFloatingKeyboardComponent) this.W.getValue(this, u1[2]);
    }

    public final AccountEmailInputComponent rW() {
        return (AccountEmailInputComponent) this.f8409Y.getValue(this, u1[4]);
    }

    public final AccountErrorComponent sW() {
        return (AccountErrorComponent) this.V.getValue(this, u1[1]);
    }

    public final DuxAccountActionButton tW() {
        return (DuxAccountActionButton) this.P0.getValue(this, u1[8]);
    }

    public final AccountPasswordInputView uW() {
        return (AccountPasswordInputView) this.Z.getValue(this, u1[5]);
    }

    public final AccountPrivacyProtocolComponent vW() {
        return (AccountPrivacyProtocolComponent) this.H0.getValue(this, u1[6]);
    }

    @Override // X.InterfaceC798150VCo
    public final C0VD0 AC() {
        AccountPadThemeComponent accountPadThemeComponent = (AccountPadThemeComponent) this.f8408X.getValue(this, u1[3]);
        if (accountPadThemeComponent != null) {
            return accountPadThemeComponent.AC();
        }
        return C796860V7p.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean TV() {
        AccountPadThemeComponent accountPadThemeComponent = (AccountPadThemeComponent) this.f8408X.getValue(this, u1[3]);
        if (accountPadThemeComponent != null && accountPadThemeComponent.LJ()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final int getLayout() {
        if (!KV() || !fW()) {
            return R.layout.__res_0x7f0d0391;
        }
        return R.layout.__res_0x7f0d0392;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean isKeyBoardOpen() {
        AccountPasswordInputView accountPasswordInputViewUW = uW();
        if (accountPasswordInputViewUW != null && accountPasswordInputViewUW.E1()) {
            return true;
        }
        AccountEmailInputComponent accountEmailInputComponentRW = rW();
        if (accountEmailInputComponentRW != null && accountEmailInputComponentRW.E1()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        AccountRootComponent accountRootComponentDW = dW();
        if (accountRootComponentDW != null) {
            accountRootComponentDW.LJFF(600L, new ALambdaS850S0100000_19(this, 226));
        }
    }

    public final void oW() {
        C1EHZ<C0VGI> uiStateDiffer;
        C1EHZ<C0VGH> uiStateDiffer2;
        AccountEmailInputComponent accountEmailInputComponentRW = rW();
        if (accountEmailInputComponentRW != null && (uiStateDiffer2 = accountEmailInputComponentRW.getUiStateDiffer()) != null) {
            uiStateDiffer2.LIZLLL(AFLambdaS377S0000000_19.get$arr$(176));
        }
        AccountPasswordInputView accountPasswordInputViewUW = uW();
        if (accountPasswordInputViewUW != null && (uiStateDiffer = accountPasswordInputViewUW.getUiStateDiffer()) != null) {
            uiStateDiffer.LIZLLL(AFLambdaS377S0000000_19.get$arr$(177));
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AccountEmailPasswordContainerFragment.class, MiPushMessage.KEY_TITLE, "getTitle()Lcom/bytedance/dux/text/DuxTextView;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AccountEmailPasswordContainerFragment.class, "errorHandleComponent", "getErrorHandleComponent()Lcom/ss/android/ugc/aweme/account/business/ui/AccountErrorComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AccountEmailPasswordContainerFragment.class, "accountFloatingKeyboardComponent", "getAccountFloatingKeyboardComponent()Lcom/ss/android/ugc/aweme/account/business/ui/AccountFloatingKeyboardComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AccountEmailPasswordContainerFragment.class, "padThemeComponent", "getPadThemeComponent()Lcom/ss/android/ugc/aweme/account/business/ui/AccountPadThemeComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(AccountEmailPasswordContainerFragment.class, "emailInputComponent", "getEmailInputComponent()Lcom/ss/android/ugc/aweme/account/business/ui/AccountEmailInputComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(AccountEmailPasswordContainerFragment.class, "passwordComponent", "getPasswordComponent()Lcom/ss/android/ugc/aweme/account/business/ui/AccountPasswordInputView;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(AccountEmailPasswordContainerFragment.class, "privacyProtocolComponent", "getPrivacyProtocolComponent()Lcom/ss/android/ugc/aweme/account/business/ui/AccountPrivacyProtocolComponent;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(AccountEmailPasswordContainerFragment.class, "otherLoginSectionComponent", "getOtherLoginSectionComponent()Lcom/ss/android/ugc/aweme/account/business/ui/AccountOtherLoginSectionView;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(AccountEmailPasswordContainerFragment.class, "loginButton", "getLoginButton()Lcom/ss/android/ugc/aweme/account/business/ui/DuxAccountActionButton;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(AccountEmailPasswordContainerFragment.class, "otherLoginSectionGuideLine", "getOtherLoginSectionGuideLine()Landroidx/constraintlayout/widget/Guideline;", 0);
        Reflection.property1(propertyReference1Impl10);
        u1 = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10};
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final void YV() {
        C0VAG c0vag = this.U;
        KProperty<Object>[] kPropertyArr = u1;
        AppCompatTextView appCompatTextView = (AppCompatTextView) c0vag.getValue(this, kPropertyArr[0]);
        if (appCompatTextView != null) {
            C798560VEd.LIZ(appCompatTextView);
        }
        AccountErrorComponent accountErrorComponentSW = sW();
        if (accountErrorComponentSW != null) {
            accountErrorComponentSW.LIZIZ(this, new C797630VAo(0), AFLambdaS377S0000000_19.get$arr$(173));
        }
        AccountEmailInputComponent accountEmailInputComponentRW = rW();
        if (accountEmailInputComponentRW != null) {
            accountEmailInputComponentRW.D1(this, new C0VGH("email", 14), AFLambdaS377S0000000_19.get$arr$(174));
        }
        AccountOtherLoginSectionView accountOtherLoginSectionView = (AccountOtherLoginSectionView) this.L0.getValue(this, kPropertyArr[7]);
        if (accountOtherLoginSectionView != null) {
            accountOtherLoginSectionView.D1(this, new C803430VWw(false, 0, false, false, false, false, false, false, 447), new ALambdaS903S0100000_19(this, 196));
        }
        AccountPasswordInputView accountPasswordInputViewUW = uW();
        if (accountPasswordInputViewUW != null) {
            accountPasswordInputViewUW.D1(this, new C0VGI(null, 31), new ALambdaS903S0100000_19(this, CameraPositionSearchWaitTime.DEFAULT));
        }
        AccountEmailInputComponent accountEmailInputComponentRW2 = rW();
        if (accountEmailInputComponentRW2 != null) {
            accountEmailInputComponentRW2.D1(this, new C0VGH(null, 15), new ALambdaS903S0100000_19(this, 201));
        }
        AccountPrivacyProtocolComponent accountPrivacyProtocolComponentVW = vW();
        if (accountPrivacyProtocolComponentVW != null) {
            boolean z = this.g1;
            Lazy lazy = AccountSpannableFactory.LIZ;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            Spannable spannableLJ = AccountSpannableFactory.LJ(contextRequireContext);
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            accountPrivacyProtocolComponentVW.D1(this, new C797620VAn(z, spannableLJ, AccountSpannableFactory.LJ(contextRequireContext2), Boolean.TRUE, 24), new ALambdaS903S0100000_19(this, 197));
        }
        AccountHeaderView accountHeaderView = this.A;
        if (accountHeaderView != null) {
            accountHeaderView.setInterceptLeftClick(new ALambdaS850S0100000_19(this, 225));
        }
        AccountFloatingKeyboardComponent accountFloatingKeyboardComponentPW = pW();
        if (accountFloatingKeyboardComponentPW != null) {
            accountFloatingKeyboardComponentPW.LIZ(this, new C0VJV(0), new ALambdaS903S0100000_19(this, 198));
        }
        AccountRootComponent accountRootComponentDW = dW();
        if (accountRootComponentDW != null) {
            String string = getString(R.string.__res_0x7f11085c);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            accountRootComponentDW.LJ(this, new C799900VJh(string, 62), new ALambdaS903S0100000_19(this, 199));
        }
        AccountPadThemeComponent accountPadThemeComponent = (AccountPadThemeComponent) this.f8408X.getValue(this, kPropertyArr[3]);
        if (accountPadThemeComponent != null) {
            accountPadThemeComponent.LIZJ(this, new C0V8H(fW(), getArguments(), 4), AFLambdaS377S0000000_19.get$arr$(175));
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final void mW(int i) {
        C1EHZ<C0VJV> c1ehz;
        super.mW(i);
        AccountFloatingKeyboardComponent accountFloatingKeyboardComponentPW = pW();
        if (accountFloatingKeyboardComponentPW != null && (c1ehz = accountFloatingKeyboardComponentPW.b) != null) {
            c1ehz.LIZLLL(new ALambdaS903S0100000_19(this, 204));
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final void nW(int i) {
        boolean z;
        AccountRootComponent accountRootComponentDW;
        boolean zIsKeyBoardOpen = isKeyBoardOpen();
        AccountEmailInputComponent accountEmailInputComponentRW = rW();
        boolean z2 = true;
        if (accountEmailInputComponentRW != null && accountEmailInputComponentRW.E1()) {
            z = true;
        } else {
            z = false;
        }
        AccountPasswordInputView accountPasswordInputViewUW = uW();
        if (accountPasswordInputViewUW == null || !accountPasswordInputViewUW.E1()) {
            z2 = false;
        }
        if (zIsKeyBoardOpen) {
            oW();
        }
        super.nW(i);
        if (zIsKeyBoardOpen && (accountRootComponentDW = dW()) != null) {
            accountRootComponentDW.LJFF(500L, new ALambdaS18S0120000_19(this, z, z2, 0));
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String string;
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("need_hide_login_way", "");
        } else {
            string = null;
        }
        boolean z = false;
        AccountThirdPartyLoginDialog accountThirdPartyLoginDialog = new AccountThirdPartyLoginDialog(activity, (BaseAccountFlowFragment) this, string, "email_password", z, true, z, z, z, (ThirdPartyClickListener) this.p1.getValue(), 960);
        this.b1 = accountThirdPartyLoginDialog;
        Intrinsics.checkNotNull(accountThirdPartyLoginDialog);
        accountThirdPartyLoginDialog.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void showErrorToast(String message) {
        C1EHZ<C797630VAo> c1ehz;
        Intrinsics.checkNotNullParameter(message, "message");
        AccountErrorComponent accountErrorComponentSW = sW();
        if (accountErrorComponentSW != null && (c1ehz = accountErrorComponentSW.c) != null) {
            c1ehz.LIZLLL(new ALambdaS70S1000000_19(message, 34));
        }
        DuxAccountActionButton duxAccountActionButtonTW = tW();
        if (duxAccountActionButtonTW != null) {
            duxAccountActionButtonTW.setState(AccountActionState.NORMAL);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final void lW(int i) {
        int iRoundToInt;
        AccountRootComponent accountRootComponentDW;
        ConstraintLayout constraintLayoutLIZLLL;
        C1EHZ<C0VJV> c1ehz;
        AccountRootComponent accountRootComponentDW2;
        ConstraintLayout constraintLayoutLIZLLL2;
        C1EHZ<C0VJV> c1ehz2;
        C1EHZ<C799900VJh> c1ehz3;
        C1EHZ<C0VGH> uiStateDiffer;
        super.lW(i);
        AccountEmailInputComponent accountEmailInputComponentRW = rW();
        if (accountEmailInputComponentRW != null && (uiStateDiffer = accountEmailInputComponentRW.getUiStateDiffer()) != null) {
            uiStateDiffer.LIZLLL(new ALambdaS34S0001000_19(i, 10));
        }
        DuxAccountActionButton duxAccountActionButtonTW = tW();
        if (i == 1) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        IMExtKt.LJIILL(duxAccountActionButtonTW, iRoundToInt);
        AccountRootComponent accountRootComponentDW3 = dW();
        if (accountRootComponentDW3 != null && (c1ehz3 = accountRootComponentDW3.g) != null) {
            c1ehz3.LIZLLL(AFLambdaS377S0000000_19.get$arr$(182));
        }
        if (i != 1) {
            if (i == 2) {
                AccountFloatingKeyboardComponent accountFloatingKeyboardComponentPW = pW();
                if (accountFloatingKeyboardComponentPW != null && (c1ehz2 = accountFloatingKeyboardComponentPW.b) != null) {
                    c1ehz2.LIZLLL(new ALambdaS903S0100000_19(this, 202));
                }
                if (AccountPadLoginOtherSectionOptExp.LIZIZ && (accountRootComponentDW2 = dW()) != null && (constraintLayoutLIZLLL2 = accountRootComponentDW2.LIZLLL()) != null) {
                    View view = (View) this.V0.getValue(this, u1[9]);
                    if (view != null) {
                        ViewExtensionsKt.LJIIIZ(view);
                    }
                    ConstraintSet constraintSet = new ConstraintSet();
                    constraintSet.clone(constraintLayoutLIZLLL2);
                    constraintSet.connect(R.id.sry, 3, R.id.d0e, 4, UnitUtils.dp2px(40.0d));
                    constraintSet.applyTo(constraintLayoutLIZLLL2);
                    return;
                }
                return;
            }
            return;
        }
        AccountFloatingKeyboardComponent accountFloatingKeyboardComponentPW2 = pW();
        if (accountFloatingKeyboardComponentPW2 != null && (c1ehz = accountFloatingKeyboardComponentPW2.b) != null) {
            c1ehz.LIZLLL(new ALambdaS903S0100000_19(this, 203));
        }
        if (!AccountPadLoginOtherSectionOptExp.LIZIZ || (accountRootComponentDW = dW()) == null || (constraintLayoutLIZLLL = accountRootComponentDW.LIZLLL()) == null) {
            return;
        }
        View view2 = (View) this.V0.getValue(this, u1[9]);
        if (view2 != null) {
            ViewExtensionsKt.LJIIIZ(view2);
        }
        ConstraintSet constraintSet2 = new ConstraintSet();
        constraintSet2.clone(constraintLayoutLIZLLL);
        constraintSet2.connect(R.id.sry, 3, R.id.d0e, 4, UnitUtils.dp2px(64.0d));
        constraintSet2.applyTo(constraintLayoutLIZLLL);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String string;
        Intrinsics.checkNotNullParameter(view, "view");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.S = (C0V5M) ViewModelProviders.of(activity).get(C0V5M.class);
        }
        super.onViewCreated(view, bundle);
        DuxAccountActionButton duxAccountActionButtonTW = tW();
        if (duxAccountActionButtonTW != null) {
            duxAccountActionButtonTW.setEnabled(false);
        }
        DuxAccountActionButton duxAccountActionButtonTW2 = tW();
        if (duxAccountActionButtonTW2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxAccountActionButtonTW2, new ACListenerS43S0100000_6(this, 387));
        }
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_suggest_method", "email_password")));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("login_notify", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountEmailPasswordContainerFragment", "com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountEmailPasswordContainerFragment", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "0");
        TextView textView = (TextView) this.U.getValue(this, u1[0]);
        if (textView != null) {
            Context context = getContext();
            if (context != null) {
                string = context.getString(R.string.__res_0x7f110872);
            } else {
                string = null;
            }
            textView.setText(string);
        }
    }
}
