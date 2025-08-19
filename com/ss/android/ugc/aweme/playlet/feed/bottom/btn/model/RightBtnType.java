package com.ss.android.ugc.aweme.playlet.feed.bottom.btn.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class RightBtnType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RightBtnType[] $VALUES;
    public static final RightBtnType NEXT_EPISODE;
    public static final RightBtnType SELECT_EPISODE;
    public static final RightBtnType WATCH_ALL;
    public static final RightBtnType WATCH_MAIN;
    public final int rightType;

    public static EnumEntries<RightBtnType> getEntries() {
        return $ENTRIES;
    }

    public final int getRightType() {
        return this.rightType;
    }

    public static RightBtnType[] values() {
        return (RightBtnType[]) $VALUES.clone();
    }

    static {
        RightBtnType rightBtnType = new RightBtnType("WATCH_ALL", 0, 1);
        WATCH_ALL = rightBtnType;
        RightBtnType rightBtnType2 = new RightBtnType("NEXT_EPISODE", 1, 2);
        NEXT_EPISODE = rightBtnType2;
        RightBtnType rightBtnType3 = new RightBtnType("SELECT_EPISODE", 2, 3);
        SELECT_EPISODE = rightBtnType3;
        RightBtnType rightBtnType4 = new RightBtnType("WATCH_MAIN", 3, 3);
        WATCH_MAIN = rightBtnType4;
        RightBtnType[] rightBtnTypeArr = {rightBtnType, rightBtnType2, rightBtnType3, rightBtnType4};
        $VALUES = rightBtnTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(rightBtnTypeArr);
    }

    public static RightBtnType valueOf(String str) {
        return (RightBtnType) Enum.valueOf(RightBtnType.class, str);
    }

    public RightBtnType(String str, int i, int i2) {
        this.rightType = i2;
    }
}
