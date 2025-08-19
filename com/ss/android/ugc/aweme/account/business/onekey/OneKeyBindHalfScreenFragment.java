package com.ss.android.ugc.aweme.account.business.onekey;

import X.C0V5I;
import X.C0XNL;
import X.C1256004p1;
import android.content.Intent;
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
import com.ss.android.ugc.aweme.account.business.ui.AccountHeaderView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyView;
import com.ss.android.ugc.aweme.account.business.ui.LeftAreaType;
import com.ss.android.ugc.aweme.account.business.ui.RightAreaType;
import com.ss.android.ugc.aweme.account.ui.dialog.AccountStatusViewDialog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.io.Serializable;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class OneKeyBindHalfScreenFragment extends BaseOneKeyBindFragment {
    public AccountStatusViewDialog R;
    public final BindDialogFragment S = new BindDialogFragment();

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "OneKeyBindHalfScreenFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.onekey.BaseOneKeyBindFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final int getLayout() {
        return R.layout.__res_0x7f0d038c;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getPanelType() {
        return "halfscreen";
    }

    @Override // com.ss.android.ugc.aweme.account.business.onekey.BaseOneKeyBindFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/onekey/OneKeyBindHalfScreenFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.onekey.BaseOneKeyBindFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "OneKeyBindHalfScreenFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return String.valueOf(Step.ONE_KEY_BIND.getValue());
    }

    @Override // com.ss.android.ugc.aweme.account.business.onekey.BaseOneKeyBindFragment
    public final View YV() {
        View view = this.S.getView();
        if (view != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.one_key_bind);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.account.business.onekey.BaseOneKeyBindFragment
    public final TextView ZV() {
        View view = this.S.getView();
        if (view != null) {
            return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.one_key_bind_authentication_title);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.account.business.onekey.BaseOneKeyBindFragment
    public final View aW() {
        View view = this.S.getView();
        if (view != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.si0);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.account.business.onekey.BaseOneKeyBindFragment
    public final TextView cW() {
        View view = this.S.getView();
        if (view != null) {
            return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.one_key_bind_phone_number);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.account.business.onekey.BaseOneKeyBindFragment
    public final View dW() {
        View view = this.S.getView();
        if (view != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.one_key_bind_use_other_phone);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.account.business.onekey.BaseOneKeyBindFragment
    public final AccountPrivacyView eW() {
        View view = this.S.getView();
        if (view != null) {
            return (AccountPrivacyView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.one_key_login_privacy_view);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        Intent intent;
        super.onPause();
        FragmentActivity activity = getActivity();
        if (activity != null && (intent = activity.getIntent()) != null) {
            intent.putExtra("need_pause_play", true);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        Intent intent;
        super.onResume();
        FragmentActivity activity = getActivity();
        if (activity != null && (intent = activity.getIntent()) != null) {
            intent.putExtra("need_pause_play", false);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.onekey.BaseOneKeyBindFragment
    public final void initView() {
        Serializable serializable;
        if (this.S.getView() == null) {
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C0V5I.LJIIJ(0, activity);
        }
        Bundle arguments = getArguments();
        OneLoginPhoneBean oneLoginPhoneBean = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("one_login_phone_bean");
        } else {
            serializable = null;
        }
        if (serializable instanceof OneLoginPhoneBean) {
            oneLoginPhoneBean = (OneLoginPhoneBean) serializable;
        }
        this.M = oneLoginPhoneBean;
        if (oneLoginPhoneBean != null) {
            gW(oneLoginPhoneBean);
        }
        super.initView();
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            String string = activity2.getString(R.string.__res_0x7f11648a);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.R = new AccountStatusViewDialog(activity2, new C1256004p1(activity2, string), R.style.__res_0x7f120620);
        }
        View viewYV = YV();
        if (viewYV != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewYV, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.onekey.OneKeyBindHalfScreenFragment.initView.3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, AnonymousClass3.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(AnonymousClass3 anonymousClass3, View view) {
                    String simpleName;
                    AccountPrivacyView accountPrivacyViewEW = OneKeyBindHalfScreenFragment.this.eW();
                    if (accountPrivacyViewEW != null) {
                        OneKeyBindHalfScreenFragment oneKeyBindHalfScreenFragment = OneKeyBindHalfScreenFragment.this;
                        AccountPrivacyView.LJI(accountPrivacyViewEW, oneKeyBindHalfScreenFragment, new ALambdaS850S0100000_19(oneKeyBindHalfScreenFragment, 209), 2);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass3.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.onekey.OneKeyBindHalfScreenFragment$initView$3", "com_ss_android_ugc_aweme_account_business_onekey_OneKeyBindHalfScreenFragment$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.onekey.BaseOneKeyBindFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        this.S.setHalfScreenFragment(this);
        super.onCreate(bundle);
        this.S.show(getChildFragmentManager(), "bottom_sheet");
    }

    @Override // com.ss.android.ugc.aweme.account.business.onekey.BaseOneKeyBindFragment
    public final void fW(boolean z) {
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putBoolean("before_jump_finish_current", !z);
        arguments.putInt("next_page_need_to_jump", Step.PHONE_BIND.getValue());
        notifyResult(arguments, 1);
    }

    @Override // com.ss.android.ugc.aweme.account.business.onekey.BaseOneKeyBindFragment
    public final void updateViewWithPhoneInfo(OneLoginPhoneBean phone) {
        AccountHeaderView accountHeaderView;
        Intrinsics.checkNotNullParameter(phone, "phone");
        super.updateViewWithPhoneInfo(phone);
        View view = this.S.getView();
        if (view != null && (accountHeaderView = (AccountHeaderView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.header_view)) != null) {
            accountHeaderView.LIZIZ(this, LeftAreaType.NONE, RightAreaType.CLOSE);
            accountHeaderView.setInterceptRightClick(new ALambdaS837S0100000_6(this, 267));
        }
        View viewDW = dW();
        if (viewDW != null) {
            viewDW.setEnabled(true);
        }
    }
}
