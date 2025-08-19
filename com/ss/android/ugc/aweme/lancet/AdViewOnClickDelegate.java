package com.ss.android.ugc.aweme.lancet;

import X.C0XNL;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* loaded from: classes52.dex */
public final class AdViewOnClickDelegate implements View.OnClickListener {
    public final View.OnClickListener origin;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_ss_android_ugc_aweme_lancet_AdViewOnClickDelegate_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    public AdViewOnClickDelegate(View.OnClickListener onClickListener) {
        this.origin = onClickListener;
    }

    public void com_ss_android_ugc_aweme_lancet_AdViewOnClickDelegate__onClick$___twin___(View view) {
        View.OnClickListener onClickListener = this.origin;
        if (onClickListener != null) {
            LocalTest.get().onAdSnapShotViewClick(view);
            onClickListener.onClick(view);
        }
    }

    public static void com_ss_android_ugc_aweme_lancet_AdViewOnClickDelegate_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AdViewOnClickDelegate adViewOnClickDelegate, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_lancet_AdViewOnClickDelegate_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(adViewOnClickDelegate, view);
        } else {
            OperateMonitor.onClick(view, adViewOnClickDelegate.getClass().getName());
            com_ss_android_ugc_aweme_lancet_AdViewOnClickDelegate_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(adViewOnClickDelegate, view);
        }
    }

    public static void com_ss_android_ugc_aweme_lancet_AdViewOnClickDelegate_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AdViewOnClickDelegate adViewOnClickDelegate, View view) {
        String simpleName;
        adViewOnClickDelegate.com_ss_android_ugc_aweme_lancet_AdViewOnClickDelegate__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(adViewOnClickDelegate.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.AdViewOnClickDelegate", "com_ss_android_ugc_aweme_lancet_AdViewOnClickDelegate_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
