package com.bytedance.timon.douyin.uitracker.model;

import X.C0XNL;
import X.C616190NzS;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.douyin.IUITrackerService;
import com.bytedance.timon.douyin.service.UITrackerServiceImpl;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class OnClickListenerDelegate extends C616190NzS<View.OnClickListener> implements View.OnClickListener {
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, OnClickListenerDelegate.class.getName());
            LIZ(this, view);
        }
    }

    public OnClickListenerDelegate(View view, View.OnClickListener onClickListener) {
        super(onClickListener);
    }

    public static void LIZ(OnClickListenerDelegate onClickListenerDelegate, View view) {
        String simpleName;
        View.OnClickListener onClickListener = (View.OnClickListener) onClickListenerDelegate.a;
        if (onClickListener != null && view != null) {
            IUITrackerService iUITrackerServiceLIZ = UITrackerServiceImpl.LIZ();
            T t2 = onClickListenerDelegate.a;
            if (t2 == 0) {
                Intrinsics.throwNpe();
            }
            iUITrackerServiceLIZ.beginViewClick(view, t2.getClass().getName());
            try {
                onClickListener.onClick(view);
            } finally {
                iUITrackerServiceLIZ.endViewClick();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(onClickListenerDelegate.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.tim.dou.uitracker.mo.OnClickListenerDelegate", "com_bytedance_timon_douyin_uitracker_model_OnClickListenerDelegate_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
