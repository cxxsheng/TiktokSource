package com.ss.android.ugc.aweme.legoImp.task.kmp.common_service;

import com.bytedance.kmp.common.context.IDeviceContext;

/* loaded from: classes12.dex */
public final class DeviceContext implements IDeviceContext {
    public static volatile DeviceContext LIZ;

    public static DeviceContext LJJLIIJ() {
        if (LIZ == null) {
            synchronized (DeviceContext.class) {
                if (LIZ == null) {
                    LIZ = new DeviceContext();
                }
            }
        }
        return LIZ;
    }
}
