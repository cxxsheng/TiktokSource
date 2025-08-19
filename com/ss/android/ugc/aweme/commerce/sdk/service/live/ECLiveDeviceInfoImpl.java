package com.ss.android.ugc.aweme.commerce.sdk.service.live;

import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.info.ECHostDeviceInfoService;
import com.ss.android.ugc.aweme.commerce.service.live.IECLiveDeviceInfoService;

/* loaded from: classes7.dex */
public final class ECLiveDeviceInfoImpl implements IECLiveDeviceInfoService {
    public static volatile ECLiveDeviceInfoImpl LIZ;

    public static ECLiveDeviceInfoImpl LIZ() {
        if (LIZ == null) {
            synchronized (ECLiveDeviceInfoImpl.class) {
                if (LIZ == null) {
                    LIZ = new ECLiveDeviceInfoImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.live.IECLiveDeviceInfoService
    public final Integer getFoldStatus() {
        return ECHostDeviceInfoService.INSTANCE.getFoldStatus();
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.live.IECLiveDeviceInfoService
    public final Integer getFoldType() {
        return ECHostDeviceInfoService.INSTANCE.getFoldType();
    }
}
