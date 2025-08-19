package com.ss.android.ugc.aweme.im.business.chat.feature.b2c.reservation;

import X.C1718820uij;
import X.C1736950vBy;
import X.C1749930vWu;
import X.C1754270vdu;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C20584715Zy;
import X.C20585215a3;
import X.C20585415a5;
import X.C545201xf;
import X.C579310Mh4;
import X.InterfaceC559030LpS;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS129S0100000_42;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.text.Editable;
import android.text.Selection;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.NumberKeyListener;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.forms.DuxLineInputView;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.reservation.OneReservationDialog;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.reservation.net.PhoneBody;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.reservation.net.PhoneSubmitResponse;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.reservation.net.ReservationApi;
import com.ss.android.ugc.aweme.im.sdk.utils.ImResUtilKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.exview.ExView;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS401S0000000_42;
import kotlin.jvm.internal.ALambdaS145S1100000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes38.dex */
public final class OneReservationDialog extends BottomSheetDialogFragment {
    public static final C20584715Zy Companion = new C20584715Zy();
    public static boolean isShowDialog;
    public ExView closeBtn;
    public int closeFlag;
    public DuxImageView closeIcon;
    public DuxButton confirmBtn;
    public CountDownTimer countDownTimer;
    public ReservationDataState data;
    public boolean isOneReservation = true;
    public String lastShow;
    public DuxTextView phoneChangeTv;
    public DuxLineInputView phoneNumberInput;
    public ExView smsBG;
    public DuxLineInputView smsInput;
    public DuxTextView smsSendTv;
    public DuxTextView smsTimeTv;
    public DuxTextView subTitle;
    public PhoneBody submitPhoneBody;
    public DuxTextView title;
    public ReservationUIState uiInfo;
    public String url;
    public IBinder windowToken;

    @JvmStatic
    public static final OneReservationDialog newInstance(boolean z, String str, ReservationUIState reservationUIState, ReservationDataState reservationDataState) {
        Companion.getClass();
        return C20584715Zy.LIZ(z, str, reservationUIState, reservationDataState);
    }

    public final PhoneBody getSubmitPhoneBody() {
        return this.submitPhoneBody;
    }

    private final void changeToBindMode() {
        this.isOneReservation = true;
        DuxLineInputView duxLineInputView = this.phoneNumberInput;
        if (duxLineInputView != null) {
            duxLineInputView.setMode(3, null);
        }
        checkAndShowConfirm();
        mobBindPanelShow();
    }

    private final void mobConfirmClick() {
        ReservationDataState reservationDataState = this.data;
        if (reservationDataState != null && reservationDataState.getSource() != null) {
            return;
        }
        if (this.isOneReservation) {
            C1866710yZG.onEventV3("action_bar_clue_enter_click");
        } else {
            C1866710yZG.onEventV3("action_bar_clue_switch_click");
        }
    }

    private final void mobConfirmShow() {
        ReservationDataState reservationDataState = this.data;
        if (reservationDataState != null && reservationDataState.getSource() != null) {
            return;
        }
        C1866710yZG.onEventV3("action_bar_clue_switch_show");
    }

    public final void mobChangeClick() {
        ReservationDataState reservationDataState = this.data;
        if (reservationDataState != null && reservationDataState.getSource() != null) {
            return;
        }
        C1866710yZG.onEventV3("action_bar_clue_enter_switch");
    }

    private final void hideIme() {
        InputMethodManager inputMethodManager;
        try {
            FragmentActivity activity = getActivity();
            Object systemService = null;
            if (activity != null) {
                systemService = activity.getSystemService("input_method");
            }
            if ((systemService instanceof InputMethodManager) && (inputMethodManager = (InputMethodManager) systemService) != null) {
                inputMethodManager.hideSoftInputFromWindow(this.windowToken, 0);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.b2.reservation.one3", "hiime1", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e("hideIme error", e);
        }
    }

    private final void initListener() {
        DuxTextView duxTextView = this.phoneChangeTv;
        if (duxTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS16S0200000_2(duxTextView, this, 614));
        }
        DuxButton duxButton = this.confirmBtn;
        if (duxButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS16S0200000_2(duxButton, this, 615));
        }
        ExView exView = this.closeBtn;
        if (exView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(exView, new ACListenerS16S0200000_2(exView, this, 616));
        }
        DuxTextView duxTextView2 = this.smsSendTv;
        if (duxTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS16S0200000_2(duxTextView2, this, 617));
        }
    }

    private final void mobBindPanelShow() {
        ReservationDataState reservationDataState = this.data;
        CharSequence text = null;
        if (reservationDataState != null && reservationDataState.getSource() != null) {
            return;
        }
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        DuxTextView duxTextView = this.title;
        if (duxTextView != null) {
            text = duxTextView.getText();
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJIILIIL(text, "enter_name");
        C1866710yZG.LJFF("action_bar_clue_enter", c1849320y7D.builder());
    }

    private final void mobPanelDismiss() {
        ReservationDataState reservationDataState = this.data;
        if (reservationDataState != null && reservationDataState.getSource() != null) {
            return;
        }
        int i = this.closeFlag;
        if (i == 0 || i == 1) {
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJIL(this.closeFlag, "is_button");
            C1866710yZG.LJFF("action_bar_clue_enter_close", c1849320y7D.builder());
        }
    }

    private final void mobSmsPanelShow() {
        ReservationDataState reservationDataState = this.data;
        CharSequence text = null;
        if (reservationDataState != null && reservationDataState.getSource() != null) {
            return;
        }
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        DuxTextView duxTextView = this.title;
        if (duxTextView != null) {
            text = duxTextView.getText();
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJIILIIL(text, "enter_name");
        C1866710yZG.LJFF("action_bar_clue_vertify_code", c1849320y7D.builder());
    }

    public final void checkAndShowSendSms() {
        CountDownTimer countDownTimer;
        if (this.isOneReservation) {
            return;
        }
        CountDownTimer countDownTimer2 = this.countDownTimer;
        if ((countDownTimer2 != null && !countDownTimer2.isFinished()) || ((countDownTimer = this.countDownTimer) != null && !countDownTimer.isCancelled())) {
            DuxTextView duxTextView = this.smsSendTv;
            if (duxTextView != null) {
                duxTextView.setVisibility(0);
                return;
            }
            return;
        }
        if (checkPhoneInvalid(false)) {
            DuxTextView duxTextView2 = this.smsSendTv;
            if (duxTextView2 == null) {
                return;
            }
            duxTextView2.setVisibility(0);
            return;
        }
        DuxTextView duxTextView3 = this.smsSendTv;
        if (duxTextView3 == null) {
            return;
        }
        duxTextView3.setVisibility(8);
    }

    public final void mobSmsSendClick() {
        ReservationDataState reservationDataState = this.data;
        CharSequence text = null;
        if (reservationDataState != null && reservationDataState.getSource() != null) {
            return;
        }
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        DuxTextView duxTextView = this.smsSendTv;
        if (duxTextView != null) {
            text = duxTextView.getText();
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJIILIIL(text, "vertify_button_name");
        C1866710yZG.LJFF("action_bar_clue_send_vertify_code", c1849320y7D.builder());
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        CountDownTimer countDownTimer = this.countDownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        markDialogShowOrDismiss(false);
        resetSoftInput();
        if (!this.isOneReservation) {
            hideIme();
        }
        EventBusWrapper.post(new C1718820uij(null));
        mobPanelDismiss();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        ViewGroup.LayoutParams layoutParams;
        BottomSheetBehavior bottomSheetBehavior;
        CoordinatorLayout.LayoutParams layoutParams2;
        View viewFindViewById;
        super.onStart();
        Dialog dialog = getDialog();
        CoordinatorLayout.Behavior behavior = null;
        if (dialog != null && (viewFindViewById = dialog.findViewById(R.id.ehu)) != null) {
            layoutParams = viewFindViewById.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof CoordinatorLayout.LayoutParams) && (layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams) != null) {
            behavior = layoutParams2.getBehavior();
        }
        if ((behavior instanceof BottomSheetBehavior) && (bottomSheetBehavior = (BottomSheetBehavior) behavior) != null) {
            bottomSheetBehavior.setSkipCollapsed(true);
            bottomSheetBehavior.setState(3);
        }
    }

    private final void resetSoftInput() {
        Activity activity;
        Window window;
        Activity activity2;
        Window window2;
        if (C1754270vdu.LIZIZ().LJJZZIII(getContext())) {
            Context context = getContext();
            if ((context instanceof Activity) && (activity2 = (Activity) context) != null && (window2 = activity2.getWindow()) != null) {
                window2.setSoftInputMode(48);
                return;
            }
            return;
        }
        if (!(getContext() instanceof Activity)) {
            return;
        }
        C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
        FragmentActivity activity3 = getActivity();
        c1736950vByLIZJ.getClass();
        if (!C1736950vBy.LJI(activity3, false, true)) {
            return;
        }
        Context context2 = getContext();
        if (!(context2 instanceof Activity) || (activity = (Activity) context2) == null || (window = activity.getWindow()) == null) {
            return;
        }
        window.setSoftInputMode(48);
    }

    public final void checkAndSendSms() {
        AppCompatEditText editText;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        if (!NetworkUtils.isNetworkAvailable(contextRequireContext)) {
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            DuxToastV2.makeShowSystemToast$default(duxToastV2, contextRequireContext2, "网络请求失败，请稍后再试", null, null, 0, false, null, false, 252, null);
            return;
        }
        if (checkPhoneInvalid(true)) {
            DuxLineInputView duxLineInputView = this.smsInput;
            if (duxLineInputView != null && (editText = duxLineInputView.getEditText()) != null) {
                editText.requestFocus();
            }
            CountDownTimer countDownTimer = new CountDownTimer(60000L, 60L, new CountDownTimer.CountDownTimerListener() { // from class: X.15Zz
                @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                public final void onStart() {
                    DuxTextView duxTextView = this.a.smsSendTv;
                    if (duxTextView != null) {
                        duxTextView.setClickable(false);
                    }
                    this.a.realSendSms();
                }

                @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                public final void onFinish() {
                    DuxTextView duxTextView = this.a.smsSendTv;
                    if (duxTextView != null) {
                        duxTextView.setText("重新发送");
                    }
                    DuxTextView duxTextView2 = this.a.smsSendTv;
                    if (duxTextView2 != null) {
                        duxTextView2.setTextColor(ImResUtilKt.getColor(R.color.__res_0x7f060156));
                    }
                    DuxTextView duxTextView3 = this.a.smsSendTv;
                    if (duxTextView3 != null) {
                        duxTextView3.setClickable(true);
                    }
                }

                @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                public final void onTick(long j) {
                    DuxTextView duxTextView = this.a.smsSendTv;
                    if (duxTextView != null) {
                        duxTextView.setClickable(false);
                    }
                    DuxTextView duxTextView2 = this.a.smsSendTv;
                    if (duxTextView2 != null) {
                        duxTextView2.setText(String.valueOf(j / 1000));
                    }
                    if (TiktokSkinHelper.isNightMode()) {
                        DuxTextView duxTextView3 = this.a.smsSendTv;
                        if (duxTextView3 != null) {
                            duxTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF"));
                            return;
                        }
                        return;
                    }
                    DuxTextView duxTextView4 = this.a.smsSendTv;
                    if (duxTextView4 == null) {
                        return;
                    }
                    duxTextView4.setTextColor(ImResUtilKt.getColor(R.color.__res_0x7f060198));
                }
            });
            this.countDownTimer = countDownTimer;
            countDownTimer.start();
        }
    }

    public final void onDialogShow() {
        Object parent;
        Object parent2;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view2;
        View view3 = getView();
        IBinder windowToken = null;
        if (view3 != null) {
            parent = view3.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof View) && (view2 = (View) parent) != null) {
            parent2 = view2.getParent();
        } else {
            parent2 = null;
        }
        if ((parent2 instanceof View) && (view = (View) parent2) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v9__res_0x7f0a9185)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 2367));
        }
        View view4 = getView();
        if (view4 != null) {
            windowToken = view4.getWindowToken();
        }
        this.windowToken = windowToken;
    }

    public final void realSendSms() {
        String strReplace$default;
        C20585415a5 c20585415a5;
        String text;
        DuxLineInputView duxLineInputView = this.phoneNumberInput;
        if (duxLineInputView != null && (text = duxLineInputView.getText()) != null) {
            strReplace$default = StringsKt__StringsJVMKt.replace$default(text, " ", "", false, 4, (Object) null);
        } else {
            strReplace$default = null;
        }
        if (TextUtils.isEmpty(strReplace$default)) {
            return;
        }
        PhoneBody phoneBody = this.submitPhoneBody;
        if (phoneBody != null) {
            c20585415a5 = new C20585415a5(phoneBody, null);
        } else {
            c20585415a5 = new C20585415a5(new PhoneBody(null, strReplace$default, null), null);
        }
        ReservationApi.LIZ.getClass();
        ReservationApi.Companion.LIZIZ.getValue().sendSms(c20585415a5).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42((Function1) AFLambdaS401S0000000_42.get$arr$(45), 52), new AConsumerS129S0100000_42((Function1) new ALambdaS904S0100000_20(this, 242), 52));
    }

    private final void addInputListener() {
        AppCompatEditText editText;
        AppCompatEditText editText2;
        AppCompatEditText editText3;
        AppCompatEditText editText4;
        AppCompatEditText editText5;
        AppCompatEditText editText6;
        AppCompatEditText editText7;
        AppCompatEditText editText8;
        DuxLineInputView duxLineInputView = this.phoneNumberInput;
        if (duxLineInputView != null && (editText8 = duxLineInputView.getEditText()) != null) {
            editText8.setKeyListener(new NumberKeyListener() { // from class: X.15Yy
                @Override // android.text.method.KeyListener
                public final int getInputType() {
                    return 3;
                }

                @Override // android.text.method.NumberKeyListener
                public final char[] getAcceptedChars() {
                    return new char[]{'1', '2', '3', '4', '5', '6', '7', '8', '9', '0'};
                }
            });
        }
        DuxLineInputView duxLineInputView2 = this.smsInput;
        if (duxLineInputView2 != null && (editText7 = duxLineInputView2.getEditText()) != null) {
            editText7.setKeyListener(new NumberKeyListener() { // from class: X.15Yz
                @Override // android.text.method.KeyListener
                public final int getInputType() {
                    return 3;
                }

                @Override // android.text.method.NumberKeyListener
                public final char[] getAcceptedChars() {
                    return new char[]{'1', '2', '3', '4', '5', '6', '7', '8', '9', '0'};
                }
            });
        }
        if (Build.VERSION.SDK_INT >= 29) {
            DuxLineInputView duxLineInputView3 = this.phoneNumberInput;
            if (duxLineInputView3 != null && (editText6 = duxLineInputView3.getEditText()) != null) {
                editText6.setTextCursorDrawable(ResUtilKt.getDrawable(R.drawable.im_push_reply_edit_cursor_drawable));
            }
            DuxLineInputView duxLineInputView4 = this.smsInput;
            if (duxLineInputView4 != null && (editText5 = duxLineInputView4.getEditText()) != null) {
                editText5.setTextCursorDrawable(ResUtilKt.getDrawable(R.drawable.im_push_reply_edit_cursor_drawable));
            }
        }
        DuxLineInputView duxLineInputView5 = this.phoneNumberInput;
        if (duxLineInputView5 != null && (editText4 = duxLineInputView5.getEditText()) != null) {
            editText4.addTextChangedListener(new TextWatcher() { // from class: X.15Zx
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    AppCompatEditText editText9;
                    AppCompatEditText editText10;
                    AppCompatEditText editText11;
                    AppCompatEditText editText12;
                    AppCompatEditText editText13;
                    AppCompatEditText editText14;
                    AppCompatEditText editText15;
                    if (!Intrinsics.areEqual(String.valueOf(editable), this.a.lastShow)) {
                        if (editable != null) {
                            Pair<String, Integer> pairReformat = this.a.reformat(editable, Selection.getSelectionEnd(editable));
                            String first = pairReformat.getFirst();
                            int iIntValue = pairReformat.getSecond().intValue();
                            if (first.length() > 13) {
                                OneReservationDialog oneReservationDialog = this.a;
                                String strSubstring = first.substring(0, 13);
                                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                oneReservationDialog.lastShow = strSubstring;
                                DuxLineInputView duxLineInputView6 = this.a.phoneNumberInput;
                                if (duxLineInputView6 != null && (editText15 = duxLineInputView6.getEditText()) != null) {
                                    editText15.setText(this.a.lastShow);
                                }
                                if (iIntValue > 13) {
                                    DuxLineInputView duxLineInputView7 = this.a.phoneNumberInput;
                                    if (duxLineInputView7 != null && (editText14 = duxLineInputView7.getEditText()) != null) {
                                        editText14.setSelection(13);
                                    }
                                } else {
                                    DuxLineInputView duxLineInputView8 = this.a.phoneNumberInput;
                                    if (duxLineInputView8 != null && (editText13 = duxLineInputView8.getEditText()) != null) {
                                        editText13.setSelection(iIntValue);
                                    }
                                }
                            } else if (this.a.getSubmitPhoneBody() != null) {
                                this.a.setSubmitPhoneBody(null);
                                OneReservationDialog oneReservationDialog2 = this.a;
                                oneReservationDialog2.lastShow = "";
                                DuxLineInputView duxLineInputView9 = oneReservationDialog2.phoneNumberInput;
                                if (duxLineInputView9 != null && (editText12 = duxLineInputView9.getEditText()) != null) {
                                    editText12.setText(this.a.lastShow);
                                }
                                DuxLineInputView duxLineInputView10 = this.a.phoneNumberInput;
                                if (duxLineInputView10 != null && (editText11 = duxLineInputView10.getEditText()) != null) {
                                    editText11.setSelection(0);
                                }
                            } else {
                                this.a.lastShow = pairReformat.getFirst();
                                DuxLineInputView duxLineInputView11 = this.a.phoneNumberInput;
                                if (duxLineInputView11 != null && (editText10 = duxLineInputView11.getEditText()) != null) {
                                    editText10.setText(this.a.lastShow);
                                }
                                DuxLineInputView duxLineInputView12 = this.a.phoneNumberInput;
                                if (duxLineInputView12 != null && (editText9 = duxLineInputView12.getEditText()) != null) {
                                    editText9.setSelection(pairReformat.getSecond().intValue());
                                }
                            }
                        } else {
                            this.a.lastShow = null;
                        }
                        this.a.checkAndShowSendSms();
                        this.a.checkAndShowConfirm();
                    }
                }
            });
        }
        DuxLineInputView duxLineInputView6 = this.smsInput;
        if (duxLineInputView6 != null && (editText3 = duxLineInputView6.getEditText()) != null) {
            editText3.addTextChangedListener(new TextWatcher() { // from class: X.15a0
                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                }

                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    AppCompatEditText editText9;
                    String string;
                    CharSequence charSequenceSubSequence;
                    if (charSequence != null && charSequence.length() > 4) {
                        DuxLineInputView duxLineInputView7 = this.a.smsInput;
                        if (duxLineInputView7 != null) {
                            if (charSequence != null && (charSequenceSubSequence = charSequence.subSequence(0, 4)) != null) {
                                string = charSequenceSubSequence.toString();
                            } else {
                                string = null;
                            }
                            duxLineInputView7.setText(string);
                        }
                        DuxLineInputView duxLineInputView8 = this.a.smsInput;
                        if (duxLineInputView8 != null && (editText9 = duxLineInputView8.getEditText()) != null) {
                            editText9.setSelection(4);
                        }
                    }
                    this.a.checkAndShowConfirm();
                }
            });
        }
        DuxLineInputView duxLineInputView7 = this.phoneNumberInput;
        if (duxLineInputView7 != null && (editText2 = duxLineInputView7.getEditText()) != null) {
            editText2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.15a1
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    DuxLineInputView duxLineInputView8;
                    AppCompatEditText editText9;
                    if (z && (duxLineInputView8 = this.a.phoneNumberInput) != null && (editText9 = duxLineInputView8.getEditText()) != null) {
                        C1749930vWu.LJI(0, editText9);
                    }
                }
            });
        }
        DuxLineInputView duxLineInputView8 = this.smsInput;
        if (duxLineInputView8 != null && (editText = duxLineInputView8.getEditText()) != null) {
            editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.15a2
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    DuxLineInputView duxLineInputView9;
                    AppCompatEditText editText9;
                    if (z && (duxLineInputView9 = this.a.smsInput) != null && (editText9 = duxLineInputView9.getEditText()) != null) {
                        C1749930vWu.LJI(0, editText9);
                    }
                }
            });
        }
    }

    private final void initData() {
        Boolean boolValueOf;
        String string;
        Serializable serializable;
        ReservationUIState reservationUIState;
        Serializable serializable2;
        ReservationDataState reservationDataState;
        PhoneBody phoneBody;
        String showPhoneNumber;
        DuxLineInputView duxLineInputView;
        String subTitleText;
        DuxTextView duxTextView;
        String titleText;
        DuxTextView duxTextView2;
        Bundle arguments = getArguments();
        String showPhoneNumber2 = null;
        if (arguments != null) {
            boolValueOf = Boolean.valueOf(arguments.getBoolean("key_show_code"));
        } else {
            boolValueOf = null;
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            string = arguments2.getString("key_url");
        } else {
            string = null;
        }
        this.url = string;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            serializable = arguments3.getSerializable("key_ui_info");
        } else {
            serializable = null;
        }
        if (serializable instanceof ReservationUIState) {
            reservationUIState = (ReservationUIState) serializable;
        } else {
            reservationUIState = null;
        }
        this.uiInfo = reservationUIState;
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            serializable2 = arguments4.getSerializable("key_data_info");
        } else {
            serializable2 = null;
        }
        if (serializable2 instanceof ReservationDataState) {
            reservationDataState = (ReservationDataState) serializable2;
        } else {
            reservationDataState = null;
        }
        this.data = reservationDataState;
        this.isOneReservation = !Intrinsics.areEqual(boolValueOf, Boolean.TRUE);
        addInputListener();
        ReservationUIState reservationUIState2 = this.uiInfo;
        if (reservationUIState2 != null && (titleText = reservationUIState2.getTitleText()) != null && (duxTextView2 = this.title) != null) {
            duxTextView2.setText(titleText);
        }
        ReservationUIState reservationUIState3 = this.uiInfo;
        if (reservationUIState3 != null && (subTitleText = reservationUIState3.getSubTitleText()) != null && (duxTextView = this.subTitle) != null) {
            duxTextView.setText(subTitleText);
        }
        ReservationUIState reservationUIState4 = this.uiInfo;
        if (reservationUIState4 != null && (showPhoneNumber = reservationUIState4.getShowPhoneNumber()) != null && (duxLineInputView = this.phoneNumberInput) != null) {
            duxLineInputView.setText(showPhoneNumber);
        }
        ReservationDataState reservationDataState2 = this.data;
        if (reservationDataState2 != null) {
            phoneBody = reservationDataState2.getPhoneBody();
        } else {
            phoneBody = null;
        }
        this.submitPhoneBody = phoneBody;
        if (this.isOneReservation) {
            changeToBindMode();
            return;
        }
        ReservationUIState reservationUIState5 = this.uiInfo;
        if (reservationUIState5 != null) {
            showPhoneNumber2 = reservationUIState5.getShowPhoneNumber();
        }
        changeToSmsMode(TextUtils.isEmpty(showPhoneNumber2));
        ReservationDataState reservationDataState3 = this.data;
        if (reservationDataState3 == null || !reservationDataState3.getAutoSend()) {
            return;
        }
        checkAndSendSms();
    }

    public final void checkAndShowConfirm() {
        String string;
        String string2;
        if (this.isOneReservation) {
            DuxButton duxButton = this.confirmBtn;
            if (duxButton != null) {
                ReservationUIState reservationUIState = this.uiInfo;
                if (reservationUIState == null || (string2 = reservationUIState.getConfirmText()) == null) {
                    string2 = getString(R.string.__res_0x7f1164a4);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                }
                duxButton.setText(string2);
            }
            DuxButton duxButton2 = this.confirmBtn;
            if (duxButton2 != null) {
                duxButton2.setAlpha(1.0f);
            }
            DuxButton duxButton3 = this.confirmBtn;
            if (duxButton3 != null) {
                duxButton3.setClickable(true);
                return;
            }
            return;
        }
        ReservationUIState reservationUIState2 = this.uiInfo;
        if (reservationUIState2 == null || (string = reservationUIState2.getSmsConfirmText()) == null) {
            string = getString(R.string.__res_0x7f1164a4);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        if (checkPhoneInvalid(false) && checkSmsInvalid(false)) {
            DuxButton duxButton4 = this.confirmBtn;
            if (duxButton4 != null) {
                duxButton4.setText(string);
            }
            DuxButton duxButton5 = this.confirmBtn;
            if (duxButton5 != null) {
                duxButton5.setAlpha(1.0f);
            }
            DuxButton duxButton6 = this.confirmBtn;
            if (duxButton6 != null) {
                duxButton6.setClickable(true);
            }
            mobConfirmShow();
            return;
        }
        DuxButton duxButton7 = this.confirmBtn;
        if (duxButton7 != null) {
            duxButton7.setText(string);
        }
        DuxButton duxButton8 = this.confirmBtn;
        if (duxButton8 != null) {
            duxButton8.setAlpha(0.5f);
        }
        DuxButton duxButton9 = this.confirmBtn;
        if (duxButton9 == null) {
            return;
        }
        duxButton9.setClickable(false);
    }

    public final void submitPhoneNumber() {
        String strReplace$default;
        Integer source;
        DuxLineInputView duxLineInputView;
        String text;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        if (!NetworkUtils.isNetworkAvailable(contextRequireContext)) {
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            DuxToastV2.makeShowSystemToast$default(duxToastV2, contextRequireContext2, "网络请求失败，请稍后再试", null, null, 0, false, null, false, 252, null);
            return;
        }
        DuxLineInputView duxLineInputView2 = this.phoneNumberInput;
        String text2 = null;
        if (duxLineInputView2 != null && (text = duxLineInputView2.getText()) != null) {
            strReplace$default = StringsKt__StringsJVMKt.replace$default(text, " ", "", false, 4, (Object) null);
        } else {
            strReplace$default = null;
        }
        DuxLineInputView duxLineInputView3 = this.smsInput;
        if (duxLineInputView3 != null && duxLineInputView3.getVisibility() == 0 && (duxLineInputView = this.smsInput) != null) {
            text2 = duxLineInputView.getText();
        }
        if (checkPhoneInvalid(true) && checkSmsInvalid(true)) {
            mobConfirmClick();
            ReservationDataState reservationDataState = this.data;
            if (reservationDataState != null && (source = reservationDataState.getSource()) != null) {
                if (source.intValue() == 1) {
                    textSubmit(strReplace$default, text2);
                    return;
                } else if (source.intValue() == 2) {
                    cardSubmit(strReplace$default, text2);
                    return;
                }
            }
            acbSubmit(strReplace$default, text2);
        }
    }

    private final void markDialogShowOrDismiss(boolean z) {
        isShowDialog = z;
    }

    public final void setSubmitPhoneBody(PhoneBody phoneBody) {
        this.submitPhoneBody = phoneBody;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f1208a7);
    }

    public final boolean checkResponseCode(PhoneSubmitResponse phoneSubmitResponse) {
        Integer numValueOf;
        if (phoneSubmitResponse != null && (numValueOf = Integer.valueOf(phoneSubmitResponse.status_code)) != null) {
            if (numValueOf.intValue() == 2408) {
                changeToSmsMode$default(this, false, 1, null);
                return true;
            }
            if (numValueOf.intValue() == 2409) {
                changeToSmsMode(false);
                this.submitPhoneBody = phoneSubmitResponse.LJJLIIIJLJLI();
                checkAndSendSms();
                return true;
            }
            return false;
        }
        return false;
    }

    private final boolean checkPhoneInvalid(boolean z) {
        String text;
        Context context;
        Context context2;
        DuxLineInputView duxLineInputView = this.phoneNumberInput;
        if (duxLineInputView != null) {
            text = duxLineInputView.getText();
        } else {
            text = null;
        }
        if (TextUtils.isEmpty(text)) {
            if (z && (context2 = getContext()) != null) {
                DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context2, context2.getText(R.string.__res_0x7f1166ef), null, null, 0, false, null, false, 252, null);
            }
            return false;
        }
        if (this.isOneReservation || (text != null && text.length() == 13)) {
            return true;
        }
        if (z && (context = getContext()) != null) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context, context.getText(R.string.__res_0x7f1166f2), null, null, 0, false, null, false, 252, null);
        }
        return false;
    }

    private final boolean checkSmsInvalid(boolean z) {
        String text;
        Context context;
        Context context2;
        DuxLineInputView duxLineInputView = this.smsInput;
        if (duxLineInputView != null) {
            text = duxLineInputView.getText();
        } else {
            text = null;
        }
        if (!this.isOneReservation) {
            if (TextUtils.isEmpty(text)) {
                if (z && (context2 = getContext()) != null) {
                    DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context2, context2.getText(R.string.__res_0x7f118496), null, null, 0, false, null, false, 252, null);
                }
                return false;
            }
            if (text == null || text.length() < 4) {
                if (z && (context = getContext()) != null) {
                    DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context, context.getText(R.string.__res_0x7f11849a), null, null, 0, false, null, false, 252, null);
                }
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.15a4
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.a.onDialogShow();
            }
        });
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
            window.setGravity(80);
            window.setSoftInputMode(16);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 201326592);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        }
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0XM4
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (keyEvent.getKeyCode() == 4) {
                    if (keyEvent.getAction() == 1) {
                        this.a.dismiss();
                    }
                    return true;
                }
                return false;
            }
        });
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        return dialogOnCreateDialog;
    }

    private final void changeToSmsMode(boolean z) {
        AppCompatEditText editText;
        AppCompatEditText editText2;
        this.isOneReservation = false;
        DuxTextView duxTextView = this.phoneChangeTv;
        if (duxTextView != null) {
            duxTextView.setVisibility(8);
        }
        ExView exView = this.smsBG;
        if (exView != null) {
            exView.setVisibility(0);
        }
        DuxLineInputView duxLineInputView = this.smsInput;
        if (duxLineInputView != null) {
            duxLineInputView.setVisibility(0);
        }
        DuxLineInputView duxLineInputView2 = this.smsInput;
        if (duxLineInputView2 != null) {
            duxLineInputView2.setMode(2, null);
        }
        DuxLineInputView duxLineInputView3 = this.phoneNumberInput;
        if (duxLineInputView3 != null) {
            duxLineInputView3.setMode(2, null);
        }
        if (z) {
            DuxTextView duxTextView2 = this.smsSendTv;
            if (duxTextView2 != null) {
                duxTextView2.setVisibility(8);
            }
            DuxTextView duxTextView3 = this.smsTimeTv;
            if (duxTextView3 != null) {
                duxTextView3.setVisibility(8);
            }
            DuxLineInputView duxLineInputView4 = this.phoneNumberInput;
            if (duxLineInputView4 != null) {
                duxLineInputView4.setText("");
            }
            DuxLineInputView duxLineInputView5 = this.phoneNumberInput;
            if (duxLineInputView5 != null) {
                duxLineInputView5.requestFocus();
            }
            DuxLineInputView duxLineInputView6 = this.phoneNumberInput;
            if (duxLineInputView6 != null && (editText2 = duxLineInputView6.getEditText()) != null) {
                C1749930vWu.LJI(0, editText2);
            }
        } else {
            DuxTextView duxTextView4 = this.smsSendTv;
            if (duxTextView4 != null) {
                duxTextView4.setVisibility(0);
            }
            DuxTextView duxTextView5 = this.smsTimeTv;
            if (duxTextView5 != null) {
                duxTextView5.setVisibility(8);
            }
            DuxLineInputView duxLineInputView7 = this.smsInput;
            if (duxLineInputView7 != null) {
                duxLineInputView7.requestFocus();
            }
            DuxLineInputView duxLineInputView8 = this.smsInput;
            if (duxLineInputView8 != null && (editText = duxLineInputView8.getEditText()) != null) {
                C1749930vWu.LJI(0, editText);
            }
        }
        checkAndShowConfirm();
        mobSmsPanelShow();
    }

    @Override // androidx.fragment.app.DialogFragment
    public int show(FragmentTransaction transaction, String str) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        markDialogShowOrDismiss(true);
        return super.show(transaction, str);
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        markDialogShowOrDismiss(true);
        super.show(manager, str);
    }

    public final void postEventToJs(String str, boolean z) {
        String cardParams;
        Event event = new Event("im_bullet_card_verify_code_result", System.currentTimeMillis(), null);
        Pair[] pairArr = new Pair[3];
        ReservationDataState reservationDataState = this.data;
        if (reservationDataState == null || (cardParams = reservationDataState.getCardParams()) == null) {
            cardParams = "";
        }
        pairArr[0] = TuplesKt.to("card_need_res_params", cardParams);
        if (str == null) {
            str = "";
        }
        pairArr[1] = TuplesKt.to("submit_number", str);
        pairArr[2] = TuplesKt.to("submit_result", Integer.valueOf(z ? 1 : 0));
        event.setMapParams(MapsKt__MapsKt.mapOf(pairArr));
        EventCenter.enqueueEvent(event);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0027 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.lang.String, java.lang.Integer> reformat(java.lang.CharSequence r9, int r10) {
        /*
            r8 = this;
            int r5 = r9.length()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r3 = 0
            r7 = 0
            r6 = 0
        Lc:
            if (r3 >= r5) goto L4e
            char r1 = r9.charAt(r3)
            r0 = 10
            int r2 = java.lang.Character.digit(r1, r0)
            r1 = 42
            r0 = -1
            if (r2 != r0) goto L2a
            char r0 = r9.charAt(r3)
            if (r0 == r1) goto L4a
            if (r3 >= r10) goto L27
            int r7 = r7 + 1
        L27:
            int r3 = r3 + 1
            goto Lc
        L2a:
            if (r2 == r0) goto L4a
            r4.append(r2)
        L2f:
            int r0 = r4.length()
            int r0 = r0 - r6
            int r0 = r0 % 4
            if (r0 != 0) goto L27
            int r0 = r4.length()
            int r1 = r0 + (-1)
            r0 = 32
            r4.insert(r1, r0)
            int r6 = r6 + 1
            if (r3 >= r10) goto L27
            int r7 = r7 + (-1)
            goto L27
        L4a:
            r4.append(r1)
            goto L2f
        L4e:
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r1 = r4.toString()
            int r10 = r10 - r7
            java.lang.Integer r0 = java.lang.Integer.valueOf(r10)
            r2.<init>(r1, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.b2c.reservation.OneReservationDialog.reformat(java.lang.CharSequence, int):kotlin.Pair");
    }

    private final void acbSubmit(String str, String str2) {
        C20585215a3 c20585215a3;
        String userId;
        String userId2;
        DuxButton duxButton = this.confirmBtn;
        if (duxButton != null) {
            duxButton.startLoading();
        }
        PhoneBody phoneBody = this.submitPhoneBody;
        String submitKey = null;
        if (phoneBody == null) {
            if (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, '*', false, 2, (Object) null)) {
                phoneBody = new PhoneBody(str, null, null);
            } else {
                phoneBody = new PhoneBody(null, str, null);
            }
        }
        if (TextUtils.isEmpty(str2)) {
            ReservationDataState reservationDataState = this.data;
            if (reservationDataState != null) {
                userId2 = reservationDataState.getUserId();
            } else {
                userId2 = null;
            }
            ReservationDataState reservationDataState2 = this.data;
            if (reservationDataState2 != null) {
                submitKey = reservationDataState2.getSubmitKey();
            }
            c20585215a3 = new C20585215a3(0, phoneBody, null, userId2, submitKey);
        } else {
            ReservationDataState reservationDataState3 = this.data;
            if (reservationDataState3 != null) {
                userId = reservationDataState3.getUserId();
            } else {
                userId = null;
            }
            ReservationDataState reservationDataState4 = this.data;
            if (reservationDataState4 != null) {
                submitKey = reservationDataState4.getSubmitKey();
            }
            c20585215a3 = new C20585215a3(1, phoneBody, str2, userId, submitKey);
        }
        ReservationApi.LIZ.getClass();
        ReservationApi.Companion.LIZIZ.getValue().submitAcbPhone(c20585215a3).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS904S0100000_20(this, ReportExperiment.MASK_REPORT), 52), new AConsumerS129S0100000_42((Function1) new ALambdaS904S0100000_20(this, 241), 52));
    }

    private final void cardSubmit(String str, String str2) {
        String maskedPhone;
        String originalPhone;
        DuxButton duxButton = this.confirmBtn;
        if (duxButton != null) {
            duxButton.startLoading();
        }
        JsonObject jsonObject = new JsonObject();
        for (Map.Entry entry : ((HashMap) C545201xf.LIZ(Uri.parse(this.url))).entrySet()) {
            jsonObject.addProperty((String) entry.getKey(), (String) entry.getValue());
        }
        if (this.submitPhoneBody != null) {
            JsonObject jsonObject2 = new JsonObject();
            PhoneBody phoneBody = this.submitPhoneBody;
            String encryptedPhone = null;
            if (phoneBody != null) {
                maskedPhone = phoneBody.getMaskedPhone();
            } else {
                maskedPhone = null;
            }
            jsonObject2.addProperty("masked_mobile_number", maskedPhone);
            PhoneBody phoneBody2 = this.submitPhoneBody;
            if (phoneBody2 != null) {
                originalPhone = phoneBody2.getOriginalPhone();
            } else {
                originalPhone = null;
            }
            jsonObject2.addProperty("original_mobile_number", originalPhone);
            PhoneBody phoneBody3 = this.submitPhoneBody;
            if (phoneBody3 != null) {
                encryptedPhone = phoneBody3.getEncryptedPhone();
            }
            jsonObject2.addProperty("encrypted_phone", encryptedPhone);
            jsonObject.add("mobile_number", jsonObject2);
        } else {
            JsonObject jsonObject3 = new JsonObject();
            jsonObject3.addProperty("original_mobile_number", str);
            jsonObject.add("mobile_number", jsonObject3);
        }
        jsonObject.addProperty("sms_code", str2);
        ReservationApi.LIZ.getClass();
        ReservationApi.Companion.LIZIZ.getValue().submitCard(jsonObject).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS145S1100000_20(this, str, 8), 52), new AConsumerS129S0100000_42((Function1) new ALambdaS145S1100000_20(this, str, 9), 52));
    }

    private final void textSubmit(String str, String str2) {
        String maskedPhone;
        String originalPhone;
        DuxButton duxButton = this.confirmBtn;
        if (duxButton != null) {
            duxButton.startLoading();
        }
        JsonObject jsonObject = new JsonObject();
        for (Map.Entry entry : ((HashMap) C545201xf.LIZ(Uri.parse(this.url))).entrySet()) {
            jsonObject.addProperty((String) entry.getKey(), (String) entry.getValue());
        }
        String encryptedPhone = null;
        if (this.submitPhoneBody != null) {
            JsonObject jsonObject2 = new JsonObject();
            PhoneBody phoneBody = this.submitPhoneBody;
            if (phoneBody != null) {
                maskedPhone = phoneBody.getMaskedPhone();
            } else {
                maskedPhone = null;
            }
            jsonObject2.addProperty("masked_mobile_number", maskedPhone);
            PhoneBody phoneBody2 = this.submitPhoneBody;
            if (phoneBody2 != null) {
                originalPhone = phoneBody2.getOriginalPhone();
            } else {
                originalPhone = null;
            }
            jsonObject2.addProperty("original_mobile_number", originalPhone);
            PhoneBody phoneBody3 = this.submitPhoneBody;
            if (phoneBody3 != null) {
                encryptedPhone = phoneBody3.getEncryptedPhone();
            }
            jsonObject2.addProperty("encrypted_phone", encryptedPhone);
            jsonObject.add("mobile_number", jsonObject2);
        } else if (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, '*', false, 2, (Object) null)) {
            JsonObject jsonObject3 = new JsonObject();
            jsonObject3.addProperty("masked_mobile_number", str);
            jsonObject.add("mobile_number", jsonObject3);
        } else {
            JsonObject jsonObject4 = new JsonObject();
            jsonObject4.addProperty("original_mobile_number", str);
            jsonObject.add("mobile_number", jsonObject4);
        }
        jsonObject.addProperty("sms_code", str2);
        ReservationApi.LIZ.getClass();
        ReservationApi.Companion.LIZIZ.getValue().submitTextPhone(jsonObject).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS904S0100000_20(this, 243), 52), new AConsumerS129S0100000_42((Function1) new ALambdaS904S0100000_20(this, 244), 52));
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        AppCompatEditText editText;
        AppCompatEditText editText2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lal);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.im_bg_dialog_service_mesage_guide);
        }
        this.title = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title);
        this.subTitle = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0ot_res_0x7f0aadb9);
        this.phoneChangeTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s_c_res_0x7f0a7f05);
        this.phoneNumberInput = (DuxLineInputView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s_o_res_0x7f0a7f11);
        this.smsBG = (ExView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ym8);
        this.smsInput = (DuxLineInputView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ync);
        this.smsSendTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ynh);
        this.smsTimeTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ynk);
        this.confirmBtn = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_b);
        this.closeBtn = (ExView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.close);
        this.closeIcon = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dx0);
        if (TiktokSkinHelper.isNightMode()) {
            DuxImageView duxImageView = this.closeIcon;
            if (duxImageView != null) {
                duxImageView.setImageResource(R.drawable.__res_0x7f081826);
            }
        } else {
            DuxImageView duxImageView2 = this.closeIcon;
            if (duxImageView2 != null) {
                duxImageView2.setImageResource(R.drawable.__res_0x7f081827);
            }
        }
        DuxLineInputView duxLineInputView = this.phoneNumberInput;
        if (duxLineInputView != null && (editText2 = duxLineInputView.getEditText()) != null) {
            editText2.setTextSize(1, 15.0f);
        }
        DuxLineInputView duxLineInputView2 = this.smsInput;
        if (duxLineInputView2 != null && (editText = duxLineInputView2.getEditText()) != null) {
            editText.setTextSize(1, 15.0f);
        }
        initData();
        initListener();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1b0e, viewGroup, false);
    }

    public static /* synthetic */ void changeToSmsMode$default(OneReservationDialog oneReservationDialog, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        oneReservationDialog.changeToSmsMode(z);
    }
}
