package com.ss.android.ugc.aweme.feed.danmaku.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class DeleteDanmakuUserType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DeleteDanmakuUserType[] $VALUES;
    public static final DeleteDanmakuUserType DanmakuAuthor;
    public static final DeleteDanmakuUserType VideoAuthor;
    public final int value;

    public static EnumEntries<DeleteDanmakuUserType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static DeleteDanmakuUserType[] values() {
        return (DeleteDanmakuUserType[]) $VALUES.clone();
    }

    static {
        DeleteDanmakuUserType deleteDanmakuUserType = new DeleteDanmakuUserType("DanmakuAuthor", 0, 1);
        DanmakuAuthor = deleteDanmakuUserType;
        DeleteDanmakuUserType deleteDanmakuUserType2 = new DeleteDanmakuUserType("VideoAuthor", 1, 2);
        VideoAuthor = deleteDanmakuUserType2;
        DeleteDanmakuUserType[] deleteDanmakuUserTypeArr = {deleteDanmakuUserType, deleteDanmakuUserType2};
        $VALUES = deleteDanmakuUserTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(deleteDanmakuUserTypeArr);
    }

    public static DeleteDanmakuUserType valueOf(String str) {
        return (DeleteDanmakuUserType) Enum.valueOf(DeleteDanmakuUserType.class, str);
    }

    public DeleteDanmakuUserType(String str, int i, int i2) {
        this.value = i2;
    }
}
