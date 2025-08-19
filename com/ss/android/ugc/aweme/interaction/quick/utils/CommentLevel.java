package com.ss.android.ugc.aweme.interaction.quick.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class CommentLevel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CommentLevel[] $VALUES;
    public static final CommentLevel LEVEL1;
    public static final CommentLevel LEVEL2;
    public static final CommentLevel LEVEL3;

    public static EnumEntries<CommentLevel> getEntries() {
        return $ENTRIES;
    }

    public static CommentLevel[] values() {
        return (CommentLevel[]) $VALUES.clone();
    }

    static {
        CommentLevel commentLevel = new CommentLevel("LEVEL1", 0);
        LEVEL1 = commentLevel;
        CommentLevel commentLevel2 = new CommentLevel("LEVEL2", 1);
        LEVEL2 = commentLevel2;
        CommentLevel commentLevel3 = new CommentLevel("LEVEL3", 2);
        LEVEL3 = commentLevel3;
        CommentLevel[] commentLevelArr = {commentLevel, commentLevel2, commentLevel3};
        $VALUES = commentLevelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(commentLevelArr);
    }

    public static CommentLevel valueOf(String str) {
        return (CommentLevel) Enum.valueOf(CommentLevel.class, str);
    }

    public CommentLevel(String str, int i) {
    }
}
