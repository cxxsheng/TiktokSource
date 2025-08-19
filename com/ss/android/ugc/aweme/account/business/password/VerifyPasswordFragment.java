package com.ss.android.ugc.aweme.account.business.password;

import X.C0V8G;
import X.C0VGF;
import X.C0XNL;
import X.C800460VLl;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS56S0100000_19;
import Y.AConsumerS106S0100000_19;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import com.ss.android.ugc.aweme.account.business.ui.AccountPhoneSmsView;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.business.ui.LeftAreaType;
import com.ss.android.ugc.aweme.account.business.ui.RightAreaType;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.functions.Action;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public final class VerifyPasswordFragment extends BaseAccountFlowFragment {
    public String M;
    public String N;
    public Map<Integer, View> L = new LinkedHashMap();

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f8406O = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(113));

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "VerifyPasswordFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final int getLayout() {
        return R.layout.__res_0x7f0d03ae;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/password/VerifyPasswordFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "VerifyPasswordFragment";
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
        return String.valueOf(Step.UPDATE_PASSWORD_VERIFY.getValue());
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        if (C0V8G.LIZ(this)) {
            TimonTransmit.android_view_View_postDelayed(_$_findCachedViewById(R.id.root_view), new Runnable() { // from class: X.0V4Z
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
        boolean z;
        super.onStart();
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) _$_findCachedViewById(R.id.r_v_res_0x7f0a786e);
        String smsCode = ((AccountPhoneSmsView) _$_findCachedViewById(R.id.yna)).getSmsCode();
        if (smsCode == null) {
            smsCode = "";
        }
        if (smsCode.length() == 4) {
            z = true;
        } else {
            z = false;
        }
        duxAccountActionButton.setEnabled(z);
        ((AccountPhoneSmsView) _$_findCachedViewById(R.id.yna)).setOnSmsCodeWatcher(new C0VGF() { // from class: X.0V4g
            @Override // X.C0VGF
            public final void LIZ(String str) {
                boolean z2;
                DuxAccountActionButton duxAccountActionButton2 = (DuxAccountActionButton) this.LIZ._$_findCachedViewById(R.id.r_v_res_0x7f0a786e);
                if (str.length() == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                duxAccountActionButton2.setEnabled(z2);
                if (((DuxAccountActionButton) this.LIZ._$_findCachedViewById(R.id.r_v_res_0x7f0a786e)).isEnabled()) {
                    this.LIZ._$_findCachedViewById(R.id.r_v_res_0x7f0a786e).performClick();
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void showErrorToast(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        _$_findCachedViewById(R.id.hv7).setVisibility(0);
        ((TextView) _$_findCachedViewById(R.id.hv7)).setText(message);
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
        String bindPhone;
        String string;
        String phoneCountryCode;
        String strRelease;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (AccountProxyService.userService().isAccountOnlyHasSafeMobile()) {
            bindPhone = AccountProxyService.userService().getSafeMobileInfo();
        } else if (AccountProxyService.userService().isAccountHasOperatorMobile().booleanValue()) {
            bindPhone = AccountProxyService.userService().getOperatorUserInfo().LIZJ();
        } else {
            User userLIZJ = C800460VLl.LIZJ();
            if (userLIZJ != null) {
                bindPhone = userLIZJ.getBindPhone();
            } else {
                bindPhone = null;
            }
        }
        this.M = bindPhone;
        Bundle arguments = getArguments();
        String str3 = "";
        if (arguments == null || (string = arguments.getString("password_to_verify")) == null) {
            string = "";
        }
        this.N = string;
        String str4 = this.M;
        if (str4 == null || str4.length() == 0 || (str2 = this.N) == null || str2.length() == 0) {
            DmtToast.makeNegativeToast(getActivity(), "发生错误").show();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.root_view), new ACListenerS40S0100000_2(this, 1275));
        if (AccountProxyService.userService().isAccountOnlyHasSafeMobile()) {
            phoneCountryCode = AccountProxyService.userService().getSafeMobileCountryCode();
        } else if (AccountProxyService.userService().isAccountHasOperatorMobile().booleanValue()) {
            phoneCountryCode = String.valueOf(AccountProxyService.userService().getOperatorUserInfo().LIZ());
        } else {
            phoneCountryCode = C800460VLl.LIZ().getPhoneCountryCode();
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id.kn3);
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        if (phoneCountryCode == null || phoneCountryCode.length() == 0 || Intrinsics.areEqual(phoneCountryCode, "0") || (str = this.M) == null || StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "+", false, 2, (Object) null)) {
            strRelease = "";
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('+');
            sb2.append(phoneCountryCode);
            strRelease = StringBuilderCache.release(sb2);
        }
        sb.append(strRelease);
        sb.append(' ');
        String str5 = this.M;
        if (str5 != null) {
            str3 = str5;
        }
        sb.append(str3);
        objArr[0] = StringBuilderCache.release(sb);
        textView.setText(getString(R.string.__res_0x7f116700, objArr));
        ((AccountPhoneSmsView) _$_findCachedViewById(R.id.yna)).setActionClickListener(new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.password.VerifyPasswordFragment.onViewCreated.2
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
                String simpleName;
                Step step;
                anonymousClass2.getClass();
                if (!NoDoubleClickUtils.isDoubleClick(view2)) {
                    VerifyPasswordFragment.this.getClass();
                    if (AccountProxyService.userService().isBusinessAccount()) {
                        step = Step.OPERATOR_MOBILE_VERIFY;
                    } else if (AccountProxyService.userService().isAccountOnlyHasSafeMobile()) {
                        step = Step.SAFE_MOBILE_VERIFY;
                    } else {
                        step = Step.UPDATE_PASSWORD_VERIFY;
                    }
                    VerifyPasswordFragment verifyPasswordFragment = VerifyPasswordFragment.this;
                    String str6 = verifyPasswordFragment.M;
                    if (str6 == null) {
                        str6 = "";
                    }
                    NetworkHelper.LJJIIJZLJL(verifyPasswordFragment, str6, Scene.MODIFY_PASSWORD, step, null, null, 0, false, null, null, null, false, null, null, null, null, 65520).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(VerifyPasswordFragment.this, 192), 58)).LJIILIIL(new AConsumerS106S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(170), 58), new AConsumerS106S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(171), 58), new Action() { // from class: X.0V3Q
                        @Override // io.reactivex.functions.Action
                        public final void run() {
                        }
                    });
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(System.currentTimeMillis());
                        sb3.append(",2,");
                        sb3.append(anonymousClass2.toString());
                        sb3.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb3.append(simpleName);
                        sb3.append(',');
                        sb3.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb3.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.password.VerifyPasswordFragment$onViewCreated$2", "com_ss_android_ugc_aweme_account_business_password_VerifyPasswordFragment$onViewCreated$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.r_v_res_0x7f0a786e), new ACListenerS56S0100000_19(this, 12));
        _$_findCachedViewById(R.id.u4).performClick();
    }
}
