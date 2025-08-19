package com.ss.android.ugc.aweme.openplatform.auth.ui;

import X.AbstractC794140Uyn;
import X.AbstractC794490UzM;
import X.C0V0J;
import X.C2179171AAe;
import X.InterfaceC2265671DfO;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.panel.DuxBasePanelDialog;
import com.bytedance.dux.panel.DuxBasicPanelFragment;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.openplatform.auth.ui.AuthVerifyCodePanel;
import com.ss.android.ugc.aweme.openplatform.entity.RiskLevel;
import com.ss.android.ugc.aweme.openplatform.viewmodel.AuthLevelViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public final class AuthVerifyCodePanel extends DuxBasicPanelFragment {
    public static final Companion Companion = new Companion();
    public C0V0J accountApi;
    public AuthLevelViewModel authLevelViewModel;
    public InterfaceC2265671DfO authVerifyCodeListener;
    public String clientKey;
    public DuxButton confirmButton;
    public CountDownTimer countDownTimer;
    public DuxTextView countDownTv;
    public String mobile;
    public DuxTextView retryTv;
    public DuxTextView verifyFailTv;

    public static CountDownTimer android_os_CountDownTimer_fork_by_transmit_start(CountDownTimer countDownTimer) {
        if (countDownTimer != null) {
            CallbackContextCarrier.captureAndSet(countDownTimer);
        }
        return countDownTimer.start();
    }

    @JvmStatic
    public static final AuthVerifyCodePanel showPanel(FragmentActivity fragmentActivity, String str, AuthLevelViewModel authLevelViewModel, String str2, InterfaceC2265671DfO interfaceC2265671DfO) {
        Companion.getClass();
        return Companion.LIZ(fragmentActivity, str, authLevelViewModel, str2, interfaceC2265671DfO);
    }

    public static final class Companion {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* loaded from: classes42.dex */
        public static final class ConfirmButtonState {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ ConfirmButtonState[] $VALUES;
            public static final ConfirmButtonState DONE;
            public static final ConfirmButtonState INPUT;
            public static final ConfirmButtonState NONE;
            public static final ConfirmButtonState VERIFY;

            public static EnumEntries<ConfirmButtonState> getEntries() {
                return $ENTRIES;
            }

            public static ConfirmButtonState[] values() {
                return (ConfirmButtonState[]) $VALUES.clone();
            }

            static {
                ConfirmButtonState confirmButtonState = new ConfirmButtonState("NONE", 0);
                NONE = confirmButtonState;
                ConfirmButtonState confirmButtonState2 = new ConfirmButtonState("INPUT", 1);
                INPUT = confirmButtonState2;
                ConfirmButtonState confirmButtonState3 = new ConfirmButtonState("VERIFY", 2);
                VERIFY = confirmButtonState3;
                ConfirmButtonState confirmButtonState4 = new ConfirmButtonState("DONE", 3);
                DONE = confirmButtonState4;
                ConfirmButtonState[] confirmButtonStateArr = {confirmButtonState, confirmButtonState2, confirmButtonState3, confirmButtonState4};
                $VALUES = confirmButtonStateArr;
                $ENTRIES = EnumEntriesKt.enumEntries(confirmButtonStateArr);
            }

            public static ConfirmButtonState valueOf(String str) {
                return (ConfirmButtonState) Enum.valueOf(ConfirmButtonState.class, str);
            }

            public ConfirmButtonState(String str, int i) {
            }
        }

        @JvmStatic
        public static AuthVerifyCodePanel LIZ(FragmentActivity activity, String mobile, AuthLevelViewModel authLevelViewModel, String str, InterfaceC2265671DfO interfaceC2265671DfO) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(mobile, "mobile");
            AuthVerifyCodePanel authVerifyCodePanel = new AuthVerifyCodePanel();
            authVerifyCodePanel.authVerifyCodeListener = interfaceC2265671DfO;
            authVerifyCodePanel.authLevelViewModel = authLevelViewModel;
            authVerifyCodePanel.mobile = mobile;
            authVerifyCodePanel.clientKey = str;
            authVerifyCodePanel.show(activity.getSupportFragmentManager(), "verifyCodePanel");
            return authVerifyCodePanel;
        }
    }

    public final void onSuccess() {
        dismiss();
        InterfaceC2265671DfO interfaceC2265671DfO = this.authVerifyCodeListener;
        if (interfaceC2265671DfO != null) {
            interfaceC2265671DfO.onSuccess();
        }
    }

    public final void onCancel() {
        dismiss();
        mobEvent("aweme_auth_risk_push_click", AFLambdaS387S0000000_29.get$arr$(155));
        InterfaceC2265671DfO interfaceC2265671DfO = this.authVerifyCodeListener;
        if (interfaceC2265671DfO != null) {
            interfaceC2265671DfO.onCancel();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0VRy] */
    public final void sendVerificationCode() {
        CountDownTimer countDownTimer = this.countDownTimer;
        if (countDownTimer != null) {
            android_os_CountDownTimer_fork_by_transmit_start(countDownTimer);
        }
        C0V0J c0v0j = this.accountApi;
        if (c0v0j != 0) {
            c0v0j.LJJJJ(new AbstractC794140Uyn() { // from class: X.0VRy
                @Override // X.AbstractC794050Uye
                /* renamed from: LJII */
                public final void LJFF(C0V19<C0VFW> c0v19) {
                    C535900KtF.LJ("AuthVerifyCodePanel", "onSuccess");
                }

                @Override // X.AbstractC794050Uye
                /* renamed from: LJI */
                public final void LIZLLL(C0V19<C0VFW> c0v19, int i) {
                    C535900KtF.LJ("AuthVerifyCodePanel", "onError");
                }
            });
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setSoftInputMode(18);
        }
        if (getDialog() instanceof DuxBasePanelDialog) {
            Dialog dialog2 = getDialog();
            Intrinsics.checkNotNull(dialog2, "null cannot be cast to non-null type com.bytedance.dux.panel.DuxBasePanelDialog");
            ((DuxBasePanelDialog) dialog2).removeMinHeight();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.accountApi = BDAccountDelegate.createBDAccountApi(getContext());
    }

    public final void confirmVerifyCode(String str) {
        mobEvent("aweme_auth_risk_push_click", AFLambdaS407S0000000_48.get$arr$(109));
        C0V0J c0v0j = this.accountApi;
        if (c0v0j != null) {
            c0v0j.LJJJ(str, 22, new AbstractC794490UzM() { // from class: X.1AAh
                @Override // X.AbstractC795540V2n
                public final void LJFF(BaseApiResponse baseApiResponse) {
                    final AuthVerifyCodePanel authVerifyCodePanel = this.c;
                    ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1AAf
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            authVerifyCodePanel.updateConfirmButton(AuthVerifyCodePanel.Companion.ConfirmButtonState.DONE);
                            authVerifyCodePanel.onSuccess();
                        }
                    });
                }

                @Override // X.AbstractC795540V2n
                public final void LIZLLL(BaseApiResponse baseApiResponse, int i) {
                    final C795050V0q c795050V0q = (C795050V0q) baseApiResponse;
                    final AuthVerifyCodePanel authVerifyCodePanel = this.c;
                    ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1AAg
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            String str2;
                            DuxTextView duxTextView;
                            authVerifyCodePanel.updateConfirmButton(AuthVerifyCodePanel.Companion.ConfirmButtonState.INPUT);
                            C795050V0q c795050V0q2 = c795050V0q;
                            if (c795050V0q2 != null && (str2 = c795050V0q2.errorMsg) != null && str2.length() > 0 && (duxTextView = authVerifyCodePanel.verifyFailTv) != null) {
                                duxTextView.setText(c795050V0q.errorMsg);
                            }
                            DuxTextView duxTextView2 = authVerifyCodePanel.verifyFailTv;
                            if (duxTextView2 != null) {
                                duxTextView2.setVisibility(0);
                            }
                        }
                    });
                }
            });
        }
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context context = getContext();
        if (context != null) {
            BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(context, null, null, false, false, 30, null);
            basicPanelDefaultHeader.setOnCloseClickListener(new ACListenerS40S0100000_2(this, 3285));
            setPanelHeader(basicPanelDefaultHeader);
        }
        setFloatHeader(true);
        setAutoSwitchDayNight(false);
        setAdaptNavBarColor(true);
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        setRemoveMinHeight(true);
        return dialogOnCreateDialog;
    }

    public final void updateConfirmButton(Companion.ConfirmButtonState confirmButtonState) {
        int i = C2179171AAe.LIZ[confirmButtonState.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    DuxButton duxButton = this.confirmButton;
                    if (duxButton != null) {
                        duxButton.setText("");
                    }
                    DuxButton duxButton2 = this.confirmButton;
                    if (duxButton2 != null) {
                        duxButton2.endLoading();
                    }
                    DuxButton duxButton3 = this.confirmButton;
                    if (duxButton3 != null) {
                        duxButton3.setIconResource(R.drawable.__res_0x7f082b90);
                    }
                    DuxButton duxButton4 = this.confirmButton;
                    if (duxButton4 != null) {
                        duxButton4.setIconTintResource(R.color.__res_0x7f0601ad);
                    }
                }
            } else {
                DuxButton duxButton5 = this.confirmButton;
                if (duxButton5 != null) {
                    duxButton5.startLoading();
                }
                DuxButton duxButton6 = this.confirmButton;
                if (duxButton6 != null) {
                    duxButton6.setText("验证中");
                }
            }
        } else {
            DuxButton duxButton7 = this.confirmButton;
            if (duxButton7 != null) {
                duxButton7.setText("同意验证");
            }
            DuxButton duxButton8 = this.confirmButton;
            if (duxButton8 != null) {
                duxButton8.endLoading();
            }
        }
        if (confirmButtonState != Companion.ConfirmButtonState.INPUT) {
            DuxButton duxButton9 = this.confirmButton;
            if (duxButton9 != null) {
                duxButton9.setAlpha(1.0f);
                return;
            }
            return;
        }
        DuxButton duxButton10 = this.confirmButton;
        if (duxButton10 == null) {
            return;
        }
        duxButton10.setAlpha(0.34f);
    }

    private final void mobEvent(String str, Function1<? super EventJsonBuilder, Unit> function1) {
        AuthLevelViewModel authLevelViewModel = this.authLevelViewModel;
        if (authLevelViewModel != null) {
            authLevelViewModel.yl1(str, function1, true);
            return;
        }
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("client_key", this.clientKey);
        eventJsonBuilderNewBuilder.addValuePair("risk_type", RiskLevel.MEDIUM.getLevel());
        eventJsonBuilderNewBuilder.addValuePair("is_skip_all", "0");
        if (function1 != null) {
            Intrinsics.checkNotNull(eventJsonBuilderNewBuilder);
            function1.invoke(eventJsonBuilderNewBuilder);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventJsonBuilderNewBuilder.build(), "com.ss.android.ugc.aweme.openplatform.auth.ui.AuthVerifyCodePanel", "com.ss.android.ugc.aweme.openplatform.auth.ui.AuthVerifyCodePanel", "mobEvent", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "0");
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.confirmButton = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ewi);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a_l_res_0x7f0a0ca5);
        String str = this.mobile;
        if (str == null) {
            str = "";
        }
        textView.setText(str);
        this.verifyFailTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3_6_res_0x7f0ac486);
        final EditText editText = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lyr);
        final DuxImageView duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dvd);
        this.countDownTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e_g_res_0x7f0a2625);
        this.retryTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v6u);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS16S0200000_2(editText, this, 843));
        duxImageView.setVisibility(8);
        DuxTextView duxTextView = this.retryTv;
        if (duxTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS40S0100000_2(this, 3286));
        }
        editText.requestFocus();
        editText.setSelection(0);
        TimonTransmit.android_view_View_postDelayed(editText, new Runnable() { // from class: X.0BW1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Object systemService = editText.getContext().getSystemService("input_method");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                ((InputMethodManager) systemService).showSoftInput(editText, 1);
            }
        }, 150L);
        editText.addTextChangedListener(new TextWatcher() { // from class: X.05Cr
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                if (editable == null) {
                    return;
                }
                int i = 8;
                if (editable.length() == 4) {
                    this.a.updateConfirmButton(AuthVerifyCodePanel.Companion.ConfirmButtonState.VERIFY);
                    this.a.confirmVerifyCode(editable.toString());
                } else {
                    DuxTextView duxTextView2 = this.a.verifyFailTv;
                    if (duxTextView2 != null) {
                        duxTextView2.setVisibility(8);
                    }
                    this.a.updateConfirmButton(AuthVerifyCodePanel.Companion.ConfirmButtonState.INPUT);
                }
                DuxImageView duxImageView2 = duxImageView;
                if (editable.length() > 0) {
                    i = 0;
                }
                duxImageView2.setVisibility(i);
            }
        });
        this.countDownTimer = new CountDownTimer() { // from class: X.05J6
            public AsyncContext _async_context;

            @Override // android.os.CountDownTimer
            public final void onFinish() {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    AuthVerifyCodePanel authVerifyCodePanel = this.LIZ;
                    authVerifyCodePanel.switchBtnVisibility(authVerifyCodePanel.retryTv, authVerifyCodePanel.countDownTv, true);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            {
                super(60000L, 1000L);
            }

            @Override // android.os.CountDownTimer
            public final void onTick(long j) {
                DuxTextView duxTextView2 = this.LIZ.countDownTv;
                if (duxTextView2 != null) {
                    duxTextView2.setText(String.valueOf(j / 1000));
                }
            }
        };
        updateConfirmButton(Companion.ConfirmButtonState.INPUT);
        sendVerificationCode();
        mobEvent("aweme_auth_risk_push_show", null);
    }

    public final void switchBtnVisibility(DuxTextView duxTextView, DuxTextView duxTextView2, boolean z) {
        int i;
        int i2 = 8;
        if (duxTextView2 != null) {
            if (z) {
                i = 8;
            } else {
                i = 0;
            }
            duxTextView2.setVisibility(i);
        }
        if (duxTextView != null) {
            if (z) {
                i2 = 0;
            }
            duxTextView.setVisibility(i2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(false);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.1DfN
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    this.a.onCancel();
                }
            });
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2735, viewGroup, false);
    }
}
