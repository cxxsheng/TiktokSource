package com.bytedance.common.jato.memory.LeakRepair;

import android.app.Activity;
import android.os.SystemClock;
import com.bytedance.common.jato.memory.LeakRepair.debug.LeakReporter;

/* loaded from: classes3.dex */
public class LeakRepair2 {
    public static boolean IS_DEBUG;
    public int mEnableFlags;

    public LeakReporter getReporter() {
        return ActivityLeakDetector.getInstance().getReporter();
    }

    public void setEnableConfigFlag(int i) {
        this.mEnableFlags = i;
    }

    public void repair(RefWatcher refWatcher) {
        Object obj = refWatcher.getTarget().get();
        if (obj == null) {
            return;
        }
        if (obj instanceof Activity) {
            Activity activity = (Activity) obj;
            if ((this.mEnableFlags & 1) == 1) {
                long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                int iReclaimRenderNodeViewGroup = RenderNodeReclaimer.getInstance().reclaimRenderNodeViewGroup(ActivityUtils.getActivityRootView(activity), activity.toString());
                long jElapsedRealtimeNanos2 = SystemClock.elapsedRealtimeNanos();
                if (IS_DEBUG) {
                    String.format("ReclaimActivity act:%s, view_count:%s usetime:%s", activity, Integer.valueOf(iReclaimRenderNodeViewGroup), Long.valueOf(jElapsedRealtimeNanos2 - jElapsedRealtimeNanos));
                }
                getReporter().reportReclaimLeakActivity(activity.getClass().getName(), iReclaimRenderNodeViewGroup);
            }
        }
        refWatcher.setRepaired();
    }
}
