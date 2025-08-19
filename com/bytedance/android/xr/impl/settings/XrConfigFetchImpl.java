package com.bytedance.android.xr.impl.settings;

import X.C033S;
import X.C0USO;
import X.C1816990xH4;
import X.C1820550xMo;
import X.C1820620xMv;
import X.C1820630xMw;
import X.C1821060xNd;
import X.C1821130xNk;
import X.C1821140xNl;
import X.C1821150xNm;
import X.C1821160xNn;
import X.C1821180xNp;
import X.C1821190xNq;
import X.C1821210xNs;
import X.C1821220xNt;
import X.C1821230xNu;
import X.C2024707pi;
import X.C965090b72;
import X.InterfaceC1817460xHp;
import com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi;
import com.bytedance.android.xr.xrsdk_api.base.setting.XRLiveCoreConfigSettings;
import com.bytedance.android.xr.xrsdk_api.base.setting.XRPerformanceMonitorConfig;
import com.bytedance.android.xr.xrsdkapi.base.setting.XrEffectGameEntranceConfig;
import com.bytedance.android.xr.xrsdkapi.base.setting.XrtcDecreaseFloatWindowThresholdConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ConfigCenter;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes31.dex */
public final class XrConfigFetchImpl implements IXrConfigFetchApi {
    public static volatile XrConfigFetchImpl LIZ;

    public static XrConfigFetchImpl LJJJJIZL() {
        if (LIZ == null) {
            synchronized (XrConfigFetchImpl.class) {
                if (LIZ == null) {
                    LIZ = new XrConfigFetchImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi
    public final void LJFF() {
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi
    public final void LJIIIIZZ() {
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi
    public final boolean LJIIL() {
        return true;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi
    public final boolean LJIILL() {
        return true;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi
    public final boolean LJJIIJ() {
        return true;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi
    public final long LJJIIZ() {
        return 1L;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi
    public final boolean LJJJ() {
        return true;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi
    public final boolean LJJJJ() {
        return true;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi
    public final boolean LIZJ() {
        return XrEffectGameEntranceConfig.INSTANCE.supportEntranceInCall();
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi
    public final boolean LJIIIZ() {
        return XrEffectGameEntranceConfig.INSTANCE.supportEntranceInIm();
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi
    public final int LJJ() {
        return XrtcDecreaseFloatWindowThresholdConfig.INSTANCE.getThreshold();
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi
    public final Integer getVideoCaptureFps() {
        return 15;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi
    public final int LIZLLL() {
        C1821130xNk c1821130xNkLIZ = C1821130xNk.LJIILJJIL.LIZ();
        if (c1821130xNkLIZ != null) {
            return c1821130xNkLIZ.LJIIJJI();
        }
        return 30;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi
    public final int LJ() {
        C1821130xNk c1821130xNkLIZ = C1821130xNk.LJIILJJIL.LIZ();
        if (c1821130xNkLIZ != null) {
            return c1821130xNkLIZ.LJII();
        }
        return 5;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi
    public final int LJIILJJIL() {
        C1821130xNk c1821130xNkLIZ = C1821130xNk.LJIILJJIL.LIZ();
        if (c1821130xNkLIZ != null) {
            return c1821130xNkLIZ.LJIIIZ();
        }
        return 4;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi
    public final int LJJIJIL() {
        C1821130xNk c1821130xNkLIZ = C1821130xNk.LJIILJJIL.LIZ();
        if (c1821130xNkLIZ != null) {
            return c1821130xNkLIZ.LJFF();
        }
        return 100;
    }

    public static IXrConfigFetchApi LJJJJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IXrConfigFetchApi.class, false);
        if (serviceFromMap != null) {
            return (IXrConfigFetchApi) serviceFromMap;
        }
        return LJJJJIZL();
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi
    public final int LIZIZ() {
        C1821220xNt c1821220xNtLIZ = C1821140xNl.LJIIIZ.LIZ().LIZ();
        if (c1821220xNtLIZ != null) {
            return c1821220xNtLIZ.LIZ();
        }
        return XrGameCallType.AUDIO_CALL.getValue();
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi
    public final Long LJI() {
        C1820550xMo c1820550xMoLIZJ = C1821140xNl.LJIIIZ.LIZ().LIZJ();
        if (c1820550xMoLIZJ != null) {
            return c1820550xMoLIZJ.LIZLLL();
        }
        return null;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi
    public final C0USO LJII() {
        C0USO c0usoLIZLLL = C1821140xNl.LJIIIZ.LIZ().LIZLLL();
        if (c0usoLIZLLL == null) {
            return new C0USO(true, 5000L);
        }
        return c0usoLIZLLL;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi
    public final boolean LJIIJ() {
        C1821130xNk c1821130xNkLIZ = C1821130xNk.LJIILJJIL.LIZ();
        if (c1821130xNkLIZ == null || c1821130xNkLIZ.LJI() != 1) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi
    public final int LJIIJJI() {
        int intValue = 1;
        try {
            intValue = SettingsManager.getInstance().getIntValue("xrtc_performance_monitor_switch", 1);
            return intValue;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.x.xrs.ba.set.xrp3", "gpermosw", "java/lang/Throwable", ProfileManager.VERSION);
            return intValue;
        }
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi
    public final boolean LJIILIIL() {
        C1821180xNp c1821180xNpLIZLLL = C1821160xNn.LJ.LIZ().LIZLLL();
        if (c1821180xNpLIZLLL == null || !c1821180xNpLIZLLL.LIZJ()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi
    public final boolean LJIILLIIL() {
        C1821130xNk c1821130xNkLIZ = C1821130xNk.LJIILJJIL.LIZ();
        if (c1821130xNkLIZ == null || c1821130xNkLIZ.LIZIZ() != 1) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi
    public final int LJIJ() {
        C1821220xNt c1821220xNtLIZ = C1821140xNl.LJIIIZ.LIZ().LIZ();
        if (c1821220xNtLIZ != null) {
            return c1821220xNtLIZ.LIZIZ();
        }
        return -1;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi
    public final XRLiveCoreConfigSettings LJIJI() {
        XRLiveCoreConfigSettings xRLiveCoreConfigSettingsLJII = C1821140xNl.LJIIIZ.LIZ().LJII();
        if (xRLiveCoreConfigSettingsLJII == null) {
            return new XRLiveCoreConfigSettings();
        }
        return xRLiveCoreConfigSettingsLJII;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi
    public final boolean LJIJJ() {
        C1821130xNk c1821130xNkLIZ = C1821130xNk.LJIILJJIL.LIZ();
        if (c1821130xNkLIZ == null || c1821130xNkLIZ.LIZ() != 1) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi
    public final boolean LJIJJLI() {
        C2024707pi c2024707piLIZIZ = C1821160xNn.LJ.LIZ().LIZIZ();
        if (c2024707piLIZIZ == null || !c2024707piLIZIZ.LIZ()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi
    public final boolean LJIL() {
        C1821180xNp c1821180xNpLIZLLL = C1821160xNn.LJ.LIZ().LIZLLL();
        if (c1821180xNpLIZLLL == null || !c1821180xNpLIZLLL.LJ()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi
    public final int LJJI() {
        int intValue = 1;
        try {
            intValue = SettingsManager.getInstance().getIntValue("xrtc_config_pre_join_room", 1);
            return intValue;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.x.im.set1.xrp2", "gpre1joroena", "java/lang/Throwable", ProfileManager.VERSION);
            return intValue;
        }
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi
    public final boolean LJJII() {
        C1821150xNm c1821150xNmLJ = C1821140xNl.LJIIIZ.LIZ().LJ();
        if (c1821150xNmLJ == null || !c1821150xNmLJ.LIZ()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi
    public final boolean LJJIII() {
        C1821180xNp c1821180xNpLIZLLL;
        C1821160xNn c1821160xNnLIZ = C1821160xNn.LJ.LIZ();
        if (c1821160xNnLIZ == null || (c1821180xNpLIZLLL = c1821160xNnLIZ.LIZLLL()) == null || !c1821180xNpLIZLLL.LIZ()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi
    public final C1821060xNd LJJIIJZLJL() {
        C1821060xNd c1821060xNdLIZJ = C1821160xNn.LJ.LIZ().LIZJ();
        if (c1821060xNdLIZJ == null) {
            return new C1821060xNd(0, 15, 15);
        }
        return c1821060xNdLIZJ;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi
    public final boolean LJJIIZI() {
        C1821180xNp c1821180xNpLIZLLL = C1821160xNn.LJ.LIZ().LIZLLL();
        if (c1821180xNpLIZLLL == null || !c1821180xNpLIZLLL.LIZIZ()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi
    public final boolean LJJIJ() {
        C1821130xNk c1821130xNkLIZ = C1821130xNk.LJIILJJIL.LIZ();
        boolean z = false;
        if (c1821130xNkLIZ != null && c1821130xNkLIZ.LJ() == 0) {
            z = true;
        }
        return !z;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi
    public final XRPerformanceMonitorConfig LJJIJIIJI() {
        XRPerformanceMonitorConfig xRPerformanceMonitorConfigLJIIIIZZ = C1821140xNl.LJIIIZ.LIZ().LJIIIIZZ();
        if (xRPerformanceMonitorConfigLJIIIIZZ == null) {
            return new XRPerformanceMonitorConfig();
        }
        return xRPerformanceMonitorConfigLJIIIIZZ;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi
    public final float LJJIJIIJIL() {
        C1821210xNs c1821210xNsLIZIZ;
        C1821150xNm c1821150xNmLJ = C1821140xNl.LJIIIZ.LIZ().LJ();
        if (c1821150xNmLJ != null && (c1821210xNsLIZIZ = c1821150xNmLJ.LIZIZ()) != null) {
            return c1821210xNsLIZIZ.LIZ();
        }
        return -1.0f;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi
    public final C1816990xH4 LJJIJLIJ() {
        C1816990xH4 c1816990xH4LJFF = C1821140xNl.LJIIIZ.LIZ().LJFF();
        if (c1816990xH4LJFF == null) {
            return new C1816990xH4();
        }
        return c1816990xH4LJFF;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi
    public final boolean LJJIL() {
        C1820550xMo c1820550xMoLIZJ = C1821140xNl.LJIIIZ.LIZ().LIZJ();
        if (c1820550xMoLIZJ != null) {
            return c1820550xMoLIZJ.LIZJ();
        }
        return false;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi
    public final int LJJIZ() {
        int intValue = 0;
        try {
            intValue = SettingsManager.getInstance().getIntValue("xrtc_config_preview_screen", 0);
            return intValue;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.x.im.set1.xrp5", "gdefpre4ty", "java/lang/Throwable", ProfileManager.VERSION);
            return intValue;
        }
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi
    public final int LJJJI() {
        C033S c033sLIZ;
        C1821160xNn c1821160xNnLIZ = C1821160xNn.LJ.LIZ();
        if (c1821160xNnLIZ != null && (c033sLIZ = c1821160xNnLIZ.LIZ()) != null) {
            return c033sLIZ.LIZ();
        }
        return 0;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi
    public final boolean LJJJIL() {
        C1821130xNk c1821130xNkLIZ = C1821130xNk.LJIILJJIL.LIZ();
        if (c1821130xNkLIZ == null || c1821130xNkLIZ.LJIIJ() != 1) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi
    public final C1820550xMo getCommonParams() {
        C1820550xMo c1820550xMoLIZJ = C1821140xNl.LJIIIZ.LIZ().LIZJ();
        if (c1820550xMoLIZJ == null) {
            return new C1820550xMo();
        }
        return c1820550xMoLIZJ;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi
    public final C1820630xMw LIZ() {
        C1820630xMw c1820630xMwLIZIZ = C1821140xNl.LJIIIZ.LIZ().LIZIZ();
        if (c1820630xMwLIZIZ == null) {
            return new C1820630xMw(false, 2, OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H, 15, false, "{\"camera_open_retry_cnt\": 30}", false, 500L, 540, 960, 15, 0L, 10, true);
        }
        return c1820630xMwLIZIZ;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi
    public final InterfaceC1817460xHp LJIIZILJ() {
        C1821230xNu c1821230xNu;
        synchronized (C1821190xNq.LIZ) {
            try {
                c1821230xNu = (C1821230xNu) ConfigCenter.getInstance().getValueSafely("rtv_stream_monitor_config", true, C1821230xNu.class, C1821190xNq.LIZIZ);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.x.im.set1.xrs4", "gcon", "java/lang/Throwable", ProfileManager.VERSION);
                c1821230xNu = C1821190xNq.LIZIZ;
            }
        }
        return c1821230xNu;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi
    public final C1820620xMv LJJIFFI() {
        C1820620xMv c1820620xMvLJI = C1821140xNl.LJIIIZ.LIZ().LJI();
        if (c1820620xMvLJI == null) {
            return new C1820620xMv(true, false, 60000L, 70000L, 0, new C965090b72(0L, "对方版本不支持"), 100, true, false, 30000L, ImSdkSlowDbOpCostLimitSettings.DEFAULT, true, false, true, null, CollectionsKt__CollectionsKt.arrayListOf("55456703574", "1997182693814364"));
        }
        return c1820620xMvLJI;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi
    public final List<Integer> LJJIJL() {
        List<Integer> listLJIIIIZZ;
        C1821130xNk c1821130xNkLIZ = C1821130xNk.LJIILJJIL.LIZ();
        if (c1821130xNkLIZ == null || (listLJIIIIZZ = c1821130xNkLIZ.LJIIIIZZ()) == null) {
            return CollectionsKt__CollectionsKt.arrayListOf(5, 5);
        }
        return listLJIIIIZZ;
    }
}
