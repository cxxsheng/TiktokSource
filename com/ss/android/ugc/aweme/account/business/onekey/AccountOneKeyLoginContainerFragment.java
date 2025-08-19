package com.ss.android.ugc.aweme.account.business.onekey;

import X.AnonymousClass0181;
import X.C0V5I;
import X.C0VAC;
import X.C0VAD;
import X.C0VAE;
import X.C0VAF;
import X.C0VBA;
import X.C0VBB;
import X.C0VBD;
import X.C0VBE;
import X.C0VD0;
import X.C0VEJ;
import X.C0VJ6;
import X.C0VLS;
import X.C0VMS;
import X.C0X1W;
import X.C793460Uxh;
import X.C793650Uy0;
import X.C797620VAn;
import X.C797750VBa;
import X.C797760VBb;
import X.C799900VJh;
import X.InterfaceC798150VCo;
import Y.AActionS583S0100000_19;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS56S0100000_19;
import android.content.Context;
import android.os.Bundle;
import android.text.Spannable;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.bean.OneLoginPhoneBean;
import com.ss.android.ugc.aweme.account.business.common.AccountSpannableFactory;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.experiment.AccountPhoneSmsMethodStyleExp;
import com.ss.android.ugc.aweme.account.business.integration.ui.IntegratedLoginFragmentDelegate;
import com.ss.android.ugc.aweme.account.business.login.loginpriority.DowngradeType;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import com.ss.android.ugc.aweme.account.business.prefetchphone.PrefetchPhoneService;
import com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyProtocolComponent;
import com.ss.android.ugc.aweme.account.business.ui.AccountRootComponent;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.monitor.AccountTimeConsumingMonitor;
import com.ss.android.ugc.aweme.account.ui.dialog.AccountStatusViewDialog;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class AccountOneKeyLoginContainerFragment extends BaseAccountLoginFragment implements C0VBD, InterfaceC798150VCo {
    public static final /* synthetic */ KProperty<Object>[] g1;
    public OneLoginPhoneBean H0;
    public boolean L0;
    public boolean P0;
    public long V0;

    /* renamed from: Y, reason: collision with root package name */
    public long f8399Y;
    public C0VBA Z;
    public AccountStatusViewDialog b1;
    public final Step R = Step.ONE_KEY_LOGIN;
    public final C0VBB S = new C0VBB(this);
    public final C0VAC T = new C0VAC(this);
    public final C0VAD U = new C0VAD(this);
    public final C0VAE V = new C0VAE(this);
    public final C0VAF W = new C0VAF(this);

    /* renamed from: X, reason: collision with root package name */
    public final boolean f8398X = true;

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "AccountOneKeyLoginContainerFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/onekey/AccountOneKeyLoginContainerFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "AccountOneKeyLoginContainerFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getSuggestMethod() {
        return "one_click";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final boolean kW(JSONObject extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        return false;
    }

    @Override // X.InterfaceC798150VCo
    public final boolean lb() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onInterceptError(JSONObject extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final Step aW() {
        return this.R;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final boolean eW() {
        return this.f8398X;
    }

    @Override // X.C0VBD
    public final long lc() {
        return this.V0;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final Integer HV() {
        return Integer.valueOf(R.string.__res_0x7f1154a1);
    }

    @Override // X.C0VBD
    public final void LLLJL() {
        C0X1W.LIZ(this.b1);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final DuxAccountActionButton gW() {
        return oW();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final Function0<Unit> zV() {
        return new ALambdaS850S0100000_19(this, 201);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return String.valueOf(Step.ONE_KEY_LOGIN.getValue());
    }

    public final DuxAccountActionButton oW() {
        return (DuxAccountActionButton) this.W.getValue(this, g1[4]);
    }

    public final DuxTextView pW() {
        return (DuxTextView) this.U.getValue(this, g1[2]);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final int getLayout() {
        if (!KV() || !fW()) {
            return R.layout.__res_0x7f0d03ba;
        }
        return R.layout.__res_0x7f0d03bb;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getPanelType() {
        if (fW()) {
            if (KV()) {
                return "window";
            }
            return "halfscreen";
        }
        return "fullscreen";
    }

    @Override // X.C0VBD
    public final void onPrefetchPhoneFailed() throws JSONException {
        DowngradeType downgradeType = DowngradeType.UNKNOWN;
        cW().LIZ(this.R, this);
        Lazy<AccountTimeConsumingMonitor> lazy = AccountTimeConsumingMonitor.LJI;
        C793460Uxh.LIZ().LIZ.LIZ(Step.ONE_KEY_LOGIN);
        rW("fail");
    }

    @Override // X.InterfaceC798150VCo
    public final C0VD0 AC() {
        if (fW()) {
            return new C0VD0(-1, -1, -1, -1, -1, 96);
        }
        return new C0VD0(R.id.theme_background_image, R.id._0f5_res_0x7f0aac5a, R.id.login, R.id.title, R.id.e88, 96);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean TV() {
        if (KV() && UIUtils.getScreenHeight(getContext()) >= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, AnonymousClass0181.LIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
            return true;
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AccountOneKeyLoginContainerFragment.class, "privacyProtocolComponent", "getPrivacyProtocolComponent()Lcom/ss/android/ugc/aweme/account/business/ui/AccountPrivacyProtocolComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AccountOneKeyLoginContainerFragment.class, "loginOtherAccountsView", "getLoginOtherAccountsView()Lcom/bytedance/dux/text/DuxTextView;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AccountOneKeyLoginContainerFragment.class, "phoneNumberView", "getPhoneNumberView()Lcom/bytedance/dux/text/DuxTextView;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AccountOneKeyLoginContainerFragment.class, MiPushMessage.KEY_TITLE, "getTitle()Lcom/bytedance/dux/text/DuxTextView;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(AccountOneKeyLoginContainerFragment.class, "login", "getLogin()Lcom/ss/android/ugc/aweme/account/business/ui/DuxAccountActionButton;", 0);
        Reflection.property1(propertyReference1Impl5);
        g1 = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final void YV() {
        String from;
        String from2;
        String mobile;
        C0VAE c0vae = this.V;
        KProperty<Object>[] kPropertyArr = g1;
        View view = (View) c0vae.getValue(this, kPropertyArr[3]);
        if (view != null) {
            ViewExtensionsKt.LJIIIIZZ(view);
        }
        DuxTextView duxTextViewPW = pW();
        if (duxTextViewPW != null) {
            ViewExtensionsKt.LJIIIIZZ(duxTextViewPW);
        }
        DuxTextView duxTextViewPW2 = pW();
        if (duxTextViewPW2 != null) {
            OneLoginPhoneBean oneLoginPhoneBean = this.H0;
            if (oneLoginPhoneBean != null) {
                mobile = oneLoginPhoneBean.getMobile();
            } else {
                mobile = null;
            }
            duxTextViewPW2.setText(mobile);
        }
        DuxAccountActionButton duxAccountActionButtonOW = oW();
        if (duxAccountActionButtonOW != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxAccountActionButtonOW, new ACListenerS56S0100000_19(this, 10));
            duxAccountActionButtonOW.setEnabled(true);
        }
        View view2 = (View) this.T.getValue(this, kPropertyArr[1]);
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 1268));
        }
        AccountPrivacyProtocolComponent accountPrivacyProtocolComponent = (AccountPrivacyProtocolComponent) this.S.getValue(this, kPropertyArr[0]);
        if (accountPrivacyProtocolComponent != null) {
            boolean z = this.P0;
            OneLoginPhoneBean oneLoginPhoneBean2 = this.H0;
            String str = "";
            if (oneLoginPhoneBean2 == null || (from = oneLoginPhoneBean2.getFrom()) == null) {
                from = "";
            }
            Lazy lazy = AccountSpannableFactory.LIZ;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            String strLIZ = C797760VBb.LIZ(from);
            C0VMS.LIZIZ();
            KV();
            Spannable spannableLJI = AccountSpannableFactory.LJI(contextRequireContext, strLIZ, 112);
            OneLoginPhoneBean oneLoginPhoneBean3 = this.H0;
            if (oneLoginPhoneBean3 != null && (from2 = oneLoginPhoneBean3.getFrom()) != null) {
                str = from2;
            }
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            String strLIZ2 = C797760VBb.LIZ(str);
            C0VMS.LIZIZ();
            KV();
            accountPrivacyProtocolComponent.D1(this, new C797620VAn(z, spannableLJI, AccountSpannableFactory.LJI(contextRequireContext2, strLIZ2, 112), Boolean.TRUE, 24), new ALambdaS903S0100000_19(this, 168));
        }
        AccountRootComponent accountRootComponentDW = dW();
        if (accountRootComponentDW != null) {
            accountRootComponentDW.LJ(this, new C799900VJh(null, 63), new ALambdaS903S0100000_19(this, 169));
        }
        if (fW()) {
            TextView textView = (TextView) this.V.getValue(this, kPropertyArr[3]);
            if (textView != null) {
                textView.setText(C0VJ6.LIZ(getArguments()));
            }
        } else if (!BV().LIZ()) {
            NV((TextView) this.V.getValue(this, kPropertyArr[3]), null);
        }
        Lazy<AccountTimeConsumingMonitor> lazy2 = AccountTimeConsumingMonitor.LJI;
        C793460Uxh.LIZ().LIZ.LIZIZ(getEnterFrom(), getEnterMethod(), Step.ONE_KEY_LOGIN, null);
        rW("success");
    }

    @Override // X.C0VBD
    public final void Bu(OneLoginPhoneBean phoneBean) {
        Intrinsics.checkNotNullParameter(phoneBean, "phoneBean");
        this.H0 = phoneBean;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        OneLoginPhoneBean oneLoginPhoneBean = this.H0;
        if (oneLoginPhoneBean != null) {
            outState.putSerializable("one_key_phone_info", oneLoginPhoneBean);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!C0VBE.LIZ()) {
            DowngradeType downgradeType = DowngradeType.UNKNOWN;
            cW().LIZ(this.R, this);
        } else {
            this.f8399Y = System.currentTimeMillis();
            this.Z = new C0VBA(this, this);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void showErrorToast(String message) {
        Bundle arguments;
        Intrinsics.checkNotNullParameter(message, "message");
        Lazy lazy = AccountPhoneSmsMethodStyleExp.LIZ;
        if ((((Number) lazy.getValue()).intValue() == 2 || ((Number) lazy.getValue()).intValue() == 0) && (arguments = getArguments()) != null) {
            arguments.putBoolean("use_container", true);
        }
        cW().LIZ(this.R, this);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final void lW(int i) {
        DuxTextView duxTextViewPW;
        super.lW(i);
        if (i != 1) {
            if (i == 2 && (duxTextViewPW = pW()) != null) {
                ViewExtensionFunctionsKt.setMargin(duxTextViewPW, -1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 80, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), -1, -1);
                return;
            }
            return;
        }
        DuxTextView duxTextViewPW2 = pW();
        if (duxTextViewPW2 == null) {
            return;
        }
        ViewExtensionFunctionsKt.setMargin(duxTextViewPW2, -1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, CameraPositionSearchWaitTime.DEFAULT, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), -1, -1);
    }

    public final void rW(String str) {
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("enter_from", getEnterFrom());
        c793650Uy0.LJFF("enter_method", getEnterMethod());
        c793650Uy0.LJFF("result", str);
        c793650Uy0.LIZIZ(System.currentTimeMillis() - this.f8399Y, "duration");
        Lazy<PrefetchPhoneService> lazy = PrefetchPhoneService.LJII;
        c793650Uy0.LJFF("phone_info_from", C0VEJ.LIZ().LIZLLL.LIZJ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("one_key_login_show_result", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.onekey.AccountOneKeyLoginContainerFragment", "com.ss.android.ugc.aweme.account.business.onekey.AccountOneKeyLoginContainerFragment", "mobCurrentPageShowToUser", "(Ljava/lang/String;)V", "0");
    }

    @Override // X.C0VBD
    public final void updateViewWithPhoneInfo(OneLoginPhoneBean phoneBean) {
        String from;
        Intrinsics.checkNotNullParameter(phoneBean, "phoneBean");
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        C0VLS.LIZ.getClass();
        HashMap<String, String> mapLIZ = C0VLS.LIZ(phoneBean);
        int i = C797750VBa.LIZ;
        OneLoginPhoneBean oneLoginPhoneBean = this.H0;
        if (oneLoginPhoneBean != null) {
            from = oneLoginPhoneBean.getFrom();
        } else {
            from = null;
        }
        if (C797750VBa.LIZ(from)) {
            mapLIZ.put("trust_one_click_is_show", ProfileManager.VERSION);
            mapLIZ.put("carrier_mask_login_is_show", ProfileManager.VERSION);
        }
        appendCommonParams(c793650Uy0, mapLIZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("login_notify", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.onekey.AccountOneKeyLoginContainerFragment", "com.ss.android.ugc.aweme.account.business.onekey.AccountOneKeyLoginContainerFragment", "updateViewWithPhoneInfo", "(Lcom/ss/android/ugc/aweme/account/bean/OneLoginPhoneBean;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final void ZV(Step nextStep, Bundle bundle) {
        Intrinsics.checkNotNullParameter(nextStep, "nextStep");
        super.ZV(nextStep, bundle);
        if (bundle == null && (bundle = getArguments()) == null) {
            bundle = new Bundle();
        }
        C0V5I.LJII(this, nextStep, Boolean.TRUE, Boolean.FALSE, bundle);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final void jW(Step nextStep, Bundle bundle) {
        Intrinsics.checkNotNullParameter(nextStep, "nextStep");
        super.jW(nextStep, bundle);
        if (bundle == null && (bundle = getArguments()) == null) {
            bundle = new Bundle();
        }
        bundle.putInt("trigger", 0);
        C0V5I.LJII(this, nextStep, null, null, bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0085  */
    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(final android.view.View r14, android.os.Bundle r15) {
        /*
            Method dump skipped, instructions count: 311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.business.onekey.AccountOneKeyLoginContainerFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onInterceptError(int i, String str, Scene scene, Step step, JSONObject extra) {
        OneLoginPhoneBean oneLoginPhoneBean;
        String fromMobLabel;
        Object obj;
        String errorMsg = str;
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (extra.optBoolean("flag_id") && (oneLoginPhoneBean = this.H0) != null) {
            if (extra.optBoolean("flag_id")) {
                this.L0 = true;
                C793650Uy0 c793650Uy0 = new C793650Uy0();
                Pair[] pairArr = new Pair[8];
                pairArr[0] = TuplesKt.to("login_method", "one_click");
                pairArr[1] = TuplesKt.to("carrier_verify_type", LiveAudienceAvatarConfig.DEFAULT);
                pairArr[2] = TuplesKt.to("platform", "carrier_one_click");
                OneLoginPhoneBean oneLoginPhoneBean2 = this.H0;
                if (oneLoginPhoneBean2 != null) {
                    fromMobLabel = oneLoginPhoneBean2.getFromMobLabel();
                } else {
                    fromMobLabel = null;
                }
                pairArr[3] = TuplesKt.to("carrier", fromMobLabel);
                String str2 = ProfileManager.VERSION;
                pairArr[4] = TuplesKt.to("is_intermediate_process", ProfileManager.VERSION);
                if (!OneKeyLoginUtils.LJI()) {
                    obj = "0";
                } else {
                    obj = ProfileManager.VERSION;
                }
                pairArr[5] = TuplesKt.to("carrier_token_is_cache", obj);
                pairArr[6] = TuplesKt.to("carrier_token_cache_source", OneKeyLoginUtils.LIZJ());
                if (!OneKeyLoginUtils.LJFF()) {
                    str2 = "0";
                }
                pairArr[7] = TuplesKt.to("carrier_token_cache_is_prefetching", str2);
                appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(pairArr));
                Map<String, String> map = c793650Uy0.LIZ;
                Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
                AccountMobHelper.LJIILIIL(map);
                NetworkHelper.LJIJI(this, oneLoginPhoneBean).doOnComplete(new AActionS583S0100000_19(this, 29)).LJIIL();
            }
            return true;
        }
        if (IntegratedLoginFragmentDelegate.r.contains(Integer.valueOf(i))) {
            if (CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{6, 999}).contains(Integer.valueOf(i))) {
                errorMsg = "请先检查网络连接后重试";
            }
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            DuxToastV2.makeShowSystemToast$default(duxToastV2, fragmentActivityRequireActivity, errorMsg, null, null, 0, false, null, false, 252, null);
            return true;
        }
        return super.onInterceptError(i, errorMsg, scene, step, extra);
    }
}
