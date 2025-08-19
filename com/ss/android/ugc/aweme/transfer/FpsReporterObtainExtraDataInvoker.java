package com.ss.android.ugc.aweme.transfer;

import X.C1690690tzM;
import X.C20037913Lq;
import com.ss.android.ugc.aweme.ab.DisplayDataReport;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.fps.IFpsReporterObtainExtraDataInvoker;
import com.ss.android.ugc.aweme.power.powersave.PowerSavingMode;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes36.dex */
public class FpsReporterObtainExtraDataInvoker implements IFpsReporterObtainExtraDataInvoker {
    public static volatile FpsReporterObtainExtraDataInvoker LIZ;

    public static FpsReporterObtainExtraDataInvoker LIZ() {
        if (LIZ == null) {
            synchronized (FpsReporterObtainExtraDataInvoker.class) {
                if (LIZ == null) {
                    LIZ = new FpsReporterObtainExtraDataInvoker();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.fps.IFpsReporterObtainExtraDataInvoker
    public final void invoke(Map<String, Object> map) {
        int i;
        IPlayerManager iPlayerManagerLIZJ = C1690690tzM.LIZJ();
        if (iPlayerManagerLIZJ != null && ((FeedPlayerWrapperV3) iPlayerManagerLIZJ).LIZLLL()) {
            i = 1;
        } else {
            i = 0;
        }
        HashMap map2 = (HashMap) map;
        map2.put("is_super_resolution", Integer.valueOf(i));
        PowerSavingMode.LIZ().getClass();
        map2.put("power_save_mode", Integer.valueOf(PowerSavingMode.LJIILJJIL));
        if (((Number) DisplayDataReport.LIZ.getValue()).intValue() == 1) {
            C20037913Lq.LIZ();
            map2.put("max_refresh_rate", Integer.valueOf(C20037913Lq.LIZJ));
            C20037913Lq.LIZ();
            map2.put("min_refresh_rate", Integer.valueOf(C20037913Lq.LIZLLL));
        }
    }
}
