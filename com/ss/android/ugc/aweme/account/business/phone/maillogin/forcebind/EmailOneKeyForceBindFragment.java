package com.ss.android.ugc.aweme.account.business.phone.maillogin.forcebind;

import X.C0V58;
import X.C0XNL;
import X.C1256004p1;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.bean.OneLoginPhoneBean;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.onekey.BaseOneKeyBindFragment;
import com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyView;
import com.ss.android.ugc.aweme.account.business.ui.LeftAreaType;
import com.ss.android.ugc.aweme.account.business.ui.RightAreaType;
import com.ss.android.ugc.aweme.account.ui.dialog.AccountStatusViewDialog;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS544S0200000_19;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class EmailOneKeyForceBindFragment extends BaseOneKeyBindFragment {
    public Map<Integer, View> R = new LinkedHashMap();
    public final Lazy S = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 268));
    public AccountStatusViewDialog T;

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "EmailOneKeyForceBindFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.onekey.BaseOneKeyBindFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/phone/maillogin/forcebind/EmailOneKeyForceBindFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.onekey.BaseOneKeyBindFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "EmailOneKeyForceBindFragment";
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
        return String.valueOf(Step.ONE_KEY_EMAIL_FORCE_BIND.getValue());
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
        arguments.putInt("next_page_need_to_jump", Step.PHONE_SMS_EMAIL_FORCE_BIND.getValue());
        notifyResult(arguments, 1);
    }

    @Override // com.ss.android.ugc.aweme.account.business.onekey.BaseOneKeyBindFragment
    public final void gW(OneLoginPhoneBean phoneBean) {
        String string;
        Intrinsics.checkNotNullParameter(phoneBean, "phoneBean");
        String enterFrom = getEnterFrom();
        HashMap map = new HashMap();
        map.put("platform", this.Q.getValue());
        map.put("enter_method", getEnterMethod());
        map.put("risk_verify", ProfileManager.VERSION);
        Bundle arguments = getArguments();
        String str = "";
        if (arguments != null && (string = arguments.getString("email", "")) != null) {
            str = string;
        }
        map.put("mail_platform", C0V58.LIZ(str));
        map.put("carrier", phoneBean.getFrom());
        AccountMobHelper.LJ(enterFrom, LiveAudienceAvatarConfig.DEFAULT, "oneclick_bind", LiveAudienceAvatarConfig.DEFAULT, "change_new_bind", map);
    }

    @Override // com.ss.android.ugc.aweme.account.business.onekey.BaseOneKeyBindFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            String string = activity.getString(R.string.__res_0x7f11648a);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.T = new AccountStatusViewDialog(activity, new C1256004p1(activity, string), R.style.__res_0x7f120620);
        }
        final Bundle arguments = getArguments();
        if (arguments != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.one_key_bind), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.phone.maillogin.forcebind.EmailOneKeyForceBindFragment$onViewCreated$2$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, EmailOneKeyForceBindFragment$onViewCreated$2$1.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(EmailOneKeyForceBindFragment$onViewCreated$2$1 emailOneKeyForceBindFragment$onViewCreated$2$1, View view2) {
                    String simpleName;
                    AccountPrivacyView accountPrivacyViewEW = emailOneKeyForceBindFragment$onViewCreated$2$1.a.eW();
                    if (accountPrivacyViewEW != null) {
                        EmailOneKeyForceBindFragment emailOneKeyForceBindFragment = emailOneKeyForceBindFragment$onViewCreated$2$1.a;
                        AccountPrivacyView.LJI(accountPrivacyViewEW, emailOneKeyForceBindFragment, new ALambdaS544S0200000_19(emailOneKeyForceBindFragment, arguments, 26), 2);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(emailOneKeyForceBindFragment$onViewCreated$2$1.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.pho11.mai28.forcebind.EmailOneKeyForceBindFragment$onViewCreated$2$1", "com_ss_android_ugc_aweme_account_business_phone_maillogin_forcebind_EmailOneKeyForceBindFragment$onViewCreated$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onInterceptError(int i, String errorMsg, Scene scene, Step step, JSONObject extra) {
        String string;
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (scene == Scene.LOGIN) {
            Context context = getContext();
            if (errorMsg.length() > 0) {
                string = errorMsg;
            } else {
                string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f11089c);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            DmtToast.makeNegativeToast(context, string).show();
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.onBackPressed();
            }
        }
        super.onInterceptError(i, errorMsg, scene, step, extra);
        return false;
    }
}
