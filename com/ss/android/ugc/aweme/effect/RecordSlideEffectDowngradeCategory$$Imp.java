package com.ss.android.ugc.aweme.effect;

import X.C1787390wVK;
import X.InterfaceC1778310wGg;
import X.InterfaceC194900iG;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;

/* loaded from: classes30.dex */
public class RecordSlideEffectDowngradeCategory$$Imp implements RecordSlideEffectDowngradeCategory {
    public InterfaceC1778310wGg mStrategyImp;
    public Gson mGson = new Gson();
    public int mRepoName = 0;
    public InterfaceC194900iG mDefaultCreate = new InterfaceC194900iG() { // from class: X.0wVV
    };

    @Override // com.ss.android.ugc.aweme.effect.RecordSlideEffectDowngradeCategory
    public void updateValue() {
    }

    @Override // com.ss.android.ugc.aweme.effect.RecordSlideEffectDowngradeCategory
    public String downgradeCategory() {
        try {
            String strLIZLLL = C1787390wVK.LIZIZ.LIZLLL(this.mRepoName, "tools_slide_effect_record_downgrade_category");
            if (strLIZLLL == null) {
                return "";
            }
            return strLIZLLL;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ef.rec99", "dow2cat", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // com.ss.android.ugc.aweme.effect.RecordSlideEffectDowngradeCategory, X.InterfaceC1787470wVS
    public void setByteBenchStrategy(InterfaceC1778310wGg interfaceC1778310wGg) {
        this.mRepoName = interfaceC1778310wGg.LIZIZ();
        this.mStrategyImp = interfaceC1778310wGg;
    }
}
