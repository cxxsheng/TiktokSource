package com.bytedance.android.livesdk.provideservices;

import com.bytedance.android.live.room.IRoomUserInfoService;
import com.bytedance.android.live.utility.ServiceManager;

/* loaded from: classes25.dex */
public class RoomUserInfoService implements IRoomUserInfoService {
    public RoomUserInfoService() {
        ServiceManager.registerService(IRoomUserInfoService.class, this);
    }
}
