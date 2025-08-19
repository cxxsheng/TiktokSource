package com.ss.android.ugc.aweme.account.business.phone.maillogin;

import X.C0V5I;
import X.C0V5M;
import X.C0V8G;
import X.C0VGK;
import X.C0XNL;
import X.C1EHZ;
import X.C793650Uy0;
import X.C796880V7r;
import X.C797210V8y;
import X.C803430VWw;
import Y.ACListenerS43S0100000_6;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.AccountSpannableFactory;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.phone.ui.AccountThirdPartyLoginDialog;
import com.ss.android.ugc.aweme.account.business.ui.AccountActionState;
import com.ss.android.ugc.aweme.account.business.ui.AccountFloatingWithKeyboardView;
import com.ss.android.ugc.aweme.account.business.ui.AccountOtherLoginSectionView;
import com.ss.android.ugc.aweme.account.business.ui.AccountOverseasInputComponent;
import com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyView;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.business.ui.ThirdPartyClickListener;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS123S0101000_19;
import kotlin.jvm.internal.ALambdaS29S0010000_19;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.ALambdaS531S0200000_6;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public final class AccountOverseasEmailInputEmailContainerFragment extends BaseAccountLoginFragment {
    public AccountOverseasInputComponent H0;
    public View L0;
    public C0V5M S;
    public DuxAccountActionButton T;
    public AccountPrivacyView U;
    public DuxTextView V;
    public boolean V0;
    public DuxTextView W;

    /* renamed from: X, reason: collision with root package name */
    public AccountThirdPartyLoginDialog f8412X;

    /* renamed from: Y, reason: collision with root package name */
    public AccountOtherLoginSectionView f8413Y;
    public AccountFloatingWithKeyboardView Z;
    public boolean b1;
    public final Step R = Step.EMAIL_SMS_LOGIN;
    public final Lazy P0 = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 229));

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "AccountOverseasEmailInputEmailContainerFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final int getLayout() {
        return R.layout.__res_0x7f0d039f;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/phone/maillogin/AccountOverseasEmailInputEmailContainerFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "AccountOverseasEmailInputEmailContainerFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getSuggestMethod() {
        return "email_sms";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final Step aW() {
        return this.R;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final DuxAccountActionButton gW() {
        return this.T;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final Integer HV() {
        return Integer.valueOf(R.string.__res_0x7f1154a1);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return String.valueOf(Step.EMAIL_SMS_LOGIN.getValue());
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        C1EHZ<C0VGK> uiStateDiffer;
        super.onPause();
        AccountOverseasInputComponent accountOverseasInputComponent = this.H0;
        if (accountOverseasInputComponent != null && (uiStateDiffer = accountOverseasInputComponent.getUiStateDiffer()) != null) {
            uiStateDiffer.LIZLLL(AFLambdaS377S0000000_19.get$arr$(201));
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        View view;
        super.onResume();
        if (C0V8G.LIZIZ(this) && (view = this.L0) != null) {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountOverseasEmailInputEmailContainerFragment.onResume.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AccountOverseasInputComponent accountOverseasInputComponent;
                    C1EHZ<C0VGK> uiStateDiffer;
                    if (AccountOverseasEmailInputEmailContainerFragment.this.MV() && (accountOverseasInputComponent = AccountOverseasEmailInputEmailContainerFragment.this.H0) != null && (uiStateDiffer = accountOverseasInputComponent.getUiStateDiffer()) != null) {
                        uiStateDiffer.LIZLLL(AFLambdaS377S0000000_19.get$arr$(202));
                    }
                }
            }, 500L);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void showErrorToast(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        DuxAccountActionButton duxAccountActionButton = this.T;
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setState(AccountActionState.NORMAL);
        }
        DuxTextView duxTextView = this.V;
        if (duxTextView != null) {
            duxTextView.setVisibility(0);
            duxTextView.setText(message);
            duxTextView.announceForAccessibility(message);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String string;
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.S = (C0V5M) ViewModelProviders.of(activity).get(C0V5M.class);
            Bundle arguments = getArguments();
            if (arguments != null) {
                string = arguments.getString("need_hide_login_way", "");
            } else {
                string = null;
            }
            boolean z = false;
            AccountThirdPartyLoginDialog accountThirdPartyLoginDialog = new AccountThirdPartyLoginDialog(activity, this, string, "email_sms", z, z, C0V5I.LJFF(this), C0V5I.LJFF(this), C0V5I.LJ(this), (ThirdPartyClickListener) this.P0.getValue(), 96);
            this.f8412X = accountThirdPartyLoginDialog;
            accountThirdPartyLoginDialog.LIZIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String str;
        boolean z;
        boolean z2;
        String value;
        MediatorLiveData<String> mediatorLiveData;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.L0 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.root_view);
        this.T = (DuxAccountActionButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jx__res_0x7f0a439c);
        this.U = (AccountPrivacyView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u4s);
        this.W = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p0__res_0x7f0a6a58);
        this.f8413Y = (AccountOtherLoginSectionView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sry);
        this.Z = (AccountFloatingWithKeyboardView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nw1);
        this.V = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hv7);
        this.H0 = (AccountOverseasInputComponent) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hla);
        View view2 = this.L0;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountOverseasEmailInputEmailContainerFragment$initRootView$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    ViewEventTracker.onViewClick(view3);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view3);
                    } else {
                        OperateMonitor.onClick(view3, AccountOverseasEmailInputEmailContainerFragment$initRootView$1.class.getName());
                        LIZ(this, view3);
                    }
                }

                public static void LIZ(AccountOverseasEmailInputEmailContainerFragment$initRootView$1 accountOverseasEmailInputEmailContainerFragment$initRootView$1, View view3) {
                    String simpleName;
                    C1EHZ<C0VGK> uiStateDiffer;
                    AccountOverseasInputComponent accountOverseasInputComponent = accountOverseasEmailInputEmailContainerFragment$initRootView$1.a.H0;
                    if (accountOverseasInputComponent != null && (uiStateDiffer = accountOverseasInputComponent.getUiStateDiffer()) != null) {
                        uiStateDiffer.LIZLLL(AFLambdaS377S0000000_19.get$arr$(CameraPositionSearchWaitTime.DEFAULT));
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(accountOverseasEmailInputEmailContainerFragment$initRootView$1.toString());
                            sb.append(',');
                            if (view3 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view3.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.pho11.mai28.AccountOverseasEmailInputEmailContainerFragment$initRootView$1", "com_ss_android_ugc_aweme_account_business_phone_maillogin_AccountOverseasEmailInputEmailContainerFragment$initRootView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        DuxAccountActionButton duxAccountActionButton = this.T;
        if (duxAccountActionButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxAccountActionButton, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountOverseasEmailInputEmailContainerFragment$initSendCodeView$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    ViewEventTracker.onViewClick(view3);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view3);
                    } else {
                        OperateMonitor.onClick(view3, AccountOverseasEmailInputEmailContainerFragment$initSendCodeView$1.class.getName());
                        LIZ(this, view3);
                    }
                }

                public static void LIZ(AccountOverseasEmailInputEmailContainerFragment$initSendCodeView$1 accountOverseasEmailInputEmailContainerFragment$initSendCodeView$1, View view3) {
                    long j;
                    C1EHZ<C0VGK> uiStateDiffer;
                    String simpleName;
                    if (!NetworkUtils.isNetworkAvailable(accountOverseasEmailInputEmailContainerFragment$initSendCodeView$1.a.getContext())) {
                        AccountOverseasEmailInputEmailContainerFragment accountOverseasEmailInputEmailContainerFragment = accountOverseasEmailInputEmailContainerFragment$initSendCodeView$1.a;
                        String string = accountOverseasEmailInputEmailContainerFragment.getString(R.string.network_unavailable);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        accountOverseasEmailInputEmailContainerFragment.showErrorToast(string);
                    } else {
                        final AccountOverseasEmailInputEmailContainerFragment accountOverseasEmailInputEmailContainerFragment2 = accountOverseasEmailInputEmailContainerFragment$initSendCodeView$1.a;
                        final ALambdaS850S0100000_19 aLambdaS850S0100000_19 = new ALambdaS850S0100000_19(accountOverseasEmailInputEmailContainerFragment2, 228);
                        if (accountOverseasEmailInputEmailContainerFragment2.isKeyBoardOpen()) {
                            AccountOverseasInputComponent accountOverseasInputComponent = accountOverseasEmailInputEmailContainerFragment2.H0;
                            if (accountOverseasInputComponent != null && (uiStateDiffer = accountOverseasInputComponent.getUiStateDiffer()) != null) {
                                uiStateDiffer.LIZLLL(AFLambdaS377S0000000_19.get$arr$(203));
                            }
                            j = 100;
                        } else {
                            j = 0;
                        }
                        accountOverseasEmailInputEmailContainerFragment2.V0 = true;
                        ThreadUtils.LIZJ(j, new Runnable() { // from class: com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountOverseasEmailInputEmailContainerFragment$remindAcceptPrivacy$2
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                AccountOverseasEmailInputEmailContainerFragment accountOverseasEmailInputEmailContainerFragment3 = accountOverseasEmailInputEmailContainerFragment2;
                                accountOverseasEmailInputEmailContainerFragment3.V0 = false;
                                AccountPrivacyView accountPrivacyView = accountOverseasEmailInputEmailContainerFragment3.U;
                                if (accountPrivacyView != null) {
                                    AccountPrivacyView.LJI(accountPrivacyView, accountOverseasEmailInputEmailContainerFragment3, new ALambdaS531S0200000_6(accountOverseasEmailInputEmailContainerFragment3, (AccountOverseasEmailInputEmailContainerFragment) aLambdaS850S0100000_19, (Function0<Unit>) 56), 2);
                                }
                            }
                        });
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(accountOverseasEmailInputEmailContainerFragment$initSendCodeView$1.toString());
                            sb.append(',');
                            if (view3 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view3.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.pho11.mai28.AccountOverseasEmailInputEmailContainerFragment$initSendCodeView$1", "com_ss_android_ugc_aweme_account_business_phone_maillogin_AccountOverseasEmailInputEmailContainerFragment$initSendCodeView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        final AccountOverseasInputComponent accountOverseasInputComponent = this.H0;
        if (accountOverseasInputComponent != null) {
            C0V5M c0v5m = this.S;
            if (c0v5m == null || (mediatorLiveData = c0v5m.e) == null || (value = mediatorLiveData.getValue()) == null) {
                value = "";
            }
            String string = getString(R.string.__res_0x7f110876);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            accountOverseasInputComponent.D1(this, new C0VGK(value, string, 33, 100, 40), new ALambdaS903S0100000_19(this, 211));
            accountOverseasInputComponent.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountOverseasEmailInputEmailContainerFragment$initEmailInputView$1$2
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view3, boolean z3) {
                    accountOverseasInputComponent.getUiStateDiffer().LIZLLL(new ALambdaS29S0010000_19(z3, 3));
                }
            });
        }
        AccountPrivacyView accountPrivacyView = this.U;
        if (accountPrivacyView != null) {
            accountPrivacyView.LIZJ(this);
            accountPrivacyView.setVisibility(0);
            Lazy lazy = AccountSpannableFactory.LIZ;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            accountPrivacyView.setPrivacySpannable(AccountSpannableFactory.LJ(contextRequireContext));
            HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", getEnterFrom()), TuplesKt.to("enter_method", getEnterMethod()), TuplesKt.to("login_suggest_method", "email_sms"), TuplesKt.to("login_panel_type", getPanelType()));
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            AccountPrivacyView.LJIIIIZZ(accountPrivacyView, mapHashMapOf, AccountSpannableFactory.LJ(contextRequireContext2), null, 12);
            accountPrivacyView.setOnCheckChangeListener(new ALambdaS903S0100000_19(this, 212));
            accountPrivacyView.setChecked(this.b1);
        }
        AccountOtherLoginSectionView accountOtherLoginSectionView = this.f8413Y;
        if (accountOtherLoginSectionView != null) {
            boolean zLJFF = C0V5I.LJFF(this);
            if (C0V5I.LJFF(this) && C797210V8y.LIZIZ.isReady()) {
                z = true;
            } else {
                z = false;
            }
            AccountThirdPartyLoginDialog accountThirdPartyLoginDialog = this.f8412X;
            if (accountThirdPartyLoginDialog != null && accountThirdPartyLoginDialog.LIZJ()) {
                z2 = true;
            } else {
                z2 = false;
            }
            accountOtherLoginSectionView.D1(this, new C803430VWw(false, zLJFF ? 1 : 0, z, false, !z2, false, false, false, 387), new ALambdaS492S0200000_19(accountOtherLoginSectionView, this, 41));
        }
        DuxTextView duxTextView = this.W;
        if (duxTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS43S0100000_6(this, 388));
        }
        final AccountFloatingWithKeyboardView accountFloatingWithKeyboardView = this.Z;
        if (accountFloatingWithKeyboardView != null) {
            accountFloatingWithKeyboardView.LIZ(this, new C796880V7r(0.0f), AFLambdaS377S0000000_19.get$arr$(198));
            AccountPrivacyView accountPrivacyView2 = this.U;
            if (accountPrivacyView2 != null) {
                accountPrivacyView2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountOverseasEmailInputEmailContainerFragment$initKeyboardFloatingView$1$2
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view3, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                        accountFloatingWithKeyboardView.getUiDiffer().LIZLLL(new ALambdaS123S0101000_19(this, i4 - i2, 1));
                    }
                });
            }
        }
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("login_suggest_method", "email_sms");
        if (C0V5I.LJFF(this) && C797210V8y.LIZIZ.isReady()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[1] = TuplesKt.to("google_is_show", str);
        appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(pairArr));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("login_notify", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountOverseasEmailInputEmailContainerFragment", "com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountOverseasEmailInputEmailContainerFragment", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "0");
    }
}
