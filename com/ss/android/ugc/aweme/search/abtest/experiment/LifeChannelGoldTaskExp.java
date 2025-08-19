package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@ABKey("should_show_gold_task_in_life_channel")
/* loaded from: classes13.dex */
public final class LifeChannelGoldTaskExp {
    public static final LifeChannelGoldTaskExp LIZ = new LifeChannelGoldTaskExp();
    public static final int LIZIZ;

    @JvmStatic
    public static final boolean enable() {
        if (LIZIZ != 0) {
            return true;
        }
        return false;
    }

    static {
        int intValue = 0;
        try {
            intValue = ABManager.getInstance().getIntValue(true, "should_show_gold_task_in_life_channel", 31744, 0);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ab.ex.LifeChannelGoldTaskExp", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
        }
        LIZIZ = intValue;
    }
}
