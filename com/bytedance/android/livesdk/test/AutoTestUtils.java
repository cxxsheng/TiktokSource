package com.bytedance.android.livesdk.test;

import X.C1621630sBy;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;

/* loaded from: classes23.dex */
public class AutoTestUtils {
    public static void handleSchema(String str) {
        ((IRoomService) ServiceManager.getService(IRoomService.class)).actionHandler().handle(C1621630sBy.LJI(), str);
    }
}
