package com.ss.android.ugc.playerkit.simapicommon.model;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Serializable;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class SimMvmaf implements Serializable {
    public double srV1080 = -1.0d;
    public double srV960 = -1.0d;
    public double srV864 = -1.0d;
    public double srV720 = -1.0d;
    public double oriV1080 = -1.0d;
    public double oriV960 = -1.0d;
    public double oriV864 = -1.0d;
    public double oriV720 = -1.0d;

    public static SimMvmaf fromJson(String str) {
        SimMvmaf simMvmaf = new SimMvmaf();
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                simMvmaf.srV1080 = jSONObject.optDouble("mvmaf_sr_v1080", -1.0d);
                simMvmaf.srV960 = jSONObject.optDouble("mvmaf_sr_v960", -1.0d);
                simMvmaf.srV864 = jSONObject.optDouble("mvmaf_sr_v864", -1.0d);
                simMvmaf.srV720 = jSONObject.optDouble("mvmaf_sr_v720", -1.0d);
                simMvmaf.oriV1080 = jSONObject.optDouble("mvmaf_ori_v1080", -1.0d);
                simMvmaf.oriV960 = jSONObject.optDouble("mvmaf_ori_v960", -1.0d);
                simMvmaf.oriV864 = jSONObject.optDouble("mvmaf_ori_v864", -1.0d);
                simMvmaf.oriV720 = jSONObject.optDouble("mvmaf_ori_v720", -1.0d);
                return simMvmaf;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.pla3.sim5.mo.sim50", "fj", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return simMvmaf;
    }
}
