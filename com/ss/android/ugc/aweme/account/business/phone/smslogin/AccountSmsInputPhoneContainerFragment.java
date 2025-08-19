package com.ss.android.ugc.aweme.account.business.phone.smslogin;

import X.C0V0V;
import X.C0V6G;
import X.C0V80;
import X.C0V81;
import X.C0V82;
import X.C0V83;
import X.C0V87;
import X.C0V8H;
import X.C0VA9;
import X.C0VB6;
import X.C0VB8;
import X.C0VC4;
import X.C0VCD;
import X.C0VD0;
import X.C0VJ6;
import X.C0VJV;
import X.C0X1W;
import X.C0XNL;
import X.C444980HQf;
import X.C793650Uy0;
import X.C794000UyZ;
import X.C796860V7p;
import X.C796900V7t;
import X.C796910V7u;
import X.C796920V7v;
import X.C796930V7w;
import X.C796940V7x;
import X.C796950V7y;
import X.C796960V7z;
import X.C798140VCn;
import X.C798560VEd;
import X.C799900VJh;
import X.C799930VJk;
import X.C803430VWw;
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
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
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
import com.ss.android.ugc.aweme.account.business.phone.smslogin.AccountSmsInputPhoneContainerFragment;
import com.ss.android.ugc.aweme.account.business.phone.ui.AccountThirdPartyLoginDialog;
import com.ss.android.ugc.aweme.account.business.ui.AccountActionState;
import com.ss.android.ugc.aweme.account.business.ui.AccountOtherLoginSectionView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPadKeyboardComponent;
import com.ss.android.ugc.aweme.account.business.ui.AccountPadThemeComponent;
import com.ss.android.ugc.aweme.account.business.ui.AccountPhoneNumberInputView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyView;
import com.ss.android.ugc.aweme.account.business.ui.AccountRootComponent;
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
import com.ss.android.ugc.aweme.legou.biz.api.ILegouBizService;
import com.ss.android.ugc.aweme.legou.biz.api.LegouBizServiceDefault;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import defpackage.v2;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS474S0200000_1;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public final class AccountSmsInputPhoneContainerFragment extends BaseAccountLoginFragment implements InterfaceC798150VCo {
    public static final /* synthetic */ KProperty<Object>[] y1;
    public boolean T;
    public OneLoginPhoneBean U;
    public C0V87 V;
    public C0VB8 W;

    /* renamed from: X, reason: collision with root package name */
    public String[] f8424X;

    /* renamed from: Y, reason: collision with root package name */
    public AccountThirdPartyLoginDialog f8425Y;
    public final Step R = Step.PHONE_SMS_LOGIN;
    public final boolean S = true;
    public final C0V82 Z = new C0V82(this);
    public final C0V83 H0 = new C0V83(this);
    public final C796900V7t L0 = new C796900V7t(this, this);
    public final C796910V7u P0 = new C796910V7u(this, this);
    public final C796920V7v V0 = new C796920V7v(this);
    public final C796930V7w b1 = new C796930V7w(this);
    public final C796940V7x g1 = new C796940V7x(this);
    public final C796950V7y p1 = new C796950V7y(this);
    public final C796960V7z u1 = new C796960V7z(this);
    public final C0V80 v1 = new C0V80(this);
    public final C0V81 x1 = new C0V81(this);

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "AccountSmsInputPhoneContainerFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/phone/smslogin/AccountSmsInputPhoneContainerFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "AccountSmsInputPhoneContainerFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getSuggestMethod() {
        return "phone_sms";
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
        return this.S;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final View AV() {
        return tW();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final Integer HV() {
        return Integer.valueOf(R.string.__res_0x7f1154a1);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final DuxAccountActionButton gW() {
        return pW();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final Function0<Unit> zV() {
        return new ALambdaS850S0100000_19(this, 265);
    }

    @Override // X.InterfaceC798150VCo
    public final C0VD0 AC() {
        AccountPadThemeComponent accountPadThemeComponentRW = rW();
        if (accountPadThemeComponentRW != null) {
            return accountPadThemeComponentRW.AC();
        }
        return C796860V7p.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean TV() {
        AccountPadThemeComponent accountPadThemeComponentRW = rW();
        if (accountPadThemeComponentRW != null && accountPadThemeComponentRW.LJ()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return String.valueOf(Step.PHONE_SMS_LOGIN.getValue());
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final int getLayout() {
        if (fW()) {
            return R.layout.__res_0x7f0d03ef;
        }
        return R.layout.__res_0x7f0d03f0;
    }

    public final DuxTextView getTitleView() {
        return (DuxTextView) this.p1.getValue(this, y1[7]);
    }

    public final DmtTextView oW() {
        return (DmtTextView) this.b1.getValue(this, y1[5]);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        AccountPhoneNumberInputView accountPhoneNumberInputViewSW = sW();
        if (accountPhoneNumberInputViewSW != null) {
            accountPhoneNumberInputViewSW.clearFocus();
        }
    }

    public final DuxAccountActionButton pW() {
        return (DuxAccountActionButton) this.H0.getValue(this, y1[1]);
    }

    public final AccountPadThemeComponent rW() {
        return (AccountPadThemeComponent) this.P0.getValue(this, y1[3]);
    }

    public final AccountPhoneNumberInputView sW() {
        return (AccountPhoneNumberInputView) this.V0.getValue(this, y1[4]);
    }

    public final AccountPrivacyView tW() {
        return (AccountPrivacyView) this.x1.getValue(this, y1[10]);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        AccountThirdPartyLoginDialog accountThirdPartyLoginDialog = this.f8425Y;
        if (accountThirdPartyLoginDialog != null) {
            C0X1W.LIZ(accountThirdPartyLoginDialog.f8432m);
        }
        AccountPhoneNumberInputView accountPhoneNumberInputViewSW = sW();
        if (accountPhoneNumberInputViewSW != null) {
            accountPhoneNumberInputViewSW.clear();
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        DmtEditText editText;
        super.onPause();
        AccountPhoneNumberInputView accountPhoneNumberInputViewSW = sW();
        if (accountPhoneNumberInputViewSW != null) {
            accountPhoneNumberInputViewSW.clearFocus();
        }
        AccountPhoneNumberInputView accountPhoneNumberInputViewSW2 = sW();
        if (accountPhoneNumberInputViewSW2 != null) {
            editText = accountPhoneNumberInputViewSW2.getEditText();
        } else {
            editText = null;
        }
        KeyboardUtils.dismissKeyboard(editText);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        AccountPhoneNumberInputView accountPhoneNumberInputViewSW = sW();
        if (accountPhoneNumberInputViewSW != null) {
            TimonTransmit.android_view_View_postDelayed(accountPhoneNumberInputViewSW, new Runnable() { // from class: X.0V7E
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AccountPhoneNumberInputView accountPhoneNumberInputViewSW2;
                    DmtEditText editText;
                    if (this.a.MV() && (accountPhoneNumberInputViewSW2 = this.a.sW()) != null && (editText = accountPhoneNumberInputViewSW2.getEditText()) != null) {
                        editText.requestFocus();
                        KeyboardUtils.openKeyboardImplicit(editText);
                    }
                }
            }, 500L);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AccountSmsInputPhoneContainerFragment.class, "otherLoginSectionComponent", "getOtherLoginSectionComponent()Lcom/ss/android/ugc/aweme/account/business/ui/AccountOtherLoginSectionView;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AccountSmsInputPhoneContainerFragment.class, "loginButton", "getLoginButton()Lcom/ss/android/ugc/aweme/account/business/ui/DuxAccountActionButton;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AccountSmsInputPhoneContainerFragment.class, "keyboardFloatingComponent", "getKeyboardFloatingComponent()Lcom/ss/android/ugc/aweme/account/business/ui/AccountPadKeyboardComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AccountSmsInputPhoneContainerFragment.class, "padThemeComponent", "getPadThemeComponent()Lcom/ss/android/ugc/aweme/account/business/ui/AccountPadThemeComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(AccountSmsInputPhoneContainerFragment.class, "phoneInputView", "getPhoneInputView()Lcom/ss/android/ugc/aweme/account/business/ui/AccountPhoneNumberInputView;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(AccountSmsInputPhoneContainerFragment.class, "errorHintTextView", "getErrorHintTextView()Lcom/bytedance/ies/dmt/ui/widget/DmtTextView;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(AccountSmsInputPhoneContainerFragment.class, "loginByPassword", "getLoginByPassword()Lcom/bytedance/dux/text/DuxTextView;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(AccountSmsInputPhoneContainerFragment.class, "titleView", "getTitleView()Lcom/bytedance/dux/text/DuxTextView;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(AccountSmsInputPhoneContainerFragment.class, "titleInBarView", "getTitleInBarView()Lcom/bytedance/dux/text/DuxTextView;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(AccountSmsInputPhoneContainerFragment.class, "introInfoView", "getIntroInfoView()Lcom/bytedance/dux/text/DuxTextView;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(AccountSmsInputPhoneContainerFragment.class, "protocolHint", "getProtocolHint()Lcom/ss/android/ugc/aweme/account/business/ui/AccountPrivacyView;", 0);
        Reflection.property1(propertyReference1Impl11);
        y1 = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11};
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        boolean z;
        DuxAccountActionButton duxAccountActionButtonPW;
        boolean z2;
        boolean z3;
        C0VB8 c0vb8;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        super.onStart();
        if (C0VCD.LIZIZ(getArguments(), this.W) && (c0vb8 = this.W) != null && (mediatorLiveData = c0vb8.a) != null) {
            mediatorLiveData.setValue(C0VCD.LIZ(c0vb8, getActivity()));
        }
        C0VB8 c0vb82 = this.W;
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
                AccountPhoneNumberInputView accountPhoneNumberInputViewSW = sW();
                if (accountPhoneNumberInputViewSW != null) {
                    C0VB8 c0vb83 = this.W;
                    if (c0vb83 != null) {
                        z3 = c0vb83.c;
                    } else {
                        z3 = false;
                    }
                    accountPhoneNumberInputViewSW.I1(value, z3);
                }
                boolean zLJ = PhoneNumberUtil.LJ(value);
                AccountPrivacyView accountPrivacyViewTW = tW();
                if ((accountPrivacyViewTW == null || !accountPrivacyViewTW.LJFF()) && (duxAccountActionButtonPW = pW()) != null) {
                    duxAccountActionButtonPW.setEnabled(zLJ);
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
        appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_suggest_method", "phone_sms"), TuplesKt.to("phone_sms_show", ProfileManager.VERSION)));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("login_notify", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.phone.smslogin.AccountSmsInputPhoneContainerFragment", "com.ss.android.ugc.aweme.account.business.phone.smslogin.AccountSmsInputPhoneContainerFragment", "onStart", "()V", "0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v41, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v50, types: [T, java.lang.Boolean] */
    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final void YV() {
        boolean z;
        AccountRootComponent accountRootComponentDW = dW();
        String string = null;
        if (accountRootComponentDW != null) {
            accountRootComponentDW.LJ(this, new C799900VJh(null, 63), new ALambdaS903S0100000_19(this, 249));
        }
        AccountPrivacyView accountPrivacyViewTW = tW();
        if (accountPrivacyViewTW != null) {
            accountPrivacyViewTW.LIZJ(this);
        }
        AccountPrivacyView accountPrivacyViewTW2 = tW();
        if (accountPrivacyViewTW2 != null) {
            accountPrivacyViewTW2.setClickStatus(true);
        }
        AccountPrivacyView accountPrivacyViewTW3 = tW();
        if (accountPrivacyViewTW3 != null) {
            accountPrivacyViewTW3.setOnCheckChangeListener(new ALambdaS903S0100000_19(this, 248));
        }
        AccountPrivacyView accountPrivacyViewTW4 = tW();
        if (accountPrivacyViewTW4 != null) {
            accountPrivacyViewTW4.setChecked(this.T);
        }
        Lazy lazy = AccountSpannableFactory.LIZ;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        Bundle arguments = getArguments();
        int i = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        if (arguments != null) {
            z = arguments.getBoolean("SHOW_HALF_PAGE_WHEN_LOGIN");
        } else {
            z = false;
        }
        Spannable spannableLJIIIZ = AccountSpannableFactory.LJIIIZ(contextRequireContext, z, true, 12);
        AccountPrivacyView accountPrivacyViewTW5 = tW();
        if (accountPrivacyViewTW5 != null) {
            accountPrivacyViewTW5.setPrivacySpannable(spannableLJIIIZ);
        }
        AccountPrivacyView accountPrivacyViewTW6 = tW();
        if (accountPrivacyViewTW6 != null) {
            AccountPrivacyView.LJIIIIZZ(accountPrivacyViewTW6, MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", getEnterFrom()), TuplesKt.to("enter_method", getEnterMethod()), TuplesKt.to("login_suggest_method", "phone_sms"), TuplesKt.to("login_panel_type", getPanelType())), spannableLJIIIZ, null, 12);
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            callScope.getCallResult().value = Boolean.TRUE;
            callScope.setHasMatched(true);
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Boolean.FALSE;
            }
            boolean zBooleanValue = ((Boolean) callScope.getCallResult().value).booleanValue();
            Context context = getContext();
            if (context == null) {
                context = AppContextManager.INSTANCE.getApplicationContext();
            }
            ThirdPartyClickListener thirdPartyClickListener = new ThirdPartyClickListener(context, this, null, new C0VC4() { // from class: X.0V40
                @Override // X.C0VC4
                public final void LIZ(String platform) {
                    Intrinsics.checkNotNullParameter(platform, "platform");
                    Bundle arguments2 = this.LIZ.getArguments();
                    if (arguments2 == null) {
                        arguments2 = new Bundle();
                    }
                    C793650Uy0 c793650Uy0 = new C793650Uy0();
                    this.LIZ.appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_method", C0VHK.LIZJ(platform)), TuplesKt.to("platform", C0VHK.LIZJ(platform)), TuplesKt.to("is_intermediate_process", "0")));
                    Map<String, String> map = c793650Uy0.LIZ;
                    Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
                    AccountMobHelper.LJIILIIL(map);
                    AccountSmsInputPhoneContainerFragment accountSmsInputPhoneContainerFragment = this.LIZ;
                    arguments2.putString("platform", platform);
                    arguments2.putBoolean("open_page_without_animation", false);
                    arguments2.putInt("next_page_need_to_jump", Step.THIRD_PARTY_LOGIN.getValue());
                    accountSmsInputPhoneContainerFragment.notifyResult(arguments2, 1);
                }
            });
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                string = arguments2.getString("need_hide_login_way", "");
            }
            AccountThirdPartyLoginDialog accountThirdPartyLoginDialog = new AccountThirdPartyLoginDialog(activity, (BaseAccountFlowFragment) this, string, "phone_sms", zBooleanValue, KV(), (boolean) (objArr3 == true ? 1 : 0), (boolean) (objArr2 == true ? 1 : 0), (boolean) (objArr == true ? 1 : 0), thirdPartyClickListener, 960);
            this.f8425Y = accountThirdPartyLoginDialog;
            accountThirdPartyLoginDialog.LIZIZ();
            AccountPrivacyView accountPrivacyViewTW7 = tW();
            if (accountPrivacyViewTW7 != null) {
                thirdPartyClickListener.LJFF = new AccountSmsInputPhoneContainerFragment$initThirdPart$1$1(accountPrivacyViewTW7);
            }
        }
        DuxTextView titleView = getTitleView();
        if (titleView != null) {
            C798560VEd.LIZ(titleView);
        }
        if (Build.VERSION.SDK_INT >= 28) {
            DuxTextView titleView2 = getTitleView();
            if (titleView2 != null) {
                titleView2.setScreenReaderFocusable(true);
            }
            TextView textView = (TextView) this.v1.getValue(this, y1[9]);
            if (textView != null) {
                textView.setScreenReaderFocusable(true);
            }
        }
        if (fW()) {
            DuxTextView titleView3 = getTitleView();
            if (titleView3 != null) {
                titleView3.setText(C0VJ6.LIZ(getArguments()));
            }
        } else if (!BV().LIZ()) {
            NV(getTitleView(), (TextView) this.u1.getValue(this, y1[8]));
        }
        AccountPhoneNumberInputView accountPhoneNumberInputViewSW = sW();
        if (accountPhoneNumberInputViewSW != null) {
            accountPhoneNumberInputViewSW.setClearClickListener(new ACListenerS40S0100000_2(this, 1308));
            accountPhoneNumberInputViewSW.setCountryCodeClickListener(new ACListenerS50S0100000_13(this, 12));
            accountPhoneNumberInputViewSW.setOnPhoneNumberChangedListener(new InterfaceC799170VGm() { // from class: X.0V84
                @Override // X.InterfaceC799170VGm
                public final void onDelete() {
                    AccountMobHelper.LJIIIIZZ(this.LIZ, "keyboard");
                }
            });
            accountPhoneNumberInputViewSW.setPhoneNumberWatcher(new C0VB6() { // from class: X.0V7D
                @Override // X.C0VB6
                public final void LIZ(PhoneNumberUtil.PhoneNumber phoneNumber, int i2) {
                    MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
                    AccountSmsInputPhoneContainerFragment accountSmsInputPhoneContainerFragment;
                    C0VB8 c0vb8;
                    AccountPhoneNumberInputView accountPhoneNumberInputViewSW2;
                    if (i2 != 0) {
                        if (i2 == 1 && (c0vb8 = (accountSmsInputPhoneContainerFragment = this.LIZ).W) != null && c0vb8.c && (accountPhoneNumberInputViewSW2 = accountSmsInputPhoneContainerFragment.sW()) != null) {
                            accountPhoneNumberInputViewSW2.E1();
                        }
                    } else {
                        C0VB8 c0vb82 = this.LIZ.W;
                        if (c0vb82 != null) {
                            c0vb82.Yk1();
                        }
                    }
                    C0VB8 c0vb83 = this.LIZ.W;
                    if (c0vb83 != null && (mediatorLiveData = c0vb83.a) != null) {
                        mediatorLiveData.setValue(phoneNumber);
                    }
                    DmtTextView dmtTextViewOW = this.LIZ.oW();
                    if (dmtTextViewOW != null) {
                        ViewExtensionsKt.makeGone(dmtTextViewOW);
                    }
                    boolean zLJ = PhoneNumberUtil.LJ(phoneNumber);
                    DuxAccountActionButton duxAccountActionButtonPW = this.LIZ.pW();
                    if (duxAccountActionButtonPW != null) {
                        duxAccountActionButtonPW.setEnabled(zLJ);
                    }
                    AccountSmsInputPhoneContainerFragment accountSmsInputPhoneContainerFragment2 = this.LIZ;
                    String rawInput = phoneNumber.getRawInput();
                    Intrinsics.checkNotNullExpressionValue(rawInput, "getRawInput(...)");
                    C796700V6z.LIZ(accountSmsInputPhoneContainerFragment2, rawInput, "login_phone_sms");
                }
            });
        }
        DuxAccountActionButton duxAccountActionButtonPW = pW();
        if (duxAccountActionButtonPW != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxAccountActionButtonPW, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.phone.smslogin.AccountSmsInputPhoneContainerFragment$initLoginComponent$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, AccountSmsInputPhoneContainerFragment$initLoginComponent$1.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(AccountSmsInputPhoneContainerFragment$initLoginComponent$1 accountSmsInputPhoneContainerFragment$initLoginComponent$1, View view) {
                    long j;
                    DmtEditText editText;
                    String simpleName = null;
                    if (accountSmsInputPhoneContainerFragment$initLoginComponent$1.a.isKeyBoardOpen()) {
                        AccountPhoneNumberInputView accountPhoneNumberInputViewSW2 = accountSmsInputPhoneContainerFragment$initLoginComponent$1.a.sW();
                        if (accountPhoneNumberInputViewSW2 != null) {
                            editText = accountPhoneNumberInputViewSW2.getEditText();
                        } else {
                            editText = null;
                        }
                        KeyboardUtils.dismissKeyboard(editText);
                        j = 100;
                    } else {
                        j = 0;
                    }
                    final AccountSmsInputPhoneContainerFragment accountSmsInputPhoneContainerFragment = accountSmsInputPhoneContainerFragment$initLoginComponent$1.a;
                    ThreadUtils.LIZJ(j, new Runnable() { // from class: com.ss.android.ugc.aweme.account.business.phone.smslogin.AccountSmsInputPhoneContainerFragment$initLoginComponent$1.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            AccountPrivacyView accountPrivacyViewTW8 = accountSmsInputPhoneContainerFragment.tW();
                            if (accountPrivacyViewTW8 != null) {
                                AccountSmsInputPhoneContainerFragment accountSmsInputPhoneContainerFragment2 = accountSmsInputPhoneContainerFragment;
                                AccountPrivacyView.LJI(accountPrivacyViewTW8, accountSmsInputPhoneContainerFragment2, new ALambdaS850S0100000_19(accountSmsInputPhoneContainerFragment2, 266), 2);
                            }
                        }
                    });
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(accountSmsInputPhoneContainerFragment$initLoginComponent$1.toString());
                            sb.append(',');
                            if (view != null) {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.pho11.sms.AccountSmsInputPhoneContainerFragment$initLoginComponent$1", "com_ss_android_ugc_aweme_account_business_phone_smslogin_AccountSmsInputPhoneContainerFragment$initLoginComponent$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        C796940V7x c796940V7x = this.g1;
        KProperty<Object>[] kPropertyArr = y1;
        View view = (View) c796940V7x.getValue(this, kPropertyArr[6]);
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.phone.smslogin.AccountSmsInputPhoneContainerFragment$initLoginByPassword$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, AccountSmsInputPhoneContainerFragment$initLoginByPassword$1.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(AccountSmsInputPhoneContainerFragment$initLoginByPassword$1 accountSmsInputPhoneContainerFragment$initLoginByPassword$1, View view2) {
                    AccountActionState accountActionState;
                    accountSmsInputPhoneContainerFragment$initLoginByPassword$1.getClass();
                    String simpleName = null;
                    if (!NoDoubleClickUtils.isDoubleClick(view2)) {
                        DuxAccountActionButton duxAccountActionButtonPW2 = accountSmsInputPhoneContainerFragment$initLoginByPassword$1.a.pW();
                        if (duxAccountActionButtonPW2 != null) {
                            accountActionState = duxAccountActionButtonPW2.e;
                        } else {
                            accountActionState = null;
                        }
                        if (accountActionState != AccountActionState.LOADING) {
                            AccountPrivacyView accountPrivacyViewTW8 = accountSmsInputPhoneContainerFragment$initLoginByPassword$1.a.tW();
                            if (accountPrivacyViewTW8 != null && accountPrivacyViewTW8.LJFF()) {
                                accountSmsInputPhoneContainerFragment$initLoginByPassword$1.a.getClass();
                                AccountLog.LIZJ("AccountSmsInputPhoneContainerFragment", "AccountPrivacyDialog is showing, do not jump");
                            } else {
                                AccountPhoneNumberInputView accountPhoneNumberInputViewSW2 = accountSmsInputPhoneContainerFragment$initLoginByPassword$1.a.sW();
                                if (accountPhoneNumberInputViewSW2 != null) {
                                    C799930VJk.LIZIZ(C799930VJk.LIZ, accountPhoneNumberInputViewSW2, accountSmsInputPhoneContainerFragment$initLoginByPassword$1.a.isKeyBoardOpen(), new ALambdaS837S0100000_6(accountSmsInputPhoneContainerFragment$initLoginByPassword$1.a, 270));
                                }
                            }
                        }
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(accountSmsInputPhoneContainerFragment$initLoginByPassword$1.toString());
                            sb.append(',');
                            if (view2 != null) {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.pho11.sms.AccountSmsInputPhoneContainerFragment$initLoginByPassword$1", "com_ss_android_ugc_aweme_account_business_phone_smslogin_AccountSmsInputPhoneContainerFragment$initLoginByPassword$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        AccountOtherLoginSectionView accountOtherLoginSectionView = (AccountOtherLoginSectionView) this.Z.getValue(this, kPropertyArr[0]);
        if (accountOtherLoginSectionView != null) {
            i = 0;
            accountOtherLoginSectionView.D1(this, new C803430VWw(false, 0, false, false, false, false, KV(), false, 383), new ALambdaS903S0100000_19(this, 247));
        }
        AccountPadKeyboardComponent accountPadKeyboardComponent = (AccountPadKeyboardComponent) this.L0.getValue(this, kPropertyArr[2]);
        if (accountPadKeyboardComponent != null) {
            accountPadKeyboardComponent.LIZJ(this, new C0VJV(i), new ALambdaS903S0100000_19(this, 246));
        }
        AccountPadThemeComponent accountPadThemeComponentRW = rW();
        if (accountPadThemeComponentRW != null) {
            accountPadThemeComponentRW.LIZJ(this, new C0V8H(fW(), getArguments(), 4), AFLambdaS377S0000000_19.get$arr$(211));
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final void mW(int i) {
        super.mW(i);
        AccountPadKeyboardComponent accountPadKeyboardComponent = (AccountPadKeyboardComponent) this.L0.getValue(this, y1[2]);
        if (accountPadKeyboardComponent != null) {
            accountPadKeyboardComponent.LJ(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onInterceptError(JSONObject extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        DuxAccountActionButton duxAccountActionButtonPW = pW();
        if (duxAccountActionButtonPW != null) {
            duxAccountActionButtonPW.setState(AccountActionState.NORMAL);
        }
        return super.onInterceptError(extra);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        DmtEditText editText;
        super.setUserVisibleHint(z);
        if (!getUserVisibleHint()) {
            AccountPhoneNumberInputView accountPhoneNumberInputViewSW = sW();
            if (accountPhoneNumberInputViewSW != null) {
                editText = accountPhoneNumberInputViewSW.getEditText();
            } else {
                editText = null;
            }
            KeyboardUtils.dismissKeyboard(editText);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final void lW(int i) {
        SmartImageView smartImageViewLIZIZ;
        AccountPadThemeComponent accountPadThemeComponentRW = rW();
        if (accountPadThemeComponentRW != null) {
            accountPadThemeComponentRW.LIZLLL(i, BV(), this.G);
        }
        AccountPadKeyboardComponent accountPadKeyboardComponent = (AccountPadKeyboardComponent) this.L0.getValue(this, y1[2]);
        if (accountPadKeyboardComponent != null) {
            AccountPadThemeComponent accountPadThemeComponentRW2 = rW();
            boolean z = false;
            if (accountPadThemeComponentRW2 != null && (smartImageViewLIZIZ = accountPadThemeComponentRW2.LIZIZ()) != null && smartImageViewLIZIZ.getVisibility() == 0) {
                z = true;
            }
            accountPadKeyboardComponent.LIZLLL(i, !z);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void showErrorToast(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        DuxAccountActionButton duxAccountActionButtonPW = pW();
        if (duxAccountActionButtonPW != null) {
            duxAccountActionButtonPW.setState(AccountActionState.NORMAL);
        }
        DmtTextView dmtTextViewOW = oW();
        if (dmtTextViewOW != null) {
            ViewExtensionsKt.LJIIIIZZ(dmtTextViewOW);
        }
        DmtTextView dmtTextViewOW2 = oW();
        if (dmtTextViewOW2 != null) {
            dmtTextViewOW2.setText(message);
        }
        DmtTextView dmtTextViewOW3 = oW();
        if (dmtTextViewOW3 != null) {
            C0VA9.LIZ(dmtTextViewOW3, message);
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
            arguments.putBoolean("use_container", true);
            arguments.putInt("next_page_need_to_jump", Step.PHONE_SMS_INPUT_SMS.getValue());
            notifyResult(arguments, 1);
            return;
        }
        DuxAccountActionButton duxAccountActionButtonPW = pW();
        if (duxAccountActionButtonPW != null) {
            duxAccountActionButtonPW.LJII(getText(R.string.__res_0x7f1108b9).toString());
        }
        DuxAccountActionButton duxAccountActionButtonPW2 = pW();
        if (duxAccountActionButtonPW2 != null) {
            duxAccountActionButtonPW2.setState(AccountActionState.LOADING);
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            arguments2.putSerializable("phone_number", phoneNumber);
        }
        String strLIZIZ = PhoneNumberUtil.LIZIZ(phoneNumber);
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "formatNumber(...)");
        NetworkHelper.LJJIIJZLJL(this, strLIZIZ, Scene.LOGIN, Step.PHONE_SMS_LOGIN, null, null, 0, false, null, null, null, false, null, null, null, null, 65392).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(this, 250), 70)).LJIIL();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.W = (C0VB8) ViewModelProviders.of(activity).get(C0VB8.class);
        }
        super.onViewCreated(view, bundle);
        AccountPhoneValidateLoginUtils.LIZIZ();
        ILegouBizService iLegouBizServiceLJJIJLIJ = LegouBizServiceDefault.LJJIJLIJ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(requireView(), R.id._43f_res_0x7f0ac94a);
        iLegouBizServiceLJJIJLIJ.LJIJ(new ALambdaS474S0200000_1(this, view, 16));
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
        String[] strArr = this.f8424X;
        if ((strArr == null || strArr.length == 0) && (context = getContext()) != null) {
            this.f8424X = C444980HQf.LIZ(context);
        }
        String[] strArr2 = this.f8424X;
        if (strArr2 != null && strArr2.length != 0) {
            DuxAccountActionButton duxAccountActionButtonPW = pW();
            if (duxAccountActionButtonPW != null) {
                duxAccountActionButtonPW.LJII(getText(R.string.__res_0x7f1108bb).toString());
            }
            DuxAccountActionButton duxAccountActionButtonPW2 = pW();
            if (duxAccountActionButtonPW2 != null) {
                duxAccountActionButtonPW2.setState(AccountActionState.LOADING);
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
            String[] strArr3 = this.f8424X;
            Intrinsics.checkNotNull(strArr3);
            NetworkHelper.LJJIJL(this, strLIZIZ, strArr3).LJIIL();
            return;
        }
        sendCode(phoneNumber);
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
        DuxAccountActionButton duxAccountActionButtonPW = pW();
        if (duxAccountActionButtonPW != null) {
            duxAccountActionButtonPW.setState(AccountActionState.NORMAL);
        }
        int i2 = C794000UyZ.LIZ[step.ordinal()];
        if (i2 != 1) {
            if (i2 != 2 || (c0vb8 = this.W) == null || (mediatorLiveData2 = c0vb8.a) == null || (value2 = mediatorLiveData2.getValue()) == null) {
                return false;
            }
            sendCode(value2);
            return true;
        }
        C0VB8 c0vb82 = this.W;
        if (c0vb82 == null || (mediatorLiveData = c0vb82.a) == null || (value = mediatorLiveData.getValue()) == null) {
            return false;
        }
        simCardLogin(value, true);
        return true;
    }
}
