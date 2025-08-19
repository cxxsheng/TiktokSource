package com.ss.android.ugc.aweme.account.business.phone.smslogin.paddialog;

import X.C0V0V;
import X.C0V1Q;
import X.C0V6G;
import X.C0V8E;
import X.C0V8G;
import X.C0VA9;
import X.C0VB6;
import X.C0VB8;
import X.C0VC4;
import X.C0VCD;
import X.C0VJ6;
import X.C0X1W;
import X.C0XNL;
import X.C444980HQf;
import X.C781550UeU;
import X.C793650Uy0;
import X.C794020Uyb;
import X.C798560VEd;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import Y.AConsumerS106S0100000_19;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.bean.OneLoginPhoneBean;
import com.ss.android.ugc.aweme.account.business.common.AccountSpannableFactory;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.experiment.AccountSMSSendOpt;
import com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.paddialog.SmsLoginInputPhonePadDialog;
import com.ss.android.ugc.aweme.account.business.phone.ui.AccountThirdPartyLoginDialog;
import com.ss.android.ugc.aweme.account.business.ui.AccountActionState;
import com.ss.android.ugc.aweme.account.business.ui.AccountPhoneNumberInputView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyView;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.business.ui.ThirdPartyClickListener;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.ss.android.ugc.aweme.account.utils.AccountPhoneValidateLoginUtils;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public final class SmsLoginInputPhonePadDialog extends BaseAccountFlowDialog<AndroidViewModel> {
    public static final C0V8E Companion = new Object() { // from class: X.0V8E
    };
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public C0V1Q<OneLoginPhoneBean> getPhoneListener;
    public OneLoginPhoneBean phoneInfo;
    public C0VB8 phoneNumberModel;
    public String[] simSerials;
    public AccountThirdPartyLoginDialog thirdPartyDialog;

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog
    public AndroidViewModel createViewModel() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d0375;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        KeyboardUtils.dismissKeyboard(_$_findCachedViewById(R.id.s_j_res_0x7f0a7f0c));
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        AccountThirdPartyLoginDialog accountThirdPartyLoginDialog = this.thirdPartyDialog;
        if (accountThirdPartyLoginDialog != null) {
            C0X1W.LIZ(accountThirdPartyLoginDialog.f8432m);
        }
        AccountPhoneNumberInputView accountPhoneNumberInputView = (AccountPhoneNumberInputView) _$_findCachedViewById(R.id.s_p_res_0x7f0a7f12);
        if (accountPhoneNumberInputView != null) {
            accountPhoneNumberInputView.clear();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        View view_$_findCachedViewById;
        super.onResume();
        if (C0V8G.LIZIZ(this) && (view_$_findCachedViewById = _$_findCachedViewById(R.id.root_view)) != null) {
            TimonTransmit.android_view_View_postDelayed(view_$_findCachedViewById, new Runnable() { // from class: X.05GT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View view_$_findCachedViewById2 = this.a._$_findCachedViewById(R.id.s_j_res_0x7f0a7f0c);
                    if (view_$_findCachedViewById2 != null) {
                        view_$_findCachedViewById2.requestFocus();
                        KeyboardUtils.openKeyboardImplicit(view_$_findCachedViewById2);
                    }
                }
            }, 500L);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        ((AccountPhoneNumberInputView) _$_findCachedViewById(R.id.s_p_res_0x7f0a7f12)).setPhoneNumberWatcher(null);
    }

    private final void initPrivacyView() {
        Context context = getContext();
        if (context != null) {
            ((AccountPrivacyView) _$_findCachedViewById(R.id.u4s)).setPrivacySpannable(AccountSpannableFactory.LJIIIZ(context, false, false, 30));
            AccountPrivacyView.LJIIIIZZ((AccountPrivacyView) _$_findCachedViewById(R.id.u4s), MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", getEnterFrom()), TuplesKt.to("enter_method", getEnterMethod()), TuplesKt.to("login_suggest_method", getSuggestMethod()), TuplesKt.to("login_panel_type", getPanelType())), null, null, 14);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        boolean z;
        boolean z2;
        boolean z3;
        C0VB8 c0vb8;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        super.onStart();
        if (C0VCD.LIZIZ(getArguments(), this.phoneNumberModel) && (c0vb8 = this.phoneNumberModel) != null && (mediatorLiveData = c0vb8.a) != null) {
            mediatorLiveData.setValue(C0VCD.LIZ(c0vb8, getActivity()));
        }
        C0VB8 c0vb82 = this.phoneNumberModel;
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
                C0VB8 c0vb83 = this.phoneNumberModel;
                if (c0vb83 != null) {
                    z2 = c0vb83.c;
                } else {
                    z2 = false;
                }
                accountPhoneNumberInputView.I1(value, z2);
                ((DuxAccountActionButton) _$_findCachedViewById(R.id.jx__res_0x7f0a439c)).setEnabled(PhoneNumberUtil.LJ(value));
                if (!c0vb82.e && PhoneNumberUtil.LJ(value)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                c0vb82.d = z3;
            }
        }
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_suggest_method", "phone_sms"), TuplesKt.to("phone_sms_show", ProfileManager.VERSION)));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("login_notify", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.phone.smslogin.paddialog.SmsLoginInputPhonePadDialog", "com.ss.android.ugc.aweme.account.business.phone.smslogin.paddialog.SmsLoginInputPhonePadDialog", "onStart", "()V", "0");
        ((AccountPhoneNumberInputView) _$_findCachedViewById(R.id.s_p_res_0x7f0a7f12)).setPhoneNumberWatcher(new C0VB6() { // from class: X.0V8C
            @Override // X.C0VB6
            public final void LIZ(PhoneNumberUtil.PhoneNumber phoneNumber, int i) {
                SmsLoginInputPhonePadDialog smsLoginInputPhonePadDialog = this.LIZ;
                Intrinsics.checkNotNull(phoneNumber);
                smsLoginInputPhonePadDialog.onPhoneNumberWatcher(phoneNumber, i);
            }
        });
        initPrivacyView();
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog
    public boolean onInterceptError(JSONObject extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) _$_findCachedViewById(R.id.jx__res_0x7f0a439c);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setState(AccountActionState.NORMAL);
            return false;
        }
        return false;
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog
    public void showErrorToast(String message) {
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
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String string;
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        this.phoneNumberModel = (C0VB8) ViewModelProviders.of(activity).get(C0VB8.class);
        BaseAccountFlowFragment parentAccountFlowFragment = getParentAccountFlowFragment();
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("need_hide_login_way", "");
        } else {
            string = null;
        }
        Context context = getContext();
        if (context == null) {
            context = AppContextManager.INSTANCE.getApplicationContext();
        }
        AccountThirdPartyLoginDialog accountThirdPartyLoginDialog = new AccountThirdPartyLoginDialog(activity, parentAccountFlowFragment, string, "phone_sms", false, false, false, false, false, false, new ThirdPartyClickListener(context, getParentAccountFlowFragment(), null, new C0VC4() { // from class: X.0V3y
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
                SmsLoginInputPhonePadDialog smsLoginInputPhonePadDialog = this.LIZ;
                arguments2.putString("platform", platform);
                arguments2.putBoolean("open_page_without_animation", false);
                arguments2.putInt("next_page_need_to_jump", Step.THIRD_PARTY_LOGIN.getValue());
                BaseAccountFlowDialog.notifyResult$default(smsLoginInputPhonePadDialog, arguments2, 0, 2, null);
            }
        }));
        this.thirdPartyDialog = accountThirdPartyLoginDialog;
        Intrinsics.checkNotNull(accountThirdPartyLoginDialog);
        accountThirdPartyLoginDialog.LIZIZ();
    }

    private final void sendCode(PhoneNumberUtil.PhoneNumber phoneNumber) {
        C0V0V.LJIILJJIL = System.currentTimeMillis();
        if (C0V6G.LIZ(getActivity(), phoneNumber, false) != null) {
            Bundle arguments = getArguments();
            if (arguments == null) {
                arguments = new Bundle();
            }
            arguments.putInt("next_page_need_to_jump", Step.PHONE_SMS_INPUT_SMS.getValue());
            BaseAccountFlowDialog.notifyResult$default(this, arguments, 0, 2, null);
            return;
        }
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) _$_findCachedViewById(R.id.jx__res_0x7f0a439c);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setState(AccountActionState.LOADING);
        }
        DuxAccountActionButton duxAccountActionButton2 = (DuxAccountActionButton) _$_findCachedViewById(R.id.jx__res_0x7f0a439c);
        if (duxAccountActionButton2 != null) {
            duxAccountActionButton2.setText(getText(R.string.__res_0x7f1108b9));
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            arguments2.putSerializable("phone_number", phoneNumber);
        }
        BaseAccountFlowFragment parentAccountFlowFragment = getParentAccountFlowFragment();
        String strLIZIZ = PhoneNumberUtil.LIZIZ(phoneNumber);
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "formatNumber(...)");
        NetworkHelper.LJJIIJZLJL(parentAccountFlowFragment, strLIZIZ, Scene.LOGIN, Step.PHONE_SMS_LOGIN, null, null, 0, false, null, null, null, false, null, null, null, null, 65392).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(this, 267), 76)).LJIIL();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0072 A[PHI: r1
      0x0072: PHI (r1v7 java.lang.Boolean) = (r1v6 java.lang.Boolean), (r1v12 java.lang.Boolean) binds: [B:14:0x0053, B:25:0x0070] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void validateLogin(final com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil.PhoneNumber r7) {
        /*
            r6 = this;
            X.0VBu r1 = X.C798360VDj.LIZIZ
            r1.LIZIZ()
            java.lang.String r0 = "local_mobile"
            r1.LJI(r0)
            X.C0V0V.LIZIZ()
            r5 = 1
            X.C0V0V.LIZ = r5
            long r0 = java.lang.System.currentTimeMillis()
            X.C0V0V.LIZIZ = r0
            r2 = 2131379100(0x7f0a439c, float:1.8378451E38)
            android.view.View r1 = r6._$_findCachedViewById(r2)
            com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton r1 = (com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton) r1
            if (r1 == 0) goto L26
            com.ss.android.ugc.aweme.account.business.ui.AccountActionState r0 = com.ss.android.ugc.aweme.account.business.ui.AccountActionState.LOADING
            r1.setState(r0)
        L26:
            android.view.View r1 = r6._$_findCachedViewById(r2)
            com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton r1 = (com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton) r1
            if (r1 == 0) goto L38
            r0 = 2131822779(0x7f1108bb, float:1.927834E38)
            java.lang.CharSequence r0 = r6.getText(r0)
            r1.setText(r0)
        L38:
            com.ss.android.ugc.aweme.account.bean.OneLoginPhoneBean r0 = r6.phoneInfo
            if (r0 != 0) goto Lcc
            kotlin.Lazy<com.ss.android.ugc.aweme.account.business.prefetchphone.PrefetchPhoneService> r0 = com.ss.android.ugc.aweme.account.business.prefetchphone.PrefetchPhoneService.LJII
            com.ss.android.ugc.aweme.account.business.prefetchphone.PrefetchPhoneService r0 = X.C0VEJ.LIZ()
            boolean r0 = r0.LJ()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            boolean r0 = r1.booleanValue()
            r3 = 0
            if (r0 != 0) goto L52
            r1 = r3
        L52:
            r4 = 0
            if (r1 != 0) goto L72
            android.content.Context r0 = r6.getContext()
            if (r0 == 0) goto L95
            X.0Vav r0 = X.C804830Vaw.LIZIZ(r0)
            if (r0 == 0) goto L95
            java.lang.String r0 = r0.LIZ
            if (r0 == 0) goto L95
            int r0 = r0.length()
            if (r0 <= 0) goto L93
            r0 = 1
        L6c:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            if (r1 == 0) goto L95
        L72:
            boolean r2 = r1.booleanValue()
        L76:
            X.C0V0V.LIZJ = r2
            boolean r0 = com.ss.android.ugc.aweme.account.business.experiment.AccountSMSSendOpt.LIZ()
            if (r0 == 0) goto L97
            android.os.Bundle r1 = r6.getArguments()
            if (r1 == 0) goto L97
            java.lang.String r0 = "one_key_try_get_phone"
            boolean r0 = r1.getBoolean(r0, r4)
            if (r0 != r5) goto L97
            if (r2 != 0) goto L97
            r0 = 2
            simCardLogin$default(r6, r7, r4, r0, r3)
            return
        L93:
            r0 = 0
            goto L6c
        L95:
            r2 = 0
            goto L76
        L97:
            long r1 = java.lang.System.currentTimeMillis()
            X.0V86 r0 = new X.0V86
            r0.<init>()
            r6.getPhoneListener = r0
            boolean r0 = com.ss.android.ugc.aweme.account.business.experiment.AccountSMSSendOpt.LIZ()
            if (r0 == 0) goto Lc2
            com.ss.android.ugc.aweme.account.business.prefetchphone.PrefetchPhoneService r0 = X.C0VEJ.LIZ()
            boolean r0 = r0.LJ()
            if (r0 == 0) goto Lc2
            X.0V1Q<com.ss.android.ugc.aweme.account.bean.OneLoginPhoneBean> r1 = r6.getPhoneListener
            if (r1 == 0) goto Ld2
            com.ss.android.ugc.aweme.account.business.prefetchphone.PrefetchPhoneService r0 = X.C0VEJ.LIZ()
            X.0VBd r0 = r0.LIZLLL
            com.ss.android.ugc.aweme.account.bean.OneLoginPhoneBean r0 = r0.LIZ
            r1.LIZ(r0, r3)
            return
        Lc2:
            X.0V8Q r1 = X.C0V8Q.LIZ()
            X.0V1Q<com.ss.android.ugc.aweme.account.bean.OneLoginPhoneBean> r0 = r6.getPhoneListener
            r1.LIZLLL(r0)
            return
        Lcc:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r6.validateLogin(r7, r0)
        Ld2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.business.phone.smslogin.paddialog.SmsLoginInputPhonePadDialog.validateLogin(com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil$PhoneNumber):void");
    }

    public final void onPhoneNumberWatcher(PhoneNumberUtil.PhoneNumber phoneNumber, int i) {
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        C0VB8 c0vb8;
        AccountPhoneNumberInputView accountPhoneNumberInputView;
        if (i != 0) {
            if (i == 1 && (c0vb8 = this.phoneNumberModel) != null && c0vb8.c && (accountPhoneNumberInputView = (AccountPhoneNumberInputView) _$_findCachedViewById(R.id.s_p_res_0x7f0a7f12)) != null) {
                accountPhoneNumberInputView.E1();
            }
        } else {
            C0VB8 c0vb82 = this.phoneNumberModel;
            if (c0vb82 != null) {
                c0vb82.Yk1();
            }
        }
        C0VB8 c0vb83 = this.phoneNumberModel;
        if (c0vb83 != null && (mediatorLiveData = c0vb83.a) != null) {
            mediatorLiveData.setValue(phoneNumber);
        }
        _$_findCachedViewById(R.id.hv7).setVisibility(8);
        ((DuxAccountActionButton) _$_findCachedViewById(R.id.jx__res_0x7f0a439c)).setEnabled(PhoneNumberUtil.LJ(phoneNumber));
    }

    public final void validateLogin(PhoneNumberUtil.PhoneNumber phoneNumber, OneLoginPhoneBean oneLoginPhoneBean) {
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_method", "phone_sms"), TuplesKt.to("sms_verify_type", "local_mobile"), TuplesKt.to("is_intermediate_process", "0")));
        Map<String, String> map = c793650Uy0.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
        AccountMobHelper.LJIILIIL(map);
        NetworkHelper.LJJJJJL(getParentAccountFlowFragment(), phoneNumber, oneLoginPhoneBean).LJIIL();
    }

    private final void simCardLogin(PhoneNumberUtil.PhoneNumber phoneNumber, boolean z) {
        Context context;
        String str;
        if (AccountSMSSendOpt.LIZ()) {
            sendCode(phoneNumber);
            return;
        }
        String[] strArr = this.simSerials;
        if ((strArr == null || strArr.length == 0) && (context = getContext()) != null) {
            this.simSerials = C444980HQf.LIZ(context);
        }
        String[] strArr2 = this.simSerials;
        if (strArr2 != null && strArr2.length != 0) {
            DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) _$_findCachedViewById(R.id.jx__res_0x7f0a439c);
            if (duxAccountActionButton != null) {
                duxAccountActionButton.setState(AccountActionState.LOADING);
            }
            DuxAccountActionButton duxAccountActionButton2 = (DuxAccountActionButton) _$_findCachedViewById(R.id.jx__res_0x7f0a439c);
            if (duxAccountActionButton2 != null) {
                duxAccountActionButton2.setText(getText(R.string.__res_0x7f1108bb));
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
            BaseAccountFlowFragment parentAccountFlowFragment = getParentAccountFlowFragment();
            String strLIZIZ = PhoneNumberUtil.LIZIZ(phoneNumber);
            Intrinsics.checkNotNullExpressionValue(strLIZIZ, "formatNumber(...)");
            String[] strArr3 = this.simSerials;
            Intrinsics.checkNotNull(strArr3);
            NetworkHelper.LJJIJL(parentAccountFlowFragment, strLIZIZ, strArr3).LJIIL();
            return;
        }
        sendCode(phoneNumber);
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        AccountPhoneValidateLoginUtils.LIZIZ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.close), new ACListenerS40S0100000_2(this, 1309));
        BaseAccountFlowDialog.resetHelpButton$default(this, (TextView) _$_findCachedViewById(R.id.p1i), false, 2, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.p1i), new ACListenerS40S0100000_2(this, 1310));
        ((TextView) _$_findCachedViewById(R.id.title)).setText(C0VJ6.LIZIZ(getContext(), getArguments()));
        C798560VEd.LIZ((AppCompatTextView) _$_findCachedViewById(R.id.title));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.root_view), new ACListenerS40S0100000_2(this, 1311));
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) _$_findCachedViewById(R.id.jx__res_0x7f0a439c);
        if (duxAccountActionButton != null) {
            DuxAccountActionButton.LJFF(duxAccountActionButton, Integer.valueOf(R.string.__res_0x7f1108ba), Integer.valueOf(R.string.__res_0x7f1108b9), null, 4);
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.jx__res_0x7f0a439c);
        if (view_$_findCachedViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.phone.smslogin.paddialog.SmsLoginInputPhonePadDialog.onViewCreated.4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, AnonymousClass4.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(AnonymousClass4 anonymousClass4, View view2) {
                    String simpleName;
                    AccountPrivacyView accountPrivacyView = (AccountPrivacyView) SmsLoginInputPhonePadDialog.this._$_findCachedViewById(R.id.u4s);
                    if (accountPrivacyView != null) {
                        SmsLoginInputPhonePadDialog smsLoginInputPhonePadDialog = SmsLoginInputPhonePadDialog.this;
                        AccountPrivacyView.LJI(accountPrivacyView, smsLoginInputPhonePadDialog, new ALambdaS833S0100000_2(smsLoginInputPhonePadDialog, 178), 2);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass4.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.pho11.sms.paddialog.SmsLoginInputPhonePadDialog$onViewCreated$4", "com_ss_android_ugc_aweme_account_business_phone_smslogin_paddialog_SmsLoginInputPhonePadDialog$onViewCreated$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.p1b), new ACListenerS43S0100000_6(this, 394));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.srx), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.phone.smslogin.paddialog.SmsLoginInputPhonePadDialog.onViewCreated.6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, AnonymousClass6.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(AnonymousClass6 anonymousClass6, View view2) {
                AccountPrivacyView accountPrivacyView;
                String simpleName;
                AccountPrivacyView accountPrivacyView2 = (AccountPrivacyView) SmsLoginInputPhonePadDialog.this._$_findCachedViewById(R.id.u4s);
                if ((accountPrivacyView2 == null || !accountPrivacyView2.LJFF()) && (accountPrivacyView = (AccountPrivacyView) SmsLoginInputPhonePadDialog.this._$_findCachedViewById(R.id.u4s)) != null) {
                    SmsLoginInputPhonePadDialog smsLoginInputPhonePadDialog = SmsLoginInputPhonePadDialog.this;
                    AccountPrivacyView.LJI(accountPrivacyView, smsLoginInputPhonePadDialog, new ALambdaS850S0100000_19(smsLoginInputPhonePadDialog, 286), 2);
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass6.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.pho11.sms.paddialog.SmsLoginInputPhonePadDialog$onViewCreated$6", "com_ss_android_ugc_aweme_account_business_phone_smslogin_paddialog_SmsLoginInputPhonePadDialog$onViewCreated$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        if (C781550UeU.LIZ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.p1c), new ACListenerS40S0100000_2(this, 1312));
        } else {
            _$_findCachedViewById(R.id.p1c).setVisibility(8);
            ViewGroup.LayoutParams layoutParams = _$_findCachedViewById(R.id.p1b).getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = 0;
        }
        AccountPrivacyView accountPrivacyView = (AccountPrivacyView) _$_findCachedViewById(R.id.u4s);
        if (accountPrivacyView != null) {
            accountPrivacyView.LIZJ(getParentAccountFlowFragment());
        }
    }

    public static /* synthetic */ void simCardLogin$default(SmsLoginInputPhonePadDialog smsLoginInputPhonePadDialog, PhoneNumberUtil.PhoneNumber phoneNumber, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        smsLoginInputPhonePadDialog.simCardLogin(phoneNumber, z);
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog
    public boolean onInterceptError(int i, String errorMsg, Scene scene, Step step, JSONObject extra) {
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
        int i2 = C794020Uyb.LIZ[step.ordinal()];
        if (i2 != 1) {
            if (i2 != 2 || (c0vb8 = this.phoneNumberModel) == null || (mediatorLiveData2 = c0vb8.a) == null || (value2 = mediatorLiveData2.getValue()) == null) {
                return false;
            }
            sendCode(value2);
            return true;
        }
        C0VB8 c0vb82 = this.phoneNumberModel;
        if (c0vb82 == null || (mediatorLiveData = c0vb82.a) == null || (value = mediatorLiveData.getValue()) == null) {
            return false;
        }
        simCardLogin(value, true);
        return true;
    }
}
