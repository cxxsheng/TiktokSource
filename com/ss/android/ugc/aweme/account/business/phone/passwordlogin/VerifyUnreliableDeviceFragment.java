package com.ss.android.ugc.aweme.account.business.phone.passwordlogin;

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
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import com.ss.android.ugc.aweme.account.business.ui.AccountPhoneSmsView;
import com.ss.android.ugc.aweme.account.business.ui.AccountVoiceCodeView;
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
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public final class VerifyUnreliableDeviceFragment extends BaseAccountFlowFragment {
    public Map<Integer, View> L = new LinkedHashMap();
    public C0VB8 M;
    public boolean N;

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "VerifyUnreliableDeviceFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final int getLayout() {
        return R.layout.__res_0x7f0d03b0;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/phone/passwordlogin/VerifyUnreliableDeviceFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "VerifyUnreliableDeviceFragment";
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
        return String.valueOf(Step.VERIFY_UNRELIABLE_DEVICE.getValue());
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        KeyboardUtils.dismissKeyboard(_$_findCachedViewById(R.id.ym9));
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        if (C0V8G.LIZ(this)) {
            TimonTransmit.android_view_View_postDelayed(_$_findCachedViewById(R.id.root_view), new Runnable() { // from class: X.0V4c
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
        ((AccountPhoneSmsView) _$_findCachedViewById(R.id._3_b_res_0x7f0ac48f)).setOnSmsCodeWatcher(new C0VGF() { // from class: X.0V4j
            @Override // X.C0VGF
            public final void LIZ(String str) {
                boolean z;
                DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) this.LIZ._$_findCachedViewById(R.id._3___res_0x7f0ac48c);
                if (duxAccountActionButton != null) {
                    if (str.length() == 4) {
                        z = true;
                    } else {
                        z = false;
                    }
                    duxAccountActionButton.setEnabled(z);
                }
                View view_$_findCachedViewById = this.LIZ._$_findCachedViewById(R.id._3___res_0x7f0ac48b);
                if (view_$_findCachedViewById != null) {
                    view_$_findCachedViewById.setVisibility(8);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void showErrorToast(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        View view_$_findCachedViewById = _$_findCachedViewById(R.id._3___res_0x7f0ac48b);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(0);
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id._3___res_0x7f0ac48b);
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

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        PhoneNumberUtil.PhoneNumber value;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C798560VEd.LIZ((AppCompatTextView) _$_findCachedViewById(R.id._3_c_res_0x7f0ac490));
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C0VB8 c0vb8 = (C0VB8) ViewModelProviders.of(activity).get(C0VB8.class);
            this.M = c0vb8;
            if (c0vb8 != null && (mediatorLiveData = c0vb8.a) != null && (value = mediatorLiveData.getValue()) != null) {
                TextView textView = (TextView) _$_findCachedViewById(R.id._3_a_res_0x7f0ac48e);
                StringBuilder sb = StringBuilderCache.get();
                sb.append('+');
                sb.append(value.getCountryCode());
                sb.append(' ');
                sb.append(value.getNationalNumber());
                textView.setText(getString(R.string.__res_0x7f116700, StringBuilderCache.release(sb)));
            }
        }
        ((AccountPhoneSmsView) _$_findCachedViewById(R.id._3_b_res_0x7f0ac48f)).setActionClickListener(new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.phone.passwordlogin.VerifyUnreliableDeviceFragment.onViewCreated.2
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
                PhoneNumberUtil.PhoneNumber phoneNumber;
                MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData2;
                PhoneNumberUtil.PhoneNumber value2;
                boolean zL1;
                String simpleName;
                MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData3;
                C0VB8 c0vb82 = VerifyUnreliableDeviceFragment.this.M;
                if (c0vb82 == null || (mediatorLiveData3 = c0vb82.a) == null || (phoneNumber = mediatorLiveData3.getValue()) == null) {
                    phoneNumber = new PhoneNumberUtil.PhoneNumber();
                }
                if (!PhoneNumberUtil.LJ(phoneNumber)) {
                    DmtToast.makeNegativeToast(VerifyUnreliableDeviceFragment.this.getContext(), VerifyUnreliableDeviceFragment.this.getResources().getString(R.string.__res_0x7f11b8df)).show();
                } else {
                    C0VB8 c0vb83 = VerifyUnreliableDeviceFragment.this.M;
                    if (c0vb83 != null && (mediatorLiveData2 = c0vb83.a) != null && (value2 = mediatorLiveData2.getValue()) != null) {
                        VerifyUnreliableDeviceFragment verifyUnreliableDeviceFragment = VerifyUnreliableDeviceFragment.this;
                        Bundle arguments = verifyUnreliableDeviceFragment.getArguments();
                        if (arguments != null) {
                            arguments.putSerializable("phone_number", value2);
                        }
                        String strLIZIZ = PhoneNumberUtil.LIZIZ(value2);
                        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "formatNumber(...)");
                        Scene scene = Scene.LOGIN;
                        Step step = Step.PHONE_SMS_LOGIN;
                        AccountPhoneSmsView accountPhoneSmsView = (AccountPhoneSmsView) verifyUnreliableDeviceFragment._$_findCachedViewById(R.id._3_b_res_0x7f0ac48f);
                        if (accountPhoneSmsView != null) {
                            zL1 = accountPhoneSmsView.L1();
                        } else {
                            zL1 = false;
                        }
                        NetworkHelper.LJJIIJZLJL(verifyUnreliableDeviceFragment, strLIZIZ, scene, step, null, null, 0, zL1, null, null, null, false, null, null, null, null, 65392).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(verifyUnreliableDeviceFragment, 233), 67)).LJIIL();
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.pho11.passwordlogin.VerifyUnreliableDeviceFragment$onViewCreated$2", "com_ss_android_ugc_aweme_account_business_phone_passwordlogin_VerifyUnreliableDeviceFragment$onViewCreated$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        AccountVoiceCodeView.LIZIZ((AccountVoiceCodeView) _$_findCachedViewById(R.id._3___res_0x7f0ac48d), new ALambdaS850S0100000_19(this, 253));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._3___res_0x7f0ac48c), new ACListenerS56S0100000_19(this, 19));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.root_view), new ACListenerS40S0100000_2(this, 1291));
        ((DuxAccountActionButton) _$_findCachedViewById(R.id._3___res_0x7f0ac48c)).setEnabled(false);
        if (!this.N) {
            this.N = true;
            _$_findCachedViewById(R.id.u4).performClick();
        }
    }
}
