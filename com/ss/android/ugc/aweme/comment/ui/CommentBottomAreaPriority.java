package com.ss.android.ugc.aweme.comment.ui;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class CommentBottomAreaPriority {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CommentBottomAreaPriority[] $VALUES;
    public static final CommentBottomAreaPriority IP;
    public static final CommentBottomAreaPriority REPLY;
    public static final CommentBottomAreaPriority TIME_GONE;
    public static final CommentBottomAreaPriority TIME_SHRINK;
    public static final CommentBottomAreaPriority TRANSLATE;
    public final int value;

    public static EnumEntries<CommentBottomAreaPriority> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static CommentBottomAreaPriority[] values() {
        return (CommentBottomAreaPriority[]) $VALUES.clone();
    }

    static {
        CommentBottomAreaPriority commentBottomAreaPriority = new CommentBottomAreaPriority("TIME_SHRINK", 0, 10);
        TIME_SHRINK = commentBottomAreaPriority;
        CommentBottomAreaPriority commentBottomAreaPriority2 = new CommentBottomAreaPriority("TIME_GONE", 1, 20);
        TIME_GONE = commentBottomAreaPriority2;
        CommentBottomAreaPriority commentBottomAreaPriority3 = new CommentBottomAreaPriority("TRANSLATE", 2, 60);
        TRANSLATE = commentBottomAreaPriority3;
        CommentBottomAreaPriority commentBottomAreaPriority4 = new CommentBottomAreaPriority("REPLY", 3, 80);
        REPLY = commentBottomAreaPriority4;
        CommentBottomAreaPriority commentBottomAreaPriority5 = new CommentBottomAreaPriority("IP", 4, 100);
        IP = commentBottomAreaPriority5;
        CommentBottomAreaPriority[] commentBottomAreaPriorityArr = {commentBottomAreaPriority, commentBottomAreaPriority2, commentBottomAreaPriority3, commentBottomAreaPriority4, commentBottomAreaPriority5};
        $VALUES = commentBottomAreaPriorityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(commentBottomAreaPriorityArr);
    }

    public static CommentBottomAreaPriority valueOf(String str) {
        return (CommentBottomAreaPriority) Enum.valueOf(CommentBottomAreaPriority.class, str);
    }

    public CommentBottomAreaPriority(String str, int i, int i2) {
        this.value = i2;
    }
}
