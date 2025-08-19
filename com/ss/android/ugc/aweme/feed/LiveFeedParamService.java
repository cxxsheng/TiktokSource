package com.ss.android.ugc.aweme.feed;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.feed.ILiveFeedParamService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class LiveFeedParamService implements ILiveFeedParamService {
    public static final LiveFeedParamService LIZ = new LiveFeedParamService();
    public static final Keva LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("live_feed_params", 1);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class RoomEnterState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ RoomEnterState[] $VALUES;
        public static final RoomEnterState ENTER_ROOM;
        public static final RoomEnterState EXIT_ROOM;
        public static final RoomEnterState UNKNOWN;
        public final int state;

        public static EnumEntries<RoomEnterState> getEntries() {
            return $ENTRIES;
        }

        public final int getState() {
            return this.state;
        }

        public static RoomEnterState[] values() {
            return (RoomEnterState[]) $VALUES.clone();
        }

        static {
            RoomEnterState roomEnterState = new RoomEnterState("UNKNOWN", 0, -1);
            UNKNOWN = roomEnterState;
            RoomEnterState roomEnterState2 = new RoomEnterState("ENTER_ROOM", 1, 0);
            ENTER_ROOM = roomEnterState2;
            RoomEnterState roomEnterState3 = new RoomEnterState("EXIT_ROOM", 2, 1);
            EXIT_ROOM = roomEnterState3;
            RoomEnterState[] roomEnterStateArr = {roomEnterState, roomEnterState2, roomEnterState3};
            $VALUES = roomEnterStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(roomEnterStateArr);
        }

        public static RoomEnterState valueOf(String str) {
            return (RoomEnterState) Enum.valueOf(RoomEnterState.class, str);
        }

        public RoomEnterState(String str, int i, int i2) {
            this.state = i2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class RoomPauseState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ RoomPauseState[] $VALUES;
        public static final RoomPauseState PAUSE_ROOM;
        public static final RoomPauseState RESUME_ROOM;
        public static final RoomPauseState UNKNOWN;
        public final int state;

        public static EnumEntries<RoomPauseState> getEntries() {
            return $ENTRIES;
        }

        public final int getState() {
            return this.state;
        }

        public static RoomPauseState[] values() {
            return (RoomPauseState[]) $VALUES.clone();
        }

        static {
            RoomPauseState roomPauseState = new RoomPauseState("UNKNOWN", 0, -1);
            UNKNOWN = roomPauseState;
            RoomPauseState roomPauseState2 = new RoomPauseState("PAUSE_ROOM", 1, 0);
            PAUSE_ROOM = roomPauseState2;
            RoomPauseState roomPauseState3 = new RoomPauseState("RESUME_ROOM", 2, 1);
            RESUME_ROOM = roomPauseState3;
            RoomPauseState[] roomPauseStateArr = {roomPauseState, roomPauseState2, roomPauseState3};
            $VALUES = roomPauseStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(roomPauseStateArr);
        }

        public static RoomPauseState valueOf(String str) {
            return (RoomPauseState) Enum.valueOf(RoomPauseState.class, str);
        }

        public RoomPauseState(String str, int i, int i2) {
            this.state = i2;
        }
    }

    public static void LIZJ() {
        Keva keva = LIZIZ;
        keva.storeInt("key_record_room_pause_state", -1);
        keva.storeInt("key_record_room_enter_state", -1);
        keva.storeLong("key_last_enter_room_id", -1L);
        keva.storeString("key_last_enter_room_anchor_id", GeckoXAdapter.INVALID_BUCKET_ID);
        keva.storeString("key_last_pause_scene", "");
        keva.storeLong("key_last_pause_room_timestamp", 0L);
    }

    public final JSONObject LIZLLL() {
        Object objCreateFailure;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Keva keva = LIZIZ;
        String string = keva.getString("key_last_pause_scene", "");
        if (!TextUtils.isEmpty(string)) {
            eventMapBuilderNewBuilder.appendParam("room_id", keva.getLong("key_last_enter_room_id", 0L));
            eventMapBuilderNewBuilder.appendParam("anchor_id", keva.getString("key_last_enter_room_anchor_id", "0"));
            eventMapBuilderNewBuilder.appendParam("duration", System.currentTimeMillis() - keva.getLong("key_last_pause_room_timestamp", 0L));
            eventMapBuilderNewBuilder.appendParam("live_scene", string);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_app_launch_request", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.LiveFeedParamService", "com.ss.android.ugc.aweme.feed.LiveFeedParamService", "mobFirstFeedRequest", "()V", "0");
        }
        long j = keva.getLong("key_last_enter_room_id", -1L);
        int i = keva.getInt("key_record_room_enter_state", -1);
        int i2 = keva.getInt("key_record_room_pause_state", -1);
        Object obj = null;
        if (j == -1 || i != RoomEnterState.ENTER_ROOM.getState() || i2 != RoomPauseState.PAUSE_ROOM.getState()) {
            return null;
        }
        long j2 = keva.getLong("key_last_pause_room_timestamp", 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        String string2 = keva.getString("key_last_enter_room_anchor_id", "0");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("terminate_time", j2);
            jSONObject.put("anchor_id", string2);
            jSONObject.put("room_id", j);
            objCreateFailure = jSONObject.put("launch_time", jCurrentTimeMillis);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.liv731", "gfirrec2fep", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        JSONObject jSONObject2 = (JSONObject) obj;
        if (jSONObject2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
        }
        LIZJ();
        return jSONObject2;
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILiveFeedParamService
    public final void recordRoomExit(long j) {
        Keva keva = LIZIZ;
        long j2 = keva.getLong("key_last_enter_room_id", -1L);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recordRoomExit, roomId: ");
        sb.append(j);
        StringBuilderCache.release(sb);
        if (j != j2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("not current room exit, last room id : ");
            sb2.append(j2);
            StringBuilderCache.release(sb2);
            return;
        }
        int i = keva.getInt("key_record_room_enter_state", -1);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("recordRoomExit, roomId: ");
        sb3.append(j);
        sb3.append(" lastEnterState: ");
        sb3.append(i);
        StringBuilderCache.release(sb3);
        RoomEnterState roomEnterState = RoomEnterState.EXIT_ROOM;
        if (i != roomEnterState.getState() && i != RoomEnterState.UNKNOWN.getState()) {
            keva.storeInt("key_record_room_enter_state", roomEnterState.getState());
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILiveFeedParamService
    public final void recordRoomPause(long j) {
        Keva keva = LIZIZ;
        long j2 = keva.getLong("key_last_enter_room_id", -1L);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recordRoomPause, roomId: ");
        sb.append(j);
        StringBuilderCache.release(sb);
        if (j != j2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("not current room pause, last room id : ");
            sb2.append(j2);
            StringBuilderCache.release(sb2);
            return;
        }
        int i = keva.getInt("key_record_room_enter_state", -1);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("recordRoomPause, roomId: ");
        sb3.append(j);
        sb3.append(" lastEnterState: ");
        sb3.append(i);
        StringBuilderCache.release(sb3);
        if (i != RoomEnterState.EXIT_ROOM.getState() && i != RoomEnterState.UNKNOWN.getState()) {
            keva.storeInt("key_record_room_pause_state", RoomPauseState.PAUSE_ROOM.getState());
            keva.storeString("key_last_pause_scene", "live_play");
            keva.storeLong("key_last_pause_room_timestamp", System.currentTimeMillis());
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILiveFeedParamService
    public final void recordRoomResume(long j) {
        Keva keva = LIZIZ;
        long j2 = keva.getLong("key_last_enter_room_id", -1L);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recordRoomResume, roomId: ");
        sb.append(j);
        StringBuilderCache.release(sb);
        if (j != j2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("not current room resume, last room id : ");
            sb2.append(j2);
            StringBuilderCache.release(sb2);
            return;
        }
        int i = keva.getInt("key_record_room_enter_state", -1);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("recordRoomResume, roomId: ");
        sb3.append(j);
        sb3.append(" lastEnterState: ");
        sb3.append(i);
        StringBuilderCache.release(sb3);
        if (i != RoomEnterState.EXIT_ROOM.getState() && i != RoomEnterState.UNKNOWN.getState()) {
            keva.storeInt("key_record_room_pause_state", RoomPauseState.RESUME_ROOM.getState());
            keva.storeString("key_last_pause_scene", "");
            keva.storeLong("key_last_pause_room_timestamp", 0L);
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILiveFeedParamService
    public final void LIZ(long j, String anchorId) {
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recordRoomEnter, roomId: ");
        sb.append(j);
        StringBuilderCache.release(sb);
        Keva keva = LIZIZ;
        keva.storeLong("key_last_enter_room_id", j);
        keva.storeString("key_last_enter_room_anchor_id", anchorId);
        keva.storeInt("key_record_room_enter_state", RoomEnterState.ENTER_ROOM.getState());
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILiveFeedParamService
    public final void LIZIZ(long j, String scene, String anchorId, boolean z) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recordLiveShowAction, scene: ");
        sb.append(scene);
        sb.append(", isPause: ");
        sb.append(z);
        StringBuilderCache.release(sb);
        if (z) {
            Keva keva = LIZIZ;
            keva.storeString("key_last_pause_scene", scene);
            keva.storeLong("key_last_enter_room_id", j);
            keva.storeString("key_last_enter_room_anchor_id", anchorId);
            keva.storeLong("key_last_pause_room_timestamp", System.currentTimeMillis());
            return;
        }
        Keva keva2 = LIZIZ;
        keva2.storeString("key_last_pause_scene", "");
        keva2.storeLong("key_last_enter_room_id", 0L);
        keva2.storeString("key_last_enter_room_anchor_id", "0");
        keva2.storeLong("key_last_pause_room_timestamp", 0L);
    }
}
