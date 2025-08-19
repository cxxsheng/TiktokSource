package com.ss.android.ugc.aweme.following.reminder.setting;

import X.C0XNL;
import X.C556340Ll7;
import X.C558670Los;
import X.C558690Lou;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS142S0100000_2;
import Y.AObjectS151S0100000_13;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarBorderView;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.following.reminder.panel.FollowSetUpdateReminderViewModel;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class FollowVideoUpdateSettingPanelFragment extends BottomSheetDialogFragment implements View.OnClickListener, SceneInterface {
    public boolean isLive;
    public User mUser;
    public FollowSetUpdateReminderViewModel setUpdateReminderViewModel;
    public C558670Los updateSettingVideoAndLiveViewModel;
    public C558690Lou updateSettingViewModel;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public String enterFrom = "";
    public String enterMethod = "";
    public final Integer[] checkIconIds = {Integer.valueOf(R.id._3w__res_0x7f0ac209), Integer.valueOf(R.id._3xb_res_0x7f0ac20b), Integer.valueOf(R.id._3xd_res_0x7f0ac20d)};
    public String currentStatus = "2";

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/following/reminder/setting/FollowVideoUpdateSettingPanelFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "FollowVideoUpdateSettingPanelFragment";
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_ss_android_ugc_aweme_following_reminder_setting_FollowVideoUpdateSettingPanelFragment_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    private final void initClickListener() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._3xa_res_0x7f0ac20a), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._3xc_res_0x7f0ac20c), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._3xe_res_0x7f0ac20e), this);
    }

    public final void setStatusCheck() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        for (Integer num : this.checkIconIds) {
            int iIntValue = num.intValue();
            View view = getView();
            Object tag = null;
            if (view != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, iIntValue);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    tag = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getTag();
                }
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            if (Intrinsics.areEqual(tag, this.currentStatus)) {
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                }
            } else if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
        }
    }

    public final void initViewModel() {
        NextLiveData<Integer> nextLiveData;
        NextLiveData<Integer> nextLiveData2;
        if (getActivity() == null) {
            return;
        }
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        this.updateSettingViewModel = (C558690Lou) ViewModelProviders.of(activity).get(C558690Lou.class);
        FragmentActivity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2);
        this.updateSettingVideoAndLiveViewModel = (C558670Los) ViewModelProviders.of(activity2).get(C558670Los.class);
        FollowSetUpdateReminderViewModel followSetUpdateReminderViewModel = (FollowSetUpdateReminderViewModel) ViewModelProviders.of(this).get(FollowSetUpdateReminderViewModel.class);
        User user = this.mUser;
        if (user == null) {
            return;
        }
        followSetUpdateReminderViewModel.setUser(user);
        this.setUpdateReminderViewModel = followSetUpdateReminderViewModel;
        NextLiveData<Integer> nextLiveData3 = followSetUpdateReminderViewModel.d;
        if (nextLiveData3 != null) {
            nextLiveData3.observe(this, new AObjectS151S0100000_13(this, 40));
        }
        FollowSetUpdateReminderViewModel followSetUpdateReminderViewModel2 = this.setUpdateReminderViewModel;
        if (followSetUpdateReminderViewModel2 != null && (nextLiveData2 = followSetUpdateReminderViewModel2.e) != null) {
            nextLiveData2.observe(this, new AObjectS151S0100000_13(this, 41));
        }
        FollowSetUpdateReminderViewModel followSetUpdateReminderViewModel3 = this.setUpdateReminderViewModel;
        if (followSetUpdateReminderViewModel3 != null && (nextLiveData = followSetUpdateReminderViewModel3.j) != null) {
            nextLiveData.observe(this, new AObjectS142S0100000_2(this, 70));
        }
    }

    public final void initView() {
        Object obj;
        User user;
        boolean z;
        String string;
        String string2;
        String string3;
        Bundle arguments = getArguments();
        String str = null;
        if (arguments != null) {
            obj = arguments.get("user");
        } else {
            obj = null;
        }
        if ((obj instanceof User) && (user = (User) obj) != null) {
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                z = arguments2.getBoolean("isLive");
            } else {
                z = false;
            }
            this.isLive = z;
            Bundle arguments3 = getArguments();
            String str2 = "";
            if (arguments3 == null || (string = arguments3.getString("enterFrom")) == null) {
                string = "";
            }
            this.enterFrom = string;
            Bundle arguments4 = getArguments();
            if (arguments4 == null || (string2 = arguments4.getString("enterMethod")) == null) {
                string2 = "";
            }
            this.enterMethod = string2;
            this.mUser = user;
            ((SmartAvatarBorderView) _$_findCachedViewById(R.id._3w2_res_0x7f0ac1fe)).LJI(user.getAvatarThumb(), (int) UIUtils.dip2Px(getContext(), 20.0f), (int) UIUtils.dip2Px(getContext(), 20.0f), "", false);
            ((TextView) _$_findCachedViewById(R.id._3w7_res_0x7f0ac203)).setText(UserNameUtils.LIZIZ(user, ""));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._3w__res_0x7f0ac207), new ACListenerS40S0100000_2(this, 2230));
            Bundle arguments5 = getArguments();
            if (arguments5 != null) {
                string3 = arguments5.getString("status");
            } else {
                string3 = null;
            }
            this.currentStatus = string3;
            setStatusCheck();
            if (!ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
                _$_findCachedViewById(R.id._3xc_res_0x7f0ac20c).setVisibility(8);
            }
            if (this.isLive) {
                TextView textView = (TextView) _$_findCachedViewById(R.id._3w__res_0x7f0ac208);
                if (textView != null) {
                    textView.setText(R.string.__res_0x7f11327f);
                }
                TextView textView2 = (TextView) _$_findCachedViewById(R.id._3w8_res_0x7f0ac204);
                if (textView2 != null) {
                    textView2.setText(R.string.__res_0x7f113222);
                }
                TextView textView3 = (TextView) _$_findCachedViewById(R.id._3w9_res_0x7f0ac205);
                if (textView3 != null) {
                    textView3.setText(R.string.__res_0x7f113223);
                }
                TextView textView4 = (TextView) _$_findCachedViewById(R.id._3w__res_0x7f0ac206);
                if (textView4 != null) {
                    textView4.setText(R.string.__res_0x7f113224);
                }
            }
            String uid = user.getUid();
            if (uid != null) {
                str2 = uid;
            }
            String str3 = this.enterFrom;
            String str4 = this.enterMethod;
            if (!this.isLive && (str = this.currentStatus) == null) {
                str = "2";
            }
            C556340Ll7.LJFF(0, str2, str3, str4, str);
        }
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

    public void com_ss_android_ugc_aweme_following_reminder_setting_FollowVideoUpdateSettingPanelFragment__onClick$___twin___(View view) {
        String str;
        FollowSetUpdateReminderViewModel followSetUpdateReminderViewModel;
        Object tag = null;
        if (view != null) {
            tag = view.getTag();
        }
        if ((tag instanceof String) && (str = (String) tag) != null && !Intrinsics.areEqual(str, this.currentStatus) && (followSetUpdateReminderViewModel = this.setUpdateReminderViewModel) != null) {
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            followSetUpdateReminderViewModel.gl1(Integer.parseInt(str), context, !this.isLive);
        }
    }

    public static void com_ss_android_ugc_aweme_following_reminder_setting_FollowVideoUpdateSettingPanelFragment_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(FollowVideoUpdateSettingPanelFragment followVideoUpdateSettingPanelFragment, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_following_reminder_setting_FollowVideoUpdateSettingPanelFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(followVideoUpdateSettingPanelFragment, view);
        } else {
            OperateMonitor.onClick(view, followVideoUpdateSettingPanelFragment.getClass().getName());
            com_ss_android_ugc_aweme_following_reminder_setting_FollowVideoUpdateSettingPanelFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(followVideoUpdateSettingPanelFragment, view);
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

    public static void com_ss_android_ugc_aweme_following_reminder_setting_FollowVideoUpdateSettingPanelFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(FollowVideoUpdateSettingPanelFragment followVideoUpdateSettingPanelFragment, View view) {
        String simpleName;
        followVideoUpdateSettingPanelFragment.com_ss_android_ugc_aweme_following_reminder_setting_FollowVideoUpdateSettingPanelFragment__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(followVideoUpdateSettingPanelFragment.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.rem1.set.FollowVideoUpdateSettingPanelFragment", "com_ss_android_ugc_aweme_following_reminder_setting_FollowVideoUpdateSettingPanelFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d11f6, viewGroup, false);
    }
}
