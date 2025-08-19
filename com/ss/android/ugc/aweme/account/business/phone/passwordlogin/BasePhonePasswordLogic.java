package com.ss.android.ugc.aweme.account.business.phone.passwordlogin;

import X.C0V5I;
import X.C0V8G;
import X.C0VA9;
import X.C0VB6;
import X.C0VB8;
import X.C0VCD;
import X.C0VJ6;
import X.C564520LyJ;
import X.C793650Uy0;
import X.C793990UyY;
import X.C796060V4n;
import X.C796700V6z;
import X.C798140VCn;
import X.C798560VEd;
import X.C817760Vvn;
import X.InterfaceC798150VCo;
import X.InterfaceC799170VGm;
import Y.AActionS583S0100000_19;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import Y.ACListenerS56S0100000_19;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.Spannable;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.AccountSpannableFactory;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.login.BaseDYLoginActivity;
import com.ss.android.ugc.aweme.account.business.login.loginpriority.LoginMethodController;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import com.ss.android.ugc.aweme.account.business.phone.passwordlogin.BasePhonePasswordLogic;
import com.ss.android.ugc.aweme.account.business.ui.AccountActionState;
import com.ss.android.ugc.aweme.account.business.ui.AccountHeaderView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPhoneNumberInputView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyView;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.log.AccountLoginAlogHelper;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public abstract class BasePhonePasswordLogic extends BaseAccountLoginFragment implements View.OnFocusChangeListener, InterfaceC798150VCo {
    public Map<Integer, View> R = new LinkedHashMap();
    public final Step S = Step.PHONE_PASSWORD_LOGIN;
    public AccountPrivacyView T;
    public C0VB8 U;
    public boolean V;
    public View W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f8419X;

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getSuggestMethod() {
        return "password";
    }

    @Override // X.InterfaceC798150VCo
    public final boolean lb() {
        return false;
    }

    public boolean tW() {
        return false;
    }

    public String vW() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final Step aW() {
        return this.S;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public void _$_clearFindViewByIdCache() {
        this.R.clear();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return String.valueOf(Step.PHONE_PASSWORD_LOGIN.getValue());
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final DuxAccountActionButton gW() {
        return (DuxAccountActionButton) _$_findCachedViewById(R.id.login);
    }

    public EditText rW() {
        return (EditText) _$_findCachedViewById(R.id.s4w);
    }

    public Spannable sW() {
        Lazy lazy = AccountSpannableFactory.LIZ;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return AccountSpannableFactory.LIZIZ(contextRequireContext);
    }

    public final void oW() {
        KeyboardUtils.dismissKeyboard(_$_findCachedViewById(R.id.s_j_res_0x7f0a7f0c));
        KeyboardUtils.dismissKeyboard(rW());
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        AccountPhoneNumberInputView accountPhoneNumberInputView = (AccountPhoneNumberInputView) _$_findCachedViewById(R.id.s_p_res_0x7f0a7f12);
        if (accountPhoneNumberInputView != null) {
            accountPhoneNumberInputView.clear();
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        EditText editTextRW = rW();
        if (editTextRW != null) {
            editTextRW.setOnFocusChangeListener(null);
        }
        oW();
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
        super.onResume();
        if (C0V8G.LIZ(this)) {
            TimonTransmit.android_view_View_postDelayed(_$_findCachedViewById(R.id.root_view), new Runnable() { // from class: X.0V5H
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AppCompatEditText appCompatEditText;
                    if (this.a.MV()) {
                        View view_$_findCachedViewById = this.a._$_findCachedViewById(R.id._3u5_res_0x7f0ac1b1);
                        if ((view_$_findCachedViewById != null && view_$_findCachedViewById.getVisibility() == 0) || (appCompatEditText = (AppCompatEditText) this.a._$_findCachedViewById(R.id.s_j_res_0x7f0a7f0c)) == null) {
                            return;
                        }
                        BasePhonePasswordLogic basePhonePasswordLogic = this.a;
                        if (String.valueOf(appCompatEditText.getText()).length() == 0) {
                            appCompatEditText.requestFocus();
                            KeyboardUtils.openKeyboardImplicit(appCompatEditText);
                        } else {
                            EditText editTextRW = basePhonePasswordLogic.rW();
                            if (editTextRW != null) {
                                editTextRW.requestFocus();
                            }
                            KeyboardUtils.openKeyboardImplicit(basePhonePasswordLogic.rW());
                        }
                    }
                }
            }, 500L);
        }
        EditText editTextRW = rW();
        if (editTextRW != null) {
            editTextRW.setOnFocusChangeListener(this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        Object obj;
        boolean z;
        boolean z2;
        boolean z3;
        C0VB8 c0vb8;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        super.onStart();
        if (C0VCD.LIZIZ(getArguments(), this.U) && (c0vb8 = this.U) != null && (mediatorLiveData = c0vb8.a) != null) {
            mediatorLiveData.setValue(C0VCD.LIZ(c0vb8, getActivity()));
        }
        C0VB8 c0vb82 = this.U;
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
                C0VB8 c0vb83 = this.U;
                if (c0vb83 != null) {
                    z2 = c0vb83.c;
                } else {
                    z2 = false;
                }
                accountPhoneNumberInputView.I1(value, z2);
                if (!c0vb82.e && PhoneNumberUtil.LJ(value)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                c0vb82.d = z3;
            }
        }
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("login_suggest_method", "password");
        String str = ProfileManager.VERSION;
        pairArr[1] = TuplesKt.to("phone_password_show", ProfileManager.VERSION);
        if (!tW()) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[2] = TuplesKt.to("google_is_show", obj);
        if (!C0V5I.LJ(this)) {
            str = "0";
        }
        pairArr[3] = TuplesKt.to("email_sms_is_show", str);
        appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(pairArr));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("login_notify", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.phone.passwordlogin.BasePhonePasswordLogic", "com.ss.android.ugc.aweme.account.business.phone.passwordlogin.BasePhonePasswordLogic", "onStart", "()V", "0");
        ((AccountPhoneNumberInputView) _$_findCachedViewById(R.id.s_p_res_0x7f0a7f12)).setPhoneNumberWatcher(new C0VB6() { // from class: X.0V6t
            @Override // X.C0VB6
            public final void LIZ(PhoneNumberUtil.PhoneNumber phoneNumber, int i) {
                BasePhonePasswordLogic basePhonePasswordLogic = this.LIZ;
                Intrinsics.checkNotNull(phoneNumber);
                basePhonePasswordLogic.onPhoneNumberWatcher(phoneNumber, i);
            }
        });
    }

    public final void pW() {
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        PhoneNumberUtil.PhoneNumber value;
        Editable text;
        if (!NetworkUtils.isNetworkAvailable(getContext())) {
            C793990UyY.LIZ = "NetworkUnavailable";
            AccountLoginAlogHelper.ALogLoginPart aLogLoginPart = AccountLoginAlogHelper.ALogLoginPart.PHONE_NUMBER_INVALID;
            AccountLoginAlogHelper.ALogLoginMethod aLogLoginMethod = AccountLoginAlogHelper.ALogLoginMethod.DEFAULT;
            AccountLoginAlogHelper.LIZLLL("NetworkUnavailable", aLogLoginPart);
            String string = getString(R.string.network_unavailable);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            showErrorToast(string);
            return;
        }
        C0VB8 c0vb8 = this.U;
        if (c0vb8 != null && (mediatorLiveData = c0vb8.a) != null && (value = mediatorLiveData.getValue()) != null) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                arguments.putSerializable("phone_number", value);
            }
            C793650Uy0 c793650Uy0 = new C793650Uy0();
            appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_method", "password"), TuplesKt.to("platform", "phone"), TuplesKt.to("phone_country", String.valueOf(value.getCountryCode())), TuplesKt.to("is_intermediate_process", "0")));
            Map<String, String> map = c793650Uy0.LIZ;
            Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
            AccountMobHelper.LJIILIIL(map);
            DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) _$_findCachedViewById(R.id.login);
            if (duxAccountActionButton != null) {
                duxAccountActionButton.setState(AccountActionState.LOADING);
            }
            String strLIZIZ = PhoneNumberUtil.LIZIZ(value);
            Intrinsics.checkNotNullExpressionValue(strLIZIZ, "formatNumber(...)");
            EditText editTextRW = rW();
            if (editTextRW != null) {
                text = editTextRW.getText();
            } else {
                text = null;
            }
            NetworkHelper.LJIL(this, strLIZIZ, String.valueOf(text)).doOnComplete(new AActionS583S0100000_19(this, 56)).LJIIL();
        }
    }

    public void uW(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        AccountPrivacyView accountPrivacyView = this.T;
        if (accountPrivacyView != null) {
            AccountPrivacyView.LJI(accountPrivacyView, this, new ALambdaS850S0100000_19(this, 244), 2);
        }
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

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void showErrorToast(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.f8419X = false;
        TextView textView = (TextView) _$_findCachedViewById(R.id.hv7);
        if (textView != null) {
            textView.setText(message);
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.hv7);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(0);
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.hv7);
        if (textView2 != null) {
            C0VA9.LIZ(textView2, message);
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
        this.f8419X = z;
        TextView textView = (TextView) _$_findCachedViewById(R.id.hv7);
        if (textView != null) {
            textView.setText(message);
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.hv7);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(0);
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.hv7);
        if (textView2 != null) {
            C0VA9.LIZ(textView2, message);
        }
        AccountMobHelper.LJIILLIIL(this, new C798140VCn("red_words", "failure", message), false, null);
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z) {
        Editable text;
        String string;
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.s4m);
        if (view_$_findCachedViewById != null) {
            EditText editTextRW = rW();
            int i = 0;
            if (editTextRW == null || (text = editTextRW.getText()) == null || (string = text.toString()) == null || string.length() <= 0 || !z) {
                i = 8;
            }
            view_$_findCachedViewById.setVisibility(i);
        }
    }

    public void onPhoneNumberWatcher(PhoneNumberUtil.PhoneNumber phoneNumber, int i) {
        Editable text;
        boolean z;
        int i2;
        DuxAccountActionButton duxAccountActionButton;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        C0VB8 c0vb8;
        AccountPhoneNumberInputView accountPhoneNumberInputView;
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        boolean z2 = false;
        if (i != 0) {
            if (i == 1 && (c0vb8 = this.U) != null && c0vb8.c && (accountPhoneNumberInputView = (AccountPhoneNumberInputView) _$_findCachedViewById(R.id.s_p_res_0x7f0a7f12)) != null) {
                accountPhoneNumberInputView.E1();
            }
        } else {
            C0VB8 c0vb82 = this.U;
            if (c0vb82 != null) {
                c0vb82.Yk1();
            }
        }
        C0VB8 c0vb83 = this.U;
        if (c0vb83 != null && (mediatorLiveData = c0vb83.a) != null) {
            mediatorLiveData.setValue(phoneNumber);
        }
        C0VB8 c0vb84 = this.U;
        if (c0vb84 != null) {
            c0vb84.e = true;
        }
        boolean zLJ = PhoneNumberUtil.LJ(phoneNumber);
        EditText editTextRW = rW();
        if (editTextRW != null) {
            text = editTextRW.getText();
        } else {
            text = null;
        }
        if (String.valueOf(text).length() > 0) {
            z = true;
        } else {
            z = false;
        }
        DuxAccountActionButton duxAccountActionButton2 = (DuxAccountActionButton) _$_findCachedViewById(R.id.login);
        if (duxAccountActionButton2 != null) {
            if (zLJ && z) {
                z2 = true;
            }
            duxAccountActionButton2.setEnabled(z2);
        }
        AhaUtil.Companion.getClass();
        if (zLJ) {
            i2 = R.string.__res_0x7f116829;
        } else {
            i2 = R.string.__res_0x7f1154a6;
        }
        String strLJFF = C817760Vvn.LJFF(i2);
        if (strLJFF != null && (duxAccountActionButton = (DuxAccountActionButton) _$_findCachedViewById(R.id.login)) != null) {
            duxAccountActionButton.setActionDisableToastText(strLJFF);
        }
        String rawInput = phoneNumber.getRawInput();
        Intrinsics.checkNotNullExpressionValue(rawInput, "getRawInput(...)");
        C796700V6z.LIZ(this, rawInput, "login_phone_password");
    }

    /* JADX WARN: Type inference failed for: r4v5, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ((AccountPrivacyView) _$_findCachedViewById(R.id.uom)).LIZJ(this);
        _$_findCachedViewById(R.id.uom).setVisibility(0);
        this.T = (AccountPrivacyView) _$_findCachedViewById(R.id.uom);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.U = (C0VB8) ViewModelProviders.of(activity).get(C0VB8.class);
            AccountPrivacyView accountPrivacyView = this.T;
            if (accountPrivacyView != null) {
                Lazy lazy = AccountSpannableFactory.LIZ;
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                accountPrivacyView.setPrivacySpannable(AccountSpannableFactory.LJII(contextRequireContext, true));
            }
            AccountPrivacyView accountPrivacyView2 = this.T;
            if (accountPrivacyView2 != null) {
                AccountPrivacyView.LJIIIIZZ(accountPrivacyView2, MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", getEnterFrom()), TuplesKt.to("enter_method", getEnterMethod()), TuplesKt.to("login_suggest_method", "password"), TuplesKt.to("login_panel_type", getPanelType())), sW(), null, 12);
            }
            AccountPrivacyView accountPrivacyView3 = this.T;
            if (accountPrivacyView3 != null) {
                accountPrivacyView3.setOnCheckChangeListener(new ALambdaS903S0100000_19(this, 226));
            }
            AccountPrivacyView accountPrivacyView4 = this.T;
            if (accountPrivacyView4 != null) {
                accountPrivacyView4.setChecked(this.V);
            }
        }
        AccountPhoneNumberInputView accountPhoneNumberInputView = (AccountPhoneNumberInputView) _$_findCachedViewById(R.id.s_p_res_0x7f0a7f12);
        if (accountPhoneNumberInputView != null) {
            accountPhoneNumberInputView.setClearClickListener(new ACListenerS40S0100000_2(this, 1295));
            accountPhoneNumberInputView.setOnPhoneNumberChangedListener(new InterfaceC799170VGm() { // from class: X.0V6u
                @Override // X.InterfaceC799170VGm
                public final void onDelete() {
                    AccountMobHelper.LJIIIIZZ(this.LIZ, "keyboard");
                }
            });
        }
        EditText editTextRW = rW();
        if (editTextRW != null) {
            C796060V4n c796060V4n = new C796060V4n();
            c796060V4n.a = new ALambdaS903S0100000_19(this, 224);
            editTextRW.addTextChangedListener(c796060V4n);
        }
        EditText editTextRW2 = rW();
        if (editTextRW2 != null) {
            editTextRW2.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0V6s
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                    View view_$_findCachedViewById = this.a._$_findCachedViewById(R.id.login);
                    if (view_$_findCachedViewById != null) {
                        return view_$_findCachedViewById.performClick();
                    }
                    return false;
                }
            });
        }
        EditText editTextRW3 = rW();
        if (editTextRW3 != null) {
            editTextRW3.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.04os
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    boolean z2;
                    EditText editTextRW4;
                    Editable text;
                    int i = 0;
                    if (z && (editTextRW4 = this.a.rW()) != null && (text = editTextRW4.getText()) != null && text.length() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    View view_$_findCachedViewById = this.a._$_findCachedViewById(R.id.s4m);
                    if (view_$_findCachedViewById != null) {
                        if (!z2) {
                            i = 8;
                        }
                        view_$_findCachedViewById.setVisibility(i);
                    }
                }
            });
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id.s_j_res_0x7f0a7f0c);
        if (textView != null) {
            C796060V4n c796060V4n2 = new C796060V4n();
            c796060V4n2.a = new ALambdaS903S0100000_19(this, 225);
            textView.addTextChangedListener(c796060V4n2);
        }
        ((TextView) _$_findCachedViewById(R.id.s_j_res_0x7f0a7f0c)).setImeOptions(5);
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.s4m);
        if (view_$_findCachedViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, new ACListenerS40S0100000_2(this, 1294));
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            TextView textView2 = (TextView) _$_findCachedViewById(R.id.ip6);
            CharSequence charSequenceVW = vW();
            if (charSequenceVW == null) {
                Lazy lazy2 = AccountSpannableFactory.LIZ;
                charSequenceVW = AccountSpannableFactory.LJFF(activity2);
            }
            textView2.setText(charSequenceVW);
            C0VA9.LIZIZ((TextView) _$_findCachedViewById(R.id.ip6));
        }
        this.W = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ot8);
        AccountHeaderView accountHeaderView = this.A;
        if (accountHeaderView != null) {
            accountHeaderView.setInterceptLeftClick(new ALambdaS837S0100000_6(this, 269));
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("phone_login_enter_password", new C793650Uy0().LIZ, "com.ss.android.ugc.aweme.account.business.phone.passwordlogin.BasePhonePasswordLogic", "com.ss.android.ugc.aweme.account.business.phone.passwordlogin.BasePhonePasswordLogic", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "0");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.ip6), new ACListenerS43S0100000_6(this, 389));
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        CallResult callResult = callScope.getCallResult();
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.hld);
        if (view_$_findCachedViewById2 != null) {
            view_$_findCachedViewById2.setVisibility(0);
        }
        C564520LyJ.LIZ(_$_findCachedViewById(R.id.hld));
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.hld);
        if (view_$_findCachedViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById3, new ACListenerS40S0100000_2(this, 1286));
        }
        ?? r4 = Unit.INSTANCE;
        callResult.value = r4;
        callScope.setHasMatched(true);
        if (!callScope.getHasMatched()) {
            CallResult callResult2 = callScope.getCallResult();
            View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.hld);
            if (view_$_findCachedViewById4 != null) {
                view_$_findCachedViewById4.setVisibility(8);
            }
            callResult2.value = r4;
        }
        callScope.getCallResult();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.login), new ACListenerS56S0100000_19(this, 17));
        TextView textView3 = (TextView) _$_findCachedViewById(R.id.title);
        getArguments();
        textView3.setText(C0VJ6.LIZJ(getContext()));
        C798560VEd.LIZ((AppCompatTextView) _$_findCachedViewById(R.id.title));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.root_view), new ACListenerS40S0100000_2(this, 1287));
        _$_findCachedViewById(R.id.root_view).setContentDescription(getString(R.string.__res_0x7f11085c));
        C564520LyJ.LIZ(_$_findCachedViewById(R.id.root_view));
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) _$_findCachedViewById(R.id.login);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setEnabled(false);
        }
    }
}
