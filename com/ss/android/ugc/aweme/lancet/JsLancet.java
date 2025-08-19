package com.ss.android.ugc.aweme.lancet;

import X.C1ECV;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.sysoptimizer.perflock.PerfLockBooster;
import com.lynx.tasm.TemplateData;
import java.util.HashMap;
import java.util.List;
import me.ele.lancet.base.Origin;

/* loaded from: classes46.dex */
public class JsLancet {
    public static final HashMap<String, List<Integer>> error_maps = new HashMap<>();

    public void renderTemplateProxy(byte[] bArr, TemplateData templateData) {
        C1ECV c1ecv;
        if ((ABManager.getInstance().getIntValue(true, "douyin_refined_boost_ab", 31744, 0) & 1) != 0 && (c1ecv = (C1ECV) ABManager.getInstance().getValueSafely(true, "douyin_framework_perflock_control_ab", 31744, C1ECV.class, null)) != null && c1ecv.LIZ) {
            PerfLockBooster.boostByFrameworkPerfLock(null, c1ecv.LIZIZ, c1ecv.LIZJ, 100);
        }
        Origin.callVoid();
    }
}
