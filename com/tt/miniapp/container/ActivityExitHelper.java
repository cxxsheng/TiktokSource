package com.tt.miniapp.container;

import android.app.Activity;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;

/* loaded from: classes4.dex */
public final class ActivityExitHelper {
    public static final ActivityExitHelper INSTANCE = new ActivityExitHelper();

    public final boolean isAbnormalExit(int i) {
        return i == 1000;
    }

    public final boolean isRemoveTask(int i) {
        return i == 1 || i == 202 || i == 203;
    }

    public final boolean isSilentClose(int i) {
        return i == 3 || i == 4 || i == 101 || i == 201 || i == 203 || i == 1;
    }

    public final boolean isUserCloseApp(int i) {
        return i == 2 || i == 3 || i == 100 || i == 101 || i == 5;
    }

    public final boolean isFinishApp(int i) {
        return !isUserCloseApp(i);
    }

    public final int getSilentExitType(int i) {
        if (i == 1) {
            return i;
        }
        boolean zIsFinishApp = isFinishApp(i);
        boolean zIsRemoveTask = isRemoveTask(i);
        if (zIsFinishApp) {
            if (zIsRemoveTask) {
                return 203;
            }
            return 201;
        }
        return 101;
    }

    public final int getCorrectExitType(int i, boolean z, boolean z2) {
        int i2;
        if (z2 && z && i != 1) {
            i2 = CameraPositionSearchWaitTime.DEFAULT;
        } else {
            i2 = i;
        }
        BdpLogger.i("ActivityExitHelper", "getCorrectExitType exitType:", Integer.valueOf(i), "correctExitType:", Integer.valueOf(i2));
        return i2;
    }

    public final void exitApp(Activity activity, boolean z, boolean z2, boolean z3) {
        exitApp(activity, z, z2, z3, false);
    }

    public final void exitApp(Activity activity, boolean z, boolean z2, boolean z3, boolean z4) {
        if (activity == null) {
            return;
        }
        BdpLogger.i("ActivityExitHelper", "finish isFinishApp:", Boolean.valueOf(z), "isRemoveTask:", Boolean.valueOf(z2), "isInHostStack:", Boolean.valueOf(z3));
        if (z3) {
            activity.finish();
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("ActivityExitHelper", "Activity finish activity isInHostStack:", activity);
                return;
            }
            return;
        }
        if (z4) {
            activity.finishAndRemoveTask();
            if (!DebugUtil.DEBUGLOG) {
                return;
            }
            BdpLogger.d("ActivityExitHelper", "Activity lining up finishAndRemoveTask activity:", activity);
            return;
        }
        if (z) {
            if (z2) {
                activity.finishAndRemoveTask();
                if (!DebugUtil.DEBUGLOG) {
                    return;
                }
                BdpLogger.d("ActivityExitHelper", "Activity finishAndRemoveTask activity:", activity);
                return;
            }
            activity.finish();
            if (!DebugUtil.DEBUGLOG) {
                return;
            }
            BdpLogger.d("ActivityExitHelper", "Activity finish activity:", activity);
            return;
        }
        try {
            activity.moveTaskToBack(true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.con.act79", "exiapp", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("ActivityExitHelper", "onActivityExit", e);
        }
        if (!DebugUtil.DEBUGLOG) {
            return;
        }
        BdpLogger.d("ActivityExitHelper", "moveTaskToBack activity:", activity);
    }
}
