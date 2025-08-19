package com.ss.android.ugc.aweme.setting.search.registry.common;

import X.AbstractC759602r9;
import X.C03BS;
import X.C221900mc;
import com.ss.android.ugc.aweme.R;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SwitchHistoryLiveRecordRegistry extends AbstractC759602r9 {
    public static volatile SwitchHistoryLiveRecordRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static SwitchHistoryLiveRecordRegistry LJI() {
        if (LJ == null) {
            synchronized (SwitchHistoryLiveRecordRegistry.class) {
                if (LJ == null) {
                    LJ = new SwitchHistoryLiveRecordRegistry();
                }
            }
        }
        return LJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LIZLLL;
    }

    public SwitchHistoryLiveRecordRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117d3f);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "switch_history_live_record";
        this.LIZLLL = title;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.Boolean] */
    @Override // X.AbstractC759602r9, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        boolean z;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            int i = C221900mc.LIZ;
            if (C221900mc.LIZ != 0) {
                z = true;
            } else {
                z = false;
            }
            callResult.value = Boolean.valueOf(z);
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }
}
