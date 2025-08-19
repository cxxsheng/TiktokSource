package com.ss.android.ugc.aweme.setting.ui;

import X.C0LM4;
import X.C0XNL;
import X.C1261510ip8;
import X.C1261570ipE;
import android.view.KeyEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* loaded from: classes5.dex */
public class DownloadControlSettingActivity extends C0LM4 {
    @Override // X.C0LM4
    public final String Y3() {
        return "download_setting";
    }

    @Override // X.C0LM4
    public final void initData() {
        this.f = getIntent().getIntExtra("currentSettingsValue", 0);
    }

    @Override // X.C0LM4, X.C0W6B
    public final void onChangeFailed() {
        DmtToast.makeNegativeToast(this, R.string.__res_0x7f116221).show();
    }

    @Override // X.C0LM4
    public final void X3() {
        this.b.setTag(0);
        this.d.setTag(3);
        this.c.setTag(1);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.C0LM4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ui.DownloadControlSettingActivity", "com_ss_android_ugc_aweme_setting_ui_DownloadControlSettingActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.set.ui.DownloadControlSettingActivity", "com_ss_android_ugc_aweme_setting_ui_DownloadControlSettingActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.C0LM4
    public final void initView() {
        this.a.setText(getString(R.string.__res_0x7f112610));
        this.d.setLeftText(getString(R.string.__res_0x7f116470));
        if (SharePrefCache.inst().getIsShowAllowDownloadTipSetting().getCache().booleanValue()) {
            String string = getString(R.string.__res_0x7f1105b8);
            DmtTextView dmtTextView = this.e;
            if (dmtTextView != null) {
                dmtTextView.setVisibility(0);
                this.e.setText(string);
            }
        }
        int i = this.f;
        if (i != 0) {
            if (i != 1) {
                if (i == 3) {
                    a4(this.d);
                    return;
                }
                return;
            }
            a4(this.c);
            return;
        }
        a4(this.b);
    }

    @Override // X.C0LM4
    public final void c4(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 3) {
                    a4(this.d);
                    return;
                }
                return;
            }
            a4(this.c);
            return;
        }
        a4(this.b);
    }

    @Override // X.C0LM4, android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            d4(this, view);
        } else {
            OperateMonitor.onClick(view, getClass().getName());
            d4(this, view);
        }
    }

    public void com_ss_android_ugc_aweme_setting_ui_DownloadControlSettingActivity__onClick$___twin___(View view) {
        if (view == null) {
            return;
        }
        boolean zIsSecret = AccountProxyService.userService().getCurUser().isSecret();
        int iIntValue = ((Integer) view.getTag()).intValue();
        if (zIsSecret && (iIntValue == 0 || iIntValue == 1)) {
            DmtToast.makeNeutralToast(this, R.string.__res_0x7f116c83).show();
        } else {
            super.onClick(view);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public static void d4(DownloadControlSettingActivity downloadControlSettingActivity, View view) {
        String simpleName;
        downloadControlSettingActivity.com_ss_android_ugc_aweme_setting_ui_DownloadControlSettingActivity__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(downloadControlSettingActivity.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.DownloadControlSettingActivity", "com_ss_android_ugc_aweme_setting_ui_DownloadControlSettingActivity_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
