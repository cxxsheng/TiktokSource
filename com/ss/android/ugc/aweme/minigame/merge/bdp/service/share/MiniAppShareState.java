package com.ss.android.ugc.aweme.minigame.merge.bdp.service.share;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class MiniAppShareState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MiniAppShareState[] $VALUES;
    public static final MiniAppShareState CANCEL;
    public static final MiniAppShareState FINISHED;
    public static final MiniAppShareState PUBLISHING;
    public static final MiniAppShareState START;

    public static EnumEntries<MiniAppShareState> getEntries() {
        return $ENTRIES;
    }

    public static MiniAppShareState[] values() {
        return (MiniAppShareState[]) $VALUES.clone();
    }

    static {
        MiniAppShareState miniAppShareState = new MiniAppShareState("START", 0);
        START = miniAppShareState;
        MiniAppShareState miniAppShareState2 = new MiniAppShareState("CANCEL", 1);
        CANCEL = miniAppShareState2;
        MiniAppShareState miniAppShareState3 = new MiniAppShareState("PUBLISHING", 2);
        PUBLISHING = miniAppShareState3;
        MiniAppShareState miniAppShareState4 = new MiniAppShareState("FINISHED", 3);
        FINISHED = miniAppShareState4;
        MiniAppShareState[] miniAppShareStateArr = {miniAppShareState, miniAppShareState2, miniAppShareState3, miniAppShareState4};
        $VALUES = miniAppShareStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(miniAppShareStateArr);
    }

    public static MiniAppShareState valueOf(String str) {
        return (MiniAppShareState) Enum.valueOf(MiniAppShareState.class, str);
    }

    public MiniAppShareState(String str, int i) {
    }
}
