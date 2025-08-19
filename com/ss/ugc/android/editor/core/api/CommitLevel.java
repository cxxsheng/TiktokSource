package com.ss.ugc.android.editor.core.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class CommitLevel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CommitLevel[] $VALUES;
    public static final CommitLevel COMMIT;
    public static final CommitLevel DONE;
    public static final CommitLevel NONE;

    public static EnumEntries<CommitLevel> getEntries() {
        return $ENTRIES;
    }

    public static CommitLevel[] values() {
        return (CommitLevel[]) $VALUES.clone();
    }

    static {
        CommitLevel commitLevel = new CommitLevel("NONE", 0);
        NONE = commitLevel;
        CommitLevel commitLevel2 = new CommitLevel("COMMIT", 1);
        COMMIT = commitLevel2;
        CommitLevel commitLevel3 = new CommitLevel("DONE", 2);
        DONE = commitLevel3;
        CommitLevel[] commitLevelArr = {commitLevel, commitLevel2, commitLevel3};
        $VALUES = commitLevelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(commitLevelArr);
    }

    public static CommitLevel valueOf(String str) {
        return (CommitLevel) Enum.valueOf(CommitLevel.class, str);
    }

    public CommitLevel(String str, int i) {
    }
}
