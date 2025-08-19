package com.ss.android.ugc.aweme.following.reminder.panel;

import X.C0XNL;
import X.C2238871CdG;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS183S0100000_48;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.Toast;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.following.reminder.panel.FollowSetUpdateReminderViewModel;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class FollowSetUpdateReminderPanelFragment extends BottomSheetDialogFragment implements View.OnClickListener, SceneInterface {
    public static final C2238871CdG Companion = new C2238871CdG();
    public String currentLiveStatus;
    public String currentVideoStatus;
    public String enterFrom;
    public String enterMethod;
    public int isGuide;
    public FollowSetUpdateReminderViewModel mViewModel;
    public User user;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final Integer[] videoCheckIconIds = {Integer.valueOf(R.id._3wq_res_0x7f0ac1f2), Integer.valueOf(R.id._3ws_res_0x7f0ac1f4), Integer.valueOf(R.id._3wu_res_0x7f0ac1f6)};
    public final Integer[] liveCheckIconIds = {Integer.valueOf(R.id._3wd_res_0x7f0ac1e5), Integer.valueOf(R.id._3wf_res_0x7f0ac1e7), Integer.valueOf(R.id._3wh_res_0x7f0ac1e9)};

    @JvmStatic
    public static final FollowSetUpdateReminderPanelFragment newInstance(User user, String str, String str2, int i) {
        Companion.getClass();
        return C2238871CdG.LIZ(user, str, str2, i);
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/following/reminder/panel/FollowSetUpdateReminderPanelFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "FollowSetUpdateReminderPanelFragment";
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws NumberFormatException {
        ViewEventTracker.onViewClick(view);
        com_ss_android_ugc_aweme_following_reminder_panel_FollowSetUpdateReminderPanelFragment_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final String getEnterFrom() {
        String str = this.enterFrom;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("enterFrom");
        return null;
    }

    public final String getEnterMethod() {
        String str = this.enterMethod;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("enterMethod");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        FollowSetUpdateReminderViewModel followSetUpdateReminderViewModel = this.mViewModel;
        if (followSetUpdateReminderViewModel != null) {
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            followSetUpdateReminderViewModel.dl1(context);
        }
    }

    private final void initView() {
        if (!ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
            _$_findCachedViewById(R.id._3wt_res_0x7f0ac1f5).setVisibility(8);
            _$_findCachedViewById(R.id._3wg_res_0x7f0ac1e8).setVisibility(8);
        }
    }

    public final void fixHeight() {
        ViewParent parent;
        _$_findCachedViewById(R.id._3w0_res_0x7f0ac1fc).measure(0, 0);
        int measuredHeight = _$_findCachedViewById(R.id._3w0_res_0x7f0ac1fc).getMeasuredHeight();
        View view = getView();
        View view2 = null;
        if (view != null) {
            parent = view.getParent();
        } else {
            parent = null;
        }
        if (parent instanceof View) {
            view2 = (View) parent;
        }
        BottomSheetBehavior.from(view2).setPeekHeight(measuredHeight);
    }

    private final void initClickListener() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._3ww_res_0x7f0ac1f8), new ACListenerS40S0100000_2(this, 2225));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._3wj_res_0x7f0ac1eb), new ACListenerS40S0100000_2(this, 2226));
        ((DmtSettingSwitch) _$_findCachedViewById(R.id._3wn_res_0x7f0ac1ef)).setOnCheckedChangeListener(new DmtSettingSwitch.OnCheckedChangeListener() { // from class: X.1CdH
            @Override // com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch.OnCheckedChangeListener
            public final void onCheckedChanged(DmtSettingSwitch dmtSettingSwitch, boolean z) {
                FollowSetUpdateReminderViewModel followSetUpdateReminderViewModel;
                if (z && (followSetUpdateReminderViewModel = this.LIZ.mViewModel) != null) {
                    Context context = dmtSettingSwitch.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    followSetUpdateReminderViewModel.el1(context, null, true);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._3wz_res_0x7f0ac1fb), new ACListenerS40S0100000_2(this, 2227));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._3wc_res_0x7f0ac1e4), new ACListenerS40S0100000_2(this, 2228));
        ((DmtSettingSwitch) _$_findCachedViewById(R.id._3wn_res_0x7f0ac1ef)).setEnableTouch(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._3wm_res_0x7f0ac1ee), new ACListenerS40S0100000_2(this, 2229));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._3wr_res_0x7f0ac1f3), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._3wt_res_0x7f0ac1f5), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._3wv_res_0x7f0ac1f7), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._3we_res_0x7f0ac1e6), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._3wg_res_0x7f0ac1e8), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._3wi_res_0x7f0ac1ea), this);
    }

    private final void initViewModel() {
        NextLiveData<Integer> nextLiveData;
        NextLiveData<Integer> nextLiveData2;
        NextLiveData<Integer> nextLiveData3;
        NextLiveData<Integer> nextLiveData4;
        NextLiveData<Boolean> nextLiveData5;
        NextLiveData<Boolean> nextLiveData6;
        NextLiveData<Boolean> nextLiveData7;
        FollowSetUpdateReminderViewModel followSetUpdateReminderViewModel = (FollowSetUpdateReminderViewModel) ViewModelProviders.of(this).get(FollowSetUpdateReminderViewModel.class);
        User user = this.user;
        if (user != null) {
            followSetUpdateReminderViewModel.setUser(user);
        }
        this.mViewModel = followSetUpdateReminderViewModel;
        if (followSetUpdateReminderViewModel != null && (nextLiveData7 = followSetUpdateReminderViewModel.a) != null) {
            nextLiveData7.observe(this, new AObjectS183S0100000_48(this, 34));
        }
        FollowSetUpdateReminderViewModel followSetUpdateReminderViewModel2 = this.mViewModel;
        if (followSetUpdateReminderViewModel2 != null && (nextLiveData6 = followSetUpdateReminderViewModel2.b) != null) {
            nextLiveData6.observe(this, new AObjectS183S0100000_48(this, 35));
        }
        FollowSetUpdateReminderViewModel followSetUpdateReminderViewModel3 = this.mViewModel;
        if (followSetUpdateReminderViewModel3 != null && (nextLiveData5 = followSetUpdateReminderViewModel3.c) != null) {
            nextLiveData5.observe(this, new AObjectS183S0100000_48(this, 36));
        }
        ((DmtStatusView) _$_findCachedViewById(R.id._3wb_res_0x7f0ac1e3)).setBuilder(null);
        FollowSetUpdateReminderViewModel followSetUpdateReminderViewModel4 = this.mViewModel;
        if (followSetUpdateReminderViewModel4 != null && (nextLiveData4 = followSetUpdateReminderViewModel4.i) != null) {
            nextLiveData4.observe(this, new AObjectS183S0100000_48(this, 37));
        }
        FollowSetUpdateReminderViewModel followSetUpdateReminderViewModel5 = this.mViewModel;
        if (followSetUpdateReminderViewModel5 != null && (nextLiveData3 = followSetUpdateReminderViewModel5.j) != null) {
            nextLiveData3.observe(this, new AObjectS183S0100000_48(this, 38));
        }
        FollowSetUpdateReminderViewModel followSetUpdateReminderViewModel6 = this.mViewModel;
        if (followSetUpdateReminderViewModel6 != null && (nextLiveData2 = followSetUpdateReminderViewModel6.e) != null) {
            nextLiveData2.observe(this, new AObjectS183S0100000_48(this, 39));
        }
        FollowSetUpdateReminderViewModel followSetUpdateReminderViewModel7 = this.mViewModel;
        if (followSetUpdateReminderViewModel7 != null && (nextLiveData = followSetUpdateReminderViewModel7.d) != null) {
            nextLiveData.observe(this, new AObjectS183S0100000_48(this, 40));
        }
        FollowSetUpdateReminderViewModel followSetUpdateReminderViewModel8 = this.mViewModel;
        if (followSetUpdateReminderViewModel8 != null) {
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            followSetUpdateReminderViewModel8.bl1(context);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        fixHeight();
    }

    public final void setEnterFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterFrom = str;
    }

    public final void setEnterMethod(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterMethod = str;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        return new BottomSheetDialog(context, R.style.__res_0x7f1207bc);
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

    public void com_ss_android_ugc_aweme_following_reminder_panel_FollowSetUpdateReminderPanelFragment__onClick$___twin___(View view) throws NumberFormatException {
        String str;
        int i;
        NextLiveData<Boolean> nextLiveData;
        NextLiveData<Boolean> nextLiveData2;
        NextLiveData<Boolean> nextLiveData3;
        NextLiveData<Boolean> nextLiveData4;
        if (view == null) {
            return;
        }
        Object tag = view.getTag();
        CharSequence text = null;
        if (tag instanceof String) {
            str = (String) tag;
        } else {
            str = null;
        }
        if (str != null) {
            i = Integer.parseInt(str);
        } else {
            i = 0;
        }
        if (!Intrinsics.areEqual(view, _$_findCachedViewById(R.id._3wr_res_0x7f0ac1f3)) && !Intrinsics.areEqual(view, _$_findCachedViewById(R.id._3wt_res_0x7f0ac1f5)) && !Intrinsics.areEqual(view, _$_findCachedViewById(R.id._3wv_res_0x7f0ac1f7))) {
            if (Intrinsics.areEqual(view, _$_findCachedViewById(R.id._3we_res_0x7f0ac1e6)) || Intrinsics.areEqual(view, _$_findCachedViewById(R.id._3wg_res_0x7f0ac1e8)) || Intrinsics.areEqual(view, _$_findCachedViewById(R.id._3wi_res_0x7f0ac1ea))) {
                FollowSetUpdateReminderViewModel followSetUpdateReminderViewModel = this.mViewModel;
                if (followSetUpdateReminderViewModel != null && (nextLiveData4 = followSetUpdateReminderViewModel.c) != null && Intrinsics.areEqual(nextLiveData4.getValue(), Boolean.FALSE)) {
                    Context context = getContext();
                    Context context2 = getContext();
                    if (context2 != null) {
                        text = context2.getText(R.string.__res_0x7f113228);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, text, 1));
                    return;
                }
                FollowSetUpdateReminderViewModel followSetUpdateReminderViewModel2 = this.mViewModel;
                if (followSetUpdateReminderViewModel2 != null && (nextLiveData3 = followSetUpdateReminderViewModel2.b) != null && Intrinsics.areEqual(nextLiveData3.getValue(), Boolean.FALSE)) {
                    Context context3 = getContext();
                    Context context4 = getContext();
                    if (context4 != null) {
                        text = context4.getText(R.string.__res_0x7f113226);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context3, text, 1));
                    return;
                }
                FollowSetUpdateReminderViewModel followSetUpdateReminderViewModel3 = this.mViewModel;
                if (followSetUpdateReminderViewModel3 != null) {
                    Context context5 = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                    followSetUpdateReminderViewModel3.gl1(i, context5, false);
                    return;
                }
                return;
            }
            return;
        }
        FollowSetUpdateReminderViewModel followSetUpdateReminderViewModel4 = this.mViewModel;
        if (followSetUpdateReminderViewModel4 != null && (nextLiveData2 = followSetUpdateReminderViewModel4.c) != null && Intrinsics.areEqual(nextLiveData2.getValue(), Boolean.FALSE)) {
            Context context6 = getContext();
            Context context7 = getContext();
            if (context7 != null) {
                text = context7.getText(R.string.__res_0x7f113228);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context6, text, 1));
            return;
        }
        FollowSetUpdateReminderViewModel followSetUpdateReminderViewModel5 = this.mViewModel;
        if (followSetUpdateReminderViewModel5 != null && (nextLiveData = followSetUpdateReminderViewModel5.a) != null && Intrinsics.areEqual(nextLiveData.getValue(), Boolean.FALSE)) {
            Context context8 = getContext();
            Context context9 = getContext();
            if (context9 != null) {
                text = context9.getText(R.string.__res_0x7f113229);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context8, text, 1));
            return;
        }
        FollowSetUpdateReminderViewModel followSetUpdateReminderViewModel6 = this.mViewModel;
        if (followSetUpdateReminderViewModel6 != null) {
            Context context10 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context10, "getContext(...)");
            followSetUpdateReminderViewModel6.gl1(i, context10, true);
        }
    }

    public final void setViewEnable(View view, boolean z) {
        float f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        view.setAlpha(f);
    }

    public static void com_ss_android_ugc_aweme_following_reminder_panel_FollowSetUpdateReminderPanelFragment_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(FollowSetUpdateReminderPanelFragment followSetUpdateReminderPanelFragment, View view) throws NumberFormatException {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_following_reminder_panel_FollowSetUpdateReminderPanelFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(followSetUpdateReminderPanelFragment, view);
        } else {
            OperateMonitor.onClick(view, followSetUpdateReminderPanelFragment.getClass().getName());
            com_ss_android_ugc_aweme_following_reminder_panel_FollowSetUpdateReminderPanelFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(followSetUpdateReminderPanelFragment, view);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView();
        initViewModel();
        initClickListener();
    }

    public static void com_ss_android_ugc_aweme_following_reminder_panel_FollowSetUpdateReminderPanelFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(FollowSetUpdateReminderPanelFragment followSetUpdateReminderPanelFragment, View view) throws NumberFormatException {
        String simpleName;
        followSetUpdateReminderPanelFragment.com_ss_android_ugc_aweme_following_reminder_panel_FollowSetUpdateReminderPanelFragment__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(followSetUpdateReminderPanelFragment.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.rem1.pa.FollowSetUpdateReminderPanelFragment", "com_ss_android_ugc_aweme_following_reminder_panel_FollowSetUpdateReminderPanelFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Serializable serializable;
        String string;
        int i;
        String string2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Bundle arguments = getArguments();
        if (arguments != null) {
            serializable = arguments.getSerializable("key_user");
        } else {
            serializable = null;
        }
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.User");
        this.user = (User) serializable;
        Bundle arguments2 = getArguments();
        String str = "";
        if (arguments2 == null || (string = arguments2.getString("key_enter_from")) == null) {
            string = "";
        }
        setEnterFrom(string);
        Bundle arguments3 = getArguments();
        if (arguments3 != null && (string2 = arguments3.getString("key_enter_method")) != null) {
            str = string2;
        }
        setEnterMethod(str);
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            i = arguments4.getInt("key_is_guide");
        } else {
            i = 0;
        }
        this.isGuide = i;
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d11f3, viewGroup, false);
    }
}
