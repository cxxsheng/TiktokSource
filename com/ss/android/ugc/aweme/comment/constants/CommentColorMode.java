package com.ss.android.ugc.aweme.comment.constants;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class CommentColorMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CommentColorMode[] $VALUES;
    public static final CommentColorMode MODE_DARK;
    public static final CommentColorMode MODE_LIGHT;
    public static final CommentColorMode MODE_LIGHT_OR_DARK;

    public static EnumEntries<CommentColorMode> getEntries() {
        return $ENTRIES;
    }

    public static CommentColorMode[] values() {
        return (CommentColorMode[]) $VALUES.clone();
    }

    static {
        CommentColorMode commentColorMode = new CommentColorMode("MODE_LIGHT", 0);
        MODE_LIGHT = commentColorMode;
        CommentColorMode commentColorMode2 = new CommentColorMode("MODE_DARK", 1);
        MODE_DARK = commentColorMode2;
        CommentColorMode commentColorMode3 = new CommentColorMode("MODE_LIGHT_OR_DARK", 2);
        MODE_LIGHT_OR_DARK = commentColorMode3;
        CommentColorMode[] commentColorModeArr = {commentColorMode, commentColorMode2, commentColorMode3};
        $VALUES = commentColorModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(commentColorModeArr);
    }

    public static CommentColorMode valueOf(String str) {
        return (CommentColorMode) Enum.valueOf(CommentColorMode.class, str);
    }

    public CommentColorMode(String str, int i) {
    }
}
