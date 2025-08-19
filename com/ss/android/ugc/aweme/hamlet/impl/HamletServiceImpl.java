package com.ss.android.ugc.aweme.hamlet.impl;

import X.C12QL;
import X.C12R8;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.hamlet.api.IHamletService;
import com.ss.android.ugc.aweme.hamlet.impl.cache.HamletCacheManager;
import com.ss.android.ugc.aweme.hamlet.impl.rtc.HamletWorldRtcMgr;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldTechMonitor;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* loaded from: classes35.dex */
public final class HamletServiceImpl implements IHamletService {
    public static volatile HamletServiceImpl LIZIZ;
    public final String LIZ = "HamletServiceImpl";

    public static HamletServiceImpl LJ() {
        if (LIZIZ == null) {
            synchronized (HamletServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new HamletServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.hamlet.api.IHamletService
    public final long getCacheSize() {
        return HamletCacheManager.LIZLLL();
    }

    public static IHamletService LIZLLL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHamletService.class, false);
        if (serviceFromMap != null) {
            return (IHamletService) serviceFromMap;
        }
        return LJ();
    }

    @Override // com.ss.android.ugc.aweme.hamlet.api.IHamletService
    public final void LIZ() {
        if (C12R8.LJIIL()) {
            Lazy lazy = LogUtil.LIZ;
            LogUtil.LJI(this.LIZ, "clearCache ignore, world is playing");
        } else {
            HamletCacheManager.LIZJ();
            HamletCacheManager.LIZIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.hamlet.api.IHamletService
    public final void LIZIZ() {
        if (C12R8.LJIIL()) {
            Lazy lazy = LogUtil.LIZ;
            LogUtil.LJI(this.LIZ, "clearResCache ignore, world is playing");
        } else {
            HamletCacheManager.LIZ(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.hamlet.api.IHamletService
    public final void LIZJ() {
        try {
            if (!C12R8.LJIIL()) {
                Lazy lazy = LogUtil.LIZ;
                LogUtil.LIZ(this.LIZ, "handleIMOnCall, world is not playing");
                return;
            }
            if (HamletWorldRtcMgr.LJII()) {
                Lazy lazy2 = LogUtil.LIZ;
                LogUtil.LIZ(this.LIZ, "handleIMOnCall,disableLocalAudio");
                HamletWorldRtcMgr.LJ();
                HamletWorldRtcMgr.LJIILL();
            }
            C12QL.LIZ("notifyIMCall", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("engine_type", C12R8.LIZLLL().getValue())), null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.HamletServiceImpl", "handleIMOnCall", "java/lang/Throwable", ProfileManager.VERSION);
            Lazy lazy3 = LogUtil.LIZ;
            LogUtil.LIZJ(this.LIZ, "handleIMOnCall error", th);
            WorldTechMonitor.monitorException("handleIMOnCall", th);
        }
    }
}
