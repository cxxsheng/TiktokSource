package com.ss.android.ugc.aweme.account.business.phone.smslogin.paddialog;

import X.C0V6D;
import X.C0V6E;
import X.C0V6G;
import X.C0V8G;
import X.C0VA9;
import X.C0VB8;
import X.C0VGF;
import X.C563570Lwm;
import X.C676670QZi;
import X.C798560VEd;
import X.HandlerC789710Ure;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import Y.ACListenerS56S0100000_19;
import Y.AContinuationS668S0100000_19;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.AccountSpannableFactory;
import com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog;
import com.ss.android.ugc.aweme.account.business.ui.AccountCountDownView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPhoneSmsView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyView;
import com.ss.android.ugc.aweme.account.business.ui.AccountVoiceCodeView;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.network.AccountApiInModule;
import com.ss.android.ugc.aweme.account.ui.dialog.DmtLoadingDialog;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public final class SmsLoginInputSmsPadDialog extends BaseAccountFlowDialog<AndroidViewModel> {
    public static final C0V6D Companion = new Object() { // from class: X.0V6D
    };
    public static final boolean DEBUG = false;
    public boolean blockBackPress;
    public C0V6E checkPhoneStateTask;
    public int countDownTime;
    public final long keyBoardDelay;
    public C0VB8 phoneNumber;
    public final Lazy phoneStateIntervalSeconds$delegate;
    public DmtLoadingDialog sendCodeLoadingDialog;
    public C0V6E showPhoneStateTask;
    public final HandlerC789710Ure<Object> viewHandler;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public boolean isFirstSendVoiceCode = true;
    public final List<Integer> alwaysClickableViewIds = new ArrayList();

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog
    public AndroidViewModel createViewModel() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d0376;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog
    public boolean onBackPressed() {
        if (this.blockBackPress) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final long getPhoneStateIntervalSeconds() {
        return ((Number) this.phoneStateIntervalSeconds$delegate.getValue()).longValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        KeyboardUtils.dismissKeyboard(_$_findCachedViewById(R.id.ym9));
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        if (C0V8G.LIZIZ(this)) {
            TimonTransmit.android_view_View_postDelayed(_$_findCachedViewById(R.id.root_view), new Runnable() { // from class: X.0V6C
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View view_$_findCachedViewById = this.a._$_findCachedViewById(R.id.ym9);
                    if (view_$_findCachedViewById != null) {
                        view_$_findCachedViewById.requestFocus();
                        KeyboardUtils.openKeyboardImplicit(view_$_findCachedViewById);
                    }
                }
            }, this.keyBoardDelay);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        ((AccountPhoneSmsView) _$_findCachedViewById(R.id.yna)).setOnSmsCodeWatcher(new C0VGF() { // from class: X.0V6B
            @Override // X.C0VGF
            public final void LIZ(String str) {
                boolean z;
                DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) this.LIZ._$_findCachedViewById(R.id.login);
                if (str.length() == 4) {
                    z = true;
                } else {
                    z = false;
                }
                duxAccountActionButton.setEnabled(z);
                this.LIZ._$_findCachedViewById(R.id.hv7).setVisibility(8);
                if (str.length() == 4) {
                    this.LIZ._$_findCachedViewById(R.id.login).performClick();
                }
            }
        });
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        ((AccountPhoneSmsView) _$_findCachedViewById(R.id.yna)).setOnSmsCodeWatcher(null);
    }

    private final void setupSmsCountDownView() {
        PhoneNumberUtil.PhoneNumber value;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        FragmentActivity activity = getActivity();
        C0VB8 c0vb8 = this.phoneNumber;
        if (c0vb8 != null && (mediatorLiveData = c0vb8.a) != null) {
            value = mediatorLiveData.getValue();
        } else {
            value = null;
        }
        if (Intrinsics.areEqual(C0V6G.LIZIZ(activity, value), Boolean.FALSE)) {
            checkPhoneNumberState();
        }
        startCountDown(15, this.countDownTime);
        ((AccountPhoneSmsView) _$_findCachedViewById(R.id.yna)).setActionClickListener(new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.phone.smslogin.paddialog.SmsLoginInputSmsPadDialog.setupSmsCountDownView.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AnonymousClass1.class.getName());
                    LIZ(this, view);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:9:0x002d  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static void LIZ(com.ss.android.ugc.aweme.account.business.phone.smslogin.paddialog.SmsLoginInputSmsPadDialog.AnonymousClass1 r22, android.view.View r23) {
                /*
                    Method dump skipped, instructions count: 310
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.business.phone.smslogin.paddialog.SmsLoginInputSmsPadDialog.AnonymousClass1.LIZ(com.ss.android.ugc.aweme.account.business.phone.smslogin.paddialog.SmsLoginInputSmsPadDialog$setupSmsCountDownView$1, android.view.View):void");
            }
        });
    }

    public SmsLoginInputSmsPadDialog() {
        HandlerC789710Ure<Object> handlerC789710Ure = new HandlerC789710Ure<>(this, null, new ALambdaS903S0100000_19(this, 270));
        QmiHandler.setName2(handlerC789710Ure, "SmsLoginInputSmsPadDialog_<init>_viewHandler");
        this.viewHandler = handlerC789710Ure;
        this.phoneStateIntervalSeconds$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(237));
        this.countDownTime = AccountCountDownView.n;
        this.keyBoardDelay = 500L;
    }

    public final void checkPhoneNumberState() {
        C0VB8 c0vb8;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        PhoneNumberUtil.PhoneNumber value;
        PhoneNumberUtil.PhoneNumber value2;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData2;
        if (this.checkPhoneStateTask != null && this.showPhoneStateTask != null && (c0vb8 = this.phoneNumber) != null && (mediatorLiveData = c0vb8.a) != null && (value = mediatorLiveData.getValue()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Checking phone state (");
            C0VB8 c0vb82 = this.phoneNumber;
            if (c0vb82 != null && (mediatorLiveData2 = c0vb82.a) != null) {
                value2 = mediatorLiveData2.getValue();
            } else {
                value2 = null;
            }
            sb.append(PhoneNumberUtil.LIZIZ(value2));
            sb.append(')');
            StringBuilderCache.release(sb);
            AccountApiInModule.LIZ(PhoneNumberUtil.LIZIZ(value)).continueWith(new AContinuationS668S0100000_19(this, 11), Task.UI_THREAD_EXECUTOR);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        LambdaSubscriber lambdaSubscriber;
        AccountCountDownView countDownView;
        super.onDestroy();
        AccountPhoneSmsView accountPhoneSmsView = (AccountPhoneSmsView) _$_findCachedViewById(R.id.yna);
        if (accountPhoneSmsView != null && (countDownView = accountPhoneSmsView.getCountDownView()) != null) {
            countDownView.setTickCallback(null);
        }
        C0V6E c0v6e = this.checkPhoneStateTask;
        if (c0v6e != null) {
            getLifecycle().removeObserver(c0v6e);
        }
        C0V6E c0v6e2 = this.showPhoneStateTask;
        if (c0v6e2 != null) {
            getLifecycle().removeObserver(c0v6e2);
        }
        AccountPhoneSmsView accountPhoneSmsView2 = (AccountPhoneSmsView) _$_findCachedViewById(R.id.yna);
        if (accountPhoneSmsView2 != null && (lambdaSubscriber = accountPhoneSmsView2.getCountDownView().d) != null) {
            lambdaSubscriber.dispose();
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog
    public boolean onInterceptError(JSONObject extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        refreshClickableViews(0);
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
        refreshClickableViews(0);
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
        int i;
        super.onCreate(bundle);
        this.checkPhoneStateTask = new C0V6E();
        this.showPhoneStateTask = new C0V6E();
        Lifecycle lifecycle = getLifecycle();
        C0V6E c0v6e = this.checkPhoneStateTask;
        Intrinsics.checkNotNull(c0v6e);
        lifecycle.addObserver(c0v6e);
        Lifecycle lifecycle2 = getLifecycle();
        C0V6E c0v6e2 = this.showPhoneStateTask;
        Intrinsics.checkNotNull(c0v6e2);
        lifecycle2.addObserver(c0v6e2);
        Bundle arguments = getArguments();
        if (arguments != null) {
            int i2 = AccountCountDownView.n;
            i = arguments.getInt("countdown_interval", AccountCountDownView.n);
        } else {
            int i3 = AccountCountDownView.n;
            i = AccountCountDownView.n;
        }
        this.countDownTime = i;
    }

    public final void refreshClickableViews(int i) {
        DmtLoadingDialog dmtLoadingDialog;
        if (i != 1) {
            if (i != 2) {
                HandlerC789710Ure<Object> handlerC789710Ure = this.viewHandler;
                if (!handlerC789710Ure.s) {
                    QmiHandler.removeCallbacksAndMessages2(handlerC789710Ure, null);
                }
                this.blockBackPress = false;
                DmtLoadingDialog dmtLoadingDialog2 = this.sendCodeLoadingDialog;
                if (dmtLoadingDialog2 != null && dmtLoadingDialog2.isShowing() && (dmtLoadingDialog = this.sendCodeLoadingDialog) != null) {
                    dmtLoadingDialog.setCancelable(true);
                }
                C676670QZi.LIZIZ(_$_findCachedViewById(R.id.root_view), this.alwaysClickableViewIds, true);
                return;
            }
            this.viewHandler.LJII(PageSessionHandleDelay.DEFAULT);
            this.blockBackPress = false;
            return;
        }
        this.viewHandler.LJII(PageSessionHandleDelay.DEFAULT);
        this.blockBackPress = true;
        C676670QZi.LIZIZ(_$_findCachedViewById(R.id.root_view), this.alwaysClickableViewIds, false);
    }

    public final void startCountDown(int i, int i2) {
        PhoneNumberUtil.PhoneNumber value;
        AccountPhoneSmsView accountPhoneSmsView;
        AccountCountDownView countDownView;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        AccountPhoneSmsView accountPhoneSmsView2;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData2;
        if (getActivity() == null) {
            return;
        }
        FragmentActivity activity = getActivity();
        C0VB8 c0vb8 = this.phoneNumber;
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
        if (activity2 != null && (accountPhoneSmsView2 = (AccountPhoneSmsView) _$_findCachedViewById(R.id.yna)) != null) {
            accountPhoneSmsView2.P1(i2, i, activity2, this, new ALambdaS850S0100000_19(this, 289));
        }
        FragmentActivity activity3 = getActivity();
        C0VB8 c0vb82 = this.phoneNumber;
        if (c0vb82 != null && (mediatorLiveData = c0vb82.a) != null) {
            value2 = mediatorLiveData.getValue();
        }
        C0V6G.LIZJ(activity3, value2, ((AccountPhoneSmsView) _$_findCachedViewById(R.id.yna)).getCountDownView());
        C0V6E c0v6e = this.checkPhoneStateTask;
        if (c0v6e != null && (accountPhoneSmsView = (AccountPhoneSmsView) _$_findCachedViewById(R.id.yna)) != null && (countDownView = accountPhoneSmsView.getCountDownView()) != null) {
            countDownView.setTickCallback(new ALambdaS492S0200000_19(this, c0v6e, 48));
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        PhoneNumberUtil.PhoneNumber value;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C0VB8 c0vb8 = (C0VB8) ViewModelProviders.of(activity).get(C0VB8.class);
            this.phoneNumber = c0vb8;
            if (c0vb8 != null && (mediatorLiveData = c0vb8.a) != null && (value = mediatorLiveData.getValue()) != null) {
                TextView textView = (TextView) _$_findCachedViewById(R.id.l5z);
                StringBuilder sb = StringBuilderCache.get();
                sb.append('+');
                sb.append(value.getCountryCode());
                sb.append(' ');
                sb.append(value.getNationalNumber());
                textView.setText(getString(R.string.__res_0x7f116700, StringBuilderCache.release(sb)));
            }
            AccountPrivacyView accountPrivacyView = (AccountPrivacyView) _$_findCachedViewById(R.id.uom);
            Lazy lazy = AccountSpannableFactory.LIZ;
            accountPrivacyView.setPrivacySpannable(AccountSpannableFactory.LJII(activity, true));
            DmtLoadingDialog dmtLoadingDialog = new DmtLoadingDialog(activity, activity.getString(R.string.__res_0x7f111d77));
            dmtLoadingDialog.setCancelable(false);
            this.sendCodeLoadingDialog = dmtLoadingDialog;
        }
        C798560VEd.LIZ((AppCompatTextView) _$_findCachedViewById(R.id.title));
        this.alwaysClickableViewIds.add(Integer.valueOf(_$_findCachedViewById(R.id.login).getId()));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.close), new ACListenerS43S0100000_6(this, 395));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.anp), new ACListenerS43S0100000_6(this, 396));
        setupSmsCountDownView();
        AccountVoiceCodeView accountVoiceCodeView = (AccountVoiceCodeView) _$_findCachedViewById(R.id.jx__res_0x7f0a439d);
        ALambdaS850S0100000_19 aLambdaS850S0100000_19 = new ALambdaS850S0100000_19(this, 287);
        new ALambdaS850S0100000_19(this, 288);
        accountVoiceCodeView.b = aLambdaS850S0100000_19;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.login), new ACListenerS56S0100000_19(this, 25));
        int iDip2Px = (int) UIUtils.dip2Px(getContext(), 8.0f);
        float f = iDip2Px;
        C563570Lwm.LIZ(_$_findCachedViewById(R.id.uom), f, f, iDip2Px, iDip2Px);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.root_view), new ACListenerS40S0100000_2(this, 1313));
        ((DuxAccountActionButton) _$_findCachedViewById(R.id.login)).setEnabled(false);
        AccountPrivacyView accountPrivacyView2 = (AccountPrivacyView) _$_findCachedViewById(R.id.uom);
        if (accountPrivacyView2 != null) {
            accountPrivacyView2.setVisibility(8);
            accountPrivacyView2.LIZJ(getParentAccountFlowFragment());
        }
    }
}
