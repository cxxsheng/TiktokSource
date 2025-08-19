package com.ss.android.ugc.aweme.account.business.phone.smslogin;

import X.C0V4L;
import X.C0V5I;
import X.C0V8G;
import X.C0VB6;
import X.C0VB8;
import X.C0VGF;
import X.C0XNL;
import X.C793650Uy0;
import X.C798560VEd;
import Y.ACListenerS20S0300000_19;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS106S0100000_19;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment;
import com.ss.android.ugc.aweme.account.business.ui.AccountPhoneNumberInputView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPhoneSmsView;
import com.ss.android.ugc.aweme.account.business.ui.AccountVoiceCodeView;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.ui.dialog.NonMainlandDialog;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public abstract class BasePhoneSmsBindFragment extends BaseAccountFlowFragment {
    public C0VB8 M;
    public Map<Integer, View> L = new LinkedHashMap();
    public boolean N = true;

    /* renamed from: O, reason: collision with root package name */
    public String f8426O = "sms";
    public final Lazy P = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 272));
    public final Lazy Q = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 271));

    public abstract Scene YV();

    public abstract Step ZV();

    public String aW() {
        return "separate";
    }

    public boolean cW() {
        return this instanceof PhoneSmsBindInputPhoneFragment;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final int getLayout() {
        return R.layout.__res_0x7f0d03a3;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/phone/smslogin/BasePhoneSmsBindFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BasePhoneSmsBindFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final View AV() {
        return _$_findCachedViewById(R.id._0ns_res_0x7f0aad90);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public void _$_clearFindViewByIdCache() {
        this.L.clear();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final boolean dW() {
        return ((Boolean) this.Q.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public boolean onBackPressed() {
        mobCancel();
        if (dW()) {
            hW();
            return true;
        }
        return false;
    }

    public void eW() {
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        appendCommonParams(c793650Uy0, getMobParams());
        C0V5I.LIZIZ(this, c793650Uy0);
        Map<String, String> map = c793650Uy0.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
        C0V4L.LIZIZ(AccountMobHelper.LIZLLL(), map);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        KeyboardUtils.dismissKeyboard(_$_findCachedViewById(R.id.ym9));
        KeyboardUtils.dismissKeyboard(_$_findCachedViewById(R.id.s_j_res_0x7f0a7f0c));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        ((AccountPhoneNumberInputView) _$_findCachedViewById(R.id.s___res_0x7f0a7eff)).setPhoneNumberWatcher(null);
        ((AccountPhoneSmsView) _$_findCachedViewById(R.id.s___res_0x7f0a7f00)).setOnSmsCodeWatcher(null);
    }

    public final void mobCancel() {
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LIZLLL("enter_from", getEnterFrom());
        c793650Uy0.LIZLLL("params_for_special", "uc_login");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("uc_bind_click_exit", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment", "com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment", "mobCancel", "()V", "0");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        LambdaSubscriber lambdaSubscriber;
        super.onDestroy();
        AccountPhoneSmsView accountPhoneSmsView = (AccountPhoneSmsView) _$_findCachedViewById(R.id.s___res_0x7f0a7f00);
        if (accountPhoneSmsView != null && (lambdaSubscriber = accountPhoneSmsView.getCountDownView().d) != null) {
            lambdaSubscriber.dispose();
        }
        AccountPhoneNumberInputView accountPhoneNumberInputView = (AccountPhoneNumberInputView) _$_findCachedViewById(R.id.s___res_0x7f0a7eff);
        if (accountPhoneNumberInputView != null) {
            accountPhoneNumberInputView.clear();
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        if (!cW() && C0V8G.LIZ(this)) {
            TimonTransmit.android_view_View_postDelayed(_$_findCachedViewById(R.id.root_view), new Runnable() { // from class: X.0V4T
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AppCompatEditText appCompatEditText;
                    if (this.a.MV() && (appCompatEditText = (AppCompatEditText) this.a._$_findCachedViewById(R.id.s_j_res_0x7f0a7f0c)) != null) {
                        BasePhoneSmsBindFragment basePhoneSmsBindFragment = this.a;
                        if (String.valueOf(appCompatEditText.getText()).length() == 0) {
                            appCompatEditText.requestFocus();
                            KeyboardUtils.openKeyboardImplicit(appCompatEditText);
                        } else {
                            basePhoneSmsBindFragment._$_findCachedViewById(R.id.ym9).requestFocus();
                            KeyboardUtils.openKeyboardImplicit(basePhoneSmsBindFragment._$_findCachedViewById(R.id.ym9));
                        }
                    }
                }
            }, 500L);
        }
    }

    public final HashMap<String, String> getMobParams() {
        boolean z;
        String string;
        String string2;
        HashMap<String, String> map = new HashMap<>();
        map.put("bind_type", "sms_bind");
        map.put("mobile_type", LiveAudienceAvatarConfig.DEFAULT);
        map.put("bind_channel", "bind_phone");
        map.put("page_kind", aW());
        map.put("uid_type", AccountMobHelper.LIZLLL());
        Bundle arguments = getArguments();
        if (arguments != null && arguments.containsKey("creds_guide_type")) {
            z = true;
        } else {
            z = false;
        }
        String str = "";
        if (z) {
            Bundle arguments2 = getArguments();
            if (arguments2 == null || (string2 = arguments2.getString("creds_guide_type")) == null) {
                string2 = "";
            }
            map.put("creds_guide_type", string2);
        }
        Bundle arguments3 = getArguments();
        if (arguments3 != null && arguments3.containsKey("creds_guide_task_id")) {
            Bundle arguments4 = getArguments();
            if (arguments4 != null && (string = arguments4.getString("creds_guide_task_id")) != null) {
                str = string;
            }
            map.put("creds_guide_task_id", str);
        }
        return map;
    }

    public final void hW() {
        String string;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                string = arguments.getString("keep_dialog_msg");
            } else {
                string = null;
            }
            NonMainlandDialog nonMainlandDialog = new NonMainlandDialog(activity);
            ACListenerS20S0300000_19 aCListenerS20S0300000_19 = new ACListenerS20S0300000_19(this, nonMainlandDialog, activity, 0);
            nonMainlandDialog.setContentText(string);
            nonMainlandDialog.setLeftButton(getString(R.string.__res_0x7f116354), aCListenerS20S0300000_19);
            nonMainlandDialog.setRightButton(getString(R.string.__res_0x7f116353), new ACListenerS40S0100000_2(nonMainlandDialog, 1303));
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(nonMainlandDialog);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        PhoneNumberUtil.PhoneNumber value;
        Bundle arguments;
        super.onStart();
        if (cW()) {
            return;
        }
        C0VB8 c0vb8 = this.M;
        if (c0vb8 != null && (mediatorLiveData = c0vb8.a) != null && (value = mediatorLiveData.getValue()) != null && ((arguments = getArguments()) == null || !arguments.getBoolean("is_in_hotsoon_qq_bind"))) {
            ((AccountPhoneNumberInputView) _$_findCachedViewById(R.id.s___res_0x7f0a7eff)).I1(value, false);
        }
        ((AccountPhoneNumberInputView) _$_findCachedViewById(R.id.s___res_0x7f0a7eff)).setPhoneNumberWatcher(new C0VB6() { // from class: X.0V4Q
            @Override // X.C0VB6
            public final void LIZ(PhoneNumberUtil.PhoneNumber phoneNumber, int i) {
                MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData2;
                C0VB8 c0vb82 = this.LIZ.M;
                if (c0vb82 != null && (mediatorLiveData2 = c0vb82.a) != null) {
                    mediatorLiveData2.setValue(phoneNumber);
                }
                ((AccountPhoneSmsView) this.LIZ._$_findCachedViewById(R.id.s___res_0x7f0a7f00)).setPhoneNumberIsAvailable(PhoneNumberUtil.LJ(phoneNumber));
            }
        });
        ((AccountPhoneSmsView) _$_findCachedViewById(R.id.s___res_0x7f0a7f00)).setOnSmsCodeWatcher(new C0VGF() { // from class: X.0V4k
            @Override // X.C0VGF
            public final void LIZ(String str) {
                boolean z;
                DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) this.LIZ._$_findCachedViewById(R.id.s_8_res_0x7f0a7efd);
                if (str.length() == 4) {
                    z = true;
                } else {
                    z = false;
                }
                duxAccountActionButton.setEnabled(z);
                this.LIZ._$_findCachedViewById(R.id.s_9_res_0x7f0a7efe).setVisibility(8);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void showErrorToast(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.s_9_res_0x7f0a7efe);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(0);
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id.s_9_res_0x7f0a7efe);
        if (textView != null) {
            textView.setText(message);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public View _$_findCachedViewById(int i) {
        if (this.L == null) {
            this.L = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.L.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.L.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void fW(String clickType) {
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        appendCommonParams(c793650Uy0, getMobParams());
        C0V5I.LIZIZ(this, c793650Uy0);
        c793650Uy0.LIZLLL("button", clickType);
        c793650Uy0.LIZLLL("send_method", this.f8426O);
        Map<String, String> map = c793650Uy0.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
        C0V4L.LJ(AccountMobHelper.LIZLLL(), map);
    }

    public final void gW(String clickType, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        appendCommonParams(c793650Uy0, getMobParams());
        C0V5I.LIZIZ(this, c793650Uy0);
        c793650Uy0.LIZLLL("click_type", clickType);
        c793650Uy0.LJ(map);
        Map<String, String> map2 = c793650Uy0.LIZ;
        Intrinsics.checkNotNullExpressionValue(map2, "builder(...)");
        C0V4L.LJFF(AccountMobHelper.LIZLLL(), map2);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        boolean z;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        PhoneNumberUtil.PhoneNumber value;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C798560VEd.LIZ((AppCompatTextView) _$_findCachedViewById(R.id.s___res_0x7f0a7f02));
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.M = (C0VB8) ViewModelProviders.of(activity).get(C0VB8.class);
        }
        ((AccountPhoneSmsView) _$_findCachedViewById(R.id.s___res_0x7f0a7f00)).setActionClickListener(new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment$initSmsView$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, BasePhoneSmsBindFragment$initSmsView$1.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(BasePhoneSmsBindFragment$initSmsView$1 basePhoneSmsBindFragment$initSmsView$1, View view2) {
                PhoneNumberUtil.PhoneNumber phoneNumber;
                MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData2;
                PhoneNumberUtil.PhoneNumber value2;
                String string;
                String string2;
                String str;
                boolean zL1;
                MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData3;
                String simpleName = null;
                if (!((AccountPhoneSmsView) basePhoneSmsBindFragment$initSmsView$1.a._$_findCachedViewById(R.id.s___res_0x7f0a7f00)).E1()) {
                    BasePhoneSmsBindFragment basePhoneSmsBindFragment = basePhoneSmsBindFragment$initSmsView$1.a;
                    String string3 = basePhoneSmsBindFragment.getString(R.string.__res_0x7f11b7ee);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    basePhoneSmsBindFragment.showErrorToast(string3);
                } else {
                    C0VB8 c0vb8 = basePhoneSmsBindFragment$initSmsView$1.a.M;
                    if (c0vb8 == null || (mediatorLiveData3 = c0vb8.a) == null || (phoneNumber = mediatorLiveData3.getValue()) == null) {
                        phoneNumber = new PhoneNumberUtil.PhoneNumber();
                    }
                    if (!PhoneNumberUtil.LJ(phoneNumber)) {
                        BasePhoneSmsBindFragment basePhoneSmsBindFragment2 = basePhoneSmsBindFragment$initSmsView$1.a;
                        String string4 = basePhoneSmsBindFragment2.getString(R.string.__res_0x7f11b8df);
                        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                        basePhoneSmsBindFragment2.showErrorToast(string4);
                    } else {
                        C0VB8 c0vb82 = basePhoneSmsBindFragment$initSmsView$1.a.M;
                        if (c0vb82 != null && (mediatorLiveData2 = c0vb82.a) != null && (value2 = mediatorLiveData2.getValue()) != null) {
                            BasePhoneSmsBindFragment basePhoneSmsBindFragment3 = basePhoneSmsBindFragment$initSmsView$1.a;
                            Bundle arguments = basePhoneSmsBindFragment3.getArguments();
                            if (arguments != null) {
                                arguments.putSerializable("phone_number", value2);
                            }
                            Bundle arguments2 = basePhoneSmsBindFragment3.getArguments();
                            String str2 = "";
                            if (arguments2 == null || (string = arguments2.getString("not_login_ticket")) == null) {
                                string = "";
                            }
                            Bundle arguments3 = basePhoneSmsBindFragment3.getArguments();
                            if (arguments3 == null || (string2 = arguments3.getString("verify_ticket")) == null) {
                                string2 = "";
                            }
                            Bundle arguments4 = basePhoneSmsBindFragment3.getArguments();
                            if (arguments4 != null && arguments4.getBoolean("is_in_hotsoon_qq_bind")) {
                                str = "";
                            } else {
                                str = string2;
                                string2 = null;
                            }
                            String strLIZIZ = PhoneNumberUtil.LIZIZ(value2);
                            Intrinsics.checkNotNullExpressionValue(strLIZIZ, "formatNumber(...)");
                            Scene sceneYV = basePhoneSmsBindFragment3.YV();
                            Step stepZV = basePhoneSmsBindFragment3.ZV();
                            if (string2 != null) {
                                str2 = string2;
                            }
                            AccountPhoneSmsView accountPhoneSmsView = (AccountPhoneSmsView) basePhoneSmsBindFragment3._$_findCachedViewById(R.id.s___res_0x7f0a7f00);
                            if (accountPhoneSmsView != null) {
                                zL1 = accountPhoneSmsView.L1();
                            } else {
                                zL1 = false;
                            }
                            NetworkHelper.LJJIIJZLJL(basePhoneSmsBindFragment3, strLIZIZ, sceneYV, stepZV, str2, null, 0, zL1, null, null, null, false, null, null, string, str, 16224).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(basePhoneSmsBindFragment3, 251), 71)).LJIIL();
                        }
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(basePhoneSmsBindFragment$initSmsView$1.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.pho11.sms.BasePhoneSmsBindFragment$initSmsView$1", "com_ss_android_ugc_aweme_account_business_phone_smslogin_BasePhoneSmsBindFragment$initSmsView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        AccountVoiceCodeView.LIZIZ((AccountVoiceCodeView) _$_findCachedViewById(R.id.s_a_res_0x7f0a7f03), new ALambdaS850S0100000_19(this, 270));
        AccountPhoneSmsView accountPhoneSmsView = (AccountPhoneSmsView) _$_findCachedViewById(R.id.s___res_0x7f0a7f00);
        C0VB8 c0vb8 = this.M;
        if (c0vb8 != null && (mediatorLiveData = c0vb8.a) != null && (value = mediatorLiveData.getValue()) != null && value.getNationalNumber() > 0) {
            z = true;
        } else {
            z = false;
        }
        accountPhoneSmsView.setPhoneNumberIsAvailable(z);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.root_view), new ACListenerS40S0100000_2(this, 1302));
        eW();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public boolean onInterceptError(int i, String errorMsg, Scene scene, Step step, JSONObject extra) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (extra.optString("from_network_scene").equals("send_sms") || extra.optString("from_network_scene").equals("send_voice_code")) {
            gW("send", MapsKt__MapsKt.hashMapOf(TuplesKt.to("status", "fail"), TuplesKt.to("error_code", String.valueOf(i)), TuplesKt.to("fail_info", errorMsg)));
            if (i == 1057) {
                C793650Uy0 c793650Uy0 = new C793650Uy0();
                appendCommonParams(c793650Uy0, getMobParams());
                C0V5I.LIZIZ(this, c793650Uy0);
                Map<String, String> map = c793650Uy0.LIZ;
                Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
                C0V5I.LIZ(this, map);
            }
        }
        super.onInterceptError(i, errorMsg, scene, step, extra);
        return false;
    }
}
