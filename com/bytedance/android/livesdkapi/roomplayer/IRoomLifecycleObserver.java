package com.bytedance.android.livesdkapi.roomplayer;

import com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver;
import com.bytedance.android.livesdkapi.depend.model.live.EnterExtra;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.logsdk.collect.data.ITrackData;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public interface IRoomLifecycleObserver extends ITrackData, com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver {
    String businessType();

    @Override // com.bytedance.android.logsdk.collect.data.IEnvData
    Map<String, Object> getEnvData();

    @Override // com.bytedance.android.logsdk.collect.data.ITrackData
    Map<String, Object> getPropertyParams();

    @Override // com.bytedance.android.logsdk.collect.data.ITrackData
    String getSpm();

    @Override // com.bytedance.android.logsdk.collect.data.ITrackData
    boolean isIgnored();

    void onOrientationChange(int i);

    void onRoomBackground();

    void onRoomEnter(Room room, EnterExtra enterExtra);

    void onRoomExit(long j, String str, boolean z, Room room, RoomError roomError, EndReason endReason);

    void onRoomPreload(Room room);

    void onRoomPrepare();

    public static final class DefaultImpls {
        public static Map<String, Object> getEnvData(IRoomLifecycleObserver iRoomLifecycleObserver) {
            return null;
        }

        public static Map<String, Object> getPropertyParams(IRoomLifecycleObserver iRoomLifecycleObserver) {
            return null;
        }

        public static String getSpm(IRoomLifecycleObserver iRoomLifecycleObserver) {
            return null;
        }

        public static boolean isIgnored(IRoomLifecycleObserver iRoomLifecycleObserver) {
            return false;
        }

        public static void onOrientationChange(IRoomLifecycleObserver iRoomLifecycleObserver, int i) {
        }

        public static void onOrientationChangeV2(IRoomLifecycleObserver iRoomLifecycleObserver, int i) {
        }

        public static void onRoomBackground(IRoomLifecycleObserver iRoomLifecycleObserver) {
        }

        public static void onRoomBackgroundV2(IRoomLifecycleObserver iRoomLifecycleObserver) {
        }

        public static void onRoomPreload(IRoomLifecycleObserver iRoomLifecycleObserver, Room room) {
            Intrinsics.checkNotNullParameter(room, "room");
        }

        public static void onRoomPrepare(IRoomLifecycleObserver iRoomLifecycleObserver) {
        }

        public static void onRoomPrepareV2(IRoomLifecycleObserver iRoomLifecycleObserver) {
        }

        public static String businessTypeV2(IRoomLifecycleObserver iRoomLifecycleObserver) {
            return IRoomLifecycleObserver.DefaultImpls.businessTypeV2(iRoomLifecycleObserver);
        }

        public static void onRoomPreloadV2(IRoomLifecycleObserver iRoomLifecycleObserver, Room room) {
            Intrinsics.checkNotNullParameter(room, "room");
        }

        public static void onRoomEnterV2(IRoomLifecycleObserver iRoomLifecycleObserver, Room room, com.bytedance.android.livesdk.room.data.EnterExtra enterExtra) {
            Intrinsics.checkNotNullParameter(room, "room");
            Intrinsics.checkNotNullParameter(enterExtra, "enterExtra");
            IRoomLifecycleObserver.DefaultImpls.LIZ(room, enterExtra);
        }
    }
}
