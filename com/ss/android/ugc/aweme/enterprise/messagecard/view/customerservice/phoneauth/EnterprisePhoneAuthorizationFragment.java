package com.ss.android.ugc.aweme.enterprise.messagecard.view.customerservice.phoneauth;

import X.C0XNL;
import X.C1324490kSi;
import X.C23621097g;
import X.C433280Gs7;
import X.C931360aEd;
import X.CountDownTimerC1884160z1P;
import X.InterfaceC23620097f;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS42S0100000_4;
import Y.AObjectS165S0100000_28;
import Y.AObjectS174S0100000_37;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtButton;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.enterprise.messagecard.model.customerserivce.Module;
import com.ss.android.ugc.aweme.enterprise.messagecard.view.customerservice.phoneauth.PhoneValidateProps;
import com.ss.android.ugc.aweme.enterprise.messagecard.view.customerservice.phoneauth.vm.EnterprisePhoneVerificationViewModel;
import com.ss.android.ugc.aweme.enterprise.ui.EnterpriseRequestPhoneView;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes32.dex */
public final class EnterprisePhoneAuthorizationFragment extends DialogFragment implements SceneInterface {
    public static final C433280Gs7 Companion = new Object() { // from class: X.0Gs7
    };
    public boolean isPhoneNumberInputFocusing;
    public InterfaceC23620097f phoneVerificationCallback;
    public View rootView;
    public final Lazy requestPhoneAuthLayoutContainer$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 320));
    public final Lazy requestPhoneNumberTv$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 321));
    public final Lazy requestRefuseButton$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 322));
    public final Lazy requestAllowButton$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 319));
    public final Lazy requestUseOtherPhoneNumber$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 323));
    public final Lazy phoneCodeInputLayoutContainer$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 316));
    public final Lazy phoneNumberInputEditText$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 317));
    public final Lazy codeInputEditText$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 311));
    public final Lazy getCodeButton$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 313));
    public final Lazy getCodeCountDownTv$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 314));
    public final Lazy confirmButton$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 312));
    public final Lazy closeDialogButton$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 310));
    public final Lazy quickFillPhoneButton$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 318));
    public final Lazy phoneCodeInputInfo$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 315));
    public final Lazy viewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 192));
    public String realPhone = "";

    public static CountDownTimer com_ss_android_ugc_aweme_enterprise_messagecard_view_customerservice_phoneauth_EnterprisePhoneAuthorizationFragment$startCountDownTimer$1_fork_by_transmit_start(CountDownTimerC1884160z1P countDownTimerC1884160z1P) {
        if (countDownTimerC1884160z1P != null) {
            CallbackContextCarrier.captureAndSet(countDownTimerC1884160z1P);
        }
        return countDownTimerC1884160z1P.start();
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/enterprise/messagecard/view/customerservice/phoneauth/EnterprisePhoneAuthorizationFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "EnterprisePhoneAuthorizationFragment";
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.097g] */
    private final C23621097g createCodeTextWatcher() {
        return new TextWatcher() { // from class: X.097g
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                String string;
                MutableLiveData<String> mutableLiveData = this.a.getViewModel().e;
                if (editable == null || (string = editable.toString()) == null) {
                    string = "";
                }
                mutableLiveData.setValue(string);
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0kSi] */
    private final C1324490kSi createPhoneNumberTextWatcher() {
        return new TextWatcher() { // from class: X.0kSi
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                String strReplace$default;
                String string;
                int length;
                Editable text;
                DmtEditText phoneNumberInputEditText = this.a.getPhoneNumberInputEditText();
                if (phoneNumberInputEditText != null) {
                    DmtEditText phoneNumberInputEditText2 = this.a.getPhoneNumberInputEditText();
                    if (phoneNumberInputEditText2 != null && (text = phoneNumberInputEditText2.getText()) != null) {
                        length = text.length();
                    } else {
                        length = 0;
                    }
                    phoneNumberInputEditText.setSelection(length);
                }
                MutableLiveData<String> mutableLiveData = this.a.getViewModel().d;
                if (editable == null || (string = editable.toString()) == null || (strReplace$default = StringsKt__StringsJVMKt.replace$default(string, " ", "", false, 4, (Object) null)) == null) {
                    strReplace$default = "";
                }
                mutableLiveData.setValue(strReplace$default);
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                DmtEditText phoneNumberInputEditText;
                DmtEditText phoneNumberInputEditText2;
                DmtEditText phoneNumberInputEditText3;
                if (charSequence != null && charSequence.length() != 0) {
                    StringBuilder sb = new StringBuilder();
                    int length = charSequence.length();
                    for (int i4 = 0; i4 < length; i4++) {
                        sb.append(charSequence.charAt(i4));
                        if ((sb.length() == 4 || sb.length() == 9) && sb.charAt(sb.length() - 1) != ' ') {
                            sb.insert(sb.length() - 1, ' ');
                        }
                    }
                    if (!Intrinsics.areEqual(charSequence.toString(), sb.toString()) && (phoneNumberInputEditText3 = this.a.getPhoneNumberInputEditText()) != null) {
                        phoneNumberInputEditText3.setText(sb.toString());
                    }
                    if (i3 == 0) {
                        if (charSequence.length() == 4 && (phoneNumberInputEditText2 = this.a.getPhoneNumberInputEditText()) != null) {
                            phoneNumberInputEditText2.setText(charSequence.subSequence(0, 3));
                        }
                        if (charSequence.length() == 9 && (phoneNumberInputEditText = this.a.getPhoneNumberInputEditText()) != null) {
                            phoneNumberInputEditText.setText(charSequence.subSequence(0, 8));
                        }
                    }
                }
            }
        };
    }

    private final ImageView getCloseDialogButton() {
        return (ImageView) this.closeDialogButton$delegate.getValue();
    }

    private final DmtEditText getCodeInputEditText() {
        return (DmtEditText) this.codeInputEditText$delegate.getValue();
    }

    private final Module getPhoneCodeInputInfo() {
        return (Module) this.phoneCodeInputInfo$delegate.getValue();
    }

    private final View getPhoneCodeInputLayoutContainer() {
        return (View) this.phoneCodeInputLayoutContainer$delegate.getValue();
    }

    private final TextView getQuickFillPhoneButton() {
        return (TextView) this.quickFillPhoneButton$delegate.getValue();
    }

    private final DmtButton getRequestAllowButton() {
        return (DmtButton) this.requestAllowButton$delegate.getValue();
    }

    private final DmtButton getRequestRefuseButton() {
        return (DmtButton) this.requestRefuseButton$delegate.getValue();
    }

    private final LinearLayout getRequestUseOtherPhoneNumber() {
        return (LinearLayout) this.requestUseOtherPhoneNumber$delegate.getValue();
    }

    public final DmtButton getConfirmButton() {
        return (DmtButton) this.confirmButton$delegate.getValue();
    }

    public final TextView getGetCodeButton() {
        return (TextView) this.getCodeButton$delegate.getValue();
    }

    public final TextView getGetCodeCountDownTv() {
        return (TextView) this.getCodeCountDownTv$delegate.getValue();
    }

    public final DmtEditText getPhoneNumberInputEditText() {
        return (DmtEditText) this.phoneNumberInputEditText$delegate.getValue();
    }

    public final EnterpriseRequestPhoneView getRequestPhoneAuthLayoutContainer() {
        return (EnterpriseRequestPhoneView) this.requestPhoneAuthLayoutContainer$delegate.getValue();
    }

    public final TextView getRequestPhoneNumberTv() {
        return (TextView) this.requestPhoneNumberTv$delegate.getValue();
    }

    public final EnterprisePhoneVerificationViewModel getViewModel() {
        return (EnterprisePhoneVerificationViewModel) this.viewModel$delegate.getValue();
    }

    public final void hideRequestPhoneAuthLayout() {
        EnterpriseRequestPhoneView requestPhoneAuthLayoutContainer = getRequestPhoneAuthLayoutContainer();
        if (requestPhoneAuthLayoutContainer != null) {
            C931360aEd.LIZJ(requestPhoneAuthLayoutContainer);
        }
        setAllViewsClickable(true);
    }

    private final void initObservers() {
        getViewModel().c.observe(this, new AObjectS174S0100000_37(this, 58));
        getViewModel().d.observe(this, new AObjectS174S0100000_37(this, 59));
        getViewModel().f.observe(this, new AObjectS165S0100000_28(this, 42));
    }

    private final void initRequestPhoneAuthLayout() {
        EnterpriseRequestPhoneView requestPhoneAuthLayoutContainer = getRequestPhoneAuthLayoutContainer();
        if (requestPhoneAuthLayoutContainer != null) {
            C931360aEd.LIZJ(requestPhoneAuthLayoutContainer);
        }
        DmtButton requestRefuseButton = getRequestRefuseButton();
        if (requestRefuseButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(requestRefuseButton, new ACListenerS40S0100000_2(this, 1978));
        }
        DmtButton requestAllowButton = getRequestAllowButton();
        if (requestAllowButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(requestAllowButton, new ACListenerS40S0100000_2(this, 1979));
        }
        LinearLayout requestUseOtherPhoneNumber = getRequestUseOtherPhoneNumber();
        if (requestUseOtherPhoneNumber != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(requestUseOtherPhoneNumber, new ACListenerS40S0100000_2(this, 1980));
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0z1P] */
    public final void startCountDownTimer() {
        long jLongValue;
        Long timeout;
        String props;
        Module innerModule;
        final PhoneValidateProps phoneValidateProps = null;
        try {
            Module phoneCodeInputInfo = getPhoneCodeInputInfo();
            if (phoneCodeInputInfo != null && (innerModule = phoneCodeInputInfo.getInnerModule("btn_get_code")) != null) {
                props = innerModule.getProps();
            } else {
                props = null;
            }
            phoneValidateProps = (PhoneValidateProps) GsonUtil.fromJson(props, PhoneValidateProps.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.mes2.v.cus4.pho26.ent41", "stcoudow1tim4", "java/lang/Exception", ProfileManager.VERSION);
        }
        TimeUnit timeUnit = TimeUnit.SECONDS;
        if (phoneValidateProps != null && (timeout = phoneValidateProps.getTimeout()) != null) {
            jLongValue = timeout.longValue();
        } else {
            jLongValue = 60;
        }
        final long millis = timeUnit.toMillis(jLongValue);
        com_ss_android_ugc_aweme_enterprise_messagecard_view_customerservice_phoneauth_EnterprisePhoneAuthorizationFragment$startCountDownTimer$1_fork_by_transmit_start(new CountDownTimer(millis) { // from class: X.0z1P
            public AsyncContext _async_context;

            @Override // android.os.CountDownTimer
            public final void onFinish() {
                String timeoutText;
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    TextView getCodeButton = this.getGetCodeButton();
                    if (getCodeButton != null) {
                        C931360aEd.LJ(getCodeButton);
                    }
                    TextView getCodeButton2 = this.getGetCodeButton();
                    if (getCodeButton2 != null) {
                        PhoneValidateProps phoneValidateProps2 = phoneValidateProps;
                        if (phoneValidateProps2 != null) {
                            timeoutText = phoneValidateProps2.getTimeoutText();
                        } else {
                            timeoutText = null;
                        }
                        getCodeButton2.setText(timeoutText);
                    }
                    TextView getCodeCountDownTv = this.getGetCodeCountDownTv();
                    if (getCodeCountDownTv != null) {
                        C931360aEd.LIZJ(getCodeCountDownTv);
                    }
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.os.CountDownTimer
            public final void onTick(long j) {
                TextView getCodeCountDownTv = this.getGetCodeCountDownTv();
                if (getCodeCountDownTv != null) {
                    getCodeCountDownTv.setText(String.valueOf(TimeUnit.MILLISECONDS.toSeconds(j)));
                }
            }
        });
    }

    private final void initPhoneCodeInputLayout() {
        Module innerModule;
        String placeholder;
        Module innerModule2;
        String text;
        Module innerModule3;
        String text2;
        Module innerModule4;
        View phoneCodeInputLayoutContainer = getPhoneCodeInputLayoutContainer();
        if (phoneCodeInputLayoutContainer != null) {
            C931360aEd.LJ(phoneCodeInputLayoutContainer);
        }
        ImageView closeDialogButton = getCloseDialogButton();
        if (closeDialogButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(closeDialogButton, new ACListenerS40S0100000_2(this, 1976));
        }
        TextView getCodeButton = getGetCodeButton();
        String placeholder2 = null;
        if (getCodeButton != null) {
            getCodeButton.setEnabled(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getCodeButton, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.enterprise.messagecard.view.customerservice.phoneauth.EnterprisePhoneAuthorizationFragment$initPhoneCodeInputLayout$2$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, EnterprisePhoneAuthorizationFragment$initPhoneCodeInputLayout$2$1.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(EnterprisePhoneAuthorizationFragment$initPhoneCodeInputLayout$2$1 enterprisePhoneAuthorizationFragment$initPhoneCodeInputLayout$2$1, View view) {
                    String simpleName;
                    EnterprisePhoneAuthorizationFragment enterprisePhoneAuthorizationFragment = enterprisePhoneAuthorizationFragment$initPhoneCodeInputLayout$2$1.a;
                    InterfaceC23620097f interfaceC23620097f = enterprisePhoneAuthorizationFragment.phoneVerificationCallback;
                    if (interfaceC23620097f != null) {
                        String value = enterprisePhoneAuthorizationFragment.getViewModel().d.getValue();
                        if (value == null) {
                            value = "";
                        }
                        interfaceC23620097f.V0(value, new ALambdaS921S0100000_37(enterprisePhoneAuthorizationFragment$initPhoneCodeInputLayout$2$1.a, 363));
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(enterprisePhoneAuthorizationFragment$initPhoneCodeInputLayout$2$1.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.mes2.v.cus4.pho26.EnterprisePhoneAuthorizationFragment$initPhoneCodeInputLayout$2$1", "com_ss_android_ugc_aweme_enterprise_messagecard_view_customerservice_phoneauth_EnterprisePhoneAuthorizationFragment$initPhoneCodeInputLayout$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            Module phoneCodeInputInfo = getPhoneCodeInputInfo();
            if (phoneCodeInputInfo != null && (innerModule4 = phoneCodeInputInfo.getInnerModule("btn_get_code")) != null) {
                text2 = innerModule4.getText();
            } else {
                text2 = null;
            }
            getCodeButton.setText(text2);
        }
        TextView getCodeCountDownTv = getGetCodeCountDownTv();
        if (getCodeCountDownTv != null) {
            C931360aEd.LIZJ(getCodeCountDownTv);
        }
        DmtButton confirmButton = getConfirmButton();
        if (confirmButton != null) {
            confirmButton.setEnabled(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(confirmButton, new ACListenerS42S0100000_4(this, 246));
            Module phoneCodeInputInfo2 = getPhoneCodeInputInfo();
            if (phoneCodeInputInfo2 != null && (innerModule3 = phoneCodeInputInfo2.getInnerModule("btn_submit")) != null) {
                text = innerModule3.getText();
            } else {
                text = null;
            }
            confirmButton.setText(text);
        }
        DmtEditText phoneNumberInputEditText = getPhoneNumberInputEditText();
        if (phoneNumberInputEditText != null) {
            phoneNumberInputEditText.addTextChangedListener(createPhoneNumberTextWatcher());
            phoneNumberInputEditText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.0z1Q
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    this.a.isPhoneNumberInputFocusing = z;
                }
            });
            Module phoneCodeInputInfo3 = getPhoneCodeInputInfo();
            if (phoneCodeInputInfo3 != null && (innerModule2 = phoneCodeInputInfo3.getInnerModule("text_phone")) != null) {
                placeholder = innerModule2.getPlaceholder();
            } else {
                placeholder = null;
            }
            phoneNumberInputEditText.setHint(placeholder);
        }
        TextView quickFillPhoneButton = getQuickFillPhoneButton();
        if (quickFillPhoneButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(quickFillPhoneButton, new ACListenerS40S0100000_2(this, 1977));
        }
        DmtEditText codeInputEditText = getCodeInputEditText();
        if (codeInputEditText != null) {
            codeInputEditText.addTextChangedListener(createCodeTextWatcher());
            Module phoneCodeInputInfo4 = getPhoneCodeInputInfo();
            if (phoneCodeInputInfo4 != null && (innerModule = phoneCodeInputInfo4.getInnerModule("text_validate_code")) != null) {
                placeholder2 = innerModule.getPlaceholder();
            }
            codeInputEditText.setHint(placeholder2);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f12076f);
    }

    public final void setAllViewsClickable(boolean z) {
        ImageView closeDialogButton = getCloseDialogButton();
        if (closeDialogButton != null) {
            closeDialogButton.setClickable(z);
        }
        TextView getCodeButton = getGetCodeButton();
        if (getCodeButton != null) {
            getCodeButton.setClickable(z);
        }
        TextView quickFillPhoneButton = getQuickFillPhoneButton();
        if (quickFillPhoneButton != null) {
            quickFillPhoneButton.setClickable(z);
        }
        DmtButton confirmButton = getConfirmButton();
        if (confirmButton != null) {
            confirmButton.setClickable(z);
        }
        if (z) {
            DmtEditText phoneNumberInputEditText = getPhoneNumberInputEditText();
            if (phoneNumberInputEditText != null) {
                phoneNumberInputEditText.setFocusableInTouchMode(true);
            }
            DmtEditText codeInputEditText = getCodeInputEditText();
            if (codeInputEditText != null) {
                codeInputEditText.setFocusableInTouchMode(true);
            }
        }
        DmtEditText phoneNumberInputEditText2 = getPhoneNumberInputEditText();
        if (phoneNumberInputEditText2 != null) {
            phoneNumberInputEditText2.setFocusable(z);
        }
        DmtEditText codeInputEditText2 = getCodeInputEditText();
        if (codeInputEditText2 != null) {
            codeInputEditText2.setFocusable(z);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initObservers();
        initRequestPhoneAuthLayout();
        initPhoneCodeInputLayout();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0fc2, viewGroup, false);
        this.rootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
