package com.bytedance.android.livesdk.room.api;

import X.InterfaceC1139504Ra;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.room.data.RoomError;
import java.util.List;

/* loaded from: classes23.dex */
public interface IRoomEngine extends IService {
    void addEndRoomInterceptorV2(InterfaceC1139504Ra interfaceC1139504Ra);

    void addLifecycleObserverV2(IRoomLifecycleObserver iRoomLifecycleObserver);

    void addLifecycleObserverV2(IRoomLifecycleObserver iRoomLifecycleObserver, int i);

    void destroyV2();

    void endRoomV2(EndReason endReason);

    void endRoomV2(EndReason endReason, String str, String str2);

    void endRoomV2(RoomError roomError, String str, String str2);

    void enterRoomV2();

    List<InterfaceC1139504Ra> getEndRoomInterceptorsV2();

    void innerPreloadV2(boolean z);

    void orientationChangeV2(int i);

    void preBackend();

    void preEnterRoomV2();

    void preLoadV2();

    void prePullStreamV2(String str, boolean z);

    Object roomPlayerContext();

    void startPullStreamV2(String str, boolean z);
}
