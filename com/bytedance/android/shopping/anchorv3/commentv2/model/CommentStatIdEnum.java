package com.bytedance.android.shopping.anchorv3.commentv2.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes38.dex */
public final class CommentStatIdEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CommentStatIdEnum[] $VALUES;
    public static final CommentStatIdEnum ALL;
    public static final CommentStatIdEnum APPEND_COMMENT;
    public static final CommentStatIdEnum BAD;
    public static final CommentStatIdEnum JUST_SO_SO;
    public static final CommentStatIdEnum JUST_SO_SO_OR_BAD;
    public static final CommentStatIdEnum NEWEST;
    public static final CommentStatIdEnum PIC_VIDEO;
    public static final CommentStatIdEnum VERY_GOOD;
    public long statId;

    public static EnumEntries<CommentStatIdEnum> getEntries() {
        return $ENTRIES;
    }

    public final long getStatId() {
        return this.statId;
    }

    public static CommentStatIdEnum[] values() {
        return (CommentStatIdEnum[]) $VALUES.clone();
    }

    static {
        CommentStatIdEnum commentStatIdEnum = new CommentStatIdEnum("ALL", 0, 1L);
        ALL = commentStatIdEnum;
        CommentStatIdEnum commentStatIdEnum2 = new CommentStatIdEnum("PIC_VIDEO", 1, 2L);
        PIC_VIDEO = commentStatIdEnum2;
        CommentStatIdEnum commentStatIdEnum3 = new CommentStatIdEnum("VERY_GOOD", 2, 3L);
        VERY_GOOD = commentStatIdEnum3;
        CommentStatIdEnum commentStatIdEnum4 = new CommentStatIdEnum("JUST_SO_SO", 3, 4L);
        JUST_SO_SO = commentStatIdEnum4;
        CommentStatIdEnum commentStatIdEnum5 = new CommentStatIdEnum("APPEND_COMMENT", 4, 5L);
        APPEND_COMMENT = commentStatIdEnum5;
        CommentStatIdEnum commentStatIdEnum6 = new CommentStatIdEnum("BAD", 5, 6L);
        BAD = commentStatIdEnum6;
        CommentStatIdEnum commentStatIdEnum7 = new CommentStatIdEnum("NEWEST", 6, 7L);
        NEWEST = commentStatIdEnum7;
        CommentStatIdEnum commentStatIdEnum8 = new CommentStatIdEnum("JUST_SO_SO_OR_BAD", 7, 8L);
        JUST_SO_SO_OR_BAD = commentStatIdEnum8;
        CommentStatIdEnum[] commentStatIdEnumArr = {commentStatIdEnum, commentStatIdEnum2, commentStatIdEnum3, commentStatIdEnum4, commentStatIdEnum5, commentStatIdEnum6, commentStatIdEnum7, commentStatIdEnum8};
        $VALUES = commentStatIdEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(commentStatIdEnumArr);
    }

    public final void setStatId(long j) {
        this.statId = j;
    }

    public static CommentStatIdEnum valueOf(String str) {
        return (CommentStatIdEnum) Enum.valueOf(CommentStatIdEnum.class, str);
    }

    public CommentStatIdEnum(String str, int i, long j) {
        this.statId = j;
    }
}
