package com.ss.android.ugc.aweme.account.business.onekey;

import X.C0XNL;
import X.C1256004p1;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.bean.OneLoginPhoneBean;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyView;
import com.ss.android.ugc.aweme.account.business.ui.LeftAreaType;
import com.ss.android.ugc.aweme.account.business.ui.RightAreaType;
import com.ss.android.ugc.aweme.account.ui.dialog.AccountStatusViewDialog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class OneKeyThirdLoginForceBindFragment extends BaseOneKeyBindFragment {
    public Map<Integer, View> R = new LinkedHashMap();
    public AccountStatusViewDialog S;

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "OneKeyThirdLoginForceBindFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.onekey.BaseOneKeyBindFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/onekey/OneKeyThirdLoginForceBindFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.onekey.BaseOneKeyBindFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "OneKeyThirdLoginForceBindFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.onekey.BaseOneKeyBindFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void _$_clearFindViewByIdCache() {
        this.R.clear();
    }

    @Override // com.ss.android.ugc.aweme.account.business.onekey.BaseOneKeyBindFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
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
        return String.valueOf(Step.ONE_KEY_THIRD_LOGIN_FORCE_BIND.getValue());
    }

    @Override // com.ss.android.ugc.aweme.account.business.onekey.BaseOneKeyBindFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onBackPressed() {
        mobCancel();
        hW("back");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.business.onekey.BaseOneKeyBindFragment
    public final void updateViewWithPhoneInfo(OneLoginPhoneBean phone) {
        Intrinsics.checkNotNullParameter(phone, "phone");
        super.updateViewWithPhoneInfo(phone);
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.one_key_bind_title);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.onekey.BaseOneKeyBindFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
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

    @Override // com.ss.android.ugc.aweme.account.business.onekey.BaseOneKeyBindFragment
    public final void fW(boolean z) {
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putBoolean("before_jump_finish_current", !z);
        arguments.putInt("next_page_need_to_jump", Step.PHONE_SMS_THIRD_LOGIN_FORCE_BIND.getValue());
        notifyResult(arguments, 1);
    }

    @Override // com.ss.android.ugc.aweme.account.business.onekey.BaseOneKeyBindFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        TextView textView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            String string = activity.getString(R.string.__res_0x7f11648a);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.S = new AccountStatusViewDialog(activity, new C1256004p1(activity, string), R.style.__res_0x7f120620);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.one_key_bind), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.onekey.OneKeyThirdLoginForceBindFragment.onViewCreated.2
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
                AccountPrivacyView accountPrivacyViewEW = OneKeyThirdLoginForceBindFragment.this.eW();
                if (accountPrivacyViewEW != null) {
                    OneKeyThirdLoginForceBindFragment oneKeyThirdLoginForceBindFragment = OneKeyThirdLoginForceBindFragment.this;
                    AccountPrivacyView.LJI(accountPrivacyViewEW, oneKeyThirdLoginForceBindFragment, new ALambdaS850S0100000_19(oneKeyThirdLoginForceBindFragment, 214), 2);
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass2.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.onekey.OneKeyThirdLoginForceBindFragment$onViewCreated$2", "com_ss_android_ugc_aweme_account_business_onekey_OneKeyThirdLoginForceBindFragment$onViewCreated$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        Bundle arguments = getArguments();
        if (arguments != null && arguments.getBoolean("is_in_hotsoon_qq_bind") && (textView = (TextView) _$_findCachedViewById(R.id.one_key_bind_title)) != null) {
            textView.setText(R.string.__res_0x7f110886);
        }
    }
}
