package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C261620A6z;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes51.dex */
public final class RoomBattleMatchEntranceStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RoomBattleMatchEntranceStatus[] $VALUES;
    public static final RoomBattleMatchEntranceStatus CLOSE;
    public static final C261620A6z Companion;
    public static final RoomBattleMatchEntranceStatus MATCHING;
    public static final RoomBattleMatchEntranceStatus RESERVATION;
    public static final RoomBattleMatchEntranceStatus UNKNOWN;
    public final int value;

    public static EnumEntries<RoomBattleMatchEntranceStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static RoomBattleMatchEntranceStatus[] values() {
        return (RoomBattleMatchEntranceStatus[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0A6z] */
    static {
        RoomBattleMatchEntranceStatus roomBattleMatchEntranceStatus = new RoomBattleMatchEntranceStatus("UNKNOWN", 0, 0);
        UNKNOWN = roomBattleMatchEntranceStatus;
        RoomBattleMatchEntranceStatus roomBattleMatchEntranceStatus2 = new RoomBattleMatchEntranceStatus("CLOSE", 1, 1);
        CLOSE = roomBattleMatchEntranceStatus2;
        RoomBattleMatchEntranceStatus roomBattleMatchEntranceStatus3 = new RoomBattleMatchEntranceStatus("RESERVATION", 2, 2);
        RESERVATION = roomBattleMatchEntranceStatus3;
        RoomBattleMatchEntranceStatus roomBattleMatchEntranceStatus4 = new RoomBattleMatchEntranceStatus("MATCHING", 3, 3);
        MATCHING = roomBattleMatchEntranceStatus4;
        RoomBattleMatchEntranceStatus[] roomBattleMatchEntranceStatusArr = {roomBattleMatchEntranceStatus, roomBattleMatchEntranceStatus2, roomBattleMatchEntranceStatus3, roomBattleMatchEntranceStatus4};
        $VALUES = roomBattleMatchEntranceStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(roomBattleMatchEntranceStatusArr);
        Companion = new Object() { // from class: X.0A6z
        };
    }

    public static RoomBattleMatchEntranceStatus valueOf(String str) {
        return (RoomBattleMatchEntranceStatus) Enum.valueOf(RoomBattleMatchEntranceStatus.class, str);
    }

    public RoomBattleMatchEntranceStatus(String str, int i, int i2) {
        this.value = i2;
    }
}
