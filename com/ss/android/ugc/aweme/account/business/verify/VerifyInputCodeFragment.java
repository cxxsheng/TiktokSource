package com.ss.android.ugc.aweme.account.business.verify;

import X.C0V8G;
import X.C0VB8;
import X.C0VGF;
import X.C0XNL;
import X.C798560VEd;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS56S0100000_19;
import Y.AConsumerS106S0100000_19;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import com.ss.android.ugc.aweme.account.business.ui.AccountPhoneSmsView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyView;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.business.ui.LeftAreaType;
import com.ss.android.ugc.aweme.account.business.ui.RightAreaType;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public final class VerifyInputCodeFragment extends BaseAccountFlowFragment {
    public Map<Integer, View> L = new LinkedHashMap();
    public C0VB8 M;
    public boolean N;

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "VerifyInputCodeFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final int getLayout() {
        return R.layout.__res_0x7f0d03a8;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/verify/VerifyInputCodeFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "VerifyInputCodeFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onBackPressed() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final View AV() {
        return _$_findCachedViewById(R.id.l5z);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void _$_clearFindViewByIdCache() {
        this.L.clear();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final Pair<LeftAreaType, RightAreaType> SV() {
        return new Pair<>(LeftAreaType.BACK, RightAreaType.NONE);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return String.valueOf(Step.VERIFY_INPUT_CODES.getValue());
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        KeyboardUtils.dismissKeyboard(_$_findCachedViewById(R.id.ym9));
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        if (C0V8G.LIZIZ(this)) {
            TimonTransmit.android_view_View_postDelayed(_$_findCachedViewById(R.id.root_view), new Runnable() { // from class: X.0V4e
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View view_$_findCachedViewById;
                    if (this.a.MV() && (view_$_findCachedViewById = this.a._$_findCachedViewById(R.id.ym9)) != null) {
                        view_$_findCachedViewById.requestFocus();
                        KeyboardUtils.openKeyboardImplicit(view_$_findCachedViewById);
                    }
                }
            }, 500L);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        ((AccountPhoneSmsView) _$_findCachedViewById(R.id.yna)).setOnSmsCodeWatcher(new C0VGF() { // from class: X.0V4h
            @Override // X.C0VGF
            public final void LIZ(String str) {
                boolean z;
                DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) this.LIZ._$_findCachedViewById(R.id.login);
                if (str.length() == 4) {
                    z = true;
                } else {
                    z = false;
                }
                duxAccountActionButton.setEnabled(z);
                this.LIZ._$_findCachedViewById(R.id.hv7).setVisibility(8);
                if (str.length() == 4) {
                    this.LIZ._$_findCachedViewById(R.id.login).performClick();
                }
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        ((AccountPhoneSmsView) _$_findCachedViewById(R.id.yna)).setOnSmsCodeWatcher(null);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void showErrorToast(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.hv7);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(0);
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id.hv7);
        if (textView != null) {
            textView.setText(message);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final View _$_findCachedViewById(int i) {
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

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void startCountDown(int i, int i2) {
        AccountPhoneSmsView accountPhoneSmsView = (AccountPhoneSmsView) _$_findCachedViewById(R.id.yna);
        if (accountPhoneSmsView != null) {
            AccountPhoneSmsView.Q1(accountPhoneSmsView, this, null, i2, i, AFLambdaS317S0000000_19.get$arr$(270), 2);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        PhoneNumberUtil.PhoneNumber value;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C0VB8 c0vb8 = (C0VB8) ViewModelProviders.of(activity).get(C0VB8.class);
            this.M = c0vb8;
            if (c0vb8 != null && (mediatorLiveData = c0vb8.a) != null && (value = mediatorLiveData.getValue()) != null) {
                TextView textView = (TextView) _$_findCachedViewById(R.id.l5z);
                StringBuilder sb = StringBuilderCache.get();
                sb.append('+');
                sb.append(value.getCountryCode());
                sb.append(' ');
                sb.append(value.getNationalNumber());
                textView.setText(getString(R.string.__res_0x7f116700, StringBuilderCache.release(sb)));
            }
        }
        C798560VEd.LIZ((AppCompatTextView) _$_findCachedViewById(R.id.title));
        _$_findCachedViewById(R.id.uom).setVisibility(8);
        AccountPrivacyView accountPrivacyView = (AccountPrivacyView) _$_findCachedViewById(R.id.uom);
        if (accountPrivacyView != null) {
            accountPrivacyView.LIZJ(this);
        }
        ((DuxAccountActionButton) _$_findCachedViewById(R.id.login)).LJ(getString(R.string.__res_0x7f1130a6), getString(R.string.__res_0x7f11854f), null);
        ((AccountPhoneSmsView) _$_findCachedViewById(R.id.yna)).setActionClickListener(new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.verify.VerifyInputCodeFragment$setupViews$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, VerifyInputCodeFragment$setupViews$1.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(VerifyInputCodeFragment$setupViews$1 verifyInputCodeFragment$setupViews$1, View view2) {
                PhoneNumberUtil.PhoneNumber phoneNumber;
                MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData2;
                PhoneNumberUtil.PhoneNumber value2;
                boolean zL1;
                MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData3;
                String simpleName;
                if (!((AccountPhoneSmsView) verifyInputCodeFragment$setupViews$1.a._$_findCachedViewById(R.id.yna)).E1()) {
                    VerifyInputCodeFragment verifyInputCodeFragment = verifyInputCodeFragment$setupViews$1.a;
                    String string = verifyInputCodeFragment.getString(R.string.__res_0x7f11b7ee);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    verifyInputCodeFragment.showErrorToast(string);
                } else {
                    C0VB8 c0vb82 = verifyInputCodeFragment$setupViews$1.a.M;
                    if (c0vb82 == null || (mediatorLiveData3 = c0vb82.a) == null || (phoneNumber = mediatorLiveData3.getValue()) == null) {
                        phoneNumber = new PhoneNumberUtil.PhoneNumber();
                    }
                    if (!PhoneNumberUtil.LJ(phoneNumber)) {
                        VerifyInputCodeFragment verifyInputCodeFragment2 = verifyInputCodeFragment$setupViews$1.a;
                        String string2 = verifyInputCodeFragment2.getString(R.string.__res_0x7f11b8df);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        verifyInputCodeFragment2.showErrorToast(string2);
                    } else {
                        C0VB8 c0vb83 = verifyInputCodeFragment$setupViews$1.a.M;
                        if (c0vb83 != null && (mediatorLiveData2 = c0vb83.a) != null && (value2 = mediatorLiveData2.getValue()) != null) {
                            VerifyInputCodeFragment verifyInputCodeFragment3 = verifyInputCodeFragment$setupViews$1.a;
                            Bundle arguments = verifyInputCodeFragment3.getArguments();
                            if (arguments != null) {
                                arguments.putSerializable("phone_number", value2);
                            }
                            String strLIZIZ = PhoneNumberUtil.LIZIZ(value2);
                            Intrinsics.checkNotNullExpressionValue(strLIZIZ, "formatNumber(...)");
                            Scene scene = Scene.VERIFY_CREDENTIAL;
                            Step step = Step.VERIFY_INPUT_CODES;
                            AccountPhoneSmsView accountPhoneSmsView = (AccountPhoneSmsView) verifyInputCodeFragment3._$_findCachedViewById(R.id.yna);
                            if (accountPhoneSmsView != null) {
                                zL1 = accountPhoneSmsView.L1();
                            } else {
                                zL1 = false;
                            }
                            NetworkHelper.LJJIIJZLJL(verifyInputCodeFragment3, strLIZIZ, scene, step, null, null, 0, zL1, null, null, null, false, null, null, null, null, 65392).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(verifyInputCodeFragment3, 376), 99)).LJIIL();
                        }
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(System.currentTimeMillis());
                        sb2.append(",2,");
                        sb2.append(verifyInputCodeFragment$setupViews$1.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.ver.VerifyInputCodeFragment$setupViews$1", "com_ss_android_ugc_aweme_account_business_verify_VerifyInputCodeFragment$setupViews$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.login), new ACListenerS56S0100000_19(this, 36));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.root_view), new ACListenerS40S0100000_2(this, 1348));
        ((DuxAccountActionButton) _$_findCachedViewById(R.id.login)).setEnabled(false);
        if (!this.N) {
            this.N = true;
            _$_findCachedViewById(R.id.u4).performClick();
        }
    }
}
