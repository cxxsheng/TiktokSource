package com.ss.android.ugc.aweme.account.business.phone.maillogin;

import X.C0V5M;
import X.C0V6N;
import X.C0V8G;
import X.C0VGK;
import X.C0X1W;
import X.C0XNL;
import X.C1EHZ;
import X.C794180Uyr;
import Y.AActionS583S0100000_19;
import Y.ACListenerS56S0100000_19;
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
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import com.ss.android.ugc.aweme.account.business.ui.AccountActionState;
import com.ss.android.ugc.aweme.account.business.ui.AccountCountDownComponent;
import com.ss.android.ugc.aweme.account.business.ui.AccountOverseasInputComponent;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.business.ui.TimerStatus;
import com.ss.android.ugc.aweme.account.ui.dialog.DmtLoadingDialog;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.functions.Predicate;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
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
public final class AccountOverseasEmailInputCodeContainerFragment extends BaseAccountFlowFragment {
    public C0V5M L;
    public DuxAccountActionButton M;
    public AccountOverseasInputComponent N;

    /* renamed from: O, reason: collision with root package name */
    public DuxTextView f8411O;
    public DuxTextView P;
    public DuxTextView Q;
    public AccountCountDownComponent R;
    public View S;
    public DmtLoadingDialog T;

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "AccountOverseasEmailInputCodeContainerFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final int getLayout() {
        return R.layout.__res_0x7f0d039e;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/phone/maillogin/AccountOverseasEmailInputCodeContainerFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "AccountOverseasEmailInputCodeContainerFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getSuggestMethod() {
        return "email_sms";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final Integer HV() {
        return Integer.valueOf(R.string.__res_0x7f1154a1);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return Step.EMAIL_SMS_INPUT_CODE.toString();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        C1EHZ<C0VGK> uiStateDiffer;
        super.onPause();
        AccountOverseasInputComponent accountOverseasInputComponent = this.N;
        if (accountOverseasInputComponent != null && (uiStateDiffer = accountOverseasInputComponent.getUiStateDiffer()) != null) {
            uiStateDiffer.LIZLLL(AFLambdaS377S0000000_19.get$arr$(196));
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        View view;
        super.onResume();
        if (C0V8G.LIZIZ(this) && (view = this.S) != null) {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountOverseasEmailInputCodeContainerFragment.onResume.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AccountOverseasInputComponent accountOverseasInputComponent;
                    C1EHZ<C0VGK> uiStateDiffer;
                    if (AccountOverseasEmailInputCodeContainerFragment.this.MV() && (accountOverseasInputComponent = AccountOverseasEmailInputCodeContainerFragment.this.N) != null && (uiStateDiffer = accountOverseasInputComponent.getUiStateDiffer()) != null) {
                        uiStateDiffer.LIZLLL(AFLambdaS377S0000000_19.get$arr$(197));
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
        DuxTextView duxTextView = this.f8411O;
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
        this.M = (DuxAccountActionButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.login);
        this.N = (AccountOverseasInputComponent) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d18);
        this.f8411O = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hv7);
        this.P = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l5z);
        this.Q = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r2x);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e9t);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.R = new AccountCountDownComponent((DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        DmtLoadingDialog dmtLoadingDialog = new DmtLoadingDialog(requireActivity(), requireActivity().getString(R.string.__res_0x7f111d77));
        dmtLoadingDialog.setCancelable(false);
        this.T = dmtLoadingDialog;
        View view2 = this.S;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountOverseasEmailInputCodeContainerFragment$initRootView$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    ViewEventTracker.onViewClick(view3);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view3);
                    } else {
                        OperateMonitor.onClick(view3, AccountOverseasEmailInputCodeContainerFragment$initRootView$1.class.getName());
                        LIZ(this, view3);
                    }
                }

                public static void LIZ(AccountOverseasEmailInputCodeContainerFragment$initRootView$1 accountOverseasEmailInputCodeContainerFragment$initRootView$1, View view3) {
                    String simpleName;
                    C1EHZ<C0VGK> uiStateDiffer;
                    AccountOverseasInputComponent accountOverseasInputComponent = accountOverseasEmailInputCodeContainerFragment$initRootView$1.a.N;
                    if (accountOverseasInputComponent != null && (uiStateDiffer = accountOverseasInputComponent.getUiStateDiffer()) != null) {
                        uiStateDiffer.LIZLLL(AFLambdaS377S0000000_19.get$arr$(195));
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(accountOverseasEmailInputCodeContainerFragment$initRootView$1.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.pho11.mai28.AccountOverseasEmailInputCodeContainerFragment$initRootView$1", "com_ss_android_ugc_aweme_account_business_phone_maillogin_AccountOverseasEmailInputCodeContainerFragment$initRootView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        DuxAccountActionButton duxAccountActionButton = this.M;
        if (duxAccountActionButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxAccountActionButton, new ACListenerS56S0100000_19(this, 14));
        }
        final AccountOverseasInputComponent accountOverseasInputComponent = this.N;
        if (accountOverseasInputComponent != null) {
            String string = getString(R.string.__res_0x7f1154a8);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            accountOverseasInputComponent.D1(this, new C0VGK("", string, 2, 0, 56), new ALambdaS903S0100000_19(this, 209));
            accountOverseasInputComponent.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountOverseasEmailInputCodeContainerFragment$initCodeInputView$1$2
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view3, boolean z2) {
                    accountOverseasInputComponent.getUiStateDiffer().LIZLLL(new ALambdaS29S0010000_19(z2, 2));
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
        if (c0v5m2 != null && (map = c0v5m2.f) != null && (l = map.get(value)) != null) {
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
            accountCountDownComponent.LIZ(this, new C0V6N(j, z, 1L, TimerStatus.START), new ALambdaS903S0100000_19(this, 210));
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
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountOverseasEmailInputCodeContainerFragment$initRetryView$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    ViewEventTracker.onViewClick(view3);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view3);
                    } else {
                        OperateMonitor.onClick(view3, AccountOverseasEmailInputCodeContainerFragment$initRetryView$1.class.getName());
                        LIZ(this, view3);
                    }
                }

                public static void LIZ(AccountOverseasEmailInputCodeContainerFragment$initRetryView$1 accountOverseasEmailInputCodeContainerFragment$initRetryView$1, View view3) {
                    String simpleName;
                    String value3;
                    MediatorLiveData<String> mediatorLiveData3;
                    accountOverseasEmailInputCodeContainerFragment$initRetryView$1.getClass();
                    if (!NoDoubleClickUtils.isDoubleClick(view3)) {
                        if (!NetworkUtils.isNetworkAvailable(accountOverseasEmailInputCodeContainerFragment$initRetryView$1.a.getContext())) {
                            AccountOverseasEmailInputCodeContainerFragment accountOverseasEmailInputCodeContainerFragment = accountOverseasEmailInputCodeContainerFragment$initRetryView$1.a;
                            String string3 = accountOverseasEmailInputCodeContainerFragment.getString(R.string.network_unavailable);
                            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                            accountOverseasEmailInputCodeContainerFragment.showErrorToast(string3);
                        } else {
                            C0V5M c0v5m4 = accountOverseasEmailInputCodeContainerFragment$initRetryView$1.a.L;
                            if (c0v5m4 == null || (mediatorLiveData3 = c0v5m4.e) == null || (value3 = mediatorLiveData3.getValue()) == null) {
                                value3 = "";
                            }
                            C0X1W.LIZJ(accountOverseasEmailInputCodeContainerFragment$initRetryView$1.a.T);
                            NetworkHelper.LJJIJ(accountOverseasEmailInputCodeContainerFragment$initRetryView$1.a, new C794180Uyr(value3, 16, Scene.LOGIN, Step.EMAIL_SMS_LOGIN)).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS144S1100000_19(accountOverseasEmailInputCodeContainerFragment$initRetryView$1.a, value3, 13), 61)).doOnError(new AConsumerS106S0100000_19((Function1) new ALambdaS144S1100000_19(accountOverseasEmailInputCodeContainerFragment$initRetryView$1.a, value3, 14), 61)).doFinally(new AActionS583S0100000_19(accountOverseasEmailInputCodeContainerFragment$initRetryView$1.a, 50)).LJIIJ(new Predicate(AFLambdaS356S0000000_4.get$arr$(158)) { // from class: X.0V3V
                                public final /* synthetic */ Function1 a;

                                {
                                    Intrinsics.checkNotNullParameter(function, "function");
                                    this.a = function;
                                }

                                @Override // io.reactivex.functions.Predicate
                                public final /* synthetic */ boolean test(Object obj) {
                                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                                }
                            }).LJIIL();
                        }
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(System.currentTimeMillis());
                            sb3.append(",2,");
                            sb3.append(accountOverseasEmailInputCodeContainerFragment$initRetryView$1.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.pho11.mai28.AccountOverseasEmailInputCodeContainerFragment$initRetryView$1", "com_ss_android_ugc_aweme_account_business_phone_maillogin_AccountOverseasEmailInputCodeContainerFragment$initRetryView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }
}
