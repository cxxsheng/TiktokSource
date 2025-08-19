package com.bytedance.android.livesdk.livecommerce.event.refactor;

import X.InterfaceC637510Osk;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class EntranceShowStatusByRoomState implements InterfaceC637510Osk<String> {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EntranceShowStatusByRoomState[] $VALUES;
    public static final EntranceShowStatusByRoomState NO;
    public static final EntranceShowStatusByRoomState YES;
    public final String value;

    public static EnumEntries<EntranceShowStatusByRoomState> getEntries() {
        return $ENTRIES;
    }

    @Override // X.InterfaceC637510Osk
    public String getValue() {
        return this.value;
    }

    public static EntranceShowStatusByRoomState[] values() {
        return (EntranceShowStatusByRoomState[]) $VALUES.clone();
    }

    static {
        EntranceShowStatusByRoomState entranceShowStatusByRoomState = new EntranceShowStatusByRoomState("YES", 0, "show_cart");
        YES = entranceShowStatusByRoomState;
        EntranceShowStatusByRoomState entranceShowStatusByRoomState2 = new EntranceShowStatusByRoomState("NO", 1, "no_cart");
        NO = entranceShowStatusByRoomState2;
        EntranceShowStatusByRoomState[] entranceShowStatusByRoomStateArr = {entranceShowStatusByRoomState, entranceShowStatusByRoomState2};
        $VALUES = entranceShowStatusByRoomStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(entranceShowStatusByRoomStateArr);
    }

    public static EntranceShowStatusByRoomState valueOf(String str) {
        return (EntranceShowStatusByRoomState) Enum.valueOf(EntranceShowStatusByRoomState.class, str);
    }

    public EntranceShowStatusByRoomState(String str, int i, String str2) {
        this.value = str2;
    }
}
