package com.ss.android.ugc.aweme.property.bytebench;

import X.C1787390wVK;
import X.InterfaceC1778310wGg;
import X.InterfaceC194900iG;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;

/* loaded from: classes30.dex */
public class ILASDKByteBenchConfig$$Imp implements ILASDKByteBenchConfig {
    public InterfaceC1778310wGg mStrategyImp;
    public Gson mGson = new Gson();
    public int mRepoName = 0;
    public InterfaceC194900iG mDefaultCreate = new InterfaceC194900iG() { // from class: X.0wVL
    };

    @Override // com.ss.android.ugc.aweme.property.bytebench.ILASDKByteBenchConfig
    public void updateValue() {
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.ILASDKByteBenchConfig
    public String getILASDKInitConfig() {
        try {
            String strLIZLLL = C1787390wVK.LIZIZ.LIZLLL(this.mRepoName, "avtools_ilasdk_init_config");
            if (strLIZLLL == null) {
                return "{}";
            }
            return strLIZLLL;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.ila1", "gilasdkincon", "java/lang/Exception", ProfileManager.VERSION);
            return "{}";
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.ILASDKByteBenchConfig
    public String getScanDeviceInfoConfig() {
        try {
            String strLIZLLL = C1787390wVK.LIZIZ.LIZLLL(this.mRepoName, "avtools_ilasdk_scan_deviceinfo");
            if (strLIZLLL == null) {
                return "{}";
            }
            return strLIZLLL;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.ila1", "gscadevicon", "java/lang/Exception", ProfileManager.VERSION);
            return "{}";
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.ILASDKByteBenchConfig
    public String jingxuanGetILASDKInitConfig() {
        try {
            String strLIZLLL = C1787390wVK.LIZIZ.LIZLLL(this.mRepoName, "avtools_ilasdk_init_config_jx");
            if (strLIZLLL == null) {
                return "{}";
            }
            return strLIZLLL;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.ila1", "jigilasdkincon", "java/lang/Exception", ProfileManager.VERSION);
            return "{}";
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.ILASDKByteBenchConfig, X.InterfaceC1787470wVS
    public void setByteBenchStrategy(InterfaceC1778310wGg interfaceC1778310wGg) {
        this.mRepoName = interfaceC1778310wGg.LIZIZ();
        this.mStrategyImp = interfaceC1778310wGg;
    }
}
