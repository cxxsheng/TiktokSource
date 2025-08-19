package com.ss.android.ugc.aweme.account.business.onekey;

import X.C0V1Q;
import X.C0V5I;
import X.C0V8Q;
import X.C0VBD;
import X.C0VBE;
import X.C0VC4;
import X.C0VEJ;
import X.C0VLS;
import X.C0VMS;
import X.C0VO9;
import X.C0X1W;
import X.C0XNL;
import X.C1256004p1;
import X.C1256104p2;
import X.C793460Uxh;
import X.C793650Uy0;
import X.C797750VBa;
import X.C797760VBb;
import X.InterfaceC798150VCo;
import X.RunnableC797920VBr;
import Y.AActionS583S0100000_19;
import Y.ACListenerS43S0100000_6;
import android.content.Context;
import android.os.Bundle;
import android.text.Spannable;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.bean.OneLoginPhoneBean;
import com.ss.android.ugc.aweme.account.business.common.AccountSpannableFactory;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.experiment.AccountOneKeyTokenPrefetchOpt;
import com.ss.android.ugc.aweme.account.business.login.loginpriority.DowngradeType;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import com.ss.android.ugc.aweme.account.business.onekey.ui.OneKeyLoginBottomView;
import com.ss.android.ugc.aweme.account.business.prefetchphone.PrefetchPhoneService;
import com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyView;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.business.ui.ThirdPartyClickListener;
import com.ss.android.ugc.aweme.account.business.ui.ThirdPartyVisibleController;
import com.ss.android.ugc.aweme.account.monitor.AccountTimeConsumingMonitor;
import com.ss.android.ugc.aweme.account.ui.dialog.AccountStatusViewDialog;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS195S1100000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public abstract class BaseOneKeyLogicFragment extends BaseAccountLoginFragment implements C0VBD, InterfaceC798150VCo {
    public long H0;
    public boolean L0;
    public OneLoginPhoneBean T;
    public C0V1Q<OneLoginPhoneBean> U;
    public AccountStatusViewDialog V;
    public AccountStatusViewDialog W;

    /* renamed from: X, reason: collision with root package name */
    public long f8401X;
    public boolean Z;
    public Map<Integer, View> R = new LinkedHashMap();
    public final Step S = Step.ONE_KEY_LOGIN;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f8402Y = true;
    public final Lazy P0 = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 205));

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/onekey/BaseOneKeyLogicFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseOneKeyLogicFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getSuggestMethod() {
        return "one_click";
    }

    @Override // X.InterfaceC798150VCo
    public boolean lb() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onInterceptError(JSONObject extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        return false;
    }

    public abstract void rW();

    public void uW() {
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final Step aW() {
        return this.S;
    }

    @Override // X.C0VBD
    public final long lc() {
        return this.f8401X;
    }

    @Override // X.C0VBD
    public final void LLLJL() {
        C0X1W.LIZ(this.V);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public void _$_clearFindViewByIdCache() {
        this.R.clear();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return String.valueOf(Step.ONE_KEY_LOGIN.getValue());
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final DuxAccountActionButton gW() {
        return (DuxAccountActionButton) _$_findCachedViewById(R.id.one_key_login);
    }

    @Override // X.C0VBD
    public final void onPrefetchPhoneFailed() throws JSONException {
        DowngradeType downgradeType = DowngradeType.UNKNOWN;
        tW();
        Lazy<AccountTimeConsumingMonitor> lazy = AccountTimeConsumingMonitor.LJI;
        C793460Uxh.LIZ().LIZ.LIZ(Step.ONE_KEY_LOGIN);
        sW("fail");
    }

    public Spannable oW() {
        String from;
        OneLoginPhoneBean oneLoginPhoneBean = this.T;
        if (oneLoginPhoneBean == null || (from = oneLoginPhoneBean.getFrom()) == null) {
            from = "";
        }
        Lazy lazy = AccountSpannableFactory.LIZ;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        String strLIZ = C797760VBb.LIZ(from);
        C0VMS.LIZIZ();
        KV();
        return AccountSpannableFactory.LJI(contextRequireContext, strLIZ, 112);
    }

    public final Spannable pW() {
        String from;
        OneLoginPhoneBean oneLoginPhoneBean = this.T;
        if (oneLoginPhoneBean == null || (from = oneLoginPhoneBean.getFrom()) == null) {
            from = "";
        }
        Lazy lazy = AccountSpannableFactory.LIZ;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        String strLIZ = C797760VBb.LIZ(from);
        C0VMS.LIZIZ();
        KV();
        return AccountSpannableFactory.LJI(contextRequireContext, strLIZ, 112);
    }

    public final void tW() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putBoolean("can_back_to_last_page", false);
        arguments.putBoolean("before_jump_finish_current", true);
        arguments.putInt("next_page_need_to_jump", Step.PHONE_SMS_LOGIN.getValue());
        notifyResult(arguments, 1);
    }

    @Override // X.C0VBD
    public final void Bu(OneLoginPhoneBean phoneBean) {
        Intrinsics.checkNotNullParameter(phoneBean, "phoneBean");
        this.T = phoneBean;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public boolean kW(JSONObject extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (this.S != Step.ONE_KEY_LOGIN) {
            return false;
        }
        String strOptString = extra.optString("platform");
        if (strOptString != null && strOptString.length() != 0) {
            return false;
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        OneLoginPhoneBean oneLoginPhoneBean = this.T;
        if (oneLoginPhoneBean != null) {
            outState.putSerializable("one_key_phone_info", oneLoginPhoneBean);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public void showErrorToast(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        DmtToast.makeNegativeToast(getContext(), message).show();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public View _$_findCachedViewById(int i) {
        if (this.R == null) {
            this.R = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.R.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.R.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        boolean zLIZ = C0VBE.LIZ();
        this.f8402Y = zLIZ;
        if (!zLIZ) {
            DowngradeType downgradeType = DowngradeType.UNKNOWN;
            tW();
            return;
        }
        this.H0 = System.currentTimeMillis();
        rW();
        ThirdPartyVisibleController thirdPartyVisibleController = (ThirdPartyVisibleController) this.P0.getValue();
        if (thirdPartyVisibleController.LIZJ == null) {
            C0VO9.LIZ(new RunnableC797920VBr(thirdPartyVisibleController));
        }
    }

    public final void sW(String str) {
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("enter_from", getEnterFrom());
        c793650Uy0.LJFF("enter_method", getEnterMethod());
        c793650Uy0.LJFF("result", str);
        c793650Uy0.LIZIZ(System.currentTimeMillis() - this.H0, "duration");
        Lazy<PrefetchPhoneService> lazy = PrefetchPhoneService.LJII;
        c793650Uy0.LJFF("phone_info_from", C0VEJ.LIZ().LIZLLL.LIZJ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("one_key_login_show_result", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.onekey.BaseOneKeyLogicFragment", "com.ss.android.ugc.aweme.account.business.onekey.BaseOneKeyLogicFragment", "mobCurrentPageShowToUser", "(Ljava/lang/String;)V", "0");
    }

    @Override // X.C0VBD
    public void updateViewWithPhoneInfo(OneLoginPhoneBean phone) {
        String from;
        Intrinsics.checkNotNullParameter(phone, "phone");
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        C0VLS.LIZ.getClass();
        HashMap<String, String> mapLIZ = C0VLS.LIZ(phone);
        int i = C797750VBa.LIZ;
        OneLoginPhoneBean oneLoginPhoneBean = this.T;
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
        TrackerAttributionWrapper.mobClickHelperOnEventV3("login_notify", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.onekey.BaseOneKeyLogicFragment", "com.ss.android.ugc.aweme.account.business.onekey.BaseOneKeyLogicFragment", "updateViewWithPhoneInfo", "(Lcom/ss/android/ugc/aweme/account/bean/OneLoginPhoneBean;)V", "0");
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.one_key_login_guide_title);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(0);
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.one_key_login_group);
        if (view_$_findCachedViewById2 != null) {
            view_$_findCachedViewById2.setVisibility(0);
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id.one_key_login_phone_number);
        if (textView != null) {
            textView.setText(phone.getMobile());
        }
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) _$_findCachedViewById(R.id.one_key_login);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setEnabled(true);
        }
        DuxAccountActionButton duxAccountActionButton2 = (DuxAccountActionButton) _$_findCachedViewById(R.id.one_key_login_other_phone_login);
        if (duxAccountActionButton2 != null) {
            duxAccountActionButton2.setEnabled(true);
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.one_key_login_authentication_title);
        if (textView2 != null) {
            String from2 = phone.getFrom();
            Intrinsics.checkNotNullExpressionValue(from2, "getFrom(...)");
            textView2.setText(getString(R.string.__res_0x7f11649b, C797760VBb.LIZ(from2)));
        }
        if (getContext() != null) {
            AccountPrivacyView accountPrivacyView = (AccountPrivacyView) _$_findCachedViewById(R.id.one_key_login_privacy_view);
            if (accountPrivacyView != null) {
                AccountPrivacyView.LJIIIIZZ(accountPrivacyView, MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", getEnterFrom()), TuplesKt.to("enter_method", getEnterMethod()), TuplesKt.to("login_suggest_method", "one_click"), TuplesKt.to("login_panel_type", getPanelType())), oW(), null, 12);
            }
            AccountPrivacyView accountPrivacyView2 = (AccountPrivacyView) _$_findCachedViewById(R.id.one_key_login_privacy_view);
            if (accountPrivacyView2 != null) {
                accountPrivacyView2.setPrivacySpannable(pW());
            }
        }
        uW();
        Lazy<AccountTimeConsumingMonitor> lazy = AccountTimeConsumingMonitor.LJI;
        C793460Uxh.LIZ().LIZ.LIZIZ(getEnterFrom(), getEnterMethod(), Step.ONE_KEY_LOGIN, null);
        sW("success");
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

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (!this.f8402Y) {
            return;
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.one_key_login_guide_title);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(8);
        }
        OneKeyLoginBottomView oneKeyLoginBottomView = (OneKeyLoginBottomView) _$_findCachedViewById(R.id.one_key_login_third_party_login);
        if (oneKeyLoginBottomView != null) {
            oneKeyLoginBottomView.setOnShowListener(new ALambdaS850S0100000_19(this, 203));
        }
        OneKeyLoginBottomView oneKeyLoginBottomView2 = (OneKeyLoginBottomView) _$_findCachedViewById(R.id.one_key_login_third_party_login);
        if (oneKeyLoginBottomView2 != null) {
            oneKeyLoginBottomView2.setFragment(this);
        }
        OneKeyLoginBottomView oneKeyLoginBottomView3 = (OneKeyLoginBottomView) _$_findCachedViewById(R.id.one_key_login_third_party_login);
        if (oneKeyLoginBottomView3 != null) {
            FragmentActivity activity = getActivity();
            ThirdPartyVisibleController controller = (ThirdPartyVisibleController) this.P0.getValue();
            Intrinsics.checkNotNullParameter(controller, "controller");
            oneKeyLoginBottomView3.c = controller;
            oneKeyLoginBottomView3.b = new WeakReference<>(activity);
        }
        OneKeyLoginBottomView oneKeyLoginBottomView4 = (OneKeyLoginBottomView) _$_findCachedViewById(R.id.one_key_login_third_party_login);
        String from = null;
        if (oneKeyLoginBottomView4 != null) {
            Context context = getContext();
            if (context == null) {
                context = AppContextManager.INSTANCE.getApplicationContext();
            }
            oneKeyLoginBottomView4.setThirdPartyClickListener(new ThirdPartyClickListener(context, this, null, new C0VC4() { // from class: com.ss.android.ugc.aweme.account.business.onekey.BaseOneKeyLogicFragment$initCommonOneKeyView$2
                @Override // X.C0VC4
                public final void LIZ(String platform) {
                    Intrinsics.checkNotNullParameter(platform, "platform");
                    AccountPrivacyView accountPrivacyView = (AccountPrivacyView) this.LIZ._$_findCachedViewById(R.id.one_key_login_privacy_view);
                    if (accountPrivacyView != null) {
                        BaseOneKeyLogicFragment baseOneKeyLogicFragment = this.LIZ;
                        AccountPrivacyView.LJI(accountPrivacyView, baseOneKeyLogicFragment, new ALambdaS195S1100000_19(baseOneKeyLogicFragment, platform, 2), 2);
                    }
                }
            }));
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            this.V = new AccountStatusViewDialog(activity2, new C1256104p2(activity2), R.style.__res_0x7f120620);
            String string = activity2.getString(R.string.__res_0x7f11648c);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.W = new AccountStatusViewDialog(activity2, new C1256004p1(activity2, string), R.style.__res_0x7f120620);
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.one_key_login_other_phone_login);
        if (view_$_findCachedViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById2, new ACListenerS43S0100000_6(this, 381));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.one_key_login), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.onekey.BaseOneKeyLogicFragment$initCommonOneKeyView$5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, BaseOneKeyLogicFragment$initCommonOneKeyView$5.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(BaseOneKeyLogicFragment$initCommonOneKeyView$5 baseOneKeyLogicFragment$initCommonOneKeyView$5, View view2) {
                String fromMobLabel;
                Context contextRequireContext = baseOneKeyLogicFragment$initCommonOneKeyView$5.a.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                String simpleName = null;
                if (!NetworkUtils.isNetworkAvailable(contextRequireContext)) {
                    DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                    Context contextRequireContext2 = baseOneKeyLogicFragment$initCommonOneKeyView$5.a.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                    DuxToastV2.makeShowSystemToast$default(duxToastV2, contextRequireContext2, "请检查网络连接后重试", null, null, 0, false, null, false, 252, null);
                } else {
                    C793650Uy0 c793650Uy0 = new C793650Uy0();
                    c793650Uy0.LJFF("enter_method", baseOneKeyLogicFragment$initCommonOneKeyView$5.a.getEnterMethod());
                    OneLoginPhoneBean oneLoginPhoneBean = baseOneKeyLogicFragment$initCommonOneKeyView$5.a.T;
                    if (oneLoginPhoneBean != null) {
                        fromMobLabel = oneLoginPhoneBean.getFromMobLabel();
                    } else {
                        fromMobLabel = null;
                    }
                    c793650Uy0.LJFF("carrier", fromMobLabel);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("click_one_click_login", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.onekey.BaseOneKeyLogicFragment", "com.ss.android.ugc.aweme.account.business.onekey.BaseOneKeyLogicFragment$initCommonOneKeyView$5", "com_ss_android_ugc_aweme_account_business_onekey_BaseOneKeyLogicFragment$initCommonOneKeyView$5__onClick$___twin___", "(Landroid/view/View;)V", "0");
                    AccountPrivacyView accountPrivacyView = (AccountPrivacyView) baseOneKeyLogicFragment$initCommonOneKeyView$5.a._$_findCachedViewById(R.id.one_key_login_privacy_view);
                    if (accountPrivacyView != null) {
                        BaseOneKeyLogicFragment baseOneKeyLogicFragment = baseOneKeyLogicFragment$initCommonOneKeyView$5.a;
                        AccountPrivacyView.LJI(accountPrivacyView, baseOneKeyLogicFragment, new ALambdaS850S0100000_19(baseOneKeyLogicFragment, 204), 2);
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(baseOneKeyLogicFragment$initCommonOneKeyView$5.toString());
                        sb.append(',');
                        if (view2 != null) {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.onekey.BaseOneKeyLogicFragment$initCommonOneKeyView$5", "com_ss_android_ugc_aweme_account_business_onekey_BaseOneKeyLogicFragment$initCommonOneKeyView$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        AccountPrivacyView accountPrivacyView = (AccountPrivacyView) _$_findCachedViewById(R.id.one_key_login_privacy_view);
        if (accountPrivacyView != null) {
            accountPrivacyView.LIZJ(this);
        }
        AccountPrivacyView accountPrivacyView2 = (AccountPrivacyView) _$_findCachedViewById(R.id.one_key_login_privacy_view);
        if (accountPrivacyView2 != null) {
            accountPrivacyView2.setOnCheckChangeListener(new ALambdaS903S0100000_19(this, 171));
        }
        AccountPrivacyView accountPrivacyView3 = (AccountPrivacyView) _$_findCachedViewById(R.id.one_key_login_privacy_view);
        if (accountPrivacyView3 != null) {
            accountPrivacyView3.setChecked(this.L0);
        }
        if (bundle != null && bundle.containsKey("one_key_phone_info")) {
            Serializable serializable = bundle.getSerializable("one_key_phone_info");
            Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.ss.android.ugc.aweme.account.bean.OneLoginPhoneBean");
            this.T = (OneLoginPhoneBean) serializable;
        }
        Bundle arguments = getArguments();
        if (arguments != null && arguments.containsKey("one_key_phone_info")) {
            Serializable serializable2 = arguments.getSerializable("one_key_phone_info");
            Intrinsics.checkNotNull(serializable2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.account.bean.OneLoginPhoneBean");
            this.T = (OneLoginPhoneBean) serializable2;
        }
        OneLoginPhoneBean oneLoginPhoneBean = this.T;
        if (oneLoginPhoneBean == null) {
            Lazy<PrefetchPhoneService> lazy = PrefetchPhoneService.LJII;
            if (!C0VEJ.LIZ().LJ()) {
                this.f8401X = System.currentTimeMillis();
                C0X1W.LIZJ(this.V);
                C0V8Q.LIZ().LJ("OnekeyLoginFragment", this.U);
            } else {
                OneLoginPhoneBean oneLoginPhoneBean2 = C0VEJ.LIZ().LIZLLL.LIZ;
                if (oneLoginPhoneBean2 != null) {
                    this.T = oneLoginPhoneBean2;
                    updateViewWithPhoneInfo(oneLoginPhoneBean2);
                }
            }
        } else {
            updateViewWithPhoneInfo(oneLoginPhoneBean);
        }
        if (!AccountOneKeyTokenPrefetchOpt.LIZ()) {
            OneLoginPhoneBean oneLoginPhoneBean3 = this.T;
            if (oneLoginPhoneBean3 != null) {
                from = oneLoginPhoneBean3.getFrom();
            }
            if (!Intrinsics.areEqual(from, "mobile")) {
                return;
            }
        }
        OneKeyLoginUtils.LJIIIIZZ("phone_one_click_login_token_prefetch", false);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public boolean onInterceptError(int i, String errorMsg, Scene scene, Step step, JSONObject extra) {
        String fromMobLabel;
        Object obj;
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(extra, "extra");
        OneLoginPhoneBean oneLoginPhoneBean = this.T;
        if (oneLoginPhoneBean != null && extra.optBoolean("flag_id")) {
            this.Z = true;
            C0X1W.LIZJ(this.W);
            C793650Uy0 c793650Uy0 = new C793650Uy0();
            Pair[] pairArr = new Pair[8];
            pairArr[0] = TuplesKt.to("login_method", "one_click");
            pairArr[1] = TuplesKt.to("carrier_verify_type", LiveAudienceAvatarConfig.DEFAULT);
            pairArr[2] = TuplesKt.to("platform", "carrier_one_click");
            OneLoginPhoneBean oneLoginPhoneBean2 = this.T;
            if (oneLoginPhoneBean2 != null) {
                fromMobLabel = oneLoginPhoneBean2.getFromMobLabel();
            } else {
                fromMobLabel = null;
            }
            pairArr[3] = TuplesKt.to("carrier", fromMobLabel);
            String str = ProfileManager.VERSION;
            pairArr[4] = TuplesKt.to("is_intermediate_process", ProfileManager.VERSION);
            if (!OneKeyLoginUtils.LJI()) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            pairArr[5] = TuplesKt.to("carrier_token_is_cache", obj);
            pairArr[6] = TuplesKt.to("carrier_token_cache_source", OneKeyLoginUtils.LIZJ());
            if (!OneKeyLoginUtils.LJFF()) {
                str = "0";
            }
            pairArr[7] = TuplesKt.to("carrier_token_cache_is_prefetching", str);
            appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(pairArr));
            Map<String, String> map = c793650Uy0.LIZ;
            Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
            AccountMobHelper.LJIILIIL(map);
            NetworkHelper.LJIJI(this, oneLoginPhoneBean).doOnComplete(new AActionS583S0100000_19(this, 20)).LJIIL();
            return true;
        }
        return super.onInterceptError(i, errorMsg, scene, step, extra);
    }
}
