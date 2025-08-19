package com.ss.android.ugc.aweme.setting.search.registry.common;

import X.AbstractC759602r9;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;

/* loaded from: classes12.dex */
public final class SwitchHistoryPlayRecordInsideRegistry extends AbstractC759602r9 {
    public static volatile SwitchHistoryPlayRecordInsideRegistry LJ;
    public final String LIZJ = "switch_history_play_record_inside";
    public final String LIZLLL = "switch_history_play_record";

    public static SwitchHistoryPlayRecordInsideRegistry LJI() {
        if (LJ == null) {
            synchronized (SwitchHistoryPlayRecordInsideRegistry.class) {
                if (LJ == null) {
                    LJ = new SwitchHistoryPlayRecordInsideRegistry();
                }
            }
        }
        return LJ;
    }

    @Override // X.AbstractC759602r9, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String LIZLLL() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.String] */
    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = C03BS.LIZ(R.string.__res_0x7f117f99);
        }
        return (String) callScope.getCallResult().value;
    }
}
