package com.ss.android.ugc.aweme.account.business.phone.smslogin;

import X.C0V8G;
import X.C0VB8;
import X.C0VGF;
import X.C0XNL;
import X.C793650Uy0;
import Y.AActionS583S0100000_19;
import Y.AConsumerS106S0100000_19;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.MediatorLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import com.ss.android.ugc.aweme.account.business.ui.AccountActionState;
import com.ss.android.ugc.aweme.account.business.ui.AccountCountDownView;
import com.ss.android.ugc.aweme.account.business.ui.AccountHeaderView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPhoneSmsView;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.business.ui.LeftAreaType;
import com.ss.android.ugc.aweme.account.business.ui.RightAreaType;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public final class PhoneSmsBindInputSmsFragment extends BasePhoneSmsBindFragment {
    public Map<Integer, View> R = new LinkedHashMap();

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment
    public final boolean cW() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment
    public final void eW() {
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "PhoneSmsBindInputSmsFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/phone/smslogin/PhoneSmsBindInputSmsFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PhoneSmsBindInputSmsFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onInterceptError(int i, String errorMsg, Scene scene, Step step, JSONObject extra) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(extra, "extra");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment
    public final Scene YV() {
        return Scene.BIND_PHONE;
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment
    public final Step ZV() {
        return Step.PHONE_BIND;
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void _$_clearFindViewByIdCache() {
        this.R.clear();
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return String.valueOf(Step.PHONE_SMS_BIND_SMS.getValue());
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onBackPressed() {
        fW("back");
        return super.onBackPressed();
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        View view_$_findCachedViewById;
        super.onResume();
        if (C0V8G.LIZ(this) && (view_$_findCachedViewById = _$_findCachedViewById(R.id.root_view)) != null) {
            TimonTransmit.android_view_View_postDelayed(view_$_findCachedViewById, new Runnable() { // from class: X.0V4d
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View view_$_findCachedViewById2;
                    if (this.a.MV() && (view_$_findCachedViewById2 = this.a._$_findCachedViewById(R.id.ym9)) != null) {
                        view_$_findCachedViewById2.requestFocus();
                        KeyboardUtils.openKeyboardImplicit(view_$_findCachedViewById2);
                    }
                }
            }, 500L);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        ((AccountPhoneSmsView) _$_findCachedViewById(R.id.s___res_0x7f0a7f00)).setOnSmsCodeWatcher(new C0VGF() { // from class: X.0V4W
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
                if (((DuxAccountActionButton) this.LIZ._$_findCachedViewById(R.id.s_8_res_0x7f0a7efd)).isEnabled()) {
                    this.LIZ._$_findCachedViewById(R.id.s_8_res_0x7f0a7efd).performClick();
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final View _$_findCachedViewById(int i) {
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

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        int i;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        PhoneNumberUtil.PhoneNumber value;
        RightAreaType rightAreaType;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("enter_from", getEnterFrom());
        c793650Uy0.LJFF("action_type", "phone_bundling");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_modify_phone", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.phone.smslogin.PhoneSmsBindInputSmsFragment", "com.ss.android.ugc.aweme.account.business.phone.smslogin.PhoneSmsBindInputSmsFragment", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "0");
        ((TextView) _$_findCachedViewById(R.id.s___res_0x7f0a7f02)).setText(R.string.__res_0x7f1154a8);
        AccountHeaderView accountHeaderView = this.A;
        if (accountHeaderView != null) {
            LeftAreaType leftAreaType = LeftAreaType.BACK;
            if (dW()) {
                AccountHeaderView accountHeaderView2 = this.A;
                if (accountHeaderView2 != null) {
                    accountHeaderView2.setInterceptRightClick(new ALambdaS850S0100000_19((BasePhoneSmsBindFragment) this, 268));
                }
                rightAreaType = RightAreaType.SKIP;
            } else {
                rightAreaType = RightAreaType.NONE;
            }
            accountHeaderView.LIZIZ(this, leftAreaType, rightAreaType);
        }
        _$_findCachedViewById(R.id.s___res_0x7f0a7eff).setVisibility(8);
        C0VB8 c0vb8 = this.M;
        if (c0vb8 != null && (mediatorLiveData = c0vb8.a) != null && (value = mediatorLiveData.getValue()) != null) {
            TextView textView = (TextView) _$_findCachedViewById(R.id.s___res_0x7f0a7f01);
            StringBuilder sb = StringBuilderCache.get();
            sb.append('+');
            sb.append(value.getCountryCode());
            sb.append(' ');
            sb.append(value.getNationalNumber());
            textView.setText(getString(R.string.__res_0x7f116700, StringBuilderCache.release(sb)));
        }
        String string = getString(R.string.__res_0x7f1130a6);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        ((DuxAccountActionButton) _$_findCachedViewById(R.id.s_8_res_0x7f0a7efd)).LJ(string, string, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.s_8_res_0x7f0a7efd), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.phone.smslogin.PhoneSmsBindInputSmsFragment.onViewCreated.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, AnonymousClass1.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(AnonymousClass1 anonymousClass1, View view2) {
                MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData2;
                PhoneNumberUtil.PhoneNumber value2;
                String simpleName;
                PhoneSmsBindInputSmsFragment.this._$_findCachedViewById(R.id.s_9_res_0x7f0a7efe).setVisibility(8);
                if (!NetworkUtils.isNetworkAvailable(PhoneSmsBindInputSmsFragment.this.getContext())) {
                    PhoneSmsBindInputSmsFragment phoneSmsBindInputSmsFragment = PhoneSmsBindInputSmsFragment.this;
                    String string2 = phoneSmsBindInputSmsFragment.getString(R.string.network_unavailable);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    phoneSmsBindInputSmsFragment.showErrorToast(string2);
                } else {
                    ((DuxAccountActionButton) PhoneSmsBindInputSmsFragment.this._$_findCachedViewById(R.id.s_8_res_0x7f0a7efd)).setState(AccountActionState.LOADING);
                    C0VB8 c0vb82 = PhoneSmsBindInputSmsFragment.this.M;
                    if (c0vb82 != null && (mediatorLiveData2 = c0vb82.a) != null && (value2 = mediatorLiveData2.getValue()) != null) {
                        PhoneSmsBindInputSmsFragment phoneSmsBindInputSmsFragment2 = PhoneSmsBindInputSmsFragment.this;
                        Bundle arguments = phoneSmsBindInputSmsFragment2.getArguments();
                        if (arguments != null) {
                            arguments.putSerializable("phone_number", value2);
                        }
                        phoneSmsBindInputSmsFragment2.fW("next");
                        String strLIZIZ = PhoneNumberUtil.LIZIZ(value2);
                        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "formatNumber(...)");
                        String smsCode = ((AccountPhoneSmsView) phoneSmsBindInputSmsFragment2._$_findCachedViewById(R.id.s___res_0x7f0a7f00)).getSmsCode();
                        HashMap<String, String> mobParams = phoneSmsBindInputSmsFragment2.getMobParams();
                        mobParams.put("button", "next");
                        mobParams.put("send_method", phoneSmsBindInputSmsFragment2.f8426O);
                        NetworkHelper.LJIJJLI(phoneSmsBindInputSmsFragment2, strLIZIZ, smsCode, mobParams).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(phoneSmsBindInputSmsFragment2, 262), 75)).doOnComplete(new AActionS583S0100000_19(phoneSmsBindInputSmsFragment2, 72)).LJIIL();
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(System.currentTimeMillis());
                        sb2.append(",2,");
                        sb2.append(anonymousClass1.toString());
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
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.pho11.sms.PhoneSmsBindInputSmsFragment$onViewCreated$1", "com_ss_android_ugc_aweme_account_business_phone_smslogin_PhoneSmsBindInputSmsFragment$onViewCreated$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        ((AccountPhoneSmsView) _$_findCachedViewById(R.id.s___res_0x7f0a7f00)).setActionClickListener(new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.phone.smslogin.PhoneSmsBindInputSmsFragment.onViewCreated.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, AnonymousClass2.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(AnonymousClass2 anonymousClass2, View view2) {
                MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData2;
                PhoneNumberUtil.PhoneNumber value2;
                String simpleName;
                if (!((AccountPhoneSmsView) PhoneSmsBindInputSmsFragment.this._$_findCachedViewById(R.id.s___res_0x7f0a7f00)).E1()) {
                    PhoneSmsBindInputSmsFragment phoneSmsBindInputSmsFragment = PhoneSmsBindInputSmsFragment.this;
                    String string2 = phoneSmsBindInputSmsFragment.getString(R.string.__res_0x7f11b7ee);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    phoneSmsBindInputSmsFragment.showErrorToast(string2);
                } else {
                    PhoneSmsBindInputSmsFragment.this.fW("resend");
                    C0VB8 c0vb82 = PhoneSmsBindInputSmsFragment.this.M;
                    if (c0vb82 != null && (mediatorLiveData2 = c0vb82.a) != null && (value2 = mediatorLiveData2.getValue()) != null) {
                        PhoneSmsBindInputSmsFragment phoneSmsBindInputSmsFragment2 = PhoneSmsBindInputSmsFragment.this;
                        Bundle arguments = phoneSmsBindInputSmsFragment2.getArguments();
                        if (arguments != null) {
                            arguments.putSerializable("phone_number", value2);
                        }
                        String strLIZIZ = PhoneNumberUtil.LIZIZ(value2);
                        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "formatNumber(...)");
                        NetworkHelper.LJJIIJZLJL(phoneSmsBindInputSmsFragment2, strLIZIZ, Scene.BIND_PHONE, Step.PHONE_BIND, null, null, 0, false, null, null, null, false, null, null, null, null, 65520).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(phoneSmsBindInputSmsFragment2, 263), 75)).LJIIL();
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(System.currentTimeMillis());
                        sb2.append(",2,");
                        sb2.append(anonymousClass2.toString());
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
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.pho11.sms.PhoneSmsBindInputSmsFragment$onViewCreated$2", "com_ss_android_ugc_aweme_account_business_phone_smslogin_PhoneSmsBindInputSmsFragment$onViewCreated$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        AccountPhoneSmsView accountPhoneSmsView = (AccountPhoneSmsView) _$_findCachedViewById(R.id.s___res_0x7f0a7f00);
        if (accountPhoneSmsView != null) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                i = arguments.getInt("countdown_interval", AccountCountDownView.n);
            } else {
                i = AccountCountDownView.n;
            }
            AccountPhoneSmsView.Q1(accountPhoneSmsView, this, null, i, 0, null, 26);
        }
    }
}
