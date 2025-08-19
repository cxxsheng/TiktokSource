package com.ss.android.ugc.aweme.setting;

import X.C01Z8;
import X.C1IMO;
import X.C818910Vxe;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.NullValueException;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes36.dex */
public final class DataSaverSetting {
    public static final DataSaverSetting INSTANCE = new DataSaverSetting();

    public final int dataSaverMode() {
        return 0;
    }

    public final boolean showDataSaver() {
        return false;
    }

    public final int applyDataSaver() {
        if (dataSaverMode() != 0) {
            return 1;
        }
        return 0;
    }

    public final boolean enableDataSaver() {
        C1IMO c1imo = C818910Vxe.LIZ;
        Integer cache = c1imo.LIZ().getCache();
        if (cache == null) {
            return false;
        }
        if (cache.intValue() == 0) {
            try {
                cache = C01Z8.LIZIZ.LIZ.getDataSaverSetting();
                c1imo.LIZ().LIZLLL(cache, false);
            } catch (NullValueException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.dat31", "enadsav2", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                cache = 2;
            }
            if (cache == null) {
                return false;
            }
        }
        if (cache.intValue() != 1) {
            return false;
        }
        return true;
    }

    public final boolean setDataSaver(int i) {
        try {
            C818910Vxe.LIZ.LIZ().LIZLLL(Integer.valueOf(i), false);
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.dat31", "sedsav2", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }
}
