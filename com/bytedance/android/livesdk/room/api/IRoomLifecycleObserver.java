package com.bytedance.android.livesdk.room.api;

import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.room.data.EnterExtra;
import com.bytedance.android.livesdk.room.data.RoomError;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.logsdk.collect.data.ITrackData;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public interface IRoomLifecycleObserver extends ITrackData {

    /* loaded from: classes23.dex */
    public static final class DefaultImpls {
        public static void LIZ(Room room, EnterExtra enterExtra) {
            Intrinsics.checkNotNullParameter(room, "room");
            Intrinsics.checkNotNullParameter(enterExtra, "enterExtra");
        }

        public static String businessTypeV2(IRoomLifecycleObserver iRoomLifecycleObserver) {
            return "";
        }

        public static void onRoomExitV2(IRoomLifecycleObserver iRoomLifecycleObserver, long j, String userId, boolean z, Room room, RoomError error, EndReason reason) {
            Intrinsics.checkNotNullParameter(userId, "userId");
            Intrinsics.checkNotNullParameter(error, "error");
            Intrinsics.checkNotNullParameter(reason, "reason");
        }
    }

    String businessTypeV2();

    @Override // com.bytedance.android.logsdk.collect.data.IEnvData
    Map<String, Object> getEnvData();

    @Override // com.bytedance.android.logsdk.collect.data.ITrackData
    Map<String, Object> getPropertyParams();

    @Override // com.bytedance.android.logsdk.collect.data.ITrackData
    String getSpm();

    @Override // com.bytedance.android.logsdk.collect.data.ITrackData
    boolean isIgnored();

    void onOrientationChangeV2(int i);

    void onRoomBackgroundV2();

    void onRoomEnterV2(Room room, EnterExtra enterExtra);

    void onRoomExitV2(long j, String str, boolean z, Room room, RoomError roomError, EndReason endReason);

    void onRoomPreloadV2(Room room);

    void onRoomPrepareV2();
}
