package com.ss.android.ugc.aweme.account.business.phone.smslogin;

import X.C0V8G;
import X.C0VB6;
import X.C0VB8;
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
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import com.ss.android.ugc.aweme.account.business.ui.AccountActionState;
import com.ss.android.ugc.aweme.account.business.ui.AccountHeaderView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPhoneNumberInputView;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.business.ui.LeftAreaType;
import com.ss.android.ugc.aweme.account.business.ui.RightAreaType;
import com.ss.android.ugc.aweme.account.model.CountryCode;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public final class PhoneSmsBindInputPhoneFragment extends BasePhoneSmsBindFragment {
    public Map<Integer, View> R = new LinkedHashMap();

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "PhoneSmsBindInputPhoneFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/phone/smslogin/PhoneSmsBindInputPhoneFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PhoneSmsBindInputPhoneFragment";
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

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return String.valueOf(Step.PHONE_SMS_BIND_PHONE.getValue());
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onBackPressed() {
        gW("back", null);
        return super.onBackPressed();
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) _$_findCachedViewById(R.id.s_8_res_0x7f0a7efd);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setState(AccountActionState.NORMAL);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        View view_$_findCachedViewById;
        super.onResume();
        if (C0V8G.LIZ(this) && (view_$_findCachedViewById = _$_findCachedViewById(R.id.root_view)) != null) {
            TimonTransmit.android_view_View_postDelayed(view_$_findCachedViewById, new Runnable() { // from class: X.0V4i
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View view_$_findCachedViewById2 = this.a._$_findCachedViewById(R.id.s_j_res_0x7f0a7f0c);
                    if (view_$_findCachedViewById2 != null) {
                        view_$_findCachedViewById2.requestFocus();
                        KeyboardUtils.openKeyboardImplicit(view_$_findCachedViewById2);
                    }
                }
            }, 500L);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        PhoneNumberUtil.PhoneNumber value;
        super.onStart();
        C0VB8 c0vb8 = this.M;
        if (c0vb8 != null && (mediatorLiveData = c0vb8.a) != null && (value = mediatorLiveData.getValue()) != null) {
            ((AccountPhoneNumberInputView) _$_findCachedViewById(R.id.s___res_0x7f0a7eff)).I1(value, false);
            ((DuxAccountActionButton) _$_findCachedViewById(R.id.s_8_res_0x7f0a7efd)).setEnabled(PhoneNumberUtil.LJ(value));
        }
        ((AccountPhoneNumberInputView) _$_findCachedViewById(R.id.s___res_0x7f0a7eff)).setPhoneNumberWatcher(new C0VB6() { // from class: X.0V4O
            @Override // X.C0VB6
            public final void LIZ(PhoneNumberUtil.PhoneNumber phoneNumber, int i) {
                MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData2;
                C0VB8 c0vb82 = this.LIZ.M;
                if (c0vb82 != null && (mediatorLiveData2 = c0vb82.a) != null) {
                    mediatorLiveData2.setValue(phoneNumber);
                }
                ((DuxAccountActionButton) this.LIZ._$_findCachedViewById(R.id.s_8_res_0x7f0a7efd)).setEnabled(PhoneNumberUtil.LJ(phoneNumber));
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
        RightAreaType rightAreaType;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("enter_from", getEnterFrom());
        c793650Uy0.LJFF("action_type", "phone_bundling");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_phone_bundling", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.phone.smslogin.PhoneSmsBindInputPhoneFragment", "com.ss.android.ugc.aweme.account.business.phone.smslogin.PhoneSmsBindInputPhoneFragment", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "0");
        _$_findCachedViewById(R.id.s___res_0x7f0a7f00).setVisibility(8);
        ((DuxAccountActionButton) _$_findCachedViewById(R.id.s_8_res_0x7f0a7efd)).LJ(getString(R.string.__res_0x7f1166fd), "", null);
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
        if (dW()) {
            ((TextView) _$_findCachedViewById(R.id.s___res_0x7f0a7f02)).setText(R.string.__res_0x7f116358);
            ((TextView) _$_findCachedViewById(R.id.s___res_0x7f0a7f01)).setText(R.string.__res_0x7f116357);
            ((AccountPhoneNumberInputView) _$_findCachedViewById(R.id.s___res_0x7f0a7eff)).setFixCountryCode(CountryCode.LJ);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.s_8_res_0x7f0a7efd), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.phone.smslogin.PhoneSmsBindInputPhoneFragment.onViewCreated.1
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
                MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
                PhoneNumberUtil.PhoneNumber value;
                String simpleName;
                anonymousClass1.getClass();
                C793650Uy0 c793650Uy02 = new C793650Uy0();
                c793650Uy02.LJFF("enter_from", PhoneSmsBindInputPhoneFragment.this.getEnterFrom());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("phone_bundling_submit", c793650Uy02.LIZ, "com.ss.android.ugc.aweme.account.business.phone.smslogin.PhoneSmsBindInputPhoneFragment", "com.ss.android.ugc.aweme.account.business.phone.smslogin.PhoneSmsBindInputPhoneFragment$onViewCreated$1", "com_ss_android_ugc_aweme_account_business_phone_smslogin_PhoneSmsBindInputPhoneFragment$onViewCreated$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
                PhoneSmsBindInputPhoneFragment.this._$_findCachedViewById(R.id.s_9_res_0x7f0a7efe).setVisibility(8);
                if (!NetworkUtils.isNetworkAvailable(PhoneSmsBindInputPhoneFragment.this.getContext())) {
                    PhoneSmsBindInputPhoneFragment phoneSmsBindInputPhoneFragment = PhoneSmsBindInputPhoneFragment.this;
                    String string = phoneSmsBindInputPhoneFragment.getString(R.string.network_unavailable);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    phoneSmsBindInputPhoneFragment.showErrorToast(string);
                } else {
                    ((DuxAccountActionButton) PhoneSmsBindInputPhoneFragment.this._$_findCachedViewById(R.id.s_8_res_0x7f0a7efd)).setState(AccountActionState.LOADING);
                    C0VB8 c0vb8 = PhoneSmsBindInputPhoneFragment.this.M;
                    if (c0vb8 != null && (mediatorLiveData = c0vb8.a) != null && (value = mediatorLiveData.getValue()) != null) {
                        PhoneSmsBindInputPhoneFragment phoneSmsBindInputPhoneFragment2 = PhoneSmsBindInputPhoneFragment.this;
                        String strLIZIZ = PhoneNumberUtil.LIZIZ(value);
                        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "formatNumber(...)");
                        phoneSmsBindInputPhoneFragment2.getClass();
                        NetworkHelper.LJJIIJZLJL(phoneSmsBindInputPhoneFragment2, strLIZIZ, Scene.BIND_PHONE, Step.PHONE_BIND, null, null, 0, false, null, null, null, false, null, null, null, null, 65520).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(phoneSmsBindInputPhoneFragment2, 261), 74)).doFinally(new AActionS583S0100000_19(phoneSmsBindInputPhoneFragment2, 71)).LJIIL();
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass1.toString());
                        sb.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.pho11.sms.PhoneSmsBindInputPhoneFragment$onViewCreated$1", "com_ss_android_ugc_aweme_account_business_phone_smslogin_PhoneSmsBindInputPhoneFragment$onViewCreated$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }
}
