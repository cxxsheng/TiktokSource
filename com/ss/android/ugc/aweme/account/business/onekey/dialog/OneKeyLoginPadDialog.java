package com.ss.android.ugc.aweme.account.business.onekey.dialog;

import X.C0V1Q;
import X.C0V8Q;
import X.C0VBF;
import X.C0VC4;
import X.C0VEJ;
import X.C0VLS;
import X.C0VMS;
import X.C0VO9;
import X.C0X1W;
import X.C0XNL;
import X.C1256004p1;
import X.C1256104p2;
import X.C781550UeU;
import X.C793650Uy0;
import X.C797750VBa;
import X.C797760VBb;
import X.RunnableC797920VBr;
import Y.AActionS583S0100000_19;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AndroidViewModel;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.bean.OneLoginPhoneBean;
import com.ss.android.ugc.aweme.account.business.common.AccountSpannableFactory;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import com.ss.android.ugc.aweme.account.business.onekey.OneKeyLoginUtils;
import com.ss.android.ugc.aweme.account.business.onekey.dialog.OneKeyLoginPadDialog;
import com.ss.android.ugc.aweme.account.business.onekey.ui.OneKeyLoginBottomView;
import com.ss.android.ugc.aweme.account.business.prefetchphone.PrefetchPhoneService;
import com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyView;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.business.ui.ThirdPartyClickListener;
import com.ss.android.ugc.aweme.account.business.ui.ThirdPartyVisibleController;
import com.ss.android.ugc.aweme.account.ui.dialog.AccountStatusViewDialog;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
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
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class OneKeyLoginPadDialog extends BaseAccountFlowDialog<AndroidViewModel> {
    public static final C0VBF Companion = new Object() { // from class: X.0VBF
    };
    public AccountStatusViewDialog getPhoneInfoLoadingDialog;
    public long getStartGetLoginKeyTime;
    public boolean interceptByOneKeyReq;
    public AccountStatusViewDialog oneKeyLoginLoadingDialog;
    public C0V1Q<OneLoginPhoneBean> oneLoginListener;
    public OneLoginPhoneBean phoneInfo;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final Lazy thirdPartyVisibleController$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 220));

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog
    public AndroidViewModel createViewModel() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d0371;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final ThirdPartyVisibleController getThirdPartyVisibleController() {
        return (ThirdPartyVisibleController) this.thirdPartyVisibleController$delegate.getValue();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        OneLoginPhoneBean oneLoginPhoneBean = this.phoneInfo;
        if (oneLoginPhoneBean == null) {
            tryGetPhoneInfo();
        } else {
            updateViewWithPhoneInfo(oneLoginPhoneBean);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog
    public void init() {
        this.oneLoginListener = new C0V1Q() { // from class: X.0VB9
            @Override // X.C0V1Q
            public final void LIZ(Object obj, C0V1C c0v1c) {
                int i;
                String fromMobLabel;
                OneLoginPhoneBean oneLoginPhoneBean = (OneLoginPhoneBean) obj;
                C793650Uy0 c793650Uy0 = new C793650Uy0();
                c793650Uy0.LJFF("enter_method", this.LIZ.getEnterMethod());
                c793650Uy0.LIZIZ(System.currentTimeMillis() - this.LIZ.getStartGetLoginKeyTime, "duration");
                if (oneLoginPhoneBean == null) {
                    i = 0;
                } else {
                    i = 1;
                }
                c793650Uy0.LIZ(i, "with_one_click");
                if (oneLoginPhoneBean == null) {
                    fromMobLabel = "";
                } else {
                    fromMobLabel = oneLoginPhoneBean.getFromMobLabel();
                }
                c793650Uy0.LJFF("carrier", fromMobLabel);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("login_main_pad_show", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.onekey.dialog.OneKeyLoginPadDialog", "com.ss.android.ugc.aweme.account.business.onekey.dialog.OneKeyLoginPadDialog$init$1", "onDataGet", "(Lcom/ss/android/ugc/aweme/account/bean/OneLoginPhoneBean;Lcom/bytedance/sdk/account/platform/base/AuthorizeErrorResponse;)V", "0");
                C0X1W.LIZ(this.LIZ.getPhoneInfoLoadingDialog);
                if (!this.LIZ.isRemoving() && !this.LIZ.isDetached() && this.LIZ.viewValid()) {
                    if (oneLoginPhoneBean != null) {
                        Lazy<PrefetchPhoneService> lazy = PrefetchPhoneService.LJII;
                        C0VEJ.LIZ().LJFF(oneLoginPhoneBean, "OnekeyLoginFragment", 0);
                        PrefetchPhoneService prefetchPhoneServiceLIZ = C0VEJ.LIZ();
                        String strLIZIZ = C0VEJ.LIZIZ("OnekeyLoginFragment");
                        prefetchPhoneServiceLIZ.getClass();
                        PrefetchPhoneService.LJI(0, 0, strLIZIZ, "");
                        OneKeyLoginPadDialog oneKeyLoginPadDialog = this.LIZ;
                        oneKeyLoginPadDialog.phoneInfo = oneLoginPhoneBean;
                        oneKeyLoginPadDialog.updateViewWithPhoneInfo(oneLoginPhoneBean);
                    } else {
                        Lazy<PrefetchPhoneService> lazy2 = PrefetchPhoneService.LJII;
                        PrefetchPhoneService prefetchPhoneServiceLIZ2 = C0VEJ.LIZ();
                        String strLIZIZ2 = C0VEJ.LIZIZ("OnekeyLoginFragment");
                        prefetchPhoneServiceLIZ2.getClass();
                        PrefetchPhoneService.LJI(1, 0, strLIZIZ2, "");
                        this.LIZ.onPrefetchPhoneFailed();
                    }
                    ThirdPartyVisibleController thirdPartyVisibleController = this.LIZ.getThirdPartyVisibleController();
                    if (thirdPartyVisibleController.LIZJ == null) {
                        C0VO9.LIZ(new RunnableC797920VBr(thirdPartyVisibleController));
                    }
                }
            }
        };
        ThirdPartyVisibleController thirdPartyVisibleController = getThirdPartyVisibleController();
        if (thirdPartyVisibleController.LIZJ == null) {
            C0VO9.LIZ(new RunnableC797920VBr(thirdPartyVisibleController));
        }
    }

    private final void tryGetPhoneInfo() {
        Lazy<PrefetchPhoneService> lazy = PrefetchPhoneService.LJII;
        if (!C0VEJ.LIZ().LJ()) {
            this.getStartGetLoginKeyTime = System.currentTimeMillis();
            C0X1W.LIZJ(this.getPhoneInfoLoadingDialog);
            C0V8Q.LIZ().LJ("OnekeyLoginFragment", this.oneLoginListener);
        } else {
            OneLoginPhoneBean oneLoginPhoneBean = C0VEJ.LIZ().LIZLLL.LIZ;
            if (oneLoginPhoneBean == null) {
                return;
            }
            this.phoneInfo = oneLoginPhoneBean;
            updateViewWithPhoneInfo(oneLoginPhoneBean);
        }
    }

    public final void onPrefetchPhoneFailed() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putBoolean("before_jump_finish_current", true);
        arguments.putInt("next_page_need_to_jump", Step.PHONE_SMS_LOGIN.getValue());
        BaseAccountFlowDialog.notifyResult$default(this, arguments, 0, 2, null);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        OneLoginPhoneBean oneLoginPhoneBean = this.phoneInfo;
        if (oneLoginPhoneBean != null) {
            outState.putSerializable("one_key_phone_info", oneLoginPhoneBean);
        }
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

    public final void updateViewWithPhoneInfo(OneLoginPhoneBean oneLoginPhoneBean) {
        String from;
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        C0VLS.LIZ.getClass();
        HashMap<String, String> mapLIZ = C0VLS.LIZ(oneLoginPhoneBean);
        int i = C797750VBa.LIZ;
        OneLoginPhoneBean oneLoginPhoneBean2 = this.phoneInfo;
        if (oneLoginPhoneBean2 != null) {
            from = oneLoginPhoneBean2.getFrom();
        } else {
            from = null;
        }
        if (C797750VBa.LIZ(from)) {
            mapLIZ.put("trust_one_click_is_show", ProfileManager.VERSION);
            mapLIZ.put("carrier_mask_login_is_show", ProfileManager.VERSION);
        }
        appendCommonParams(c793650Uy0, mapLIZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("login_notify", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.onekey.dialog.OneKeyLoginPadDialog", "com.ss.android.ugc.aweme.account.business.onekey.dialog.OneKeyLoginPadDialog", "updateViewWithPhoneInfo", "(Lcom/ss/android/ugc/aweme/account/bean/OneLoginPhoneBean;)V", "0");
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.one_key_login_group);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(0);
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id.one_key_login_phone_number);
        if (textView != null) {
            textView.setText(oneLoginPhoneBean.getMobile());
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
            String from2 = oneLoginPhoneBean.getFrom();
            Intrinsics.checkNotNullExpressionValue(from2, "getFrom(...)");
            textView2.setText(getString(R.string.__res_0x7f11649b, C797760VBb.LIZ(from2)));
        }
        Context context = getContext();
        if (context != null) {
            AccountPrivacyView accountPrivacyView = (AccountPrivacyView) _$_findCachedViewById(R.id.one_key_login_privacy_view);
            if (accountPrivacyView != null) {
                AccountPrivacyView.LJIIIIZZ(accountPrivacyView, MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", getEnterFrom()), TuplesKt.to("enter_method", getEnterMethod()), TuplesKt.to("login_suggest_method", getSuggestMethod()), TuplesKt.to("login_panel_type", getPanelType())), null, null, 14);
            }
            AccountPrivacyView accountPrivacyView2 = (AccountPrivacyView) _$_findCachedViewById(R.id.one_key_login_privacy_view);
            if (accountPrivacyView2 != null) {
                Lazy lazy = AccountSpannableFactory.LIZ;
                String from3 = oneLoginPhoneBean.getFrom();
                Intrinsics.checkNotNullExpressionValue(from3, "getFrom(...)");
                String strLIZ = C797760VBb.LIZ(from3);
                C0VMS.LIZIZ();
                accountPrivacyView2.setPrivacySpannable(AccountSpannableFactory.LJI(context, strLIZ, 112));
            }
        }
        getParentAccountFlowFragment().NV((TextView) _$_findCachedViewById(R.id.one_key_login_guide_title), null);
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.close), new ACListenerS40S0100000_2(this, 1270));
        BaseAccountFlowDialog.resetHelpButton$default(this, (TextView) _$_findCachedViewById(R.id.one_key_login_help), false, 2, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.one_key_login_help), new ACListenerS43S0100000_6(this, 382));
        ((OneKeyLoginBottomView) _$_findCachedViewById(R.id.one_key_login_third_party_login)).setOnShowListener(new ALambdaS850S0100000_19(this, 218));
        OneKeyLoginBottomView oneKeyLoginBottomView = (OneKeyLoginBottomView) _$_findCachedViewById(R.id.one_key_login_third_party_login);
        FragmentActivity activity = getActivity();
        ThirdPartyVisibleController controller = getThirdPartyVisibleController();
        oneKeyLoginBottomView.getClass();
        Intrinsics.checkNotNullParameter(controller, "controller");
        oneKeyLoginBottomView.c = controller;
        oneKeyLoginBottomView.b = new WeakReference<>(activity);
        OneKeyLoginBottomView oneKeyLoginBottomView2 = (OneKeyLoginBottomView) _$_findCachedViewById(R.id.one_key_login_third_party_login);
        Context context = getContext();
        if (context == null) {
            context = AppContextManager.INSTANCE.getApplicationContext();
        }
        oneKeyLoginBottomView2.setThirdPartyClickListener(new ThirdPartyClickListener(context, getParentAccountFlowFragment(), null, new C0VC4() { // from class: com.ss.android.ugc.aweme.account.business.onekey.dialog.OneKeyLoginPadDialog.onViewCreated.4
            @Override // X.C0VC4
            public final void LIZ(String platform) {
                Intrinsics.checkNotNullParameter(platform, "platform");
                AccountPrivacyView accountPrivacyView = (AccountPrivacyView) OneKeyLoginPadDialog.this._$_findCachedViewById(R.id.one_key_login_privacy_view);
                if (accountPrivacyView != null) {
                    OneKeyLoginPadDialog oneKeyLoginPadDialog = OneKeyLoginPadDialog.this;
                    AccountPrivacyView.LJI(accountPrivacyView, oneKeyLoginPadDialog, new ALambdaS195S1100000_19(oneKeyLoginPadDialog, platform, 3), 2);
                }
            }
        }));
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            this.getPhoneInfoLoadingDialog = new AccountStatusViewDialog(activity2, new C1256104p2(activity2), R.style.__res_0x7f120620);
            String string = activity2.getString(R.string.__res_0x7f11648c);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.oneKeyLoginLoadingDialog = new AccountStatusViewDialog(activity2, new C1256004p1(activity2, string), R.style.__res_0x7f120620);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.one_key_login_other_phone_login), new ACListenerS43S0100000_6(this, 383));
        if (C781550UeU.LIZ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.one_key_login_qr_code_login), new ACListenerS40S0100000_2(this, 1271));
        } else {
            _$_findCachedViewById(R.id.one_key_login_qr_code_login).setVisibility(8);
            ((ImageView) _$_findCachedViewById(R.id.kx8)).setVisibility(8);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.one_key_login), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.onekey.dialog.OneKeyLoginPadDialog.onViewCreated.8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, AnonymousClass8.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(AnonymousClass8 anonymousClass8, View view2) {
                String fromMobLabel;
                anonymousClass8.getClass();
                C793650Uy0 c793650Uy0 = new C793650Uy0();
                c793650Uy0.LJFF("enter_method", OneKeyLoginPadDialog.this.getEnterMethod());
                OneLoginPhoneBean oneLoginPhoneBean = OneKeyLoginPadDialog.this.phoneInfo;
                String simpleName = null;
                if (oneLoginPhoneBean != null) {
                    fromMobLabel = oneLoginPhoneBean.getFromMobLabel();
                } else {
                    fromMobLabel = null;
                }
                c793650Uy0.LJFF("carrier", fromMobLabel);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("click_one_click_login", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.onekey.dialog.OneKeyLoginPadDialog", "com.ss.android.ugc.aweme.account.business.onekey.dialog.OneKeyLoginPadDialog$onViewCreated$8", "com_ss_android_ugc_aweme_account_business_onekey_dialog_OneKeyLoginPadDialog$onViewCreated$8__onClick$___twin___", "(Landroid/view/View;)V", "0");
                AccountPrivacyView accountPrivacyView = (AccountPrivacyView) OneKeyLoginPadDialog.this._$_findCachedViewById(R.id.one_key_login_privacy_view);
                if (accountPrivacyView != null) {
                    OneKeyLoginPadDialog oneKeyLoginPadDialog = OneKeyLoginPadDialog.this;
                    AccountPrivacyView.LJI(accountPrivacyView, oneKeyLoginPadDialog, new ALambdaS850S0100000_19(oneKeyLoginPadDialog, 219), 2);
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass8.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.onekey.di.OneKeyLoginPadDialog$onViewCreated$8", "com_ss_android_ugc_aweme_account_business_onekey_dialog_OneKeyLoginPadDialog$onViewCreated$8_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        if (bundle != null && bundle.containsKey("one_key_phone_info")) {
            Serializable serializable = bundle.getSerializable("one_key_phone_info");
            Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.ss.android.ugc.aweme.account.bean.OneLoginPhoneBean");
            this.phoneInfo = (OneLoginPhoneBean) serializable;
        }
        AccountPrivacyView accountPrivacyView = (AccountPrivacyView) _$_findCachedViewById(R.id.one_key_login_privacy_view);
        if (accountPrivacyView != null) {
            accountPrivacyView.LIZJ(getParentAccountFlowFragment());
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog
    public boolean onInterceptError(int i, String errorMsg, Scene scene, Step step, JSONObject extra) {
        String fromMobLabel;
        Object obj;
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(extra, "extra");
        OneLoginPhoneBean oneLoginPhoneBean = this.phoneInfo;
        if (oneLoginPhoneBean != null && extra.optBoolean("flag_id")) {
            this.interceptByOneKeyReq = true;
            C0X1W.LIZJ(this.oneKeyLoginLoadingDialog);
            C793650Uy0 c793650Uy0 = new C793650Uy0();
            Pair[] pairArr = new Pair[8];
            pairArr[0] = TuplesKt.to("login_method", "one_click");
            pairArr[1] = TuplesKt.to("carrier_verify_type", LiveAudienceAvatarConfig.DEFAULT);
            pairArr[2] = TuplesKt.to("platform", "carrier_one_click");
            OneLoginPhoneBean oneLoginPhoneBean2 = this.phoneInfo;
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
            NetworkHelper.LJIJI(getParentAccountFlowFragment(), oneLoginPhoneBean).doOnComplete(new AActionS583S0100000_19(this, 30)).LJIIL();
            return true;
        }
        return super.onInterceptError(i, errorMsg, scene, step, extra);
    }
}
