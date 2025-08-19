package com.ss.android.ugc.aweme.account.business.login;

import X.C0V3W;
import X.C0V4D;
import X.C781550UeU;
import X.C797290V9g;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.integration.ui.AccountIntegratedLoginContainerFragment;
import com.ss.android.ugc.aweme.account.business.integration.ui.IntegratedLoginDialogFragment;
import com.ss.android.ugc.aweme.account.business.integration.ui.IntegratedLoginFragment;
import com.ss.android.ugc.aweme.account.business.onekey.AccountOneKeyLoginContainerFragment;
import com.ss.android.ugc.aweme.account.business.onekey.OneKeyLoginFragmentV2;
import com.ss.android.ugc.aweme.account.business.onekey.dialog.OneKeyLoginDialogFragment;
import com.ss.android.ugc.aweme.account.business.password.UpdatePasswordFragment;
import com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountEmailPasswordContainerFragment;
import com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountOverseasEmailFindPasswordFragment;
import com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountOverseasEmailInputCodeContainerFragment;
import com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountOverseasEmailInputEmailContainerFragment;
import com.ss.android.ugc.aweme.account.business.phone.maillogin.EmailPasswordLoginFragmentV2;
import com.ss.android.ugc.aweme.account.business.phone.maillogin.SafeMobileBindFragment;
import com.ss.android.ugc.aweme.account.business.phone.passwordlogin.AccountPhonePasswordContainerFragment;
import com.ss.android.ugc.aweme.account.business.phone.passwordlogin.ChooseResetPasswordFragment;
import com.ss.android.ugc.aweme.account.business.phone.passwordlogin.FindPasswordFragment;
import com.ss.android.ugc.aweme.account.business.phone.passwordlogin.PhonePasswordLoginFragmentV2;
import com.ss.android.ugc.aweme.account.business.phone.passwordlogin.ResetPasswordByTicketFragment;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.AccountSmsInputCodeContainerFragment;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.DialogSmsLoginInputPhoneFragmentV2;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.DialogSmsLoginInputSmsFragmentV2;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.PhoneSmsLoginInputPhoneFragmentV2;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.PhoneSmsLoginInputSmsFragmentV2;
import com.ss.android.ugc.aweme.account.business.qrcode.AccountQrCodeLoginContainerFragment;
import com.ss.android.ugc.aweme.account.business.qrcode.paddialog.QrCodeLoginPadFragment;
import com.ss.android.ugc.aweme.account.business.subaccount.ChooseSubAccountFragment;
import com.ss.android.ugc.aweme.account.business.trusted.TrustedEnvLoginDialogFragment;
import com.ss.android.ugc.aweme.account.business.trusted.TrustedEnvLoginFragment;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes13.dex */
public final class LoginFlowFactory extends BaseLoginFlowFactory {
    public static final LoginFlowFactory LIZJ = new LoginFlowFactory();
    public static final boolean LIZLLL = PadCommonServiceImpl.LIZJ().isPad();
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(215));

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.account.business.login.BaseLoginFlowFactory
    public final BaseAccountFlowFragment LIZLLL(Step step, Bundle bundle) {
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult();
            if (LIZLLL && step == Step.QR_CODE_LOGIN && C781550UeU.LIZ()) {
                LIZJ.getClass();
                BaseLoginFlowFactory.LJFF(step, bundle);
                boolean z = bundle.getBoolean("use_container", false);
                bundle.remove("use_container");
                if (z) {
                    return new AccountQrCodeLoginContainerFragment();
                }
                return new QrCodeLoginPadFragment();
            }
            LoginFlowFactory loginFlowFactory = LIZJ;
            loginFlowFactory.getClass();
            BaseLoginFlowFactory.LJFF(step, bundle);
            if (bundle.getBoolean("force_full_screen_login", false)) {
                bundle.putBoolean("SHOW_HALF_PAGE_WHEN_LOGIN", false);
            }
            boolean z2 = bundle.getBoolean("SHOW_HALF_PAGE_WHEN_LOGIN");
            boolean z3 = bundle.getBoolean("use_container", false);
            bundle.remove("use_container");
            if (loginFlowFactory.LIZ) {
                int i = C0V3W.LIZ[step.ordinal()];
                if (i != 22) {
                    switch (i) {
                        case MotionEventCompat.AXIS_TILT /* 25 */:
                            return new C797290V9g();
                        case 26:
                            return new AccountIntegratedLoginContainerFragment();
                        case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                            if (z2) {
                                return new TrustedEnvLoginDialogFragment();
                            }
                            return new TrustedEnvLoginFragment() { // from class: X.0V8U
                                public Map<Integer, View> Z = new LinkedHashMap();

                                @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
                                public final boolean KV() {
                                    return true;
                                }

                                @Override // com.ss.android.ugc.aweme.account.business.trusted.TrustedEnvLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
                                public final String getFragmentName() {
                                    return "TrustedEnvLoginPadFragment";
                                }

                                @Override // com.ss.android.ugc.aweme.account.business.trusted.TrustedEnvLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
                                public final int getLayout() {
                                    return R.layout.__res_0x7f0d0385;
                                }

                                @Override // com.ss.android.ugc.aweme.account.business.trusted.TrustedEnvLoginFragment, com.ss.android.ugc.aweme.account.business.trusted.BaseTrustedEnvLogicFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                                public final String getSceneFullName() {
                                    return "com/ss/android/ugc/aweme/account/business/trusted/TrustedEnvLoginPadFragment";
                                }

                                @Override // com.ss.android.ugc.aweme.account.business.trusted.TrustedEnvLoginFragment, com.ss.android.ugc.aweme.account.business.trusted.BaseTrustedEnvLogicFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                                public final String getSceneSimpleName() {
                                    return "TrustedEnvLoginPadFragment";
                                }

                                @Override // com.ss.android.ugc.aweme.account.business.trusted.TrustedEnvLoginFragment, com.ss.android.ugc.aweme.account.business.trusted.BaseTrustedEnvLogicFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
                                public final void _$_clearFindViewByIdCache() {
                                    this.Z.clear();
                                }

                                @Override // com.ss.android.ugc.aweme.account.business.trusted.TrustedEnvLoginFragment, com.ss.android.ugc.aweme.account.business.trusted.BaseTrustedEnvLogicFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
                                public final void onDestroyView() {
                                    super.onDestroyView();
                                    _$_clearFindViewByIdCache();
                                }

                                @Override // com.ss.android.ugc.aweme.account.business.trusted.TrustedEnvLoginFragment, X.InterfaceC798150VCo
                                public final C0VD0 AC() {
                                    return new C0VD0(R.id.theme_background_image, R.id._0f5_res_0x7f0aac5a, R.id._08b_res_0x7f0ab0df, R.id._08d_res_0x7f0ab0e1, R.id.e88, 96);
                                }

                                @Override // com.ss.android.ugc.aweme.account.business.trusted.TrustedEnvLoginFragment, com.ss.android.ugc.aweme.account.business.trusted.BaseTrustedEnvLogicFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
                                public final View _$_findCachedViewById(int i2) {
                                    if (this.Z == null) {
                                        this.Z = new LinkedHashMap();
                                    }
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.Z.get(Integer.valueOf(i2));
                                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                                        View view = getView();
                                        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i2)) != null) {
                                            this.Z.put(Integer.valueOf(i2), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                                        } else {
                                            return null;
                                        }
                                    }
                                    return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                                }

                                @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
                                public final void onOrientationChange(int i2) {
                                    ViewGroup.MarginLayoutParams marginLayoutParams;
                                    super.onOrientationChange(i2);
                                    rW(i2);
                                    if (BV().LIZ()) {
                                        View view_$_findCachedViewById = _$_findCachedViewById(R.id._08b_res_0x7f0ab0df);
                                        ViewGroup.LayoutParams layoutParams = null;
                                        if (view_$_findCachedViewById != null) {
                                            layoutParams = view_$_findCachedViewById.getLayoutParams();
                                        }
                                        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                                            marginLayoutParams.topMargin = getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0701d9);
                                        }
                                        sW(i2);
                                    }
                                }

                                public final void rW(int i2) {
                                    if (i2 == 2) {
                                        ConstraintSet constraintSet = new ConstraintSet();
                                        constraintSet.clone((ConstraintLayout) _$_findCachedViewById(R.id.root_view));
                                        constraintSet.connect(R.id._08e_res_0x7f0ab0e2, 4, R.id._08c_res_0x7f0ab0e0, 3);
                                        constraintSet.connect(R.id._08c_res_0x7f0ab0e0, 3, R.id._08e_res_0x7f0ab0e2, 4);
                                        constraintSet.applyTo((ConstraintLayout) _$_findCachedViewById(R.id.root_view));
                                        return;
                                    }
                                    ConstraintSet constraintSet2 = new ConstraintSet();
                                    constraintSet2.clone((ConstraintLayout) _$_findCachedViewById(R.id.root_view));
                                    constraintSet2.clear(R.id._08e_res_0x7f0ab0e2, 4);
                                    constraintSet2.clear(R.id._08c_res_0x7f0ab0e0, 3);
                                    constraintSet2.applyTo((ConstraintLayout) _$_findCachedViewById(R.id.root_view));
                                }

                                public final void sW(int i2) {
                                    if (i2 == 1) {
                                        ConstraintSet constraintSet = new ConstraintSet();
                                        constraintSet.clone((ConstraintLayout) _$_findCachedViewById(R.id.root_view));
                                        constraintSet.connect(R.id._08d_res_0x7f0ab0e1, 4, R.id.k6x, 3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                        constraintSet.clear(R.id._08d_res_0x7f0ab0e1, 3);
                                        constraintSet.applyTo((ConstraintLayout) _$_findCachedViewById(R.id.root_view));
                                        return;
                                    }
                                    ConstraintSet constraintSet2 = new ConstraintSet();
                                    constraintSet2.clone((ConstraintLayout) _$_findCachedViewById(R.id.root_view));
                                    constraintSet2.connect(R.id._08d_res_0x7f0ab0e1, 3, R.id._0f5_res_0x7f0aac5a, 4, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                    constraintSet2.clear(R.id._08d_res_0x7f0ab0e1, 4);
                                    constraintSet2.applyTo((ConstraintLayout) _$_findCachedViewById(R.id.root_view));
                                }

                                @Override // com.ss.android.ugc.aweme.account.business.trusted.BaseTrustedEnvLogicFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
                                public final void onViewCreated(View view, Bundle bundle2) {
                                    Intrinsics.checkNotNullParameter(view, "view");
                                    super.onViewCreated(view, bundle2);
                                    if (BV().LIZ()) {
                                        sW(getResources().getConfiguration().orientation);
                                    }
                                    rW(getResources().getConfiguration().orientation);
                                }
                            };
                        case 28:
                            return BaseLoginFlowFactory.LJ(z3);
                        case 29:
                            return new AccountSmsInputCodeContainerFragment();
                        case 30:
                            return new AccountOverseasEmailInputCodeContainerFragment();
                        case 31:
                            return new AccountPhonePasswordContainerFragment();
                        case 32:
                            return new AccountOneKeyLoginContainerFragment();
                        case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                            return new FindPasswordFragment();
                        case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                            return new AccountOverseasEmailFindPasswordFragment();
                        case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                            return new C0V4D();
                        case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                            return new SafeMobileBindFragment();
                        case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                            return new UpdatePasswordFragment();
                        case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                            return new ChooseResetPasswordFragment();
                        case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                            return new ResetPasswordByTicketFragment();
                        case 40:
                            if (z3) {
                                return new AccountQrCodeLoginContainerFragment();
                            }
                            return new QrCodeLoginPadFragment();
                        default:
                            return BaseLoginFlowFactory.LJ(z3);
                    }
                }
                return new ChooseSubAccountFragment();
            }
            int i2 = C0V3W.LIZ[step.ordinal()];
            if (i2 != 14) {
                if (i2 != 15) {
                    if (i2 != 22) {
                        switch (i2) {
                            case 26:
                                if (z2) {
                                    return new IntegratedLoginDialogFragment();
                                }
                                return new IntegratedLoginFragment();
                            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                                if (z2) {
                                    return new TrustedEnvLoginDialogFragment();
                                }
                                return new TrustedEnvLoginFragment();
                            case 28:
                                if (z2) {
                                    return new DialogSmsLoginInputPhoneFragmentV2();
                                }
                                return new PhoneSmsLoginInputPhoneFragmentV2();
                            case 29:
                                if (z2) {
                                    return new DialogSmsLoginInputSmsFragmentV2();
                                }
                                return new PhoneSmsLoginInputSmsFragmentV2();
                            case 30:
                                return new AccountOverseasEmailInputCodeContainerFragment();
                            case 31:
                                return new PhonePasswordLoginFragmentV2();
                            case 32:
                                if (z2) {
                                    return new OneKeyLoginDialogFragment();
                                }
                                return new OneKeyLoginFragmentV2();
                            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                                return new FindPasswordFragment();
                            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                                return new AccountOverseasEmailFindPasswordFragment();
                            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                                return new C0V4D();
                            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                                return new SafeMobileBindFragment();
                            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                                return new UpdatePasswordFragment();
                            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                                return new ChooseResetPasswordFragment();
                            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                                return new ResetPasswordByTicketFragment();
                            default:
                                if (z2) {
                                    return new DialogSmsLoginInputPhoneFragmentV2();
                                }
                                return new PhoneSmsLoginInputPhoneFragmentV2();
                        }
                    }
                    return new ChooseSubAccountFragment();
                }
                if (loginFlowFactory.LJI()) {
                    return new AccountEmailPasswordContainerFragment();
                }
                return new EmailPasswordLoginFragmentV2();
            }
            return new AccountOverseasEmailInputEmailContainerFragment();
        }
        return (BaseAccountFlowFragment) callScope.getCallResult().value;
    }
}
