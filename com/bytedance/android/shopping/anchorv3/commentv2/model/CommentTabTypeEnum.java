package com.bytedance.android.shopping.anchorv3.commentv2.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class CommentTabTypeEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CommentTabTypeEnum[] $VALUES;
    public static final CommentTabTypeEnum STAT;
    public static final CommentTabTypeEnum TAG;
    public final long type;

    public static EnumEntries<CommentTabTypeEnum> getEntries() {
        return $ENTRIES;
    }

    public final long getType() {
        return this.type;
    }

    public static CommentTabTypeEnum[] values() {
        return (CommentTabTypeEnum[]) $VALUES.clone();
    }

    static {
        CommentTabTypeEnum commentTabTypeEnum = new CommentTabTypeEnum("STAT", 0, 1L);
        STAT = commentTabTypeEnum;
        CommentTabTypeEnum commentTabTypeEnum2 = new CommentTabTypeEnum("TAG", 1, 2L);
        TAG = commentTabTypeEnum2;
        CommentTabTypeEnum[] commentTabTypeEnumArr = {commentTabTypeEnum, commentTabTypeEnum2};
        $VALUES = commentTabTypeEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(commentTabTypeEnumArr);
    }

    public static CommentTabTypeEnum valueOf(String str) {
        return (CommentTabTypeEnum) Enum.valueOf(CommentTabTypeEnum.class, str);
    }

    public CommentTabTypeEnum(String str, int i, long j) {
        this.type = j;
    }
}
