package com.ss.android.ugc.aweme.dsp;

import X.C0LEF;
import X.C21712719rW;
import X.C2197561Asp;
import X.C2197931AtQ;
import X.InterfaceC1349820l7Z;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils;
import com.ss.android.ugc.aweme.logger.OutDspLoggerManager;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;

/* loaded from: classes42.dex */
public final class DspBaseHelper implements IDspBaseHelper {
    public static DspBaseHelper LJIIJJI() {
        return new DspBaseHelper();
    }

    @Override // com.ss.android.ugc.aweme.dsp.IDspBaseHelper
    public final void LIZIZ() {
    }

    @Override // com.ss.android.ugc.aweme.dsp.IDspBaseHelper
    public final void LIZJ() {
    }

    @Override // com.ss.android.ugc.aweme.dsp.IDspBaseHelper
    public final void LJ() {
    }

    @Override // com.ss.android.ugc.aweme.dsp.IDspBaseHelper
    public final void LJII() {
    }

    @Override // com.ss.android.ugc.aweme.dsp.IDspBaseHelper
    public final void LJIIIIZZ() {
    }

    @Override // com.ss.android.ugc.aweme.dsp.IDspBaseHelper
    public final void LJIIIZ() {
    }

    @Override // com.ss.android.ugc.aweme.dsp.IDspBaseHelper
    public final C0LEF getMusicForwardingProtocolHelper() {
        return C2197931AtQ.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.dsp.IDspBaseHelper
    public final boolean LIZ() {
        return GuideUseLunaUtils.LJIJJLI();
    }

    @Override // com.ss.android.ugc.aweme.dsp.IDspBaseHelper
    public final String LJI() {
        return C2197561Asp.LIZIZ();
    }

    public static IDspBaseHelper LJIIJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDspBaseHelper.class, false);
        if (serviceFromMap != null) {
            return (IDspBaseHelper) serviceFromMap;
        }
        return new DspBaseHelper();
    }

    @Override // com.ss.android.ugc.aweme.dsp.IDspBaseHelper
    public final InterfaceC1349820l7Z LIZLLL() {
        InterfaceC1349820l7Z c21712719rW;
        synchronized (OutDspLoggerManager.LIZ) {
            Lazy lazy = OutDspLoggerManager.LIZIZ;
            c21712719rW = (InterfaceC1349820l7Z) ((ConcurrentHashMap) lazy.getValue()).get("music_performance");
            if (c21712719rW == null) {
                c21712719rW = new C21712719rW("music_performance");
                ((ConcurrentHashMap) lazy.getValue()).put("music_performance", c21712719rW);
            }
        }
        return c21712719rW;
    }

    @Override // com.ss.android.ugc.aweme.dsp.IDspBaseHelper
    public final boolean LJFF(boolean z) {
        return GuideUseLunaUtils.LJIL(z);
    }
}
