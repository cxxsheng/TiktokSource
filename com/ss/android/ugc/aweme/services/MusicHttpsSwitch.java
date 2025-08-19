package com.ss.android.ugc.aweme.services;

import X.C400820Fgr;
import X.C686802fP;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.music.service.IMusicHttpsSwitch;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class MusicHttpsSwitch implements IMusicHttpsSwitch {
    public static volatile MusicHttpsSwitch singletonServiceImplInstanceOfSPI;

    public static MusicHttpsSwitch createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (MusicHttpsSwitch.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new MusicHttpsSwitch();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicHttpsSwitch
    public boolean isNeedToSwitchToHttps() {
        ABManager aBManager = ABManager.getInstance();
        Intrinsics.checkNotNullExpressionValue(aBManager, "getInstance(...)");
        C400820Fgr c400820FgrLIZ = C686802fP.LIZ(aBManager);
        if (c400820FgrLIZ != null && c400820FgrLIZ.LIZIZ()) {
            return true;
        }
        return false;
    }

    public static IMusicHttpsSwitch createIMusicHttpsSwitchbyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMusicHttpsSwitch.class, z);
        if (serviceFromMap != null) {
            return (IMusicHttpsSwitch) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }
}
