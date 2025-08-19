package com.ss.android.ugc.aweme.account.business.phone.smslogin;

import X.C0V00;
import X.C0V1H;
import X.C0V6E;
import X.C0V6G;
import X.C0V7O;
import X.C0V7P;
import X.C0V7Q;
import X.C0V7R;
import X.C0V7S;
import X.C0V7T;
import X.C0V7U;
import X.C0V7V;
import X.C0V7W;
import X.C0V8H;
import X.C0VA9;
import X.C0VB7;
import X.C0VB8;
import X.C0VD0;
import X.C0VGF;
import X.C0VGM;
import X.C0VJV;
import X.C0VLE;
import X.C0X1W;
import X.C1258404pP;
import X.C793650Uy0;
import X.C796860V7p;
import X.C798140VCn;
import X.C798560VEd;
import X.C799900VJh;
import X.InterfaceC798150VCo;
import Y.AActionS583S0100000_19;
import Y.ACListenerS56S0100000_19;
import Y.AConsumerS106S0100000_19;
import Y.AContinuationS668S0100000_19;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import com.ss.android.ugc.aweme.account.business.network.transformer.SendCodeBySecUidOrTokenTransformer;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.AccountSmsInputCodeContainerFragment;
import com.ss.android.ugc.aweme.account.business.pushverify.PushVerifyLoginPadFragment;
import com.ss.android.ugc.aweme.account.business.ui.AccountActionState;
import com.ss.android.ugc.aweme.account.business.ui.AccountCountDownView;
import com.ss.android.ugc.aweme.account.business.ui.AccountHeaderView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPadKeyboardComponent;
import com.ss.android.ugc.aweme.account.business.ui.AccountPadThemeComponent;
import com.ss.android.ugc.aweme.account.business.ui.AccountPhoneSmsViewV2;
import com.ss.android.ugc.aweme.account.business.ui.AccountRootComponent;
import com.ss.android.ugc.aweme.account.business.ui.AccountVoiceCodeView;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.experiment.AccountLoginLimitLargeFontExp;
import com.ss.android.ugc.aweme.account.experiment.SmsLoginOpt;
import com.ss.android.ugc.aweme.account.network.AccountApiInModule;
import com.ss.android.ugc.aweme.account.ui.dialog.DmtLoadingDialog;
import com.ss.android.ugc.aweme.account.ui.theme.LoginThemeResHelper;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import io.reactivex.Maybe;
import io.reactivex.functions.Predicate;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public final class AccountSmsInputCodeContainerFragment extends BaseAccountLoginFragment implements InterfaceC798150VCo, C0VB7 {
    public static final /* synthetic */ KProperty<Object>[] L1;
    public DmtLoadingDialog H0;
    public String P0;
    public int U;
    public SendCodeBySecUidOrTokenTransformer.Params V0;
    public C0V6E W;

    /* renamed from: X, reason: collision with root package name */
    public C0V6E f8422X;
    public C0VB8 Z;
    public final Step R = Step.PHONE_SMS_INPUT_SMS;
    public final boolean S = true;
    public final long T = 600;
    public boolean V = true;

    /* renamed from: Y, reason: collision with root package name */
    public int f8423Y = AccountCountDownView.n;
    public final Lazy L0 = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(232));
    public final C0V7Q b1 = new C0V7Q(this);
    public final C0V7R g1 = new C0V7R(this);
    public final C0V7O p1 = new C0V7O(this, this);
    public final C0V7P u1 = new C0V7P(this, this);
    public final C0V7S v1 = new C0V7S(this);
    public final C0V7T x1 = new C0V7T(this);
    public final C0V7U y1 = new C0V7U(this);
    public final C0V7V C1 = new C0V7V(this);
    public final C0V7W H1 = new C0V7W(this);

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "AccountSmsInputCodeContainerFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/phone/smslogin/AccountSmsInputCodeContainerFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "AccountSmsInputCodeContainerFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getSuggestMethod() {
        return "phone_sms";
    }

    @Override // X.InterfaceC798150VCo
    public final boolean lb() {
        return false;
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
    public final Integer HV() {
        return Integer.valueOf(R.string.__res_0x7f1154a1);
    }

    @Override // X.InterfaceC798150VCo
    public final C0VD0 AC() {
        AccountPadThemeComponent accountPadThemeComponentVW = vW();
        if (accountPadThemeComponentVW != null) {
            return accountPadThemeComponentVW.AC();
        }
        return C796860V7p.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean TV() {
        AccountPadThemeComponent accountPadThemeComponentVW = vW();
        if (accountPadThemeComponentVW != null && accountPadThemeComponentVW.LJ()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return String.valueOf(Step.PHONE_SMS_INPUT_SMS.getValue());
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final int getLayout() {
        if (fW()) {
            return R.layout.__res_0x7f0d03ed;
        }
        return R.layout.__res_0x7f0d03ee;
    }

    public final DmtTextView getTitleView() {
        return (DmtTextView) this.y1.getValue(this, L1[6]);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        AccountPhoneSmsViewV2 accountPhoneSmsViewV2WW = wW();
        if (accountPhoneSmsViewV2WW != null) {
            accountPhoneSmsViewV2WW.V1(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        AccountPhoneSmsViewV2 accountPhoneSmsViewV2WW = wW();
        if (accountPhoneSmsViewV2WW != null) {
            accountPhoneSmsViewV2WW.setOnSmsCodeWatcher(null);
        }
    }

    public final AccountCountDownView rW() {
        return (AccountCountDownView) this.H1.getValue(this, L1[9]);
    }

    public final DmtTextView tW() {
        return (DmtTextView) this.v1.getValue(this, L1[4]);
    }

    public final DuxAccountActionButton uW() {
        return (DuxAccountActionButton) this.g1.getValue(this, L1[1]);
    }

    public final AccountPadThemeComponent vW() {
        return (AccountPadThemeComponent) this.u1.getValue(this, L1[3]);
    }

    public final AccountPhoneSmsViewV2 wW() {
        return (AccountPhoneSmsViewV2) this.b1.getValue(this, L1[0]);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onBackPressed() {
        AccountActionState accountActionState;
        DuxAccountActionButton duxAccountActionButtonUW = uW();
        if (duxAccountActionButtonUW != null) {
            accountActionState = duxAccountActionButtonUW.e;
        } else {
            accountActionState = null;
        }
        if (accountActionState == AccountActionState.LOADING) {
            return true;
        }
        return this instanceof PushVerifyLoginPadFragment;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        AccountPhoneSmsViewV2 accountPhoneSmsViewV2WW = wW();
        if (accountPhoneSmsViewV2WW != null) {
            TimonTransmit.android_view_View_postDelayed(accountPhoneSmsViewV2WW, new Runnable() { // from class: X.0V7N
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AccountPhoneSmsViewV2 accountPhoneSmsViewV2WW2;
                    AccountSmsInputCodeContainerFragment accountSmsInputCodeContainerFragment = this.a;
                    if (accountSmsInputCodeContainerFragment.f8385t && accountSmsInputCodeContainerFragment.isResumed() && (accountPhoneSmsViewV2WW2 = this.a.wW()) != null) {
                        accountPhoneSmsViewV2WW2.V1(true);
                    }
                }
            }, this.T);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        AccountPhoneSmsViewV2 accountPhoneSmsViewV2WW = wW();
        if (accountPhoneSmsViewV2WW != null) {
            accountPhoneSmsViewV2WW.setOnSmsCodeWatcher(new C0VGF() { // from class: X.0V6n
                @Override // X.C0VGF
                public final void LIZ(String str) {
                    DuxAccountActionButton duxAccountActionButtonUW;
                    boolean z;
                    AccountSmsInputCodeContainerFragment accountSmsInputCodeContainerFragment = this.LIZ;
                    Intrinsics.checkNotNull(str);
                    C796700V6z.LIZIZ(accountSmsInputCodeContainerFragment, str);
                    DuxAccountActionButton duxAccountActionButtonUW2 = this.LIZ.uW();
                    if (duxAccountActionButtonUW2 != null) {
                        if (str.length() == 4) {
                            z = true;
                        } else {
                            z = false;
                        }
                        duxAccountActionButtonUW2.setEnabled(z);
                    }
                    DmtTextView dmtTextViewTW = this.LIZ.tW();
                    if (dmtTextViewTW != null) {
                        ViewExtensionsKt.makeGone(dmtTextViewTW);
                    }
                    if (str.length() == 4 && (duxAccountActionButtonUW = this.LIZ.uW()) != null) {
                        duxAccountActionButtonUW.performClick();
                    }
                }
            });
        }
    }

    public final boolean yW() {
        if (this.P0 != null && this.V0 != null && this.k.getValue() == Step.INTEGRATED_LOGIN) {
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        AccountCountDownView accountCountDownViewRW = rW();
        if (accountCountDownViewRW != null) {
            accountCountDownViewRW.setTickCallback(null);
        }
        C0V6E c0v6e = this.W;
        if (c0v6e != null) {
            getLifecycle().removeObserver(c0v6e);
        }
        C0V6E c0v6e2 = this.f8422X;
        if (c0v6e2 != null) {
            getLifecycle().removeObserver(c0v6e2);
        }
        AccountPhoneSmsViewV2 accountPhoneSmsViewV2WW = wW();
        if (accountPhoneSmsViewV2WW != null) {
            accountPhoneSmsViewV2WW.H1();
        }
        if (SmsLoginOpt.LIZ()) {
            ((ArrayList) C0V1H.LIZ).remove(this);
        }
    }

    public final void zW() {
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("enter_method", getEnterMethod());
        c793650Uy0.LJFF("enter_from", getEnterFrom());
        c793650Uy0.LJFF("platform", "phone");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("login_choose_platform", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.phone.smslogin.AccountSmsInputCodeContainerFragment", "com.ss.android.ugc.aweme.account.business.phone.smslogin.AccountSmsInputCodeContainerFragment", "mobLoginChoosePlatform", "()V", "0");
    }

    public final void checkPhoneNumberState() {
        C0VB8 c0vb8;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        PhoneNumberUtil.PhoneNumber value;
        PhoneNumberUtil.PhoneNumber value2;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData2;
        if (this.W != null && this.f8422X != null && !SmsLoginOpt.LIZ() && (c0vb8 = this.Z) != null && (mediatorLiveData = c0vb8.a) != null && (value = mediatorLiveData.getValue()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Checking phone state (");
            C0VB8 c0vb82 = this.Z;
            if (c0vb82 != null && (mediatorLiveData2 = c0vb82.a) != null) {
                value2 = mediatorLiveData2.getValue();
            } else {
                value2 = null;
            }
            sb.append(PhoneNumberUtil.LIZIZ(value2));
            sb.append(')');
            StringBuilderCache.release(sb);
            AccountApiInModule.LIZ(PhoneNumberUtil.LIZIZ(value)).continueWith(new AContinuationS668S0100000_19(this, 9), Task.UI_THREAD_EXECUTOR);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AccountSmsInputCodeContainerFragment.class, "smsCodeView", "getSmsCodeView()Lcom/ss/android/ugc/aweme/account/business/ui/AccountPhoneSmsViewV2;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AccountSmsInputCodeContainerFragment.class, "loginButton", "getLoginButton()Lcom/ss/android/ugc/aweme/account/business/ui/DuxAccountActionButton;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AccountSmsInputCodeContainerFragment.class, "keyboardFloatingComponent", "getKeyboardFloatingComponent()Lcom/ss/android/ugc/aweme/account/business/ui/AccountPadKeyboardComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AccountSmsInputCodeContainerFragment.class, "padThemeComponent", "getPadThemeComponent()Lcom/ss/android/ugc/aweme/account/business/ui/AccountPadThemeComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(AccountSmsInputCodeContainerFragment.class, "errorHint", "getErrorHint()Lcom/bytedance/ies/dmt/ui/widget/DmtTextView;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(AccountSmsInputCodeContainerFragment.class, "voiceCodeView", "getVoiceCodeView()Lcom/ss/android/ugc/aweme/account/business/ui/AccountVoiceCodeView;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(AccountSmsInputCodeContainerFragment.class, "titleView", "getTitleView()Lcom/bytedance/ies/dmt/ui/widget/DmtTextView;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(AccountSmsInputCodeContainerFragment.class, "titleInBarView", "getTitleInBarView()Lcom/bytedance/ies/dmt/ui/widget/DmtTextView;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(AccountSmsInputCodeContainerFragment.class, "introInfo", "getIntroInfo()Lcom/bytedance/ies/dmt/ui/widget/DmtTextView;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(AccountSmsInputCodeContainerFragment.class, "countDownView", "getCountDownView()Lcom/ss/android/ugc/aweme/account/business/ui/AccountCountDownView;", 0);
        Reflection.property1(propertyReference1Impl10);
        L1 = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10};
    }

    public final void BW() {
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        PhoneNumberUtil.PhoneNumber value;
        boolean zL1;
        if (yW()) {
            C0X1W.LIZJ(this.H0);
            SendCodeBySecUidOrTokenTransformer.Params params = this.V0;
            if (params != null) {
                Maybe maybeDoOnSuccess = NetworkHelper.LJJIIZ(this, params).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(this, 242), 69));
                final ALambdaS903S0100000_19 aLambdaS903S0100000_19 = new ALambdaS903S0100000_19(this, 243);
                maybeDoOnSuccess.LJIIJ(new Predicate(aLambdaS903S0100000_19) { // from class: X.0V7Y
                    public final /* synthetic */ Function1 a;

                    {
                        Intrinsics.checkNotNullParameter(aLambdaS903S0100000_19, "function");
                        this.a = aLambdaS903S0100000_19;
                    }

                    @Override // io.reactivex.functions.Predicate
                    public final /* synthetic */ boolean test(Object obj) {
                        return ((Boolean) this.a.invoke(obj)).booleanValue();
                    }
                }).doFinally(new AActionS583S0100000_19(this, 64)).LJIIL();
                return;
            }
            return;
        }
        C0VB8 c0vb8 = this.Z;
        if (c0vb8 != null && (mediatorLiveData = c0vb8.a) != null && (value = mediatorLiveData.getValue()) != null) {
            C0X1W.LIZJ(this.H0);
            Bundle arguments = getArguments();
            if (arguments != null) {
                arguments.putSerializable("phone_number", value);
            }
            String strLIZIZ = PhoneNumberUtil.LIZIZ(value);
            Intrinsics.checkNotNullExpressionValue(strLIZIZ, "formatNumber(...)");
            Scene scene = Scene.LOGIN;
            Step step = Step.PHONE_SMS_LOGIN;
            AccountPhoneSmsViewV2 accountPhoneSmsViewV2WW = wW();
            if (accountPhoneSmsViewV2WW != null) {
                zL1 = accountPhoneSmsViewV2WW.L1();
            } else {
                zL1 = false;
            }
            NetworkHelper.LJJIIJZLJL(this, strLIZIZ, scene, step, null, null, 0, zL1, null, null, null, false, null, null, null, null, 65392).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(this, 244), 69)).doFinally(new AActionS583S0100000_19(this, 65)).LJIIL();
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final void YV() {
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        PhoneNumberUtil.PhoneNumber value;
        TextView textView;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData2;
        DmtTextView actionView;
        AccountRootComponent accountRootComponentDW = dW();
        PhoneNumberUtil.PhoneNumber value2 = null;
        if (accountRootComponentDW != null) {
            accountRootComponentDW.LJ(this, new C799900VJh(null, 63), new ALambdaS903S0100000_19(this, 241));
        }
        AccountHeaderView accountHeaderView = this.A;
        if (accountHeaderView != null) {
            accountHeaderView.setInterceptLeftClick(new ALambdaS850S0100000_19(this, 260));
        }
        if (yW()) {
            TextView textView2 = (TextView) this.C1.getValue(this, L1[8]);
            if (textView2 != null) {
                FragmentActivity fragmentActivityRequireActivity = requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                textView2.setText(sW(this, fragmentActivityRequireActivity, new PhoneNumberUtil.PhoneNumber()));
            }
        } else {
            C0VB8 c0vb8 = this.Z;
            if (c0vb8 != null && (mediatorLiveData = c0vb8.a) != null && (value = mediatorLiveData.getValue()) != null && (textView = (TextView) this.C1.getValue(this, L1[8])) != null) {
                FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
                textView.setText(sW(this, fragmentActivityRequireActivity2, value));
            }
        }
        DmtTextView titleView = getTitleView();
        if (titleView != null) {
            C798560VEd.LIZ(titleView);
        }
        DmtLoadingDialog dmtLoadingDialog = new DmtLoadingDialog(requireActivity(), requireActivity().getString(R.string.__res_0x7f111d77));
        dmtLoadingDialog.setCancelable(false);
        this.H0 = dmtLoadingDialog;
        AccountCountDownView accountCountDownViewRW = rW();
        if (accountCountDownViewRW != null && (actionView = accountCountDownViewRW.getActionView()) != null) {
            actionView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.__res_0x7f0601f4));
        }
        FragmentActivity activity = getActivity();
        C0VB8 c0vb82 = this.Z;
        if (c0vb82 != null && (mediatorLiveData2 = c0vb82.a) != null) {
            value2 = mediatorLiveData2.getValue();
        }
        if (Intrinsics.areEqual(C0V6G.LIZIZ(activity, value2), Boolean.FALSE)) {
            checkPhoneNumberState();
        }
        startCountDown(15, this.f8423Y);
        AccountCountDownView accountCountDownViewRW2 = rW();
        if (accountCountDownViewRW2 != null) {
            accountCountDownViewRW2.setActionClickListener(new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.phone.smslogin.AccountSmsInputCodeContainerFragment$initCountDownView$2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, AccountSmsInputCodeContainerFragment$initCountDownView$2.class.getName());
                        LIZ(this, view);
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:46:0x00c0  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public static void LIZ(com.ss.android.ugc.aweme.account.business.phone.smslogin.AccountSmsInputCodeContainerFragment$initCountDownView$2 r8, android.view.View r9) {
                    /*
                        Method dump skipped, instructions count: 307
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.business.phone.smslogin.AccountSmsInputCodeContainerFragment$initCountDownView$2.LIZ(com.ss.android.ugc.aweme.account.business.phone.smslogin.AccountSmsInputCodeContainerFragment$initCountDownView$2, android.view.View):void");
                }
            });
        }
        AccountPhoneSmsViewV2 accountPhoneSmsViewV2WW = wW();
        if (accountPhoneSmsViewV2WW != null) {
            accountPhoneSmsViewV2WW.setCountdownViewDelegate(rW());
        }
        AccountPhoneSmsViewV2 accountPhoneSmsViewV2WW2 = wW();
        if (accountPhoneSmsViewV2WW2 != null) {
            accountPhoneSmsViewV2WW2.T1(this, new C0VGM(0), AFLambdaS377S0000000_19.get$arr$(210));
        }
        C0V7T c0v7t = this.x1;
        KProperty<Object>[] kPropertyArr = L1;
        AccountVoiceCodeView accountVoiceCodeView = (AccountVoiceCodeView) c0v7t.getValue(this, kPropertyArr[5]);
        if (accountVoiceCodeView != null) {
            AccountSmsInputCodeContainerFragment$initVoiceCodeView$1 accountSmsInputCodeContainerFragment$initVoiceCodeView$1 = new AccountSmsInputCodeContainerFragment$initVoiceCodeView$1(this);
            new ALambdaS850S0100000_19(this, 262);
            accountVoiceCodeView.b = accountSmsInputCodeContainerFragment$initVoiceCodeView$1;
        }
        DuxAccountActionButton duxAccountActionButtonUW = uW();
        if (duxAccountActionButtonUW != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxAccountActionButtonUW, new ACListenerS56S0100000_19(this, 23));
        }
        DuxAccountActionButton duxAccountActionButtonUW2 = uW();
        if (duxAccountActionButtonUW2 != null) {
            duxAccountActionButtonUW2.setEnabled(false);
        }
        AccountPadKeyboardComponent accountPadKeyboardComponent = (AccountPadKeyboardComponent) this.p1.getValue(this, kPropertyArr[2]);
        if (accountPadKeyboardComponent != null) {
            accountPadKeyboardComponent.LIZJ(this, new C0VJV(0), new ALambdaS903S0100000_19(this, ReportExperiment.MASK_REPORT));
        }
        AccountPadThemeComponent accountPadThemeComponentVW = vW();
        if (accountPadThemeComponentVW != null) {
            accountPadThemeComponentVW.LIZJ(this, new C0V8H(getArguments(), fW(), false), AFLambdaS377S0000000_19.get$arr$(209));
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final void mW(int i) {
        super.mW(i);
        AccountPadKeyboardComponent accountPadKeyboardComponent = (AccountPadKeyboardComponent) this.p1.getValue(this, L1[2]);
        if (accountPadKeyboardComponent != null) {
            accountPadKeyboardComponent.LJ(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void showErrorToast(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        DmtTextView dmtTextViewTW = tW();
        if (dmtTextViewTW != null) {
            ViewExtensionsKt.LJIIIIZZ(dmtTextViewTW);
        }
        DmtTextView dmtTextViewTW2 = tW();
        if (dmtTextViewTW2 != null) {
            dmtTextViewTW2.setText(message);
        }
        DmtTextView dmtTextViewTW3 = tW();
        if (dmtTextViewTW3 != null) {
            C0VA9.LIZ(dmtTextViewTW3, message);
        }
        AccountMobHelper.LJIILLIIL(this, new C798140VCn("red_words", "failure", message), yW(), null);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void uV(C793650Uy0 builder) {
        String string;
        Intrinsics.checkNotNullParameter(builder, "builder");
        super.uV(builder);
        if (yW()) {
            builder.LIZLLL("is_auto_send_sms", ProfileManager.VERSION);
            Bundle arguments = getArguments();
            if (arguments != null && (string = arguments.getString("account_source")) != null) {
                builder.LIZLLL("account_source", string);
            }
        }
    }

    public static void AW(AccountSmsInputCodeContainerFragment accountSmsInputCodeContainerFragment) {
        accountSmsInputCodeContainerFragment.getClass();
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        accountSmsInputCodeContainerFragment.appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_method", "phone_sms"), TuplesKt.to("sms_verify_type", LiveAudienceAvatarConfig.DEFAULT), TuplesKt.to("platform", "sms_verification"), TuplesKt.to("is_intermediate_process", "0")));
        Map<String, String> map = c793650Uy0.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
        AccountMobHelper.LJIILIIL(map);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final void lW(int i) {
        SmartImageView smartImageViewLIZIZ;
        DmtTextView titleView;
        SmartImageView smartImageViewLIZIZ2;
        if (BV().LIZ() && this.G == null && (titleView = getTitleView()) != null) {
            AccountPadThemeComponent accountPadThemeComponentVW = vW();
            if (accountPadThemeComponentVW != null) {
                smartImageViewLIZIZ2 = accountPadThemeComponentVW.LIZIZ();
            } else {
                smartImageViewLIZIZ2 = null;
            }
            this.G = new C0VLE(this, smartImageViewLIZIZ2, titleView, this.A, C1258404pP.LIZIZ(LoginThemeResHelper.LIZ(FV()), "#ff000000"), C1258404pP.LIZIZ(LoginThemeResHelper.LIZIZ(FV()), "#161823"));
        }
        AccountPadThemeComponent accountPadThemeComponentVW2 = vW();
        if (accountPadThemeComponentVW2 != null) {
            accountPadThemeComponentVW2.LIZLLL(i, BV(), this.G);
        }
        AccountPadKeyboardComponent accountPadKeyboardComponent = (AccountPadKeyboardComponent) this.p1.getValue(this, L1[2]);
        if (accountPadKeyboardComponent != null) {
            AccountPadThemeComponent accountPadThemeComponentVW3 = vW();
            boolean z = false;
            if (accountPadThemeComponentVW3 != null && (smartImageViewLIZIZ = accountPadThemeComponentVW3.LIZIZ()) != null && smartImageViewLIZIZ.getVisibility() == 0) {
                z = true;
            }
            accountPadKeyboardComponent.LIZLLL(i, !z);
        }
    }

    @Override // X.C0VB7
    public final void onReceiveLongConnectionMessage(String str) {
        Long lValueOf;
        String str2 = str;
        try {
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            JSONObject jSONObject = new JSONObject(str2);
            if (!Intrinsics.areEqual(jSONObject.optString("frontier_scene", ""), "sms_login")) {
                return;
            }
            String strOptString = jSONObject.optString("log_id", "");
            Intrinsics.checkNotNull(strOptString);
            String strLIZ = C0V1H.LIZ(strOptString);
            String strOptString2 = jSONObject.optString("message", "");
            FragmentActivity activity = getActivity();
            String strValueOf = str3;
            if (activity != null) {
                String str4 = this.P0;
                strValueOf = str4;
                if (str4 == null) {
                    PhoneNumberUtil.PhoneNumber value = ((C0VB8) ViewModelProviders.of(activity).get(C0VB8.class)).a.getValue();
                    if (value != null) {
                        lValueOf = Long.valueOf(value.getNationalNumber());
                    } else {
                        lValueOf = null;
                    }
                    strValueOf = String.valueOf(lValueOf);
                }
            }
            if (StringsKt__StringsJVMKt.startsWith$default(strLIZ, "+", false, 2, null)) {
                strLIZ = (String) StringsKt__StringsKt.split$default((CharSequence) strLIZ, new String[]{" "}, false, 0, 6, (Object) null).get(1);
            }
            boolean zStartsWith$default = StringsKt__StringsJVMKt.startsWith$default(strValueOf, "+", false, 2, null);
            Object obj = strValueOf;
            if (zStartsWith$default) {
                obj = StringsKt__StringsKt.split$default((CharSequence) strValueOf, new String[]{" "}, false, 0, 6, (Object) null).get(1);
            }
            if (Intrinsics.areEqual(strLIZ, obj)) {
                Intrinsics.checkNotNull(strOptString2);
                showErrorToast(strOptString2);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.bu.pho11.sms.AccountSmsInputCodeContainerFragment", "orec1loncon12me", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th, "onReceiveLongConnectionMessage, error");
        }
    }

    public final void pW(String str, String str2) {
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("enter_from", getEnterFrom());
        c793650Uy0.LJFF("enter_method", getEnterMethod());
        c793650Uy0.LJFF("params_for_special", "uc_login");
        c793650Uy0.LJFF("popup_type", str2);
        c793650Uy0.LJFF("status_code", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("phone_number_status_popup_notify", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.phone.smslogin.AccountSmsInputCodeContainerFragment", "com.ss.android.ugc.aweme.account.business.phone.smslogin.AccountSmsInputCodeContainerFragment", "abnormalPhoneDialogShowMob", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void startCountDown(int i, int i2) {
        PhoneNumberUtil.PhoneNumber value;
        AccountCountDownView accountCountDownViewRW;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        AccountCountDownView accountCountDownViewRW2;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData2;
        int currentCountdownTimeAfterDestroy = i2;
        if (getActivity() == null) {
            return;
        }
        FragmentActivity activity = getActivity();
        C0VB8 c0vb8 = this.Z;
        PhoneNumberUtil.PhoneNumber value2 = null;
        if (c0vb8 != null && (mediatorLiveData2 = c0vb8.a) != null) {
            value = mediatorLiveData2.getValue();
        } else {
            value = null;
        }
        AccountCountDownView accountCountDownViewLIZ = C0V6G.LIZ(activity, value, false);
        if (accountCountDownViewLIZ != null && accountCountDownViewLIZ.getCurrentCountdownTimeAfterDestroy() > 0) {
            currentCountdownTimeAfterDestroy = accountCountDownViewLIZ.getCurrentCountdownTimeAfterDestroy();
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null && (accountCountDownViewRW2 = rW()) != null) {
            accountCountDownViewRW2.LIZJ(i, currentCountdownTimeAfterDestroy, activity2, this, AFLambdaS317S0000000_19.get$arr$(233));
        }
        AccountCountDownView accountCountDownViewRW3 = rW();
        if (accountCountDownViewRW3 != null) {
            FragmentActivity activity3 = getActivity();
            C0VB8 c0vb82 = this.Z;
            if (c0vb82 != null && (mediatorLiveData = c0vb82.a) != null) {
                value2 = mediatorLiveData.getValue();
            }
            C0V6G.LIZJ(activity3, value2, accountCountDownViewRW3);
        }
        C0V6E c0v6e = this.W;
        if (c0v6e != null && (accountCountDownViewRW = rW()) != null) {
            accountCountDownViewRW.setTickCallback(new ALambdaS492S0200000_19(this, c0v6e, 44));
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String string;
        SendCodeBySecUidOrTokenTransformer.Params params;
        int i;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        Intrinsics.checkNotNullParameter(view, "view");
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("integrated_mobile");
        } else {
            string = null;
        }
        this.P0 = string;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            params = (SendCodeBySecUidOrTokenTransformer.Params) arguments2.getParcelable("integrated_params");
        } else {
            params = null;
        }
        this.V0 = params;
        this.W = new C0V6E();
        this.f8422X = new C0V6E();
        Lifecycle lifecycle = getLifecycle();
        C0V6E c0v6e = this.W;
        Intrinsics.checkNotNull(c0v6e);
        lifecycle.addObserver(c0v6e);
        Lifecycle lifecycle2 = getLifecycle();
        C0V6E c0v6e2 = this.f8422X;
        Intrinsics.checkNotNull(c0v6e2);
        lifecycle2.addObserver(c0v6e2);
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            i = arguments3.getInt("countdown_interval", AccountCountDownView.n);
        } else {
            i = AccountCountDownView.n;
        }
        this.f8423Y = i;
        if (SmsLoginOpt.LIZ()) {
            ((ArrayList) C0V1H.LIZ).add(this);
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.Z = (C0VB8) ViewModelProviders.of(activity).get(C0VB8.class);
        }
        if (yW()) {
            C793650Uy0 c793650Uy0 = new C793650Uy0();
            Intrinsics.checkNotNull(c793650Uy0);
            appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_suggest_method", "phone_sms")));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("login_notify", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.phone.smslogin.AccountSmsInputCodeContainerFragment", "com.ss.android.ugc.aweme.account.business.phone.smslogin.AccountSmsInputCodeContainerFragment", "mobLoginNotify", "()V", "0");
            C0VB8 c0vb8 = this.Z;
            if (c0vb8 != null && (mediatorLiveData = c0vb8.a) != null) {
                mediatorLiveData.setValue(null);
            }
        }
        super.onViewCreated(view, bundle);
    }

    public final void CW(PhoneNumberUtil.PhoneNumber phoneNumber, boolean z, Map<String, String> map) {
        String strLIZIZ = PhoneNumberUtil.LIZIZ(phoneNumber);
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "formatNumber(...)");
        NetworkHelper.LJJIJIIJI(this, new C0V00(strLIZIZ, Scene.LOGIN, Step.PHONE_SMS_LOGIN, true, map, 8)).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(this, 245), 69)).LJIIL();
    }

    public final void oW(String str, String str2, String str3) {
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("enter_from", getEnterFrom());
        c793650Uy0.LJFF("enter_method", getEnterMethod());
        c793650Uy0.LJFF("params_for_special", "uc_login");
        c793650Uy0.LJFF("popup_type", str2);
        c793650Uy0.LJFF("status_code", str);
        c793650Uy0.LJFF("click_button", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("phone_number_status_popup_click", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.phone.smslogin.AccountSmsInputCodeContainerFragment", "com.ss.android.ugc.aweme.account.business.phone.smslogin.AccountSmsInputCodeContainerFragment", "abnormalPhoneDialogClickMob", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static CharSequence sW(AccountSmsInputCodeContainerFragment accountSmsInputCodeContainerFragment, FragmentActivity fragmentActivity, PhoneNumberUtil.PhoneNumber phoneNumber) {
        boolean z;
        String strRelease;
        accountSmsInputCodeContainerFragment.getClass();
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivity, R.color.__res_0x7f06174f);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivity, R.color.TextReverse);
        String str = accountSmsInputCodeContainerFragment.P0;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z && !accountSmsInputCodeContainerFragment.yW()) {
            String strValueOf = String.valueOf(phoneNumber.getNationalNumber());
            if (phoneNumber.getCountryCode() == 86 && strValueOf.length() == 11) {
                C0VB8 c0vb8 = accountSmsInputCodeContainerFragment.Z;
                if (c0vb8 != null && c0vb8.c) {
                    strValueOf = PhoneNumberUtil.LJFF(phoneNumber);
                }
                StringBuilder sb = new StringBuilder(strValueOf);
                sb.insert(3, " ");
                sb.insert(8, " ");
                strValueOf = sb.toString();
                Intrinsics.checkNotNullExpressionValue(strValueOf, "toString(...)");
            }
            StringBuilder sb2 = StringBuilderCache.get();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" +");
            sb3.append(phoneNumber.getCountryCode());
            sb3.append(' ');
            sb2.append(StringBuilderCache.release(sb3));
            sb2.append(strValueOf);
            strRelease = StringBuilderCache.release(sb2);
        } else {
            String str2 = accountSmsInputCodeContainerFragment.P0;
            if (str2 != null && StringsKt__StringsJVMKt.startsWith$default(str2, "+", false, 2, null)) {
                strRelease = accountSmsInputCodeContainerFragment.P0;
            } else {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(" +86 ");
                sb4.append(accountSmsInputCodeContainerFragment.P0);
                strRelease = StringBuilderCache.release(sb4);
            }
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("短信已发送至");
        sb5.append(strRelease);
        String strRelease2 = StringBuilderCache.release(sb5);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strRelease2);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2), 0, 6, 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22), 6, strRelease2.length(), 33);
        spannableStringBuilder.setSpan(new StyleSpan(1), 6, strRelease2.length(), 33);
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 17, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        if (AccountLoginLimitLargeFontExp.LIZ()) {
            float f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale;
            float f2 = iRoundToInt;
            if (f > 1.15f) {
                f2 = (f2 / f) * 1.15f;
            }
            iRoundToInt = MathKt__MathJVMKt.roundToInt(f2);
        }
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(iRoundToInt), 6, strRelease2.length(), 33);
        return spannableStringBuilder;
    }
}
