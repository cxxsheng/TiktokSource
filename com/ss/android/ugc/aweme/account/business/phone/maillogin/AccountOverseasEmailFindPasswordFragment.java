package com.ss.android.ugc.aweme.account.business.phone.maillogin;

import X.C0V3G;
import X.C0V5M;
import X.C0V6N;
import X.C0V8G;
import X.C0VGK;
import X.C0X1W;
import X.C0XNL;
import X.C1EHZ;
import X.C794180Uyr;
import X.C795090V0u;
import X.C795100V0v;
import X.C795610V2u;
import X.C795620V2v;
import Y.AActionS583S0100000_19;
import Y.AConsumerS106S0100000_19;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.util.TypedValue;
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
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.MaybeBindLifeCycleTransformerKt;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import com.ss.android.ugc.aweme.account.business.ui.AccountActionState;
import com.ss.android.ugc.aweme.account.business.ui.AccountCountDownComponent;
import com.ss.android.ugc.aweme.account.business.ui.AccountOverseasInputComponent;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.business.ui.LeftAreaType;
import com.ss.android.ugc.aweme.account.business.ui.RightAreaType;
import com.ss.android.ugc.aweme.account.business.ui.TimerStatus;
import com.ss.android.ugc.aweme.account.ui.dialog.DmtLoadingDialog;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Maybe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS144S1100000_19;
import kotlin.jvm.internal.ALambdaS29S0010000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public final class AccountOverseasEmailFindPasswordFragment extends BaseAccountFlowFragment {
    public C0V5M L;
    public DuxAccountActionButton M;
    public AccountOverseasInputComponent N;

    /* renamed from: O, reason: collision with root package name */
    public DuxTextView f8410O;
    public DuxTextView P;
    public DuxTextView Q;
    public AccountCountDownComponent R;
    public View S;
    public DmtLoadingDialog T;

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "AccountOverseasEmailFindPasswordFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final int getLayout() {
        return R.layout.__res_0x7f0d039d;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/phone/maillogin/AccountOverseasEmailFindPasswordFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "AccountOverseasEmailFindPasswordFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return Step.EMAIL_FIND_PASSWORD.toString();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final Pair<LeftAreaType, RightAreaType> SV() {
        return new Pair<>(LeftAreaType.BACK, RightAreaType.NONE);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        C1EHZ<C0VGK> uiStateDiffer;
        super.onPause();
        AccountOverseasInputComponent accountOverseasInputComponent = this.N;
        if (accountOverseasInputComponent != null && (uiStateDiffer = accountOverseasInputComponent.getUiStateDiffer()) != null) {
            uiStateDiffer.LIZLLL(AFLambdaS377S0000000_19.get$arr$(191));
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        View view;
        super.onResume();
        if (C0V8G.LIZ(this) && (view = this.S) != null) {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountOverseasEmailFindPasswordFragment.onResume.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AccountOverseasInputComponent accountOverseasInputComponent;
                    C1EHZ<C0VGK> uiStateDiffer;
                    if (AccountOverseasEmailFindPasswordFragment.this.MV() && (accountOverseasInputComponent = AccountOverseasEmailFindPasswordFragment.this.N) != null && (uiStateDiffer = accountOverseasInputComponent.getUiStateDiffer()) != null) {
                        uiStateDiffer.LIZLLL(AFLambdaS377S0000000_19.get$arr$(192));
                    }
                }
            }, 500L);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.L = (C0V5M) ViewModelProviders.of(activity).get(C0V5M.class);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void showErrorToast(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        DuxAccountActionButton duxAccountActionButton = this.M;
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setState(AccountActionState.NORMAL);
        }
        DuxTextView duxTextView = this.f8410O;
        if (duxTextView != null) {
            duxTextView.setVisibility(0);
            duxTextView.setText(message);
            duxTextView.announceForAccessibility(message);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String value;
        long jLongValue;
        MediatorLiveData<String> mediatorLiveData;
        String value2;
        boolean z;
        HashMap<String, Long> map;
        Long l;
        MediatorLiveData<String> mediatorLiveData2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.S = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.root_view);
        this.M = (DuxAccountActionButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r_v_res_0x7f0a786e);
        this.N = (AccountOverseasInputComponent) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d18);
        this.f8410O = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hv7);
        this.P = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uvg);
        this.Q = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r2x);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e9t);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.R = new AccountCountDownComponent((DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        DmtLoadingDialog dmtLoadingDialog = new DmtLoadingDialog(requireActivity(), requireActivity().getString(R.string.__res_0x7f111d77));
        dmtLoadingDialog.setCancelable(false);
        this.T = dmtLoadingDialog;
        View view2 = this.S;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountOverseasEmailFindPasswordFragment$initRootView$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    ViewEventTracker.onViewClick(view3);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view3);
                    } else {
                        OperateMonitor.onClick(view3, AccountOverseasEmailFindPasswordFragment$initRootView$1.class.getName());
                        LIZ(this, view3);
                    }
                }

                public static void LIZ(AccountOverseasEmailFindPasswordFragment$initRootView$1 accountOverseasEmailFindPasswordFragment$initRootView$1, View view3) {
                    String simpleName;
                    C1EHZ<C0VGK> uiStateDiffer;
                    AccountOverseasInputComponent accountOverseasInputComponent = accountOverseasEmailFindPasswordFragment$initRootView$1.a.N;
                    if (accountOverseasInputComponent != null && (uiStateDiffer = accountOverseasInputComponent.getUiStateDiffer()) != null) {
                        uiStateDiffer.LIZLLL(AFLambdaS377S0000000_19.get$arr$(BuildConfig.VERSION_CODE));
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(accountOverseasEmailFindPasswordFragment$initRootView$1.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.pho11.mai28.AccountOverseasEmailFindPasswordFragment$initRootView$1", "com_ss_android_ugc_aweme_account_business_phone_maillogin_AccountOverseasEmailFindPasswordFragment$initRootView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        DuxAccountActionButton duxAccountActionButton = this.M;
        if (duxAccountActionButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxAccountActionButton, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountOverseasEmailFindPasswordFragment$initNextStepView$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    ViewEventTracker.onViewClick(view3);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view3);
                    } else {
                        OperateMonitor.onClick(view3, AccountOverseasEmailFindPasswordFragment$initNextStepView$1.class.getName());
                        LIZ(this, view3);
                    }
                }

                public static void LIZ(AccountOverseasEmailFindPasswordFragment$initNextStepView$1 accountOverseasEmailFindPasswordFragment$initNextStepView$1, View view3) {
                    String value3;
                    String inputText;
                    MediatorLiveData<String> mediatorLiveData3;
                    String simpleName;
                    if (!NetworkUtils.isNetworkAvailable(accountOverseasEmailFindPasswordFragment$initNextStepView$1.a.getContext())) {
                        AccountOverseasEmailFindPasswordFragment accountOverseasEmailFindPasswordFragment = accountOverseasEmailFindPasswordFragment$initNextStepView$1.a;
                        String string = accountOverseasEmailFindPasswordFragment.getString(R.string.network_unavailable);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        accountOverseasEmailFindPasswordFragment.showErrorToast(string);
                    } else {
                        DuxTextView duxTextView = accountOverseasEmailFindPasswordFragment$initNextStepView$1.a.f8410O;
                        if (duxTextView != null) {
                            duxTextView.setVisibility(8);
                        }
                        C795610V2u.LIZ("uc_forget_password_submit", new C795620V2v(accountOverseasEmailFindPasswordFragment$initNextStepView$1.a.getEnterFrom(), accountOverseasEmailFindPasswordFragment$initNextStepView$1.a.getEnterMethod(), "email_sms"));
                        C0V5M c0v5m = accountOverseasEmailFindPasswordFragment$initNextStepView$1.a.L;
                        String str = "";
                        if (c0v5m == null || (mediatorLiveData3 = c0v5m.e) == null || (value3 = mediatorLiveData3.getValue()) == null) {
                            value3 = "";
                        }
                        AccountOverseasInputComponent accountOverseasInputComponent = accountOverseasEmailFindPasswordFragment$initNextStepView$1.a.N;
                        if (accountOverseasInputComponent != null && (inputText = accountOverseasInputComponent.getInputText()) != null) {
                            str = inputText;
                        }
                        DuxAccountActionButton duxAccountActionButton2 = accountOverseasEmailFindPasswordFragment$initNextStepView$1.a.M;
                        if (duxAccountActionButton2 != null) {
                            duxAccountActionButton2.setState(AccountActionState.LOADING);
                        }
                        AccountOverseasEmailFindPasswordFragment fragment = accountOverseasEmailFindPasswordFragment$initNextStepView$1.a;
                        C795100V0v c795100V0v = new C795100V0v(value3, str, Scene.LOGIN, Step.EMAIL_SMS_INPUT_CODE);
                        Intrinsics.checkNotNullParameter(fragment, "fragment");
                        Maybe maybeSubscribeOn = Maybe.create(new C795090V0u(fragment, c795100V0v)).subscribeOn(AndroidSchedulers.mainThread());
                        Intrinsics.checkNotNullExpressionValue(maybeSubscribeOn, "subscribeOn(...)");
                        MaybeBindLifeCycleTransformerKt.LIZIZ(maybeSubscribeOn, fragment).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(accountOverseasEmailFindPasswordFragment$initNextStepView$1.a, 207), 60)).doOnError(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(accountOverseasEmailFindPasswordFragment$initNextStepView$1.a, 208), 60)).doFinally(new AActionS583S0100000_19(accountOverseasEmailFindPasswordFragment$initNextStepView$1.a, 48)).LJIIJ(new C0V3G(AFLambdaS356S0000000_4.get$arr$(156))).LJIIL();
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(accountOverseasEmailFindPasswordFragment$initNextStepView$1.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.pho11.mai28.AccountOverseasEmailFindPasswordFragment$initNextStepView$1", "com_ss_android_ugc_aweme_account_business_phone_maillogin_AccountOverseasEmailFindPasswordFragment$initNextStepView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        final AccountOverseasInputComponent accountOverseasInputComponent = this.N;
        if (accountOverseasInputComponent != null) {
            String string = getString(R.string.__res_0x7f1154a8);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            accountOverseasInputComponent.D1(this, new C0VGK("", string, 2, 0, 56), new ALambdaS903S0100000_19(this, 205));
            accountOverseasInputComponent.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountOverseasEmailFindPasswordFragment$initCodeInputView$1$2
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view3, boolean z2) {
                    accountOverseasInputComponent.getUiStateDiffer().LIZLLL(new ALambdaS29S0010000_19(z2, 1));
                }
            });
        }
        C0V5M c0v5m = this.L;
        String str = "";
        if (c0v5m == null || (mediatorLiveData2 = c0v5m.e) == null || (value = mediatorLiveData2.getValue()) == null) {
            value = "";
        }
        C0V5M c0v5m2 = this.L;
        long j = -1;
        if (c0v5m2 != null && (map = c0v5m2.g) != null && (l = map.get(value)) != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = -1;
        }
        long seconds = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis() - jLongValue);
        if (jLongValue > 0 && seconds < 60) {
            j = 60 - seconds;
        }
        AccountCountDownComponent accountCountDownComponent = this.R;
        if (accountCountDownComponent != null) {
            if (j > 0) {
                z = true;
            } else {
                z = false;
            }
            accountCountDownComponent.LIZ(this, new C0V6N(j, z, 1L, TimerStatus.START), new ALambdaS903S0100000_19(this, 206));
        }
        DuxTextView duxTextView = this.P;
        if (duxTextView != null) {
            C0V5M c0v5m3 = this.L;
            if (c0v5m3 != null && (mediatorLiveData = c0v5m3.e) != null && (value2 = mediatorLiveData.getValue()) != null) {
                str = value2;
            }
            FragmentActivity activity = getActivity();
            if (activity != null) {
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f06173e);
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.TextReverse);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(' ');
                sb.append(str);
                String strRelease = StringBuilderCache.release(sb);
                String string2 = getString(R.string.__res_0x7f110873);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(string2);
                sb2.append(strRelease);
                String strRelease2 = StringBuilderCache.release(sb2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strRelease2);
                spannableStringBuilder.setSpan(new ForegroundColorSpan(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2), 0, string2.length(), 33);
                spannableStringBuilder.setSpan(new ForegroundColorSpan(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22), string2.length(), strRelease2.length(), 33);
                spannableStringBuilder.setSpan(new StyleSpan(1), string2.length(), strRelease2.length(), 33);
                spannableStringBuilder.setSpan(new AbsoluteSizeSpan(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 17, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), string2.length(), strRelease2.length(), 18);
                duxTextView.setText(spannableStringBuilder);
            }
        }
        DuxTextView duxTextView2 = this.Q;
        if (duxTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountOverseasEmailFindPasswordFragment$initRetryView$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    ViewEventTracker.onViewClick(view3);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view3);
                    } else {
                        OperateMonitor.onClick(view3, AccountOverseasEmailFindPasswordFragment$initRetryView$1.class.getName());
                        LIZ(this, view3);
                    }
                }

                public static void LIZ(AccountOverseasEmailFindPasswordFragment$initRetryView$1 accountOverseasEmailFindPasswordFragment$initRetryView$1, View view3) {
                    String simpleName;
                    String value3;
                    MediatorLiveData<String> mediatorLiveData3;
                    accountOverseasEmailFindPasswordFragment$initRetryView$1.getClass();
                    if (!NoDoubleClickUtils.isDoubleClick(view3)) {
                        if (!NetworkUtils.isNetworkAvailable(accountOverseasEmailFindPasswordFragment$initRetryView$1.a.getContext())) {
                            AccountOverseasEmailFindPasswordFragment accountOverseasEmailFindPasswordFragment = accountOverseasEmailFindPasswordFragment$initRetryView$1.a;
                            String string3 = accountOverseasEmailFindPasswordFragment.getString(R.string.network_unavailable);
                            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                            accountOverseasEmailFindPasswordFragment.showErrorToast(string3);
                        } else {
                            DuxTextView duxTextView3 = accountOverseasEmailFindPasswordFragment$initRetryView$1.a.f8410O;
                            if (duxTextView3 != null) {
                                duxTextView3.setVisibility(8);
                            }
                            C0V5M c0v5m4 = accountOverseasEmailFindPasswordFragment$initRetryView$1.a.L;
                            if (c0v5m4 == null || (mediatorLiveData3 = c0v5m4.e) == null || (value3 = mediatorLiveData3.getValue()) == null) {
                                value3 = "";
                            }
                            C0X1W.LIZJ(accountOverseasEmailFindPasswordFragment$initRetryView$1.a.T);
                            NetworkHelper.LJJIJ(accountOverseasEmailFindPasswordFragment$initRetryView$1.a, new C794180Uyr(value3, 4, Scene.SET_PASSWORD, Step.EMAIL_SMS_LOGIN)).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS144S1100000_19(accountOverseasEmailFindPasswordFragment$initRetryView$1.a, value3, 11), 60)).doOnError(new AConsumerS106S0100000_19((Function1) new ALambdaS144S1100000_19(accountOverseasEmailFindPasswordFragment$initRetryView$1.a, value3, 12), 60)).doFinally(new AActionS583S0100000_19(accountOverseasEmailFindPasswordFragment$initRetryView$1.a, 49)).LJIIJ(new C0V3G(AFLambdaS356S0000000_4.get$arr$(157))).LJIIL();
                        }
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(System.currentTimeMillis());
                            sb3.append(",2,");
                            sb3.append(accountOverseasEmailFindPasswordFragment$initRetryView$1.toString());
                            sb3.append(',');
                            if (view3 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view3.getClass().getSimpleName();
                            }
                            sb3.append(simpleName);
                            sb3.append(',');
                            sb3.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb3.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.pho11.mai28.AccountOverseasEmailFindPasswordFragment$initRetryView$1", "com_ss_android_ugc_aweme_account_business_phone_maillogin_AccountOverseasEmailFindPasswordFragment$initRetryView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        C795610V2u.LIZ("uc_forget_password_notify", new C795620V2v(getEnterFrom(), getEnterMethod(), "email_sms"));
    }
}
