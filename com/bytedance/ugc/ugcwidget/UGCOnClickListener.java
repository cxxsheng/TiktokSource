package com.bytedance.ugc.ugcwidget;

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
public abstract class UGCOnClickListener implements View.OnClickListener {
    public long interval;
    public long timeMillis;

    public abstract void doClick(View view);

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_ugc_ugcwidget_UGCOnClickListener_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    public long getInterval() {
        return this.interval;
    }

    public UGCOnClickListener() {
        this(500L);
    }

    public void setInterval(long j) {
        this.interval = j;
    }

    public UGCOnClickListener(long j) {
        this.interval = j;
    }

    public final void com_bytedance_ugc_ugcwidget_UGCOnClickListener__onClick$___twin___(View view) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.timeMillis < jCurrentTimeMillis) {
            this.timeMillis = jCurrentTimeMillis + this.interval;
            doClick(view);
        }
    }

    public static void com_bytedance_ugc_ugcwidget_UGCOnClickListener_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(UGCOnClickListener uGCOnClickListener, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_ugc_ugcwidget_UGCOnClickListener_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(uGCOnClickListener, view);
        } else {
            OperateMonitor.onClick(view, uGCOnClickListener.getClass().getName());
            com_bytedance_ugc_ugcwidget_UGCOnClickListener_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(uGCOnClickListener, view);
        }
    }

    public static void com_bytedance_ugc_ugcwidget_UGCOnClickListener_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(UGCOnClickListener uGCOnClickListener, View view) {
        String simpleName;
        uGCOnClickListener.com_bytedance_ugc_ugcwidget_UGCOnClickListener__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(uGCOnClickListener.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.u.ugcwidget.UGCOnClickListener", "com_bytedance_ugc_ugcwidget_UGCOnClickListener_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
