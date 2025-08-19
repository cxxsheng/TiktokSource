package com.ss.android.ugc.aweme.property.bytebench;

import X.C1787390wVK;
import X.InterfaceC1778310wGg;
import X.InterfaceC194900iG;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;

/* loaded from: classes.dex */
public class MomentCameraConfiguration$$Imp implements MomentCameraConfiguration {
    public InterfaceC1778310wGg mStrategyImp;
    public Gson mGson = new Gson();
    public int mRepoName = 0;
    public InterfaceC194900iG mDefaultCreate = new InterfaceC194900iG() { // from class: X.01gC
    };

    @Override // com.ss.android.ugc.aweme.property.bytebench.MomentCameraConfiguration
    public void updateValue() {
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.MomentCameraConfiguration
    public String getFakeDualCameraConfig() {
        try {
            String strLIZLLL = C1787390wVK.LIZIZ.LIZLLL(this.mRepoName, "d_moment_record_quality_parameters");
            if (strLIZLLL == null) {
                return "";
            }
            return strLIZLLL;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.mom11", "gfakduacamcon", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.MomentCameraConfiguration
    public String getRealDualCameraConfiguration() {
        try {
            String strLJIIJJI = this.mStrategyImp.LJIIJJI("d_moment_dual_camera_quality_parameters", "");
            if (strLJIIJJI != null) {
                if (strLJIIJJI.length() > 0) {
                    return strLJIIJJI;
                }
            }
            return "";
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.mom11", "grea1duacamcon22", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.MomentCameraConfiguration, X.InterfaceC1787470wVS
    public void setByteBenchStrategy(InterfaceC1778310wGg interfaceC1778310wGg) {
        this.mRepoName = interfaceC1778310wGg.LIZIZ();
        this.mStrategyImp = interfaceC1778310wGg;
    }
}
