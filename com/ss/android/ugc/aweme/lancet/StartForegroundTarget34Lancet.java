package com.ss.android.ugc.aweme.lancet;

import android.app.Notification;
import android.os.Build;
import android.util.Log;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.JingxuanAnrFixAB;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import me.ele.lancet.base.Origin;

/* loaded from: classes3.dex */
public class StartForegroundTarget34Lancet {
    public final void startForeground(int i, Notification notification) {
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (AppContextManager.INSTANCE.isPreinstall()) {
            if (((Boolean) JingxuanAnrFixAB.LIZ.getValue()).booleanValue()) {
                if (Build.VERSION.SDK_INT >= 34) {
                    try {
                        Origin.callVoid();
                        return;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.sta91", "stfor3", "java/lang/Throwable", ProfileManager.VERSION);
                        ALogger.e("StartForegroundTarget34Lancet", Log.getStackTraceString(new Throwable("startForeground 异常")));
                        ALogger.e("StartForegroundTarget34Lancet", th.getMessage());
                        return;
                    }
                }
                Origin.callVoid();
                return;
            }
            Origin.callVoid();
            return;
        }
        Origin.callVoid();
    }
}
