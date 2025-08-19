package com.ss.android.ugc.aweme.property.bytebench;

import X.C1787390wVK;
import X.InterfaceC1778310wGg;
import X.InterfaceC194900iG;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;

/* loaded from: classes.dex */
public class RecordVideoSizeDowngradeConfiguration$$Imp implements RecordVideoSizeDowngradeConfiguration {
    public InterfaceC1778310wGg mStrategyImp;
    public Gson mGson = new Gson();
    public int mRepoName = 0;
    public InterfaceC194900iG mDefaultCreate = new InterfaceC194900iG() { // from class: X.01KC
    };

    @Override // com.ss.android.ugc.aweme.property.bytebench.RecordVideoSizeDowngradeConfiguration
    public void updateValue() {
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.RecordVideoSizeDowngradeConfiguration
    public String isDowngradeForEffectPreferUser() {
        try {
            String strLIZLLL = C1787390wVK.LIZIZ.LIZLLL(this.mRepoName, "tools_effect_prefer_record_resolution_downgrade_init");
            if (strLIZLLL == null) {
                return "0";
            }
            return strLIZLLL;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.rec57", "isdow2foefpre28us", "java/lang/Exception", ProfileManager.VERSION);
            return "0";
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.RecordVideoSizeDowngradeConfiguration
    public String jingxuanIsDowngradeForEffectPreferUser() {
        try {
            String strLIZLLL = C1787390wVK.LIZIZ.LIZLLL(this.mRepoName, "tools_effect_prefer_record_resolution_downgrade_init_jx");
            if (strLIZLLL == null) {
                return "0";
            }
            return strLIZLLL;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.by.rec57", "jiisdow2foefpre28us", "java/lang/Exception", ProfileManager.VERSION);
            return "0";
        }
    }

    @Override // com.ss.android.ugc.aweme.property.bytebench.RecordVideoSizeDowngradeConfiguration, X.InterfaceC1787470wVS
    public void setByteBenchStrategy(InterfaceC1778310wGg interfaceC1778310wGg) {
        this.mRepoName = interfaceC1778310wGg.LIZIZ();
        this.mStrategyImp = interfaceC1778310wGg;
    }
}
