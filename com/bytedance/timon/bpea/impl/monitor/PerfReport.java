package com.bytedance.timon.bpea.impl.monitor;

import com.bytedance.timon.bpea.impl.util.AppLogReportUtil;
import com.bytedance.timonbase.utils.TMThreadUtils;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class PerfReport {
    public static final /* synthetic */ int LJ = 0;
    public final String LIZLLL = "timon_bpea_performance";
    public final JSONObject LIZ = new JSONObject();
    public final JSONObject LIZIZ = new JSONObject();
    public final JSONObject LIZJ = new JSONObject();

    public final void LIZIZ() {
        Lazy lazy = TMThreadUtils.LIZ;
        TMThreadUtils.LIZ(new ALambdaS858S0100000_27(this, 79));
    }

    public final void LIZ(Object obj, String str) {
        this.LIZ.put(str, obj);
        if (AppLogReportUtil.LIZJ) {
            AppLogReportUtil.LIZIZ.put(str, obj);
        }
    }
}
