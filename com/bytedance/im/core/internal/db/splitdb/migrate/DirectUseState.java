package com.bytedance.im.core.internal.db.splitdb.migrate;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class DirectUseState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DirectUseState[] $VALUES;
    public static final DirectUseState DEFAULT;
    public static final DirectUseState ROLLBACK;
    public static final DirectUseState SINGLE;
    public static final DirectUseState SPLIT;

    public static EnumEntries<DirectUseState> getEntries() {
        return $ENTRIES;
    }

    public static DirectUseState[] values() {
        return (DirectUseState[]) $VALUES.clone();
    }

    static {
        DirectUseState directUseState = new DirectUseState("DEFAULT", 0);
        DEFAULT = directUseState;
        DirectUseState directUseState2 = new DirectUseState("SPLIT", 1);
        SPLIT = directUseState2;
        DirectUseState directUseState3 = new DirectUseState("SINGLE", 2);
        SINGLE = directUseState3;
        DirectUseState directUseState4 = new DirectUseState("ROLLBACK", 3);
        ROLLBACK = directUseState4;
        DirectUseState[] directUseStateArr = {directUseState, directUseState2, directUseState3, directUseState4};
        $VALUES = directUseStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(directUseStateArr);
    }

    public static DirectUseState valueOf(String str) {
        return (DirectUseState) Enum.valueOf(DirectUseState.class, str);
    }

    public DirectUseState(String str, int i) {
    }
}
