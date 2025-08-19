package com.ss.android.ugc.aweme.setting;

import X.C610602Jp;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.legoImp.ISettingsByteSync;

/* loaded from: classes12.dex */
public final class SettingsByteSyncImpl implements ISettingsByteSync {
    public static volatile SettingsByteSyncImpl singletonServiceImplInstanceOfSPI;

    public static SettingsByteSyncImpl createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (SettingsByteSyncImpl.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new SettingsByteSyncImpl();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.ss.android.ugc.aweme.legoImp.ISettingsByteSync
    public void onUpdate() {
        C610602Jp.LIZIZ();
    }

    public static ISettingsByteSync createISettingsByteSyncbyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISettingsByteSync.class, z);
        if (serviceFromMap != null) {
            return (ISettingsByteSync) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }
}
