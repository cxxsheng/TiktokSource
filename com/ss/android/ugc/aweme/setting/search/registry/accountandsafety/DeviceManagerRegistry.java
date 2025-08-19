package com.ss.android.ugc.aweme.setting.search.registry.accountandsafety;

import X.AbstractC776102to;
import X.C01Z8;
import X.C808840VhP;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class DeviceManagerRegistry extends AbstractC776102to {
    public static volatile DeviceManagerRegistry LIZLLL;
    public final String LIZJ = "device_manager";

    public static DeviceManagerRegistry LJI() {
        if (LIZLLL == null) {
            synchronized (DeviceManagerRegistry.class) {
                if (LIZLLL == null) {
                    LIZLLL = new DeviceManagerRegistry();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return C808840VhP.LIZ("device_manager");
    }

    @Override // X.AbstractC776102to, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        Integer showDeviceManagerEntry = C01Z8.LIZIZ.LIZ.getShowDeviceManagerEntry();
        Intrinsics.checkNotNullExpressionValue(showDeviceManagerEntry, "getShowDeviceManagerEntry(...)");
        if (showDeviceManagerEntry.intValue() != 1 || C808840VhP.LIZIZ(this.LIZJ) == SateAccountItemVisibleType.GONE_BY_SETTINGS) {
            return false;
        }
        return true;
    }
}
