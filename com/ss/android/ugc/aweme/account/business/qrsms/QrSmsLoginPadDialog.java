package com.ss.android.ugc.aweme.account.business.qrsms;

import X.C05DQ;
import X.C0V6G;
import X.C0V8G;
import X.C0V8T;
import X.C0V8Y;
import X.C0VA9;
import X.C0VB6;
import X.C0VB8;
import X.C0VCD;
import X.C0VGF;
import X.C0VHQ;
import X.C0VJ6;
import X.C0XNL;
import X.C793650Uy0;
import X.C796700V6z;
import X.InterfaceC797020V8f;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS42S0100000_4;
import Y.ACListenerS43S0100000_6;
import android.animation.Animator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.AccountSpannableFactory;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog;
import com.ss.android.ugc.aweme.account.business.qrcode.QrCodeLoginViewModel;
import com.ss.android.ugc.aweme.account.business.qrcode.QrCodeStatus;
import com.ss.android.ugc.aweme.account.business.qrsms.QrSmsLoginPadDialog;
import com.ss.android.ugc.aweme.account.business.ui.AccountCountDownView;
import com.ss.android.ugc.aweme.account.business.ui.AccountHeaderView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPhoneNumberInputView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPhoneSmsView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyView;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.ui.button.CloseButton;
import com.ss.android.ugc.aweme.account.ui.dialog.DmtLoadingDialog;
import com.ss.android.ugc.aweme.account.ui.dialog.LoginGuideThemeUiManager;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public final class QrSmsLoginPadDialog extends BaseAccountFlowDialog<C0V8T> implements InterfaceC797020V8f {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public int countDownTime;
    public boolean hasAgreedUserPolicy;
    public boolean isValidCaptcha;
    public boolean isValidPhone;
    public C0VB8 phoneNumberModel;
    public final Lazy sendCodeLoadingDialog$delegate;
    public Animator showButtonAnimator;

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d0374;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    private final String getScanTip1Text() {
        String string = getString(R.string.__res_0x7f1108d2);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog
    public C0V8T createViewModel() {
        return (C0V8T) ViewModelProviders.of(this).get(C0V8T.class);
    }

    @Override // X.InterfaceC797020V8f
    public SimpleDraweeView getQrCodeView() {
        return (SimpleDraweeView) _$_findCachedViewById(R.id.u_x);
    }

    public final DmtLoadingDialog getSendCodeLoadingDialog() {
        return (DmtLoadingDialog) this.sendCodeLoadingDialog$delegate.getValue();
    }

    public QrSmsLoginPadDialog() {
        int i = AccountCountDownView.n;
        this.countDownTime = AccountCountDownView.n;
        this.sendCodeLoadingDialog$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 316));
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        Animator animator = this.showButtonAnimator;
        if (animator != null && (animator.isStarted() || animator.isRunning())) {
            animator.cancel();
        }
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        ((AccountPhoneNumberInputView) _$_findCachedViewById(R.id.s_p_res_0x7f0a7f12)).setPhoneNumberWatcher(null);
        ((AccountPhoneSmsView) _$_findCachedViewById(R.id.yna)).setOnSmsCodeWatcher(null);
    }

    private final void initProtocolHint() {
        AccountPrivacyView accountPrivacyView = (AccountPrivacyView) _$_findCachedViewById(R.id.u4s);
        if (accountPrivacyView != null) {
            accountPrivacyView.LIZJ(getParentAccountFlowFragment());
        }
        AccountPrivacyView accountPrivacyView2 = (AccountPrivacyView) _$_findCachedViewById(R.id.u4s);
        if (accountPrivacyView2 != null) {
            accountPrivacyView2.setOnCheckChangeListener(new ALambdaS903S0100000_19(this, 283));
        }
        AccountPrivacyView accountPrivacyView3 = (AccountPrivacyView) _$_findCachedViewById(R.id.u4s);
        if (accountPrivacyView3 != null) {
            accountPrivacyView3.setChecked(this.hasAgreedUserPolicy);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog
    public void init() {
        C0V8T viewModel = getViewModel();
        if (viewModel != null) {
            viewModel.Zk1(getParentAccountFlowFragment(), this, new ALambdaS850S0100000_19(this, 313));
        }
        C0V8T viewModel2 = getViewModel();
        if (viewModel2 != null) {
            viewModel2.Yk1();
        }
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        this.phoneNumberModel = (C0VB8) ViewModelProviders.of(activity).get(C0VB8.class);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        C0V8T viewModel = getViewModel();
        if (viewModel != null) {
            viewModel.al1();
        }
        KeyboardUtils.dismissKeyboard(_$_findCachedViewById(R.id.s_j_res_0x7f0a7f0c));
        KeyboardUtils.dismissKeyboard(_$_findCachedViewById(R.id.ym9));
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        View view_$_findCachedViewById;
        super.onResume();
        C0V8T viewModel = getViewModel();
        if (viewModel != null) {
            viewModel.bl1();
        }
        if (C0V8G.LIZIZ(this) && (view_$_findCachedViewById = _$_findCachedViewById(R.id.root_view)) != null) {
            TimonTransmit.android_view_View_postDelayed(view_$_findCachedViewById, new Runnable() { // from class: X.0V50
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View view_$_findCachedViewById2;
                    MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
                    PhoneNumberUtil.PhoneNumber value;
                    MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData2;
                    C0VB8 c0vb8 = this.a.phoneNumberModel;
                    if ((c0vb8 == null || (mediatorLiveData2 = c0vb8.a) == null || mediatorLiveData2.getValue() == null) && (view_$_findCachedViewById2 = this.a._$_findCachedViewById(R.id.s_j_res_0x7f0a7f0c)) != null) {
                        view_$_findCachedViewById2.requestFocus();
                        KeyboardUtils.openKeyboardImplicit(view_$_findCachedViewById2);
                    }
                    C0VB8 c0vb82 = this.a.phoneNumberModel;
                    if (c0vb82 != null && (mediatorLiveData = c0vb82.a) != null && (value = mediatorLiveData.getValue()) != null) {
                        QrSmsLoginPadDialog qrSmsLoginPadDialog = this.a;
                        AccountPhoneNumberInputView accountPhoneNumberInputView = (AccountPhoneNumberInputView) qrSmsLoginPadDialog._$_findCachedViewById(R.id.s_p_res_0x7f0a7f12);
                        if (accountPhoneNumberInputView != null) {
                            accountPhoneNumberInputView.I1(value, false);
                        }
                        if (PhoneNumberUtil.LJ(value)) {
                            View view_$_findCachedViewById3 = qrSmsLoginPadDialog._$_findCachedViewById(R.id.ym9);
                            if (view_$_findCachedViewById3 != null) {
                                view_$_findCachedViewById3.requestFocus();
                                KeyboardUtils.openKeyboardImplicit(view_$_findCachedViewById3);
                                return;
                            }
                            return;
                        }
                        View view_$_findCachedViewById4 = qrSmsLoginPadDialog._$_findCachedViewById(R.id.s_j_res_0x7f0a7f0c);
                        if (view_$_findCachedViewById4 == null) {
                            return;
                        }
                        view_$_findCachedViewById4.requestFocus();
                        KeyboardUtils.openKeyboardImplicit(view_$_findCachedViewById4);
                    }
                }
            }, 500L);
        }
    }

    private final void initPrivacyView() {
        Context context = getContext();
        if (context != null) {
            AccountPrivacyView accountPrivacyView = (AccountPrivacyView) _$_findCachedViewById(R.id.u4s);
            Lazy lazy = AccountSpannableFactory.LIZ;
            accountPrivacyView.setPrivacySpannable(AccountSpannableFactory.LJIIIIZZ(context, true));
            AccountPrivacyView.LJIIIIZZ((AccountPrivacyView) _$_findCachedViewById(R.id.u4s), MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", getEnterFrom()), TuplesKt.to("enter_method", getEnterMethod()), TuplesKt.to("login_suggest_method", getSuggestMethod()), TuplesKt.to("login_panel_type", getPanelType())), AccountSpannableFactory.LIZIZ(context), null, 12);
        }
    }

    private final void initRetrieveAccount() {
        boolean z;
        TextView textView;
        if ("手机号不用了？找回账号".length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.v6f);
            if (view_$_findCachedViewById != null) {
                view_$_findCachedViewById.setVisibility(8);
                return;
            }
            return;
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.v6f);
        if (textView2 != null) {
            textView2.setText("手机号不用了？找回账号");
        }
        Context context = getContext();
        if (context != null && (textView = (TextView) _$_findCachedViewById(R.id.v6f)) != null) {
            C05DQ.LIZ(textView, "找回账号", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0601f4), new ALambdaS903S0100000_19(this, 284), null, 16);
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.v6f);
        if (view_$_findCachedViewById2 != null) {
            view_$_findCachedViewById2.setVisibility(0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        LambdaSubscriber lambdaSubscriber;
        AccountCountDownView countDownView;
        super.onDestroy();
        C0V8T viewModel = getViewModel();
        if (viewModel != null) {
            viewModel.al1();
        }
        AccountPhoneNumberInputView accountPhoneNumberInputView = (AccountPhoneNumberInputView) _$_findCachedViewById(R.id.s_p_res_0x7f0a7f12);
        if (accountPhoneNumberInputView != null) {
            accountPhoneNumberInputView.clear();
        }
        AccountPhoneSmsView accountPhoneSmsView = (AccountPhoneSmsView) _$_findCachedViewById(R.id.yna);
        if (accountPhoneSmsView != null && (countDownView = accountPhoneSmsView.getCountDownView()) != null) {
            countDownView.setTickCallback(null);
        }
        AccountPhoneSmsView accountPhoneSmsView2 = (AccountPhoneSmsView) _$_findCachedViewById(R.id.yna);
        if (accountPhoneSmsView2 != null && (lambdaSubscriber = accountPhoneSmsView2.getCountDownView().d) != null) {
            lambdaSubscriber.dispose();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        boolean z;
        boolean z2;
        String str;
        boolean z3;
        boolean z4;
        C0VB8 c0vb8;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        super.onStart();
        _$_findCachedViewById(R.id.yna).setEnabled(false);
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
            c0vb82.d = !c0vb82.e;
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
                this.isValidPhone = PhoneNumberUtil.LJ(value);
                TextView textView = (TextView) _$_findCachedViewById(R.id.u4);
                if (this.isValidPhone) {
                    str = "#FE2C55";
                } else {
                    str = "#66161823";
                }
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
                _$_findCachedViewById(R.id.yna).setEnabled(this.isValidPhone);
                DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) _$_findCachedViewById(R.id.ynd);
                if (this.isValidCaptcha && this.isValidPhone) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                duxAccountActionButton.setEnabled(z3);
                if (!c0vb82.e && this.isValidPhone) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                c0vb82.d = z4;
            }
        }
        C0V8T viewModel = getViewModel();
        if (viewModel != null) {
            C793650Uy0 c793650Uy0 = new C793650Uy0();
            BaseAccountFlowFragment baseAccountFlowFragment = viewModel.b;
            if (baseAccountFlowFragment != null) {
                baseAccountFlowFragment.appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_suggest_method", "qrcode_sms")));
            }
            BaseAccountFlowFragment baseAccountFlowFragment2 = viewModel.b;
            if (baseAccountFlowFragment2 != null) {
                AccountMobHelper.LIZ(baseAccountFlowFragment2, c793650Uy0);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("login_notify", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.qrsms.QrSmsLoginViewModel", "com.ss.android.ugc.aweme.account.business.qrsms.QrSmsLoginViewModel", "onShow", "()V", "0");
        }
        ((AccountPhoneNumberInputView) _$_findCachedViewById(R.id.s_p_res_0x7f0a7f12)).setPhoneNumberWatcher(new C0VB6() { // from class: X.0V8S
            @Override // X.C0VB6
            public final void LIZ(PhoneNumberUtil.PhoneNumber phoneNumber, int i) {
                QrSmsLoginPadDialog qrSmsLoginPadDialog = this.LIZ;
                Intrinsics.checkNotNull(phoneNumber);
                qrSmsLoginPadDialog.onPhoneNumberWatcher(phoneNumber, i);
            }
        });
        ((AccountPhoneSmsView) _$_findCachedViewById(R.id.yna)).setOnSmsCodeWatcher(new C0VGF() { // from class: X.0V7C
            @Override // X.C0VGF
            public final void LIZ(String str2) {
                boolean z5;
                BaseAccountFlowFragment parentAccountFlowFragment = this.LIZ.getParentAccountFlowFragment();
                Intrinsics.checkNotNull(str2);
                C796700V6z.LIZIZ(parentAccountFlowFragment, str2);
                QrSmsLoginPadDialog qrSmsLoginPadDialog = this.LIZ;
                boolean z6 = true;
                if (str2.length() == 4) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                qrSmsLoginPadDialog.isValidCaptcha = z5;
                DuxAccountActionButton duxAccountActionButton2 = (DuxAccountActionButton) this.LIZ._$_findCachedViewById(R.id.ynd);
                QrSmsLoginPadDialog qrSmsLoginPadDialog2 = this.LIZ;
                if (!qrSmsLoginPadDialog2.isValidCaptcha || !qrSmsLoginPadDialog2.isValidPhone) {
                    z6 = false;
                }
                duxAccountActionButton2.setEnabled(z6);
                this.LIZ._$_findCachedViewById(R.id.hv7).setVisibility(8);
                QrSmsLoginPadDialog qrSmsLoginPadDialog3 = this.LIZ;
                if (qrSmsLoginPadDialog3.isValidCaptcha && qrSmsLoginPadDialog3.isValidPhone) {
                    qrSmsLoginPadDialog3._$_findCachedViewById(R.id.ynd).performClick();
                }
            }
        });
        initPrivacyView();
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onCancel(dialog);
        C0VHQ.LIZ.LJIJ(2);
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        if (z) {
            C0V8T viewModel = getViewModel();
            if (viewModel != null) {
                viewModel.al1();
                return;
            }
            return;
        }
        C0V8T viewModel2 = getViewModel();
        if (viewModel2 == null) {
            return;
        }
        viewModel2.bl1();
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog
    public void showErrorToast(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        TextView textView = (TextView) _$_findCachedViewById(R.id.hv7);
        if (textView != null) {
            textView.setVisibility(0);
            textView.setText(message);
            C0VA9.LIZ(textView, message);
        }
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

    public final void sendSms(boolean z) {
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        PhoneNumberUtil.PhoneNumber value;
        AccountPrivacyView accountPrivacyView;
        AccountPhoneSmsView accountPhoneSmsView = (AccountPhoneSmsView) _$_findCachedViewById(R.id.yna);
        if (accountPhoneSmsView != null && accountPhoneSmsView.E1()) {
            C0VB8 c0vb8 = this.phoneNumberModel;
            if (c0vb8 != null && (mediatorLiveData = c0vb8.a) != null && (value = mediatorLiveData.getValue()) != null && PhoneNumberUtil.LJ(value) && (accountPrivacyView = (AccountPrivacyView) _$_findCachedViewById(R.id.u4s)) != null) {
                AccountPrivacyView.LJI(accountPrivacyView, this, new ALambdaS850S0100000_19(this, 317), 2);
                return;
            }
            return;
        }
        if (!z) {
            String string = getString(R.string.__res_0x7f11b7ee);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            showErrorToast(string);
        }
    }

    @Override // X.InterfaceC797020V8f
    public void showQrCodeStatus(QrCodeStatus status) {
        QrCodeLoginViewModel qrCodeLoginViewModel;
        Intrinsics.checkNotNullParameter(status, "status");
        if (!isRemoving() && !isDetached()) {
            switch (C0V8Y.LIZ[status.ordinal()]) {
                case 1:
                    _$_findCachedViewById(R.id.u_9).setVisibility(0);
                    ((ImageView) _$_findCachedViewById(R.id.u___res_0x7f0a8b85)).setVisibility(8);
                    ((TextView) _$_findCachedViewById(R.id.u__)).setText(getString(R.string.__res_0x7f1108c9));
                    return;
                case 2:
                    _$_findCachedViewById(R.id.u_9).setVisibility(0);
                    ((ImageView) _$_findCachedViewById(R.id.u___res_0x7f0a8b85)).setImageResource(R.drawable.__res_0x7f0807b6);
                    ((ImageView) _$_findCachedViewById(R.id.u___res_0x7f0a8b85)).setVisibility(0);
                    ((TextView) _$_findCachedViewById(R.id.u__)).setText(getString(R.string.__res_0x7f1108c8));
                    return;
                case 3:
                    _$_findCachedViewById(R.id.u_9).setVisibility(0);
                    ((ImageView) _$_findCachedViewById(R.id.u___res_0x7f0a8b85)).setImageResource(R.drawable.__res_0x7f0807b7);
                    ((ImageView) _$_findCachedViewById(R.id.u___res_0x7f0a8b85)).setVisibility(0);
                    ((TextView) _$_findCachedViewById(R.id.u__)).setText(getString(R.string.__res_0x7f1108cc));
                    C0V8T viewModel = getViewModel();
                    if (viewModel != null && (qrCodeLoginViewModel = viewModel.a) != null) {
                        qrCodeLoginViewModel.dl1();
                        return;
                    }
                    return;
                case 4:
                    _$_findCachedViewById(R.id.u_9).setVisibility(0);
                    ((ImageView) _$_findCachedViewById(R.id.u___res_0x7f0a8b85)).setImageResource(R.drawable.__res_0x7f0807b6);
                    ((ImageView) _$_findCachedViewById(R.id.u___res_0x7f0a8b85)).setVisibility(0);
                    ((TextView) _$_findCachedViewById(R.id.u__)).setText(getString(R.string.__res_0x7f1108c7));
                    return;
                case 5:
                    _$_findCachedViewById(R.id.u_9).setVisibility(0);
                    ((ImageView) _$_findCachedViewById(R.id.u___res_0x7f0a8b85)).setImageResource(R.drawable.__res_0x7f0807b7);
                    ((ImageView) _$_findCachedViewById(R.id.u___res_0x7f0a8b85)).setVisibility(0);
                    ((TextView) _$_findCachedViewById(R.id.u__)).setText(getString(R.string.__res_0x7f1108d0));
                    Dialog dialog = getDialog();
                    if (dialog != null) {
                        dialog.setCanceledOnTouchOutside(false);
                        return;
                    }
                    return;
                case 6:
                    _$_findCachedViewById(R.id.u_9).setVisibility(0);
                    ((ImageView) _$_findCachedViewById(R.id.u___res_0x7f0a8b85)).setImageResource(R.drawable.__res_0x7f0807b6);
                    ((ImageView) _$_findCachedViewById(R.id.u___res_0x7f0a8b85)).setVisibility(0);
                    ((TextView) _$_findCachedViewById(R.id.u__)).setText(getString(R.string.__res_0x7f1108ca));
                    return;
                case 7:
                    _$_findCachedViewById(R.id.u_9).setVisibility(8);
                    return;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final void startCountDown(int i, int i2) {
        PhoneNumberUtil.PhoneNumber value;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        AccountPhoneSmsView accountPhoneSmsView;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData2;
        if (getActivity() == null) {
            return;
        }
        FragmentActivity activity = getActivity();
        C0VB8 c0vb8 = this.phoneNumberModel;
        PhoneNumberUtil.PhoneNumber value2 = null;
        if (c0vb8 != null && (mediatorLiveData2 = c0vb8.a) != null) {
            value = mediatorLiveData2.getValue();
        } else {
            value = null;
        }
        AccountCountDownView accountCountDownViewLIZ = C0V6G.LIZ(activity, value, false);
        if (accountCountDownViewLIZ != null) {
            ((AccountPhoneSmsView) _$_findCachedViewById(R.id.yna)).setCountdownView(accountCountDownViewLIZ);
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null && (accountPhoneSmsView = (AccountPhoneSmsView) _$_findCachedViewById(R.id.yna)) != null) {
            AccountPhoneSmsView.Q1(accountPhoneSmsView, activity2, this, i2, i, null, 16);
        }
        FragmentActivity activity3 = getActivity();
        C0VB8 c0vb82 = this.phoneNumberModel;
        if (c0vb82 != null && (mediatorLiveData = c0vb82.a) != null) {
            value2 = mediatorLiveData.getValue();
        }
        C0V6G.LIZJ(activity3, value2, ((AccountPhoneSmsView) _$_findCachedViewById(R.id.yna)).getCountDownView());
    }

    public final void onPhoneNumberWatcher(PhoneNumberUtil.PhoneNumber phoneNumber, int i) {
        String str;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        C0VB8 c0vb8;
        AccountPhoneNumberInputView accountPhoneNumberInputView;
        boolean z = false;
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
        BaseAccountFlowFragment parentAccountFlowFragment = getParentAccountFlowFragment();
        String rawInput = phoneNumber.getRawInput();
        Intrinsics.checkNotNullExpressionValue(rawInput, "getRawInput(...)");
        C796700V6z.LIZ(parentAccountFlowFragment, rawInput, "login_phone_sms");
        C0VB8 c0vb83 = this.phoneNumberModel;
        if (c0vb83 != null && (mediatorLiveData = c0vb83.a) != null) {
            mediatorLiveData.setValue(phoneNumber);
        }
        _$_findCachedViewById(R.id.hv7).setVisibility(8);
        this.isValidPhone = PhoneNumberUtil.LJ(phoneNumber);
        TextView textView = (TextView) _$_findCachedViewById(R.id.u4);
        if (this.isValidPhone) {
            str = "#FE2C55";
        } else {
            str = "#66161823";
        }
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
        _$_findCachedViewById(R.id.yna).setEnabled(this.isValidPhone);
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) _$_findCachedViewById(R.id.ynd);
        if (this.isValidCaptcha && this.isValidPhone) {
            z = true;
        }
        duxAccountActionButton.setEnabled(z);
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        CloseButton closeView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        TextView textView = (TextView) _$_findCachedViewById(R.id.u_y_res_0x7f0a8ba1);
        if (textView != null) {
            textView.setText(C0VJ6.LIZ(getArguments()));
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.u_s_res_0x7f0a8b9b);
        if (textView2 != null) {
            textView2.setText(getScanTip1Text());
        }
        AccountHeaderView headerView = getHeaderView();
        if (headerView != null) {
            headerView.setInterceptLeftClick(new ALambdaS850S0100000_19(this, 314));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.u_1), new ACListenerS43S0100000_6(this, 401));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.u_9), new ACListenerS42S0100000_4(this, 135));
        ((TextView) _$_findCachedViewById(R.id.u4)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#66161823"));
        ((AccountPhoneSmsView) _$_findCachedViewById(R.id.yna)).setActionClickListener(new ACListenerS40S0100000_2(this, 1315));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.ynd), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.qrsms.QrSmsLoginPadDialog.onViewCreated.5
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
                String simpleName;
                View view_$_findCachedViewById = QrSmsLoginPadDialog.this._$_findCachedViewById(R.id.hv7);
                if (view_$_findCachedViewById != null) {
                    view_$_findCachedViewById.setVisibility(8);
                }
                AccountPrivacyView accountPrivacyView = (AccountPrivacyView) QrSmsLoginPadDialog.this._$_findCachedViewById(R.id.u4s);
                if (accountPrivacyView != null) {
                    QrSmsLoginPadDialog qrSmsLoginPadDialog = QrSmsLoginPadDialog.this;
                    AccountPrivacyView.LJI(accountPrivacyView, qrSmsLoginPadDialog, new ALambdaS850S0100000_19(qrSmsLoginPadDialog, 315), 2);
                }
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.qrs1.QrSmsLoginPadDialog$onViewCreated$5", "com_ss_android_ugc_aweme_account_business_qrsms_QrSmsLoginPadDialog$onViewCreated$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        initProtocolHint();
        C0VB8 c0vb8 = this.phoneNumberModel;
        if (c0vb8 != null) {
            c0vb8.Zk1();
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.d0e);
        SmartImageView smartImageView = (SmartImageView) _$_findCachedViewById(R.id.u_x_res_0x7f0a8ba0);
        SmartImageView smartImageView2 = (SmartImageView) _$_findCachedViewById(R.id.u_w_res_0x7f0a8b9f);
        AccountHeaderView headerView2 = getHeaderView();
        if (headerView2 != null) {
            closeView = headerView2.getCloseView();
        } else {
            closeView = null;
        }
        TextView textView3 = (TextView) _$_findCachedViewById(R.id.u_y_res_0x7f0a8ba1);
        TextView textView4 = (TextView) _$_findCachedViewById(R.id.e88);
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) _$_findCachedViewById(R.id.ynd);
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        LoginGuideThemeUiManager.LIZ.LIZIZ(view_$_findCachedViewById, smartImageView, smartImageView2, closeView, textView3, textView4, duxAccountActionButton, arguments, true, null);
        initRetrieveAccount();
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog
    public boolean onInterceptError(int i, String errorMsg, Scene scene, Step step, JSONObject extra) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (!isRemoving() && !isDetached()) {
            C0V8T viewModel = getViewModel();
            if (viewModel != null) {
                return viewModel.cl1(i, errorMsg, scene, step, extra);
            }
            return false;
        }
        return true;
    }
}
