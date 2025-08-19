package com.bytedance.android.livesdk.room.state;

import X.C04NP;
import X.C1120404Jr;
import X.C1128804Mx;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes23.dex */
public final class LiveRoomNewState implements C04NP {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveRoomNewState[] $VALUES;
    public static final C1120404Jr Companion;
    public static final LiveRoomNewState ROOM_CONTAINER_FINISH;
    public static final LiveRoomNewState ROOM_CONTAINER_INIT;
    public static final LiveRoomNewState ROOM_CONTAINER_STATE_CHANGED;
    public static final LiveRoomNewState ROOM_DATA_READY;
    public static final LiveRoomNewState ROOM_HIDE_START_LOAD_INTERACTION;

    @Deprecated(level = DeprecationLevel.WARNING, message = "该方法不建议使用,这里标识播放器绑定完成的回调，考虑使用ROOM_START_ENTER_ROOM_FINISH来替代", replaceWith = @ReplaceWith(expression = "startEnterRoomFinish", imports = {}))
    public static final LiveRoomNewState ROOM_PLAYER_BIND_FINISH;

    @Deprecated(level = DeprecationLevel.WARNING, message = "该方法不建议使用，请使用ROOM_START_ENTER_ROOM_FINISH来替代", replaceWith = @ReplaceWith(expression = "startEnterRoomFinish", imports = {}))
    public static final LiveRoomNewState ROOM_START_ENTER_ROOM;
    public static final LiveRoomNewState ROOM_START_ENTER_ROOM_FINISH;

    @Deprecated(level = DeprecationLevel.WARNING, message = "该方法不建议使用,这里标识播放器绑定完成的回调，考虑使用ROOM_STOP_ROOM_FINISH来替代", replaceWith = @ReplaceWith(expression = "exitRoom", imports = {}))
    public static final LiveRoomNewState ROOM_START_STOP;
    public static final LiveRoomNewState ROOM_STATE_CHANGE;
    public static final LiveRoomNewState ROOM_STOP_ROOM_FINISH;
    public static final LiveRoomNewState ROOM_STREAM_READY;
    public static final LiveRoomNewState ROOM_WIDGET_LOAD_FINISH;
    public ContainerLifecycle containerLifecycle;
    public final String des;
    public C1128804Mx extraContainerData;
    public RoomStateChangeLifecycle roomStateChangeLifecycle;

    public LiveRoomNewState() {
        throw null;
    }

    public static EnumEntries<LiveRoomNewState> getEntries() {
        return $ENTRIES;
    }

    public final ContainerLifecycle getContainerLifecycle() {
        return this.containerLifecycle;
    }

    public final String getDes() {
        return this.des;
    }

    public final C1128804Mx getExtraContainerData() {
        return this.extraContainerData;
    }

    public final RoomStateChangeLifecycle getRoomStateChangeLifecycle() {
        return this.roomStateChangeLifecycle;
    }

    public static LiveRoomNewState[] values() {
        return (LiveRoomNewState[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(name());
        sb.append(" ->> ");
        Object obj = this.containerLifecycle;
        Object obj2 = "";
        if (obj == null) {
            obj = "";
        }
        sb.append(obj);
        sb.append(", ");
        Object obj3 = this.extraContainerData;
        if (obj3 == null) {
            obj3 = "";
        }
        sb.append(obj3);
        sb.append(", ");
        RoomStateChangeLifecycle roomStateChangeLifecycle = this.roomStateChangeLifecycle;
        if (roomStateChangeLifecycle != null) {
            obj2 = roomStateChangeLifecycle;
        }
        sb.append(obj2);
        return StringBuilderCache.release(sb);
    }

    static {
        LiveRoomNewState liveRoomNewState = new LiveRoomNewState("ROOM_CONTAINER_INIT", 0, "room_container_create", null, null, null, 14, null);
        ROOM_CONTAINER_INIT = liveRoomNewState;
        LiveRoomNewState liveRoomNewState2 = new LiveRoomNewState("ROOM_CONTAINER_FINISH", 1, "container_create", null, null, null, 14, null);
        ROOM_CONTAINER_FINISH = liveRoomNewState2;
        LiveRoomNewState liveRoomNewState3 = new LiveRoomNewState("ROOM_DATA_READY", 2, "room_data_ready", null, null, null, 14, null);
        ROOM_DATA_READY = liveRoomNewState3;
        LiveRoomNewState liveRoomNewState4 = new LiveRoomNewState("ROOM_START_ENTER_ROOM_FINISH", 3, "enter_room_finish", null, null, null, 14, null);
        ROOM_START_ENTER_ROOM_FINISH = liveRoomNewState4;
        LiveRoomNewState liveRoomNewState5 = new LiveRoomNewState("ROOM_CONTAINER_STATE_CHANGED", 4, "container_changed", null, null, null, 14, null);
        ROOM_CONTAINER_STATE_CHANGED = liveRoomNewState5;
        LiveRoomNewState liveRoomNewState6 = new LiveRoomNewState("ROOM_STREAM_READY", 5, "stream_ready", null, null, null, 14, null);
        ROOM_STREAM_READY = liveRoomNewState6;
        LiveRoomNewState liveRoomNewState7 = new LiveRoomNewState("ROOM_STATE_CHANGE", 6, "room_change", null, null, null, 14, null);
        ROOM_STATE_CHANGE = liveRoomNewState7;
        LiveRoomNewState liveRoomNewState8 = new LiveRoomNewState("ROOM_WIDGET_LOAD_FINISH", 7, "widget_load", null, null, null, 14, null);
        ROOM_WIDGET_LOAD_FINISH = liveRoomNewState8;
        LiveRoomNewState liveRoomNewState9 = new LiveRoomNewState("ROOM_STOP_ROOM_FINISH", 8, "room_stop_finish", null, null, null, 14, null);
        ROOM_STOP_ROOM_FINISH = liveRoomNewState9;
        LiveRoomNewState liveRoomNewState10 = new LiveRoomNewState("ROOM_START_STOP", 9, "room_stop_start", null, null, null, 14, null);
        ROOM_START_STOP = liveRoomNewState10;
        LiveRoomNewState liveRoomNewState11 = new LiveRoomNewState("ROOM_HIDE_START_LOAD_INTERACTION", 10, "start_load_interaction", null, null, null, 14, null);
        ROOM_HIDE_START_LOAD_INTERACTION = liveRoomNewState11;
        LiveRoomNewState liveRoomNewState12 = new LiveRoomNewState("ROOM_PLAYER_BIND_FINISH", 11, "player_bind_finish", null, null, null, 14, null);
        ROOM_PLAYER_BIND_FINISH = liveRoomNewState12;
        LiveRoomNewState liveRoomNewState13 = new LiveRoomNewState("ROOM_START_ENTER_ROOM", 12, "enter_room_start", null, null, null, 14, null);
        ROOM_START_ENTER_ROOM = liveRoomNewState13;
        LiveRoomNewState[] liveRoomNewStateArr = {liveRoomNewState, liveRoomNewState2, liveRoomNewState3, liveRoomNewState4, liveRoomNewState5, liveRoomNewState6, liveRoomNewState7, liveRoomNewState8, liveRoomNewState9, liveRoomNewState10, liveRoomNewState11, liveRoomNewState12, liveRoomNewState13};
        $VALUES = liveRoomNewStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveRoomNewStateArr);
        Companion = new C1120404Jr();
    }

    public final void setContainerLifecycle(ContainerLifecycle containerLifecycle) {
        this.containerLifecycle = containerLifecycle;
    }

    public final void setExtraContainerData(C1128804Mx c1128804Mx) {
        this.extraContainerData = c1128804Mx;
    }

    public final void setRoomStateChangeLifecycle(RoomStateChangeLifecycle roomStateChangeLifecycle) {
        this.roomStateChangeLifecycle = roomStateChangeLifecycle;
    }

    public static LiveRoomNewState valueOf(String str) {
        return (LiveRoomNewState) Enum.valueOf(LiveRoomNewState.class, str);
    }

    public LiveRoomNewState(String str, int i, String str2, ContainerLifecycle containerLifecycle, C1128804Mx c1128804Mx, RoomStateChangeLifecycle roomStateChangeLifecycle, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        str2 = (i2 & 1) != 0 ? "" : str2;
        containerLifecycle = (i2 & 2) != 0 ? null : containerLifecycle;
        c1128804Mx = (i2 & 4) != 0 ? null : c1128804Mx;
        roomStateChangeLifecycle = (i2 & 8) != 0 ? null : roomStateChangeLifecycle;
        this.des = str2;
        this.containerLifecycle = containerLifecycle;
        this.extraContainerData = c1128804Mx;
        this.roomStateChangeLifecycle = roomStateChangeLifecycle;
    }
}
