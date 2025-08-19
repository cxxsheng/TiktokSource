package com.ss.android.ugc.aweme.pad_impl.business.tab;

import X.C2396821IlR;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.pad_api.business.tab.IPadBottomTabService;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_impl.experiment.PadBottomTabMultiScreenOpt;
import com.ss.android.ugc.aweme.pad_impl.profile.PadUIManager;
import kotlin.Lazy;

/* loaded from: classes42.dex */
public final class PadBottomTabService implements IPadBottomTabService {
    public static volatile PadBottomTabService LIZIZ;

    public static PadBottomTabService LIZLLL() {
        if (LIZIZ == null) {
            synchronized (PadBottomTabService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new PadBottomTabService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.tab.IPadBottomTabService
    public final boolean LIZIZ() {
        Lazy lazy = PadUIManager.LIZ;
        return PadUIManager.LJFF;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.tab.IPadBottomTabService
    public final Object LIZJ() {
        if (C2396821IlR.LIZIZ.LJIJJLI() != 0) {
            return new MPFPadBottomControlComponent();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.tab.IPadBottomTabService
    public final int LIZ(FragmentActivity fragmentActivity) {
        if (IPadCommonServiceDelegate.INSTANCE.isPad() && PadUIManager.LIZJ()) {
            if (PadBottomTabMultiScreenOpt.LIZ()) {
                int iLIZLLL = PadUIManager.LIZLLL(fragmentActivity);
                PadUIManager.LIZJ = iLIZLLL;
                return iLIZLLL;
            }
            return PadUIManager.LIZLLL(fragmentActivity);
        }
        return 0;
    }
}
