package com.ss.android.ugc.aweme.property.bytebench;

import X.C1787390wVK;
import X.InterfaceC1778310wGg;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;

/* loaded from: classes.dex */
public class SaliencyCutoutConfig$$Imp implements SaliencyCutoutConfig {
    public Gson mGson = new Gson();
    public int mRepoName = 0;
    public InterfaceC1778310wGg mStrategyImp;

    @Override // com.ss.android.ugc.aweme.property.bytebench.SaliencyCutoutConfig
    public void updateValue() {
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.SaliencyCutoutConfig
    public int jingxuanSaliencyCutoutType() {
        try {
            return C1787390wVK.LIZIZ.LIZJ(this.mRepoName, "avtools_saliency_cutout_config_jx", 0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.sal", "jisalcut1ty", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.SaliencyCutoutConfig
    public int saliencyCutoutType() {
        try {
            return C1787390wVK.LIZIZ.LIZJ(this.mRepoName, "avtools_saliency_cutout_config", 0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.sal", "salcut1ty", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.SaliencyCutoutConfig, X.InterfaceC1787470wVS
    public void setByteBenchStrategy(InterfaceC1778310wGg interfaceC1778310wGg) {
        this.mRepoName = interfaceC1778310wGg.LIZIZ();
        this.mStrategyImp = interfaceC1778310wGg;
    }
}
