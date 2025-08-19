package com.ss.android.ugc.aweme.innerpush.manager.backoff.util;

import X.C0XNL;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* loaded from: classes23.dex */
public final class InnerPushExitTestPanel$showPanel$content$1$1$1 implements View.OnClickListener {
    public static final InnerPushExitTestPanel$showPanel$content$1$1$1 INSTANCE = new InnerPushExitTestPanel$showPanel$content$1$1$1();

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_ss_android_ugc_aweme_innerpush_manager_backoff_util_InnerPushExitTestPanel$showPanel$content$1$1$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    public final void com_ss_android_ugc_aweme_innerpush_manager_backoff_util_InnerPushExitTestPanel$showPanel$content$1$1$1__onClick$___twin___(View view) {
        InnerPushExitTestPanel.INSTANCE.clearExitInfo();
    }

    public static void com_ss_android_ugc_aweme_innerpush_manager_backoff_util_InnerPushExitTestPanel$showPanel$content$1$1$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(InnerPushExitTestPanel$showPanel$content$1$1$1 innerPushExitTestPanel$showPanel$content$1$1$1, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_innerpush_manager_backoff_util_InnerPushExitTestPanel$showPanel$content$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(innerPushExitTestPanel$showPanel$content$1$1$1, view);
        } else {
            OperateMonitor.onClick(view, innerPushExitTestPanel$showPanel$content$1$1$1.getClass().getName());
            com_ss_android_ugc_aweme_innerpush_manager_backoff_util_InnerPushExitTestPanel$showPanel$content$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(innerPushExitTestPanel$showPanel$content$1$1$1, view);
        }
    }

    public static void com_ss_android_ugc_aweme_innerpush_manager_backoff_util_InnerPushExitTestPanel$showPanel$content$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(InnerPushExitTestPanel$showPanel$content$1$1$1 innerPushExitTestPanel$showPanel$content$1$1$1, View view) {
        String simpleName;
        innerPushExitTestPanel$showPanel$content$1$1$1.com_ss_android_ugc_aweme_innerpush_manager_backoff_util_InnerPushExitTestPanel$showPanel$content$1$1$1__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(innerPushExitTestPanel$showPanel$content$1$1$1.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.man.bac32.uti.InnerPushExitTestPanel$showPanel$content$1$1$1", "com_ss_android_ugc_aweme_innerpush_manager_backoff_util_InnerPushExitTestPanel$showPanel$content$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
