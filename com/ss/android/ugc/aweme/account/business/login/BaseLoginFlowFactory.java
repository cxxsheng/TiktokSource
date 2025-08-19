package com.ss.android.ugc.aweme.account.business.login;

import X.C0V3W;
import X.C0V4E;
import X.C0V5E;
import X.C0V9Y;
import X.C0VA1;
import X.C0XNL;
import X.C793580Uxt;
import X.C793650Uy0;
import X.C795630V2w;
import X.C799380VHh;
import X.ViewOnClickListenerC797480V9z;
import Y.AActionS583S0100000_19;
import Y.AConsumerS106S0100000_19;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.authorize.AuthorizeFragment;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.experiment.AccountPhoneSmsMethodStyleExp;
import com.ss.android.ugc.aweme.account.business.lark.LarkAuthCodeLoginFragment;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import com.ss.android.ugc.aweme.account.business.onekey.OneKeyForceBindFragment;
import com.ss.android.ugc.aweme.account.business.onekey.OneKeyThirdLoginForceBindFragment;
import com.ss.android.ugc.aweme.account.business.onekey.dialog.OneKeyLoginDialogFragment;
import com.ss.android.ugc.aweme.account.business.password.AccountOverseasSetPasswordFragment;
import com.ss.android.ugc.aweme.account.business.password.SetPasswordFragment;
import com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountEmailPasswordContainerFragment;
import com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountOverseasEmailInputEmailContainerFragment;
import com.ss.android.ugc.aweme.account.business.phone.maillogin.EmailPasswordLoginFragmentV2;
import com.ss.android.ugc.aweme.account.business.phone.maillogin.forcebind.EmailOneKeyForceBindFragment;
import com.ss.android.ugc.aweme.account.business.phone.maillogin.forcebind.EmailSmsForceBindFragment;
import com.ss.android.ugc.aweme.account.business.phone.passwordlogin.VerifyUnreliableDeviceFragment;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.AccountSmsInputPhoneContainerFragment;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.PhoneSmsForceBindFragment;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.PhoneSmsThirdLoginForceBindFragment;
import com.ss.android.ugc.aweme.account.business.phone.upsmslogin.UpSmsLoginFragment;
import com.ss.android.ugc.aweme.account.business.qrcode.AccountQrCodeLoginContainerFragment;
import com.ss.android.ugc.aweme.account.business.qrsms.newqrsms.AccountQrSmsLoginContainerFragment;
import com.ss.android.ugc.aweme.account.business.settings.AccountPadScreenSizeSettings;
import com.ss.android.ugc.aweme.account.business.subaccount.ChooseSubAccountFragment;
import com.ss.android.ugc.aweme.account.business.subaccount.CreateSubAccountFragment;
import com.ss.android.ugc.aweme.account.business.trusted.TrustedEnvLoginDialogFragment;
import com.ss.android.ugc.aweme.account.business.twiceaccount.TwiceAccountConfirmFragment;
import com.ss.android.ugc.aweme.account.business.ui.AccountActionState;
import com.ss.android.ugc.aweme.account.business.ui.AccountCountDownView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPhoneSmsView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyView;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.business.unusablecheck.UnusableCheckFragment;
import com.ss.android.ugc.aweme.account.business.verify.BaseSmsVerifyFragment;
import com.ss.android.ugc.aweme.account.business.verify.VerifyInputCodeFragment;
import com.ss.android.ugc.aweme.account.business.verify.VerifyPhonePasswordFragment;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class BaseLoginFlowFactory {
    public final boolean LIZ = PadCommonServiceImpl.LIZJ().isPad();
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(214));

    public BaseAccountFlowFragment LIZLLL(Step step, Bundle bundle) {
        throw null;
    }

    public final boolean LJI() {
        DuxWindowAdaptManager.INSTANCE.getClass();
        AvailableWindowSize availableWindowSizeLJI = DuxWindowAdaptManager.LJI(null);
        float width = availableWindowSizeLJI.getWidth();
        float height = availableWindowSizeLJI.getHeight();
        AccountPadScreenSizeSettings.AccountScreenSizeConfig accountScreenSizeConfig = AccountPadScreenSizeSettings.LIZ;
        if ((width >= accountScreenSizeConfig.getWidth() || height >= accountScreenSizeConfig.getHeight()) && this.LIZ) {
            return true;
        }
        return false;
    }

    public static BaseAccountLoginFragment LJ(boolean z) {
        if (z) {
            return new AccountSmsInputPhoneContainerFragment();
        }
        Lazy lazy = AccountPhoneSmsMethodStyleExp.LIZ;
        if (((Number) lazy.getValue()).intValue() == 1) {
            return new AccountQrSmsLoginContainerFragment();
        }
        if (((Number) lazy.getValue()).intValue() == 2) {
            return new AccountQrCodeLoginContainerFragment();
        }
        return new AccountSmsInputPhoneContainerFragment();
    }

    /* JADX WARN: Type inference failed for: r0v19, types: [T, java.util.Map] */
    public static BaseAccountFlowFragment LIZ(BaseAccountFlowFragment baseAccountFlowFragment) {
        Object objNewInstance;
        C799380VHh c799380VHh = C799380VHh.LIZ;
        if (IPadCommonServiceDelegate.INSTANCE.isPad()) {
            DuxWindowAdaptManager.INSTANCE.getClass();
            if (DuxWindowAdaptManager.LJIILL()) {
                LoginFlowFactory.LIZJ.getClass();
                if ((baseAccountFlowFragment instanceof BaseAccountFlowDialogFragment) || (baseAccountFlowFragment instanceof OneKeyLoginDialogFragment) || (baseAccountFlowFragment instanceof TrustedEnvLoginDialogFragment)) {
                    C793650Uy0 c793650Uy0 = new C793650Uy0();
                    c793650Uy0.LIZLLL("fragment_name", baseAccountFlowFragment.getFragmentName());
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("pad_dialog_to_full_screen_page_fragment_name", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.login.BaseLoginFlowFactory", "com.ss.android.ugc.aweme.account.business.login.BaseLoginFlowFactory", "checkPadDialogToFullScreenPage", "(Lcom/ss/android/ugc/aweme/account/business/common/BaseAccountFlowFragment;)Lcom/ss/android/ugc/aweme/account/business/common/BaseAccountFlowFragment;", "0");
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope.getHasMatched()) {
                        CallResult callResult = callScope.getCallResult();
                        Object value = LoginFlowFactory.LJ.getValue();
                        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.collections.MutableMap<java.lang.Class<*>, java.lang.Class<*>>");
                        callResult.value = TypeIntrinsics.asMutableMap(value);
                    }
                    Class cls = (Class) ((Map) callScope.getCallResult().value).get(baseAccountFlowFragment.getClass());
                    FunctoolsKt.LIZIZ(c799380VHh);
                    if (cls == null) {
                        objNewInstance = null;
                    } else {
                        try {
                            objNewInstance = cls.newInstance();
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.bu.log4.bas99", "chpadditfuscrpag", "java/lang/Throwable", ProfileManager.VERSION);
                            AccountLog.LIZJ(FunctoolsKt.LIZIZ(C799380VHh.LIZ), "checkPadDialogToFullScreenPage(), error: " + th);
                        }
                    }
                    Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment");
                    return (BaseAccountFlowFragment) objNewInstance;
                }
            }
        }
        return baseAccountFlowFragment;
    }

    public static void LJFF(Step step, Bundle bundle) {
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (step != Step.CHOOSE_MULTI_ACCOUNT) {
            bundle.putInt("current_show_page", step.getValue());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /* JADX WARN: Type inference failed for: r0v38, types: [T, X.0V9g] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment LIZIZ(android.os.Bundle r8, java.lang.String r9) {
        /*
            Method dump skipped, instructions count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.business.login.BaseLoginFlowFactory.LIZIZ(android.os.Bundle, java.lang.String):com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final BaseAccountFlowFragment LIZJ(Step step, Bundle bundle) {
        BaseAccountFlowFragment authorizeFragment;
        T larkAuthCodeLoginFragment;
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        LJFF(step, bundle);
        bundle.getBoolean("SHOW_HALF_PAGE_WHEN_LOGIN");
        int[] iArr = C0V3W.LIZ;
        switch (iArr[step.ordinal()]) {
            case 1:
                authorizeFragment = new AuthorizeFragment();
                break;
            case 2:
                authorizeFragment = new OneKeyForceBindFragment();
                break;
            case 3:
                authorizeFragment = new PhoneSmsForceBindFragment();
                break;
            case 4:
                authorizeFragment = new VerifyUnreliableDeviceFragment();
                break;
            case 5:
                authorizeFragment = new UpSmsLoginFragment();
                break;
            case 6:
                authorizeFragment = new C0V5E();
                break;
            case 7:
                authorizeFragment = new VerifyInputCodeFragment();
                break;
            case 8:
                authorizeFragment = new VerifyPhonePasswordFragment();
                break;
            case 9:
                authorizeFragment = new AuthorizeFragment();
                break;
            case 10:
                authorizeFragment = new UnusableCheckFragment();
                break;
            case 11:
                authorizeFragment = new OneKeyThirdLoginForceBindFragment();
                break;
            case 12:
                authorizeFragment = new PhoneSmsThirdLoginForceBindFragment();
                break;
            case 13:
                String strOptString = null;
                try {
                    String string = bundle.getString("key_response");
                    if (string != null) {
                        JSONObject jSONObjectOptJSONObject = new JSONObject(string).optJSONObject("data");
                        if (jSONObjectOptJSONObject != null) {
                            strOptString = jSONObjectOptJSONObject.optString("account");
                        }
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.log4.bas99", "chotwi1acc1fr", "org/json/JSONException", ProfileManager.VERSION);
                }
                if (GsonUtil.toList(strOptString, C0VA1[].class).size() <= 1) {
                    authorizeFragment = new ViewOnClickListenerC797480V9z();
                    break;
                } else {
                    authorizeFragment = new TwiceAccountConfirmFragment();
                    break;
                }
            case 14:
                authorizeFragment = new AccountOverseasEmailInputEmailContainerFragment();
                break;
            case 15:
                if (LJI()) {
                    authorizeFragment = new AccountEmailPasswordContainerFragment();
                    break;
                } else {
                    authorizeFragment = new EmailPasswordLoginFragmentV2();
                    break;
                }
            case 16:
                authorizeFragment = new EmailOneKeyForceBindFragment();
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                authorizeFragment = new EmailSmsForceBindFragment();
                break;
            case 18:
                authorizeFragment = new SetPasswordFragment();
                break;
            case 19:
                authorizeFragment = new AccountOverseasSetPasswordFragment();
                break;
            case 20:
                authorizeFragment = new C0V9Y();
                break;
            default:
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    CallResult callResult = callScope.getCallResult();
                    switch (iArr[step.ordinal()]) {
                        case 21:
                            larkAuthCodeLoginFragment = new LarkAuthCodeLoginFragment();
                            break;
                        case MotionEventCompat.AXIS_GAS /* 22 */:
                            larkAuthCodeLoginFragment = new ChooseSubAccountFragment();
                            break;
                        case MotionEventCompat.AXIS_BRAKE /* 23 */:
                            larkAuthCodeLoginFragment = new BaseSmsVerifyFragment() { // from class: X.0V4E
                                public Map<Integer, View> N = new LinkedHashMap();

                                @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
                                public final String getFragmentName() {
                                    return "VerifyCurrentMobileCodeFragment";
                                }

                                @Override // com.ss.android.ugc.aweme.account.business.verify.BaseSmsVerifyFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                                public final String getSceneFullName() {
                                    return "com/ss/android/ugc/aweme/account/business/verify/VerifyCurrentMobileCodeFragment";
                                }

                                @Override // com.ss.android.ugc.aweme.account.business.verify.BaseSmsVerifyFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                                public final String getSceneSimpleName() {
                                    return "VerifyCurrentMobileCodeFragment";
                                }

                                @Override // com.ss.android.ugc.aweme.account.business.verify.BaseSmsVerifyFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
                                public final void _$_clearFindViewByIdCache() {
                                    this.N.clear();
                                }

                                @Override // com.ss.android.ugc.aweme.account.business.verify.BaseSmsVerifyFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
                                public final void onDestroyView() {
                                    super.onDestroyView();
                                    _$_clearFindViewByIdCache();
                                }

                                @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
                                public final String VV() {
                                    return String.valueOf(Step.VERIFY_CURRENT_MOBILE_CODES.getValue());
                                }

                                @Override // com.ss.android.ugc.aweme.account.business.verify.BaseSmsVerifyFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
                                public final View _$_findCachedViewById(int i) {
                                    if (this.N == null) {
                                        this.N = new LinkedHashMap();
                                    }
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.N.get(Integer.valueOf(i));
                                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                                        View view = getView();
                                        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                                            this.N.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                                        } else {
                                            return null;
                                        }
                                    }
                                    return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                                }

                                @Override // com.ss.android.ugc.aweme.account.business.verify.BaseSmsVerifyFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
                                public final void onViewCreated(View view, Bundle bundle2) {
                                    String string2;
                                    AccountCountDownView countDownView;
                                    DmtTextView actionView;
                                    Intrinsics.checkNotNullParameter(view, "view");
                                    super.onViewCreated(view, bundle2);
                                    if (getActivity() != null) {
                                        String bindPhone = AccountProxyService.userService().getCurUser().getBindPhone();
                                        String phoneCountryCode = AccountProxyService.userService().getPhoneCountryCode();
                                        TextView textView = (TextView) _$_findCachedViewById(R.id.l5z);
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append('+');
                                        sb.append(phoneCountryCode);
                                        sb.append(' ');
                                        sb.append(bindPhone);
                                        textView.setText(getString(R.string.__res_0x7f116700, StringBuilderCache.release(sb)));
                                    }
                                    C798560VEd.LIZ((AppCompatTextView) _$_findCachedViewById(R.id.title));
                                    _$_findCachedViewById(R.id.uom).setVisibility(8);
                                    AccountPrivacyView accountPrivacyView = (AccountPrivacyView) _$_findCachedViewById(R.id.uom);
                                    if (accountPrivacyView != null) {
                                        accountPrivacyView.LIZJ(this);
                                    }
                                    ((DuxAccountActionButton) _$_findCachedViewById(R.id.login)).LJ(getString(R.string.__res_0x7f1130a6), getString(R.string.__res_0x7f11854f), null);
                                    ((AccountPhoneSmsView) _$_findCachedViewById(R.id.yna)).setActionClickListener(new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.verify.VerifyCurrentMobileCodeFragment$setupViews$1
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view2) {
                                            ViewEventTracker.onViewClick(view2);
                                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                                LIZ(this, view2);
                                            } else {
                                                OperateMonitor.onClick(view2, VerifyCurrentMobileCodeFragment$setupViews$1.class.getName());
                                                LIZ(this, view2);
                                            }
                                        }

                                        public static void LIZ(VerifyCurrentMobileCodeFragment$setupViews$1 verifyCurrentMobileCodeFragment$setupViews$1, View view2) {
                                            boolean zL1;
                                            String simpleName;
                                            if (!((AccountPhoneSmsView) verifyCurrentMobileCodeFragment$setupViews$1.a._$_findCachedViewById(R.id.yna)).E1()) {
                                                C0V4E c0v4e = verifyCurrentMobileCodeFragment$setupViews$1.a;
                                                String string3 = c0v4e.getString(R.string.__res_0x7f11b7ee);
                                                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                                                c0v4e.showErrorToast(string3);
                                            } else {
                                                C0V4E c0v4e2 = verifyCurrentMobileCodeFragment$setupViews$1.a;
                                                Scene scene = Scene.VERIFY_CREDENTIAL;
                                                Step step2 = Step.VERIFY_CURRENT_MOBILE_CODES;
                                                AccountPhoneSmsView accountPhoneSmsView = (AccountPhoneSmsView) c0v4e2._$_findCachedViewById(R.id.yna);
                                                if (accountPhoneSmsView != null) {
                                                    zL1 = accountPhoneSmsView.L1();
                                                } else {
                                                    zL1 = false;
                                                }
                                                NetworkHelper.LJJIIJZLJL(c0v4e2, "", scene, step2, null, null, 0, zL1, null, null, null, false, null, null, null, null, 65392).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(verifyCurrentMobileCodeFragment$setupViews$1.a, 374), 100)).LJIIL();
                                            }
                                            try {
                                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                    String strLIZ = v2.LIZ();
                                                    StringBuilder sb2 = new StringBuilder();
                                                    sb2.append(System.currentTimeMillis());
                                                    sb2.append(",2,");
                                                    sb2.append(verifyCurrentMobileCodeFragment$setupViews$1.toString());
                                                    sb2.append(',');
                                                    if (view2 == null) {
                                                        simpleName = null;
                                                    } else {
                                                        simpleName = view2.getClass().getSimpleName();
                                                    }
                                                    sb2.append(simpleName);
                                                    sb2.append(',');
                                                    sb2.append(strLIZ);
                                                    C0XNL.LIZJ.LIZ(sb2.toString());
                                                }
                                            } catch (Exception e2) {
                                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ac.bu.ver.VerifyCurrentMobileCodeFragment$setupViews$1", "com_ss_android_ugc_aweme_account_business_verify_VerifyCurrentMobileCodeFragment$setupViews$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                            }
                                        }
                                    });
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.login), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.verify.VerifyCurrentMobileCodeFragment$setupViews$2
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view2) {
                                            ViewEventTracker.onViewClick(view2);
                                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                                LIZ(this, view2);
                                            } else {
                                                OperateMonitor.onClick(view2, VerifyCurrentMobileCodeFragment$setupViews$2.class.getName());
                                                LIZ(this, view2);
                                            }
                                        }

                                        public static void LIZ(VerifyCurrentMobileCodeFragment$setupViews$2 verifyCurrentMobileCodeFragment$setupViews$2, View view2) {
                                            String string3;
                                            verifyCurrentMobileCodeFragment$setupViews$2.a._$_findCachedViewById(R.id.hv7).setVisibility(8);
                                            String simpleName = null;
                                            if (((DuxAccountActionButton) verifyCurrentMobileCodeFragment$setupViews$2.a._$_findCachedViewById(R.id.login)).e == AccountActionState.NORMAL) {
                                                if (!NetworkUtils.isNetworkAvailable(verifyCurrentMobileCodeFragment$setupViews$2.a.getContext())) {
                                                    DmtToast.makeNegativeToast(verifyCurrentMobileCodeFragment$setupViews$2.a.getContext(), R.string.network_unavailable).show();
                                                } else {
                                                    ((DuxAccountActionButton) verifyCurrentMobileCodeFragment$setupViews$2.a._$_findCachedViewById(R.id.login)).setState(AccountActionState.LOADING);
                                                    String enterFrom = verifyCurrentMobileCodeFragment$setupViews$2.a.getEnterFrom();
                                                    String enterMethod = verifyCurrentMobileCodeFragment$setupViews$2.a.getEnterMethod();
                                                    Bundle arguments = verifyCurrentMobileCodeFragment$setupViews$2.a.getArguments();
                                                    if (arguments == null || (string3 = arguments.getString("verify_scene")) == null) {
                                                        string3 = "";
                                                    }
                                                    C795630V2w.LIZJ(enterFrom, enterMethod, string3, null);
                                                    C0V4E c0v4e = verifyCurrentMobileCodeFragment$setupViews$2.a;
                                                    Scene scene = Scene.VERIFY_CREDENTIAL;
                                                    Step step2 = Step.VERIFY_CURRENT_MOBILE_CODES;
                                                    String code = ((AccountPhoneSmsView) c0v4e._$_findCachedViewById(R.id.yna)).getSmsCode();
                                                    Intrinsics.checkNotNullParameter(scene, "scene");
                                                    Intrinsics.checkNotNullParameter(step2, "step");
                                                    Intrinsics.checkNotNullParameter(code, "code");
                                                    NetworkHelper.LJJIII(c0v4e, new C793580Uxt(c0v4e, "/passport/mobile/validate_code/", MapsKt__MapsKt.mapOf(TuplesKt.to("mix_mode", ProfileManager.VERSION), TuplesKt.to("type", StringUtils.encryptWithXor(String.valueOf(NetworkHelper.LJJIIZI(step2)))), TuplesKt.to("code", StringUtils.encryptWithXor(code))), scene, step2, (HashMap) null, 96)).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(verifyCurrentMobileCodeFragment$setupViews$2.a, 375), 100)).doOnComplete(new AActionS583S0100000_19(verifyCurrentMobileCodeFragment$setupViews$2.a, 94)).LJIIL();
                                                }
                                            }
                                            try {
                                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                    String strLIZ = v2.LIZ();
                                                    StringBuilder sb2 = new StringBuilder();
                                                    sb2.append(System.currentTimeMillis());
                                                    sb2.append(",2,");
                                                    sb2.append(verifyCurrentMobileCodeFragment$setupViews$2.toString());
                                                    sb2.append(',');
                                                    if (view2 != null) {
                                                        simpleName = view2.getClass().getSimpleName();
                                                    }
                                                    sb2.append(simpleName);
                                                    sb2.append(',');
                                                    sb2.append(strLIZ);
                                                    C0XNL.LIZJ.LIZ(sb2.toString());
                                                }
                                            } catch (Exception e2) {
                                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ac.bu.ver.VerifyCurrentMobileCodeFragment$setupViews$2", "com_ss_android_ugc_aweme_account_business_verify_VerifyCurrentMobileCodeFragment$setupViews$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                            }
                                        }
                                    });
                                    AccountPhoneSmsView accountPhoneSmsView = (AccountPhoneSmsView) _$_findCachedViewById(R.id.yna);
                                    if (accountPhoneSmsView != null && (countDownView = accountPhoneSmsView.getCountDownView()) != null && (actionView = countDownView.getActionView()) != null) {
                                        actionView.performClick();
                                    }
                                    String enterFrom = getEnterFrom();
                                    String enterMethod = getEnterMethod();
                                    Bundle arguments = getArguments();
                                    if (arguments == null || (string2 = arguments.getString("verify_scene")) == null) {
                                        string2 = "";
                                    }
                                    C795630V2w.LIZ(enterFrom, enterMethod, string2, null);
                                }

                                @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
                                public final boolean onInterceptError(int i, String errorMsg, Scene scene, Step step2, JSONObject extra) {
                                    String string2;
                                    Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                                    Intrinsics.checkNotNullParameter(scene, "scene");
                                    Intrinsics.checkNotNullParameter(step2, "step");
                                    Intrinsics.checkNotNullParameter(extra, "extra");
                                    String enterFrom = getEnterFrom();
                                    String enterMethod = getEnterMethod();
                                    Bundle arguments = getArguments();
                                    if (arguments == null || (string2 = arguments.getString("verify_scene")) == null) {
                                        string2 = "";
                                    }
                                    C795630V2w.LIZIZ(enterFrom, enterMethod, false, i, errorMsg, string2, null);
                                    return false;
                                }
                            };
                            break;
                        case 24:
                            larkAuthCodeLoginFragment = new CreateSubAccountFragment();
                            break;
                        default:
                            larkAuthCodeLoginFragment = LIZLLL(step, bundle);
                            break;
                    }
                    callResult.value = larkAuthCodeLoginFragment;
                }
                authorizeFragment = (BaseAccountFlowFragment) callScope.getCallResult().value;
                break;
        }
        return LIZ(authorizeFragment);
    }
}
