package com.ss.android.ugc.aweme.emoji.store.mine;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes23.dex */
public final class MineEmojiState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MineEmojiState[] $VALUES;
    public static final MineEmojiState EDIT;
    public static final MineEmojiState NORMAL;

    public static EnumEntries<MineEmojiState> getEntries() {
        return $ENTRIES;
    }

    public static MineEmojiState[] values() {
        return (MineEmojiState[]) $VALUES.clone();
    }

    static {
        MineEmojiState mineEmojiState = new MineEmojiState("NORMAL", 0);
        NORMAL = mineEmojiState;
        MineEmojiState mineEmojiState2 = new MineEmojiState("EDIT", 1);
        EDIT = mineEmojiState2;
        MineEmojiState[] mineEmojiStateArr = {mineEmojiState, mineEmojiState2};
        $VALUES = mineEmojiStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mineEmojiStateArr);
    }

    public static MineEmojiState valueOf(String str) {
        return (MineEmojiState) Enum.valueOf(MineEmojiState.class, str);
    }

    public MineEmojiState(String str, int i) {
    }
}
