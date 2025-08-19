package com.bytedance.android.xrsdk.api.jsb;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class JsbRoomState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ JsbRoomState[] $VALUES;
    public static final JsbRoomState END;
    public static final JsbRoomState WAIT_TO_CLOSE;

    public static EnumEntries<JsbRoomState> getEntries() {
        return $ENTRIES;
    }

    public static JsbRoomState[] values() {
        return (JsbRoomState[]) $VALUES.clone();
    }

    static {
        JsbRoomState jsbRoomState = new JsbRoomState("WAIT_TO_CLOSE", 0);
        WAIT_TO_CLOSE = jsbRoomState;
        JsbRoomState jsbRoomState2 = new JsbRoomState("END", 1);
        END = jsbRoomState2;
        JsbRoomState[] jsbRoomStateArr = {jsbRoomState, jsbRoomState2};
        $VALUES = jsbRoomStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(jsbRoomStateArr);
    }

    public static JsbRoomState valueOf(String str) {
        return (JsbRoomState) Enum.valueOf(JsbRoomState.class, str);
    }

    public JsbRoomState(String str, int i) {
    }
}
