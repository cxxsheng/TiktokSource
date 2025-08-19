package com.ss.android.ugc.aweme.account.business.phone.smslogin;

import X.C05DQ;
import X.C0V0V;
import X.C0V5I;
import X.C0V6G;
import X.C0V88;
import X.C0V89;
import X.C0V8G;
import X.C0VA9;
import X.C0VB6;
import X.C0VB8;
import X.C0VCD;
import X.C0VEN;
import X.C0X1W;
import X.C0XNL;
import X.C444980HQf;
import X.C793650Uy0;
import X.C794010Uya;
import X.C798140VCn;
import X.C798560VEd;
import X.C799930VJk;
import X.InterfaceC798150VCo;
import X.InterfaceC799170VGm;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS50S0100000_13;
import Y.AConsumerS106S0100000_19;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.Spannable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.bean.OneLoginPhoneBean;
import com.ss.android.ugc.aweme.account.business.common.AccountSpannableFactory;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.experiment.AccountSMSSendOpt;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputPhoneLogic;
import com.ss.android.ugc.aweme.account.business.phone.ui.AccountThirdPartyLoginDialog;
import com.ss.android.ugc.aweme.account.business.ui.AccountActionState;
import com.ss.android.ugc.aweme.account.business.ui.AccountPhoneNumberInputView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyView;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.business.ui.ThirdPartyClickListener;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.ss.android.ugc.aweme.account.utils.AccountPhoneValidateLoginUtils;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS132S0110000_19;
import kotlin.jvm.internal.ALambdaS531S0200000_6;
import kotlin.jvm.internal.ALambdaS544S0200000_19;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public abstract class BaseSmsLoginInputPhoneLogic extends BaseAccountLoginFragment implements InterfaceC798150VCo {
    public AccountPrivacyView H0;
    public boolean L0;
    public boolean P0;
    public ViewGroup T;
    public View U;
    public C0VB8 V;
    public AccountThirdPartyLoginDialog W;

    /* renamed from: X, reason: collision with root package name */
    public OneLoginPhoneBean f8427X;

    /* renamed from: Y, reason: collision with root package name */
    public C0V88 f8428Y;
    public String[] Z;
    public Map<Integer, View> R = new LinkedHashMap();
    public final Step S = Step.PHONE_SMS_LOGIN;
    public final Lazy V0 = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 275));
    public boolean b1 = true;
    public final C0V89 g1 = new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: X.0V89
        @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
        public final void onWindowFocusChanged(boolean z) {
            ViewTreeObserver viewTreeObserver;
            if (z) {
                this.a.oW(true, false);
                ViewGroup viewGroup = this.a.T;
                if (viewGroup != null && (viewTreeObserver = viewGroup.getViewTreeObserver()) != null) {
                    viewTreeObserver.removeOnWindowFocusChangeListener(this);
                }
            }
        }
    };

    public boolean AW() {
        return false;
    }

    public boolean BW() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getSuggestMethod() {
        return "phone_sms";
    }

    @Override // X.InterfaceC798150VCo
    public boolean lb() {
        return false;
    }

    public boolean pW() {
        return false;
    }

    public boolean tW() {
        return false;
    }

    public boolean uW() {
        return false;
    }

    public void vW() {
    }

    public boolean wW() {
        return true;
    }

    public boolean zW() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final Step aW() {
        return this.S;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public void _$_clearFindViewByIdCache() {
        this.R.clear();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final Function0<Unit> zV() {
        return new ALambdaS850S0100000_19(this, 273);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return String.valueOf(Step.PHONE_SMS_LOGIN.getValue());
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final DuxAccountActionButton gW() {
        return (DuxAccountActionButton) _$_findCachedViewById(R.id.jx__res_0x7f0a439c);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        KeyboardUtils.dismissKeyboard(_$_findCachedViewById(R.id.s_j_res_0x7f0a7f0c));
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        AccountThirdPartyLoginDialog accountThirdPartyLoginDialog = this.W;
        if (accountThirdPartyLoginDialog != null) {
            C0X1W.LIZ(accountThirdPartyLoginDialog.f8432m);
        }
        AccountPhoneNumberInputView accountPhoneNumberInputView = (AccountPhoneNumberInputView) _$_findCachedViewById(R.id.s_p_res_0x7f0a7f12);
        if (accountPhoneNumberInputView != null) {
            accountPhoneNumberInputView.clear();
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        AccountPhoneNumberInputView accountPhoneNumberInputView = (AccountPhoneNumberInputView) _$_findCachedViewById(R.id.s_p_res_0x7f0a7f12);
        if (accountPhoneNumberInputView != null) {
            accountPhoneNumberInputView.setPhoneNumberWatcher(null);
        }
        AccountPhoneNumberInputView accountPhoneNumberInputView2 = (AccountPhoneNumberInputView) _$_findCachedViewById(R.id.s_p_res_0x7f0a7f12);
        if (accountPhoneNumberInputView2 != null) {
            accountPhoneNumberInputView2.setOnPhoneNumberChangedListener(null);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        ViewGroup viewGroup;
        ViewTreeObserver viewTreeObserver;
        if (pW() && (viewGroup = this.T) != null && (viewTreeObserver = viewGroup.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnWindowFocusChangeListener(this.g1);
        }
        super.onDestroyView();
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.s_j_res_0x7f0a7f0c);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.clearFocus();
        }
    }

    public Spannable rW() {
        boolean z;
        Lazy lazy = AccountSpannableFactory.LIZ;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        Bundle arguments = getArguments();
        if (arguments != null) {
            z = arguments.getBoolean("SHOW_HALF_PAGE_WHEN_LOGIN");
        } else {
            z = false;
        }
        return AccountSpannableFactory.LJIIIZ(contextRequireContext, z, false, 28);
    }

    public final Spannable sW() {
        boolean z;
        Lazy lazy = AccountSpannableFactory.LIZ;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        Bundle arguments = getArguments();
        if (arguments != null) {
            z = arguments.getBoolean("SHOW_HALF_PAGE_WHEN_LOGIN");
        } else {
            z = false;
        }
        return AccountSpannableFactory.LJIIIZ(contextRequireContext, z, false, 28);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        ViewTreeObserver viewTreeObserver;
        super.onResume();
        if (wW() && C0V8G.LIZIZ(this)) {
            if (pW() && this.b1) {
                FragmentActivity activity = getActivity();
                if (activity != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_hasWindowFocus(activity)) {
                    oW(false, false);
                } else {
                    ViewGroup viewGroup = this.T;
                    if (viewGroup != null && (viewTreeObserver = viewGroup.getViewTreeObserver()) != null) {
                        viewTreeObserver.addOnWindowFocusChangeListener(this.g1);
                    }
                }
            } else {
                ViewGroup viewGroup2 = this.T;
                if (viewGroup2 != null) {
                    TimonTransmit.android_view_View_postDelayed(viewGroup2, new Runnable() { // from class: X.0V8D
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.oW(false, true);
                        }
                    }, 500L);
                }
            }
        }
        this.b1 = false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        Object obj;
        boolean z;
        DuxAccountActionButton duxAccountActionButton;
        boolean z2;
        boolean z3;
        C0VB8 c0vb8;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        super.onStart();
        if (C0VCD.LIZIZ(getArguments(), this.V) && (c0vb8 = this.V) != null && (mediatorLiveData = c0vb8.a) != null) {
            mediatorLiveData.setValue(C0VCD.LIZ(c0vb8, getActivity()));
        }
        C0VB8 c0vb82 = this.V;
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
                AccountPhoneNumberInputView accountPhoneNumberInputView = (AccountPhoneNumberInputView) _$_findCachedViewById(R.id.s_p_res_0x7f0a7f12);
                if (accountPhoneNumberInputView != null) {
                    C0VB8 c0vb83 = this.V;
                    if (c0vb83 != null) {
                        z3 = c0vb83.c;
                    } else {
                        z3 = false;
                    }
                    accountPhoneNumberInputView.I1(value, z3);
                }
                boolean zLJ = PhoneNumberUtil.LJ(value);
                AccountPrivacyView accountPrivacyView = this.H0;
                if ((accountPrivacyView == null || !accountPrivacyView.LJFF()) && (duxAccountActionButton = (DuxAccountActionButton) _$_findCachedViewById(R.id.jx__res_0x7f0a439c)) != null) {
                    duxAccountActionButton.setEnabled(zLJ);
                }
                if (!c0vb82.e && PhoneNumberUtil.LJ(value)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                c0vb82.d = z2;
            }
        }
        AccountPhoneNumberInputView accountPhoneNumberInputView2 = (AccountPhoneNumberInputView) _$_findCachedViewById(R.id.s_p_res_0x7f0a7f12);
        if (accountPhoneNumberInputView2 != null) {
            accountPhoneNumberInputView2.setPhoneNumberWatcher(new C0VB6() { // from class: X.0V6y
                @Override // X.C0VB6
                public final void LIZ(PhoneNumberUtil.PhoneNumber phoneNumber, int i) {
                    MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData2;
                    C0VB8 c0vb84;
                    AccountPhoneNumberInputView accountPhoneNumberInputView3;
                    BaseSmsLoginInputPhoneLogic baseSmsLoginInputPhoneLogic = this.LIZ;
                    Intrinsics.checkNotNull(phoneNumber);
                    if (i != 0) {
                        if (i == 1 && (c0vb84 = baseSmsLoginInputPhoneLogic.V) != null && c0vb84.c && (accountPhoneNumberInputView3 = (AccountPhoneNumberInputView) baseSmsLoginInputPhoneLogic._$_findCachedViewById(R.id.s_p_res_0x7f0a7f12)) != null) {
                            accountPhoneNumberInputView3.E1();
                        }
                    } else {
                        C0VB8 c0vb85 = baseSmsLoginInputPhoneLogic.V;
                        if (c0vb85 != null) {
                            c0vb85.Yk1();
                        }
                    }
                    C0VB8 c0vb86 = baseSmsLoginInputPhoneLogic.V;
                    if (c0vb86 != null && (mediatorLiveData2 = c0vb86.a) != null) {
                        mediatorLiveData2.setValue(phoneNumber);
                    }
                    C0VB8 c0vb87 = baseSmsLoginInputPhoneLogic.V;
                    if (c0vb87 != null) {
                        c0vb87.e = true;
                    }
                    baseSmsLoginInputPhoneLogic._$_findCachedViewById(R.id.hv7).setVisibility(8);
                    boolean zLJ2 = PhoneNumberUtil.LJ(phoneNumber);
                    DuxAccountActionButton duxAccountActionButton2 = (DuxAccountActionButton) baseSmsLoginInputPhoneLogic._$_findCachedViewById(R.id.jx__res_0x7f0a439c);
                    if (duxAccountActionButton2 != null) {
                        duxAccountActionButton2.setEnabled(zLJ2);
                    }
                    String rawInput = phoneNumber.getRawInput();
                    Intrinsics.checkNotNullExpressionValue(rawInput, "getRawInput(...)");
                    C796700V6z.LIZ(baseSmsLoginInputPhoneLogic, rawInput, "login_phone_sms");
                }
            });
        }
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("login_suggest_method", "phone_sms");
        String str = ProfileManager.VERSION;
        pairArr[1] = TuplesKt.to("phone_sms_show", ProfileManager.VERSION);
        if (!uW()) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[2] = TuplesKt.to("google_is_show", obj);
        if (!tW()) {
            str = "0";
        }
        pairArr[3] = TuplesKt.to("email_sms_is_show", str);
        appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(pairArr));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("login_notify", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputPhoneLogic", "com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputPhoneLogic", "onStart", "()V", "0");
        if (getContext() != null) {
            AccountPrivacyView accountPrivacyView2 = this.H0;
            if (accountPrivacyView2 != null) {
                accountPrivacyView2.setPrivacySpannable(sW());
            }
            AccountPrivacyView accountPrivacyView3 = this.H0;
            if (accountPrivacyView3 != null) {
                AccountPrivacyView.LJIIIIZZ(accountPrivacyView3, MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", getEnterFrom()), TuplesKt.to("enter_method", getEnterMethod()), TuplesKt.to("login_suggest_method", "phone_sms"), TuplesKt.to("login_panel_type", getPanelType())), rW(), null, 12);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (!z) {
            KeyboardUtils.dismissKeyboard(_$_findCachedViewById(R.id.s_j_res_0x7f0a7f0c));
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (!getUserVisibleHint()) {
            KeyboardUtils.dismissKeyboard(_$_findCachedViewById(R.id.s_j_res_0x7f0a7f0c));
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onInterceptError(JSONObject extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) _$_findCachedViewById(R.id.jx__res_0x7f0a439c);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setState(AccountActionState.NORMAL);
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public View _$_findCachedViewById(int i) {
        if (this.R == null) {
            this.R = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.R.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.R.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public void yW(final View button) {
        AccountActionState accountActionState;
        long j;
        Intrinsics.checkNotNullParameter(button, "button");
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) _$_findCachedViewById(R.id.jx__res_0x7f0a439c);
        if (duxAccountActionButton != null) {
            accountActionState = duxAccountActionButton.e;
        } else {
            accountActionState = null;
        }
        if (accountActionState == AccountActionState.LOADING) {
            return;
        }
        if (isKeyBoardOpen()) {
            KeyboardUtils.dismissKeyboard(_$_findCachedViewById(R.id.s_j_res_0x7f0a7f0c));
            j = 100;
        } else {
            j = 0;
        }
        TimonTransmit.android_view_View_postDelayed(button, new Runnable() { // from class: com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputPhoneLogic$openThirdLogin$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BaseSmsLoginInputPhoneLogic baseSmsLoginInputPhoneLogic = this.a;
                AccountPrivacyView accountPrivacyView = baseSmsLoginInputPhoneLogic.H0;
                if (accountPrivacyView != null) {
                    AccountPrivacyView.LJI(accountPrivacyView, baseSmsLoginInputPhoneLogic, new ALambdaS544S0200000_19(baseSmsLoginInputPhoneLogic, button, 27), 2);
                }
            }
        }, j);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String string;
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        this.V = (C0VB8) ViewModelProviders.of(activity).get(C0VB8.class);
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("need_hide_login_way", "");
        } else {
            string = null;
        }
        AccountThirdPartyLoginDialog accountThirdPartyLoginDialog = new AccountThirdPartyLoginDialog(activity, (BaseAccountFlowFragment) this, string, "phone_sms", zW(), false, AW(), BW(), C0V5I.LJFF(this), C0V5I.LJ(this), (ThirdPartyClickListener) this.V0.getValue());
        this.W = accountThirdPartyLoginDialog;
        Intrinsics.checkNotNull(accountThirdPartyLoginDialog);
        accountThirdPartyLoginDialog.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void showErrorToast(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) _$_findCachedViewById(R.id.jx__res_0x7f0a439c);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setState(AccountActionState.NORMAL);
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.hv7);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(0);
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id.hv7);
        if (textView != null) {
            textView.setText(message);
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.hv7);
        if (textView2 != null) {
            C0VA9.LIZ(textView2, message);
        }
        AccountMobHelper.LJIILLIIL(this, new C798140VCn("red_words", "submit", message), false, null);
    }

    public final void sendCode(PhoneNumberUtil.PhoneNumber phoneNumber) {
        C0V0V.LJIILJJIL = System.currentTimeMillis();
        if (C0V6G.LIZ(getActivity(), phoneNumber, false) != null) {
            Bundle arguments = getArguments();
            if (arguments == null) {
                arguments = new Bundle();
            }
            arguments.putInt("next_page_need_to_jump", Step.PHONE_SMS_INPUT_SMS.getValue());
            notifyResult(arguments, 1);
            return;
        }
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) _$_findCachedViewById(R.id.jx__res_0x7f0a439c);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.LJII(getText(R.string.__res_0x7f1108b9).toString());
        }
        DuxAccountActionButton duxAccountActionButton2 = (DuxAccountActionButton) _$_findCachedViewById(R.id.jx__res_0x7f0a439c);
        if (duxAccountActionButton2 != null) {
            duxAccountActionButton2.setState(AccountActionState.LOADING);
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            arguments2.putSerializable("phone_number", phoneNumber);
        }
        String strLIZIZ = PhoneNumberUtil.LIZIZ(phoneNumber);
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "formatNumber(...)");
        NetworkHelper.LJJIIJZLJL(this, strLIZIZ, Scene.LOGIN, Step.PHONE_SMS_LOGIN, null, null, 0, false, null, null, null, false, null, null, null, null, 65392).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(this, 255), 72)).LJIIL();
    }

    public final void oW(boolean z, boolean z2) {
        final ALambdaS132S0110000_19 aLambdaS132S0110000_19 = new ALambdaS132S0110000_19(z2, this, 0);
        if (z) {
            ViewGroup viewGroup = this.T;
            if (viewGroup != null) {
                TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.0Jae
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        aLambdaS132S0110000_19.invoke();
                    }
                });
                return;
            }
            return;
        }
        aLambdaS132S0110000_19.invoke();
    }

    public final void validateLogin(PhoneNumberUtil.PhoneNumber phoneNumber, OneLoginPhoneBean oneLoginPhoneBean) {
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_method", "phone_sms"), TuplesKt.to("sms_verify_type", "local_mobile"), TuplesKt.to("is_intermediate_process", "0")));
        Map<String, String> map = c793650Uy0.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
        AccountMobHelper.LJIILIIL(map);
        NetworkHelper.LJJJJJL(this, phoneNumber, oneLoginPhoneBean).LJIIL();
    }

    public final void simCardLogin(PhoneNumberUtil.PhoneNumber phoneNumber, boolean z) {
        Context context;
        String str;
        if (AccountSMSSendOpt.LIZ()) {
            sendCode(phoneNumber);
            return;
        }
        String[] strArr = this.Z;
        if ((strArr == null || strArr.length == 0) && (context = getContext()) != null) {
            this.Z = C444980HQf.LIZ(context);
        }
        String[] strArr2 = this.Z;
        if (strArr2 != null && strArr2.length != 0) {
            DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) _$_findCachedViewById(R.id.jx__res_0x7f0a439c);
            if (duxAccountActionButton != null) {
                duxAccountActionButton.LJII(getText(R.string.__res_0x7f1108bb).toString());
            }
            DuxAccountActionButton duxAccountActionButton2 = (DuxAccountActionButton) _$_findCachedViewById(R.id.jx__res_0x7f0a439c);
            if (duxAccountActionButton2 != null) {
                duxAccountActionButton2.setState(AccountActionState.LOADING);
            }
            C793650Uy0 c793650Uy0 = new C793650Uy0();
            Pair[] pairArr = new Pair[3];
            pairArr[0] = TuplesKt.to("login_method", "phone_sms");
            pairArr[1] = TuplesKt.to("sms_verify_type", "hist_account");
            if (z) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            pairArr[2] = TuplesKt.to("is_intermediate_process", str);
            appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(pairArr));
            Map<String, String> map = c793650Uy0.LIZ;
            Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
            AccountMobHelper.LJIILIIL(map);
            String strLIZIZ = PhoneNumberUtil.LIZIZ(phoneNumber);
            Intrinsics.checkNotNullExpressionValue(strLIZIZ, "formatNumber(...)");
            String[] strArr3 = this.Z;
            Intrinsics.checkNotNull(strArr3);
            NetworkHelper.LJJIJL(this, strLIZIZ, strArr3).LJIIL();
            return;
        }
        sendCode(phoneNumber);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        TextView textView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        AccountPhoneValidateLoginUtils.LIZIZ();
        this.U = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p1b);
        ((AccountPrivacyView) _$_findCachedViewById(R.id.u4s)).LIZJ(this);
        _$_findCachedViewById(R.id.u4s).setVisibility(0);
        AccountPrivacyView accountPrivacyView = (AccountPrivacyView) _$_findCachedViewById(R.id.u4s);
        this.H0 = accountPrivacyView;
        if (accountPrivacyView != null) {
            accountPrivacyView.setClickStatus(true);
        }
        AccountPrivacyView accountPrivacyView2 = this.H0;
        if (accountPrivacyView2 != null) {
            accountPrivacyView2.setOnCheckChangeListener(new ALambdaS903S0100000_19(this, 253));
        }
        AccountPrivacyView accountPrivacyView3 = this.H0;
        if (accountPrivacyView3 != null) {
            accountPrivacyView3.setChecked(this.P0);
        }
        AccountPrivacyView accountPrivacyView4 = this.H0;
        if (accountPrivacyView4 != null) {
            ((ThirdPartyClickListener) this.V0.getValue()).LJFF = new BaseSmsLoginInputPhoneLogic$onViewCreated$1$1(accountPrivacyView4);
        }
        AppCompatTextView appCompatTextView = (AppCompatTextView) _$_findCachedViewById(R.id.title);
        if (appCompatTextView != null) {
            C798560VEd.LIZ(appCompatTextView);
        }
        if (Build.VERSION.SDK_INT >= 28) {
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title);
            if (textView2 != null) {
                textView2.setScreenReaderFocusable(true);
            }
            TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l5z);
            if (textView3 != null) {
                textView3.setScreenReaderFocusable(true);
            }
        }
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.root_view);
        this.T = viewGroup;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS40S0100000_2(this, 1304));
        }
        AccountPhoneNumberInputView accountPhoneNumberInputView = (AccountPhoneNumberInputView) _$_findCachedViewById(R.id.s_p_res_0x7f0a7f12);
        if (accountPhoneNumberInputView != null) {
            accountPhoneNumberInputView.setClearClickListener(new ACListenerS40S0100000_2(this, 1305));
            accountPhoneNumberInputView.setCountryCodeClickListener(new ACListenerS50S0100000_13(this, 11));
            accountPhoneNumberInputView.setOnPhoneNumberChangedListener(new InterfaceC799170VGm() { // from class: X.0V8B
                @Override // X.InterfaceC799170VGm
                public final void onDelete() {
                    AccountMobHelper.LJIIIIZZ(this.LIZ, "keyboard");
                }
            });
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.jx__res_0x7f0a439c);
        if (view_$_findCachedViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputPhoneLogic.onViewCreated.5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, AnonymousClass5.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(AnonymousClass5 anonymousClass5, View view2) {
                    long j;
                    String simpleName;
                    final BaseSmsLoginInputPhoneLogic baseSmsLoginInputPhoneLogic = BaseSmsLoginInputPhoneLogic.this;
                    final ALambdaS850S0100000_19 aLambdaS850S0100000_19 = new ALambdaS850S0100000_19(baseSmsLoginInputPhoneLogic, 274);
                    if (baseSmsLoginInputPhoneLogic.isKeyBoardOpen()) {
                        KeyboardUtils.dismissKeyboard(baseSmsLoginInputPhoneLogic._$_findCachedViewById(R.id.s_j_res_0x7f0a7f0c));
                        j = 100;
                    } else {
                        j = 0;
                    }
                    baseSmsLoginInputPhoneLogic.L0 = true;
                    ThreadUtils.LIZJ(j, new Runnable() { // from class: com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputPhoneLogic$remindAcceptPrivacy$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            BaseSmsLoginInputPhoneLogic baseSmsLoginInputPhoneLogic2 = baseSmsLoginInputPhoneLogic;
                            baseSmsLoginInputPhoneLogic2.L0 = false;
                            AccountPrivacyView accountPrivacyView5 = baseSmsLoginInputPhoneLogic2.H0;
                            if (accountPrivacyView5 != null) {
                                AccountPrivacyView.LJI(accountPrivacyView5, baseSmsLoginInputPhoneLogic2, new ALambdaS531S0200000_6(baseSmsLoginInputPhoneLogic2, (BaseSmsLoginInputPhoneLogic) aLambdaS850S0100000_19, (Function0<Unit>) 57), 2);
                            }
                        }
                    });
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass5.toString());
                            sb.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.pho11.sms.BaseSmsLoginInputPhoneLogic$onViewCreated$5", "com_ss_android_ugc_aweme_account_business_phone_smslogin_BaseSmsLoginInputPhoneLogic$onViewCreated$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        View view2 = this.U;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputPhoneLogic.onViewCreated.6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    ViewEventTracker.onViewClick(view3);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view3);
                    } else {
                        OperateMonitor.onClick(view3, AnonymousClass6.class.getName());
                        LIZ(this, view3);
                    }
                }

                public static void LIZ(AnonymousClass6 anonymousClass6, View view3) {
                    AccountActionState accountActionState;
                    AccountPrivacyView accountPrivacyView5;
                    anonymousClass6.getClass();
                    String simpleName = null;
                    if (!NoDoubleClickUtils.isDoubleClick(view3)) {
                        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) BaseSmsLoginInputPhoneLogic.this._$_findCachedViewById(R.id.jx__res_0x7f0a439c);
                        if (duxAccountActionButton != null) {
                            accountActionState = duxAccountActionButton.e;
                        } else {
                            accountActionState = null;
                        }
                        if (accountActionState != AccountActionState.LOADING) {
                            BaseSmsLoginInputPhoneLogic baseSmsLoginInputPhoneLogic = BaseSmsLoginInputPhoneLogic.this;
                            if (baseSmsLoginInputPhoneLogic.L0 || ((accountPrivacyView5 = baseSmsLoginInputPhoneLogic.H0) != null && accountPrivacyView5.LJFF())) {
                                AccountLog.LIZJ("BaseSmsLoginInputPhoneLogic", "AccountPrivacyDialog is showing, do not jump");
                            } else {
                                C799930VJk.LIZIZ(C799930VJk.LIZ, BaseSmsLoginInputPhoneLogic.this._$_findCachedViewById(R.id.s_j_res_0x7f0a7f0c), BaseSmsLoginInputPhoneLogic.this.isKeyBoardOpen(), new ALambdaS837S0100000_6(BaseSmsLoginInputPhoneLogic.this, 271));
                            }
                        }
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass6.toString());
                            sb.append(',');
                            if (view3 != null) {
                                simpleName = view3.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.pho11.sms.BaseSmsLoginInputPhoneLogic$onViewCreated$6", "com_ss_android_ugc_aweme_account_business_phone_smslogin_BaseSmsLoginInputPhoneLogic$onViewCreated$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.srx);
        if (view_$_findCachedViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById2, new ACListenerS40S0100000_2(this, 1306));
        }
        TextView textView4 = (TextView) _$_findCachedViewById(R.id.v6f);
        if (textView4 != null) {
            textView4.setText("手机号不用了？找回账号");
        }
        Context context = getContext();
        if (context != null && (textView = (TextView) _$_findCachedViewById(R.id.v6f)) != null) {
            C05DQ.LIZ(textView, "找回账号", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0601f4), new ALambdaS903S0100000_19(this, 254), null, 16);
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.v6f);
        if (view_$_findCachedViewById3 != null) {
            view_$_findCachedViewById3.setVisibility(0);
        }
        C0VEN.LIZIZ.LJIILJJIL(getContext());
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onInterceptError(int i, String errorMsg, Scene scene, Step step, JSONObject extra) {
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        PhoneNumberUtil.PhoneNumber value;
        C0VB8 c0vb8;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData2;
        PhoneNumberUtil.PhoneNumber value2;
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(extra, "extra");
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) _$_findCachedViewById(R.id.jx__res_0x7f0a439c);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setState(AccountActionState.NORMAL);
        }
        int i2 = C794010Uya.LIZ[step.ordinal()];
        if (i2 != 1) {
            if (i2 != 2 || (c0vb8 = this.V) == null || (mediatorLiveData2 = c0vb8.a) == null || (value2 = mediatorLiveData2.getValue()) == null) {
                return false;
            }
            sendCode(value2);
            return true;
        }
        C0VB8 c0vb82 = this.V;
        if (c0vb82 == null || (mediatorLiveData = c0vb82.a) == null || (value = mediatorLiveData.getValue()) == null) {
            return false;
        }
        simCardLogin(value, true);
        return true;
    }
}
