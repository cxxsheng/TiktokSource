package com.ss.android.ugc.aweme.goldbooster;

import X.C1138880fdL;
import X.C1855070yGU;
import X.C5651022c;
import X.InterfaceC1138870fdK;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradeActivitySettingsManager;
import com.ss.android.ugc.aweme.experiment.GoldBoosterColdLaunchOptimExperiment;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterGeneralService;
import com.ss.android.ugc.aweme.goldbooster_api.activity.IActivitySettingsManager;
import com.ss.android.ugc.campaign.coin.manager.CoinGlobalManager;
import kotlin.Lazy;
import kotlin.jvm.functions.Function4;

/* loaded from: classes19.dex */
public final class GoldBoosterGeneralServiceImpl implements IGoldBoosterGeneralService {
    public static volatile GoldBoosterGeneralServiceImpl LIZIZ;
    public volatile boolean LIZ;

    public static GoldBoosterGeneralServiceImpl LIZJ() {
        if (LIZIZ == null) {
            synchronized (GoldBoosterGeneralServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new GoldBoosterGeneralServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterGeneralService
    public final boolean LIZ() {
        Lazy lazy = GoldBoosterColdLaunchOptimExperiment.LIZ;
        return ((Boolean) GoldBoosterColdLaunchOptimExperiment.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterGeneralService
    public final void tryInit() {
        if (this.LIZ) {
            return;
        }
        C1138880fdL.LIZIZ.LIZIZ(false, null);
        boolean z = C5651022c.LIZ;
        C5651022c.LIZ = true;
        C5651022c.LJFF();
        CoinGlobalManager.LIZ().afterBoot();
        if (LIZ()) {
            IActivitySettingsManager iActivitySettingsManagerLIZIZ = DowngradeActivitySettingsManager.LIZIZ();
            if (iActivitySettingsManagerLIZIZ != null) {
                iActivitySettingsManagerLIZIZ.LIZ(new InterfaceC1138870fdK() { // from class: X.0fdM
                });
            }
            IActivitySettingsManager iActivitySettingsManagerLIZIZ2 = DowngradeActivitySettingsManager.LIZIZ();
            if (iActivitySettingsManagerLIZIZ2 != null) {
                iActivitySettingsManagerLIZIZ2.getSettings();
            }
        }
        this.LIZ = true;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterGeneralService
    public final void LIZIZ(boolean z, Function4 function4) {
        C1855070yGU.LIZIZ.LJIIIIZZ().LJIJJ("cold_launch", z, function4);
    }
}
