package com.ss.android.ugc.aweme.cmtmanager.adapter;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class CommentManagerSortEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CommentManagerSortEnum[] $VALUES;
    public static final CommentManagerSortEnum CreateTimeAsc;
    public static final CommentManagerSortEnum CreateTimeDesc;
    public static final CommentManagerSortEnum DiggDesc;
    public static final CommentManagerSortEnum OPINIONDesc;
    public final int value;

    public static EnumEntries<CommentManagerSortEnum> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static CommentManagerSortEnum[] values() {
        return (CommentManagerSortEnum[]) $VALUES.clone();
    }

    static {
        CommentManagerSortEnum commentManagerSortEnum = new CommentManagerSortEnum("CreateTimeDesc", 0, 0);
        CreateTimeDesc = commentManagerSortEnum;
        CommentManagerSortEnum commentManagerSortEnum2 = new CommentManagerSortEnum("CreateTimeAsc", 1, 1);
        CreateTimeAsc = commentManagerSortEnum2;
        CommentManagerSortEnum commentManagerSortEnum3 = new CommentManagerSortEnum("DiggDesc", 2, 2);
        DiggDesc = commentManagerSortEnum3;
        CommentManagerSortEnum commentManagerSortEnum4 = new CommentManagerSortEnum("OPINIONDesc", 3, 3);
        OPINIONDesc = commentManagerSortEnum4;
        CommentManagerSortEnum[] commentManagerSortEnumArr = {commentManagerSortEnum, commentManagerSortEnum2, commentManagerSortEnum3, commentManagerSortEnum4};
        $VALUES = commentManagerSortEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(commentManagerSortEnumArr);
    }

    public static CommentManagerSortEnum valueOf(String str) {
        return (CommentManagerSortEnum) Enum.valueOf(CommentManagerSortEnum.class, str);
    }

    public CommentManagerSortEnum(String str, int i, int i2) {
        this.value = i2;
    }
}
