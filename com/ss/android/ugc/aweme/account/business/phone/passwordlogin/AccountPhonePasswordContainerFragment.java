package com.ss.android.ugc.aweme.account.business.phone.passwordlogin;

import X.C0V5I;
import X.C0V7X;
import X.C0V8H;
import X.C0VA9;
import X.C0VB6;
import X.C0VB8;
import X.C0VCD;
import X.C0VD0;
import X.C0VGI;
import X.C0VJ6;
import X.C0VJV;
import X.C0VLE;
import X.C0XNL;
import X.C1258404pP;
import X.C793650Uy0;
import X.C793990UyY;
import X.C796060V4n;
import X.C796720V7b;
import X.C796740V7d;
import X.C796750V7e;
import X.C796760V7f;
import X.C796770V7g;
import X.C796780V7h;
import X.C796790V7i;
import X.C796800V7j;
import X.C796810V7k;
import X.C796820V7l;
import X.C796830V7m;
import X.C796860V7p;
import X.C798140VCn;
import X.C798560VEd;
import X.C799900VJh;
import X.C803430VWw;
import X.InterfaceC798150VCo;
import X.InterfaceC799170VGm;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.Spannable;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.AccountSpannableFactory;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.login.BaseDYLoginActivity;
import com.ss.android.ugc.aweme.account.business.login.loginpriority.LoginMethodController;
import com.ss.android.ugc.aweme.account.business.phone.passwordlogin.AccountPhonePasswordContainerFragment;
import com.ss.android.ugc.aweme.account.business.phone.ui.AccountThirdPartyLoginDialog;
import com.ss.android.ugc.aweme.account.business.ui.AccountHeaderView;
import com.ss.android.ugc.aweme.account.business.ui.AccountOtherLoginSectionView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPadKeyboardComponent;
import com.ss.android.ugc.aweme.account.business.ui.AccountPadThemeComponent;
import com.ss.android.ugc.aweme.account.business.ui.AccountPasswordInputView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPhoneNumberInputView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyView;
import com.ss.android.ugc.aweme.account.business.ui.AccountRootComponent;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.business.ui.ThirdPartyClickListener;
import com.ss.android.ugc.aweme.account.log.AccountLoginAlogHelper;
import com.ss.android.ugc.aweme.account.ui.theme.LoginThemeResHelper;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ttm.player.MediaPlayer;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public final class AccountPhonePasswordContainerFragment extends BaseAccountLoginFragment implements InterfaceC798150VCo {
    public static final /* synthetic */ KProperty<Object>[] v1;
    public C0VB8 T;
    public boolean U;
    public AccountThirdPartyLoginDialog u1;
    public final Step R = Step.PHONE_PASSWORD_LOGIN;
    public final boolean S = true;
    public final C796720V7b V = new C796720V7b(this);
    public final C796830V7m W = new C796830V7m(this);

    /* renamed from: X, reason: collision with root package name */
    public final C796820V7l f8417X = new C796820V7l(this);

    /* renamed from: Y, reason: collision with root package name */
    public final C796740V7d f8418Y = new C796740V7d(this, this);
    public final C796750V7e Z = new C796750V7e(this, this);
    public final C796760V7f H0 = new C796760V7f(this);
    public final C796770V7g L0 = new C796770V7g(this);
    public final C796780V7h P0 = new C796780V7h(this);
    public final C796790V7i V0 = new C796790V7i(this);
    public final C796800V7j b1 = new C796800V7j(this);
    public final C796810V7k g1 = new C796810V7k(this);
    public final C0V7X p1 = new C0V7X(this);

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final boolean fW() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "AccountPhonePasswordContainerFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final int getLayout() {
        return R.layout.__res_0x7f0d03a1;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/phone/passwordlogin/AccountPhonePasswordContainerFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "AccountPhonePasswordContainerFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getSuggestMethod() {
        return "password";
    }

    @Override // X.InterfaceC798150VCo
    public final boolean lb() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final Step aW() {
        return this.R;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final boolean eW() {
        return this.S;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final Integer HV() {
        return Integer.valueOf(R.string.__res_0x7f1154a1);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final DuxAccountActionButton gW() {
        return tW();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final Function0<Unit> zV() {
        return new ALambdaS850S0100000_19(this, 239);
    }

    @Override // X.InterfaceC798150VCo
    public final C0VD0 AC() {
        AccountPadThemeComponent accountPadThemeComponentUW = uW();
        if (accountPadThemeComponentUW != null) {
            return accountPadThemeComponentUW.AC();
        }
        return C796860V7p.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean TV() {
        AccountPadThemeComponent accountPadThemeComponentUW = uW();
        if (accountPadThemeComponentUW != null && accountPadThemeComponentUW.LJ()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return String.valueOf(Step.PHONE_PASSWORD_LOGIN.getValue());
    }

    public final DmtTextView getTitleView() {
        return (DmtTextView) this.H0.getValue(this, v1[5]);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        AccountPhoneNumberInputView accountPhoneNumberInputViewWW = wW();
        if (accountPhoneNumberInputViewWW != null) {
            accountPhoneNumberInputViewWW.clear();
        }
    }

    public final AccountPasswordInputView pW() {
        return (AccountPasswordInputView) this.V.getValue(this, v1[0]);
    }

    public final DmtTextView rW() {
        return (DmtTextView) this.P0.getValue(this, v1[8]);
    }

    public final DmtTextView sW() {
        return (DmtTextView) this.b1.getValue(this, v1[10]);
    }

    public final DuxAccountActionButton tW() {
        return (DuxAccountActionButton) this.f8417X.getValue(this, v1[2]);
    }

    public final AccountPadThemeComponent uW() {
        return (AccountPadThemeComponent) this.Z.getValue(this, v1[4]);
    }

    public final EditText vW() {
        AccountPasswordInputView accountPasswordInputViewPW = pW();
        if (accountPasswordInputViewPW != null) {
            return accountPasswordInputViewPW.getPasswordEditText();
        }
        return null;
    }

    public final AccountPhoneNumberInputView wW() {
        return (AccountPhoneNumberInputView) this.L0.getValue(this, v1[7]);
    }

    public final AccountPrivacyView yW() {
        return (AccountPrivacyView) this.V0.getValue(this, v1[9]);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        EditText editTextVW = vW();
        if (editTextVW != null) {
            editTextVW.setOnFocusChangeListener(null);
        }
        oW();
    }

    public final void oW() {
        AccountPhoneNumberInputView accountPhoneNumberInputViewWW = wW();
        if (accountPhoneNumberInputViewWW != null) {
            accountPhoneNumberInputViewWW.clearFocus();
        }
        EditText editTextVW = vW();
        if (editTextVW != null) {
            editTextVW.clearFocus();
        }
        KeyboardUtils.dismissKeyboard(wW());
        KeyboardUtils.dismissKeyboard(vW());
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onBackPressed() {
        FragmentManager supportFragmentManager;
        BaseDYLoginActivity baseDYLoginActivity;
        LoginMethodController loginMethodControllerB4;
        FragmentActivity activity = getActivity();
        if (activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null && supportFragmentManager.getBackStackEntryCount() == 1) {
            FragmentActivity activity2 = getActivity();
            if ((activity2 instanceof BaseDYLoginActivity) && (baseDYLoginActivity = (BaseDYLoginActivity) activity2) != null && (loginMethodControllerB4 = baseDYLoginActivity.B4()) != null) {
                loginMethodControllerB4.LIZ(Step.LAST_LOGIN_METHOD, this);
            }
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        ConstraintLayout constraintLayoutLIZLLL;
        super.onResume();
        AccountRootComponent accountRootComponentDW = dW();
        if (accountRootComponentDW != null && (constraintLayoutLIZLLL = accountRootComponentDW.LIZLLL()) != null) {
            TimonTransmit.android_view_View_postDelayed(constraintLayoutLIZLLL, new Runnable() { // from class: X.0V71
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AccountPhoneNumberInputView accountPhoneNumberInputViewWW;
                    DmtEditText editText;
                    if (this.a.MV() && (accountPhoneNumberInputViewWW = this.a.wW()) != null && (editText = accountPhoneNumberInputViewWW.getEditText()) != null) {
                        AccountPhonePasswordContainerFragment accountPhonePasswordContainerFragment = this.a;
                        if (String.valueOf(editText.getText()).length() == 0) {
                            editText.requestFocus();
                            KeyboardUtils.openKeyboardImplicit(editText);
                        } else {
                            EditText editTextVW = accountPhonePasswordContainerFragment.vW();
                            if (editTextVW != null) {
                                editTextVW.requestFocus();
                            }
                            KeyboardUtils.openKeyboardImplicit(accountPhonePasswordContainerFragment.vW());
                        }
                    }
                }
            }, 500L);
        }
        EditText editTextVW = vW();
        if (editTextVW != null) {
            editTextVW.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.0V70
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    AccountPasswordInputView accountPasswordInputViewPW = this.a.pW();
                    if (accountPasswordInputViewPW != null) {
                        accountPasswordInputViewPW.H1(z);
                    }
                }
            });
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AccountPhonePasswordContainerFragment.class, "accountPasswordInputComponent", "getAccountPasswordInputComponent()Lcom/ss/android/ugc/aweme/account/business/ui/AccountPasswordInputView;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AccountPhonePasswordContainerFragment.class, "otherLoginSectionView", "getOtherLoginSectionView()Lcom/ss/android/ugc/aweme/account/business/ui/AccountOtherLoginSectionView;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AccountPhonePasswordContainerFragment.class, "loginBtn", "getLoginBtn()Lcom/ss/android/ugc/aweme/account/business/ui/DuxAccountActionButton;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AccountPhonePasswordContainerFragment.class, "keyboardFloatingComponent", "getKeyboardFloatingComponent()Lcom/ss/android/ugc/aweme/account/business/ui/AccountPadKeyboardComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(AccountPhonePasswordContainerFragment.class, "padThemeComponent", "getPadThemeComponent()Lcom/ss/android/ugc/aweme/account/business/ui/AccountPadThemeComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(AccountPhonePasswordContainerFragment.class, "titleView", "getTitleView()Lcom/bytedance/ies/dmt/ui/widget/DmtTextView;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(AccountPhonePasswordContainerFragment.class, "titleInBarView", "getTitleInBarView()Lcom/bytedance/ies/dmt/ui/widget/DmtTextView;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(AccountPhonePasswordContainerFragment.class, "phoneInputView", "getPhoneInputView()Lcom/ss/android/ugc/aweme/account/business/ui/AccountPhoneNumberInputView;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(AccountPhonePasswordContainerFragment.class, "errorHintTextView", "getErrorHintTextView()Lcom/bytedance/ies/dmt/ui/widget/DmtTextView;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(AccountPhonePasswordContainerFragment.class, "privacyView", "getPrivacyView()Lcom/ss/android/ugc/aweme/account/business/ui/AccountPrivacyView;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(AccountPhonePasswordContainerFragment.class, "findPasswordView", "getFindPasswordView()Lcom/bytedance/ies/dmt/ui/widget/DmtTextView;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(AccountPhonePasswordContainerFragment.class, "loginBySms", "getLoginBySms()Lcom/bytedance/dux/text/DuxTextView;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(AccountPhonePasswordContainerFragment.class, "phoneNumberViewLineSplit", "getPhoneNumberViewLineSplit()Landroid/view/View;", 0);
        Reflection.property1(propertyReference1Impl13);
        v1 = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13};
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        boolean z;
        boolean z2;
        boolean z3;
        C0VB8 c0vb8;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        super.onStart();
        if (C0VCD.LIZIZ(getArguments(), this.T) && (c0vb8 = this.T) != null && (mediatorLiveData = c0vb8.a) != null) {
            mediatorLiveData.setValue(C0VCD.LIZ(c0vb8, getActivity()));
        }
        C0VB8 c0vb82 = this.T;
        if (c0vb82 != null) {
            if (c0vb82.c && !c0vb82.e) {
                z = true;
            } else {
                z = false;
            }
            c0vb82.b = z;
            c0vb82.Zk1();
            PhoneNumberUtil.PhoneNumber value = c0vb82.a.getValue();
            if (value != null) {
                AccountPhoneNumberInputView accountPhoneNumberInputViewWW = wW();
                if (accountPhoneNumberInputViewWW != null) {
                    C0VB8 c0vb83 = this.T;
                    if (c0vb83 != null) {
                        z3 = c0vb83.c;
                    } else {
                        z3 = false;
                    }
                    accountPhoneNumberInputViewWW.I1(value, z3);
                }
                if (!c0vb82.e && PhoneNumberUtil.LJ(value)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                c0vb82.d = z2;
            }
        }
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_suggest_method", "password"), TuplesKt.to("phone_password_show", ProfileManager.VERSION)));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("login_notify", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.phone.passwordlogin.AccountPhonePasswordContainerFragment", "com.ss.android.ugc.aweme.account.business.phone.passwordlogin.AccountPhonePasswordContainerFragment", "onStart", "()V", "0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v28, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v2 */
    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final void YV() {
        AccountRootComponent accountRootComponentDW = dW();
        String string = null;
        if (accountRootComponentDW != null) {
            accountRootComponentDW.LJ(this, new C799900VJh(null, 63), new ALambdaS903S0100000_19(this, 223));
        }
        AccountHeaderView accountHeaderView = this.A;
        if (accountHeaderView != null) {
            accountHeaderView.setInterceptLeftClick(new ALambdaS850S0100000_19(this, ReportExperiment.MASK_REPORT));
        }
        DmtTextView titleView = getTitleView();
        if (titleView != null) {
            getArguments();
            titleView.setText(C0VJ6.LIZJ(getContext()));
            C798560VEd.LIZ(titleView);
        }
        AccountPasswordInputView accountPasswordInputViewPW = pW();
        if (accountPasswordInputViewPW != null) {
            accountPasswordInputViewPW.D1(this, new C0VGI(null, 31), AFLambdaS377S0000000_19.get$arr$(206));
        }
        AccountPhoneNumberInputView accountPhoneNumberInputViewWW = wW();
        if (accountPhoneNumberInputViewWW != null) {
            accountPhoneNumberInputViewWW.setClearClickListener(new ACListenerS40S0100000_2(this, 1292));
            accountPhoneNumberInputViewWW.setOnPhoneNumberChangedListener(new InterfaceC799170VGm() { // from class: X.0V7o
                @Override // X.InterfaceC799170VGm
                public final void onDelete() {
                    AccountMobHelper.LJIIIIZZ(this.LIZ, "keyboard");
                }
            });
            DmtEditText editText = accountPhoneNumberInputViewWW.getEditText();
            C796060V4n c796060V4n = new C796060V4n();
            c796060V4n.a = new ALambdaS903S0100000_19(this, 218);
            editText.addTextChangedListener(c796060V4n);
            accountPhoneNumberInputViewWW.getEditText().setImeOptions(5);
            accountPhoneNumberInputViewWW.setPhoneNumberWatcher(new C0VB6() { // from class: X.0V6v
                @Override // X.C0VB6
                public final void LIZ(PhoneNumberUtil.PhoneNumber phoneNumber, int i) {
                    Editable text;
                    boolean z;
                    int i2;
                    DuxAccountActionButton duxAccountActionButtonTW;
                    MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
                    AccountPhoneNumberInputView accountPhoneNumberInputViewWW2;
                    final AccountPhonePasswordContainerFragment accountPhonePasswordContainerFragment = this.LIZ;
                    Intrinsics.checkNotNull(phoneNumber);
                    boolean z2 = false;
                    if (i != 0) {
                        if (i == 1) {
                            C0VB8 c0vb8 = accountPhonePasswordContainerFragment.T;
                            if (c0vb8 != null && c0vb8.c && (accountPhoneNumberInputViewWW2 = accountPhonePasswordContainerFragment.wW()) != null) {
                                accountPhoneNumberInputViewWW2.E1();
                            }
                            View view = (View) accountPhonePasswordContainerFragment.p1.getValue(accountPhonePasswordContainerFragment, AccountPhonePasswordContainerFragment.v1[12]);
                            if (view != null) {
                                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0V6w
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        AccountPasswordInputView accountPasswordInputViewPW2;
                                        AccountPhonePasswordContainerFragment accountPhonePasswordContainerFragment2 = accountPhonePasswordContainerFragment;
                                        View view2 = (View) accountPhonePasswordContainerFragment2.p1.getValue(accountPhonePasswordContainerFragment2, AccountPhonePasswordContainerFragment.v1[12]);
                                        if (view2 != null && (accountPasswordInputViewPW2 = accountPhonePasswordContainerFragment.pW()) != null) {
                                            accountPasswordInputViewPW2.I1(view2.getLeft());
                                        }
                                    }
                                });
                            }
                        }
                    } else {
                        C0VB8 c0vb82 = accountPhonePasswordContainerFragment.T;
                        if (c0vb82 != null) {
                            c0vb82.Yk1();
                        }
                    }
                    C0VB8 c0vb83 = accountPhonePasswordContainerFragment.T;
                    if (c0vb83 != null && (mediatorLiveData = c0vb83.a) != null) {
                        mediatorLiveData.setValue(phoneNumber);
                    }
                    C0VB8 c0vb84 = accountPhonePasswordContainerFragment.T;
                    if (c0vb84 != null) {
                        c0vb84.e = true;
                    }
                    boolean zLJ = PhoneNumberUtil.LJ(phoneNumber);
                    EditText editTextVW = accountPhonePasswordContainerFragment.vW();
                    if (editTextVW != null) {
                        text = editTextVW.getText();
                    } else {
                        text = null;
                    }
                    if (String.valueOf(text).length() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    DuxAccountActionButton duxAccountActionButtonTW2 = accountPhonePasswordContainerFragment.tW();
                    if (duxAccountActionButtonTW2 != null) {
                        if (zLJ && z) {
                            z2 = true;
                        }
                        duxAccountActionButtonTW2.setEnabled(z2);
                    }
                    AhaUtil.Companion.getClass();
                    if (zLJ) {
                        i2 = R.string.__res_0x7f116829;
                    } else {
                        i2 = R.string.__res_0x7f1154a6;
                    }
                    String strLJFF = C817760Vvn.LJFF(i2);
                    if (strLJFF != null && (duxAccountActionButtonTW = accountPhonePasswordContainerFragment.tW()) != null) {
                        duxAccountActionButtonTW.setActionDisableToastText(strLJFF);
                    }
                    String rawInput = phoneNumber.getRawInput();
                    Intrinsics.checkNotNullExpressionValue(rawInput, "getRawInput(...)");
                    C796700V6z.LIZ(accountPhonePasswordContainerFragment, rawInput, "login_phone_password");
                }
            });
        }
        EditText editTextVW = vW();
        if (editTextVW != null) {
            C796060V4n c796060V4n2 = new C796060V4n();
            c796060V4n2.a = new ALambdaS903S0100000_19(this, 219);
            editTextVW.addTextChangedListener(c796060V4n2);
        }
        EditText editTextVW2 = vW();
        if (editTextVW2 != null) {
            editTextVW2.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0V7n
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                    DuxAccountActionButton duxAccountActionButtonTW = this.a.tW();
                    if (duxAccountActionButtonTW != null) {
                        return duxAccountActionButtonTW.performClick();
                    }
                    return false;
                }
            });
        }
        EditText editTextVW3 = vW();
        if (editTextVW3 != null) {
            C796060V4n c796060V4n3 = new C796060V4n();
            c796060V4n3.a = new ALambdaS903S0100000_19(this, 220);
            editTextVW3.addTextChangedListener(c796060V4n3);
        }
        EditText editTextVW4 = vW();
        if (editTextVW4 != null) {
            editTextVW4.setImeOptions(5);
        }
        AccountPrivacyView accountPrivacyViewYW = yW();
        if (accountPrivacyViewYW != null) {
            accountPrivacyViewYW.LIZJ(this);
        }
        AccountPrivacyView accountPrivacyViewYW2 = yW();
        if (accountPrivacyViewYW2 != null) {
            ViewExtensionsKt.LJIIIIZZ(accountPrivacyViewYW2);
        }
        if (getActivity() != null) {
            Lazy lazy = AccountSpannableFactory.LIZ;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            Spannable spannableLJII = AccountSpannableFactory.LJII(contextRequireContext, true);
            AccountPrivacyView accountPrivacyViewYW3 = yW();
            if (accountPrivacyViewYW3 != null) {
                accountPrivacyViewYW3.setPrivacySpannable(spannableLJII);
            }
            AccountPrivacyView accountPrivacyViewYW4 = yW();
            if (accountPrivacyViewYW4 != null) {
                AccountPrivacyView.LJIIIIZZ(accountPrivacyViewYW4, MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", getEnterFrom()), TuplesKt.to("enter_method", getEnterMethod()), TuplesKt.to("login_suggest_method", "password"), TuplesKt.to("login_panel_type", getPanelType())), spannableLJII, null, 12);
            }
        }
        if (getActivity() != null) {
            DmtTextView dmtTextViewSW = sW();
            if (dmtTextViewSW != null) {
                dmtTextViewSW.setText("忘记密码");
            }
            DmtTextView dmtTextViewSW2 = sW();
            if (dmtTextViewSW2 != null) {
                C0VA9.LIZIZ(dmtTextViewSW2);
            }
        }
        DmtTextView dmtTextViewSW3 = sW();
        if (dmtTextViewSW3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextViewSW3, new ACListenerS43S0100000_6(this, 390));
        }
        DuxAccountActionButton duxAccountActionButtonTW = tW();
        if (duxAccountActionButtonTW != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxAccountActionButtonTW, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.phone.passwordlogin.AccountPhonePasswordContainerFragment$initLoginButton$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, AccountPhonePasswordContainerFragment$initLoginButton$1.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(AccountPhonePasswordContainerFragment$initLoginButton$1 accountPhonePasswordContainerFragment$initLoginButton$1, View view) {
                    PhoneNumberUtil.PhoneNumber phoneNumber;
                    long j;
                    String simpleName;
                    MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
                    DmtTextView dmtTextViewRW = accountPhonePasswordContainerFragment$initLoginButton$1.a.rW();
                    if (dmtTextViewRW != null) {
                        dmtTextViewRW.setVisibility(8);
                    }
                    C0VB8 c0vb8 = accountPhonePasswordContainerFragment$initLoginButton$1.a.T;
                    if (c0vb8 == null || (mediatorLiveData = c0vb8.a) == null || (phoneNumber = mediatorLiveData.getValue()) == null) {
                        phoneNumber = new PhoneNumberUtil.PhoneNumber();
                    }
                    if (!PhoneNumberUtil.LJ(phoneNumber)) {
                        C793990UyY.LIZ = "PhoneNumberIsWrong";
                        AccountLoginAlogHelper.LIZJ("", "PhoneNumberIsWrong", AccountLoginAlogHelper.ALogLoginPart.PHONE_NUMBER_INVALID, AccountLoginAlogHelper.ALogLoginMethod.PHONE_NUMBER_PASS);
                        AccountPhonePasswordContainerFragment accountPhonePasswordContainerFragment = accountPhonePasswordContainerFragment$initLoginButton$1.a;
                        String string2 = accountPhonePasswordContainerFragment.getString(R.string.__res_0x7f11b8df);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        accountPhonePasswordContainerFragment.showErrorToast(string2);
                    } else {
                        if (accountPhonePasswordContainerFragment$initLoginButton$1.a.isKeyBoardOpen()) {
                            accountPhonePasswordContainerFragment$initLoginButton$1.a.oW();
                            j = 100;
                        } else {
                            j = 0;
                        }
                        final AccountPhonePasswordContainerFragment accountPhonePasswordContainerFragment2 = accountPhonePasswordContainerFragment$initLoginButton$1.a;
                        TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: com.ss.android.ugc.aweme.account.business.phone.passwordlogin.AccountPhonePasswordContainerFragment$initLoginButton$1.1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                AccountPrivacyView accountPrivacyViewYW5 = accountPhonePasswordContainerFragment2.yW();
                                if (accountPrivacyViewYW5 != null) {
                                    AccountPhonePasswordContainerFragment accountPhonePasswordContainerFragment3 = accountPhonePasswordContainerFragment2;
                                    AccountPrivacyView.LJI(accountPrivacyViewYW5, accountPhonePasswordContainerFragment3, new ALambdaS850S0100000_19(accountPhonePasswordContainerFragment3, 241), 2);
                                }
                            }
                        }, j);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(accountPhonePasswordContainerFragment$initLoginButton$1.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.pho11.passwordlogin.AccountPhonePasswordContainerFragment$initLoginButton$1", "com_ss_android_ugc_aweme_account_business_phone_passwordlogin_AccountPhonePasswordContainerFragment$initLoginButton$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        DuxAccountActionButton duxAccountActionButtonTW2 = tW();
        if (duxAccountActionButtonTW2 != null) {
            duxAccountActionButtonTW2.setEnabled(false);
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope.getCallResult().value = Boolean.TRUE;
        callScope.setHasMatched(true);
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        boolean zBooleanValue = ((Boolean) callScope.getCallResult().value).booleanValue();
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 242));
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("need_hide_login_way", "");
        }
        ?? r15 = 0;
        AccountThirdPartyLoginDialog accountThirdPartyLoginDialog = new AccountThirdPartyLoginDialog(fragmentActivityRequireActivity, (BaseAccountFlowFragment) this, string, "password", zBooleanValue, KV(), (boolean) (0 == true ? 1 : 0), (boolean) (0 == true ? 1 : 0), (boolean) (0 == true ? 1 : 0), (ThirdPartyClickListener) lazy2.getValue(), 960);
        this.u1 = accountThirdPartyLoginDialog;
        Intrinsics.checkNotNull(accountThirdPartyLoginDialog);
        accountThirdPartyLoginDialog.LIZIZ();
        AccountPrivacyView accountPrivacyViewYW5 = yW();
        if (accountPrivacyViewYW5 != null) {
            ((ThirdPartyClickListener) lazy2.getValue()).LJFF = new AccountPhonePasswordContainerFragment$initOtherLoginSection$1$1(accountPrivacyViewYW5);
        }
        C796830V7m c796830V7m = this.W;
        KProperty<Object>[] kPropertyArr = v1;
        AccountOtherLoginSectionView accountOtherLoginSectionView = (AccountOtherLoginSectionView) c796830V7m.getValue(this, kPropertyArr[1]);
        if (accountOtherLoginSectionView != null) {
            r15 = 0;
            accountOtherLoginSectionView.D1(this, new C803430VWw(false, 0, false, false, false, false, false, false, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME), new ALambdaS903S0100000_19(this, 222));
        }
        View view = (View) this.g1.getValue(this, kPropertyArr[11]);
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 1293));
        }
        AccountPadKeyboardComponent accountPadKeyboardComponent = (AccountPadKeyboardComponent) this.f8418Y.getValue(this, kPropertyArr[3]);
        if (accountPadKeyboardComponent != null) {
            accountPadKeyboardComponent.LIZJ(this, new C0VJV(r15), new ALambdaS903S0100000_19(this, 221));
        }
        AccountPadThemeComponent accountPadThemeComponentUW = uW();
        if (accountPadThemeComponentUW != null) {
            accountPadThemeComponentUW.LIZJ(this, new C0V8H(getArguments(), (boolean) r15, (boolean) r15), AFLambdaS377S0000000_19.get$arr$(205));
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final void mW(int i) {
        super.mW(i);
        AccountPadKeyboardComponent accountPadKeyboardComponent = (AccountPadKeyboardComponent) this.f8418Y.getValue(this, v1[3]);
        if (accountPadKeyboardComponent != null) {
            accountPadKeyboardComponent.LJ(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void showErrorToast(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.U = false;
        DmtTextView dmtTextViewRW = rW();
        if (dmtTextViewRW != null) {
            dmtTextViewRW.setText(message);
        }
        DmtTextView dmtTextViewRW2 = rW();
        if (dmtTextViewRW2 != null) {
            dmtTextViewRW2.setVisibility(0);
        }
        DmtTextView dmtTextViewRW3 = rW();
        if (dmtTextViewRW3 != null) {
            C0VA9.LIZ(dmtTextViewRW3, message);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final void lW(int i) {
        SmartImageView smartImageViewLIZIZ;
        DmtTextView titleView;
        SmartImageView smartImageViewLIZIZ2;
        if (BV().LIZ() && this.G == null && (titleView = getTitleView()) != null) {
            AccountPadThemeComponent accountPadThemeComponentUW = uW();
            if (accountPadThemeComponentUW != null) {
                smartImageViewLIZIZ2 = accountPadThemeComponentUW.LIZIZ();
            } else {
                smartImageViewLIZIZ2 = null;
            }
            this.G = new C0VLE(this, smartImageViewLIZIZ2, titleView, this.A, C1258404pP.LIZIZ(LoginThemeResHelper.LIZ(FV()), "#ff000000"), C1258404pP.LIZIZ(LoginThemeResHelper.LIZIZ(FV()), "#161823"));
        }
        AccountPadThemeComponent accountPadThemeComponentUW2 = uW();
        if (accountPadThemeComponentUW2 != null) {
            accountPadThemeComponentUW2.LIZLLL(i, BV(), this.G);
        }
        AccountPadKeyboardComponent accountPadKeyboardComponent = (AccountPadKeyboardComponent) this.f8418Y.getValue(this, v1[3]);
        if (accountPadKeyboardComponent != null) {
            AccountPadThemeComponent accountPadThemeComponentUW3 = uW();
            boolean z = false;
            if (accountPadThemeComponentUW3 != null && (smartImageViewLIZIZ = accountPadThemeComponentUW3.LIZIZ()) != null && smartImageViewLIZIZ.getVisibility() == 0) {
                z = true;
            }
            accountPadKeyboardComponent.LIZLLL(i, !z);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final void ZV(Step nextStep, Bundle bundle) {
        Intrinsics.checkNotNullParameter(nextStep, "nextStep");
        super.ZV(nextStep, bundle);
        if (bundle == null && (bundle = getArguments()) == null) {
            bundle = new Bundle();
        }
        C0V5I.LJII(this, nextStep, Boolean.TRUE, null, bundle);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void UV(int i, String message) {
        boolean z;
        Intrinsics.checkNotNullParameter(message, "message");
        if (i == 1467) {
            z = true;
        } else {
            z = false;
        }
        this.U = z;
        DmtTextView dmtTextViewRW = rW();
        if (dmtTextViewRW != null) {
            dmtTextViewRW.setText(message);
        }
        DmtTextView dmtTextViewRW2 = rW();
        if (dmtTextViewRW2 != null) {
            dmtTextViewRW2.setVisibility(0);
        }
        DmtTextView dmtTextViewRW3 = rW();
        if (dmtTextViewRW3 != null) {
            C0VA9.LIZ(dmtTextViewRW3, message);
        }
        AccountMobHelper.LJIILLIIL(this, new C798140VCn("red_words", "failure", message), false, null);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.T = (C0VB8) ViewModelProviders.of(activity).get(C0VB8.class);
        }
        super.onViewCreated(view, bundle);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("phone_login_enter_password", new C793650Uy0().LIZ, "com.ss.android.ugc.aweme.account.business.phone.passwordlogin.AccountPhonePasswordContainerFragment", "com.ss.android.ugc.aweme.account.business.phone.passwordlogin.AccountPhonePasswordContainerFragment", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "0");
    }
}
