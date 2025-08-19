package com.ss.android.ugc.aweme.feed.danmaku.model;

import X.C0XA2;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class DanmakuPriorityType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DanmakuPriorityType[] $VALUES;
    public static final DanmakuPriorityType Ad;
    public static final DanmakuPriorityType Author;
    public static final DanmakuPriorityType Bottom;
    public static final DanmakuPriorityType Comment;
    public static final DanmakuPriorityType Commercial;
    public static final C0XA2 Companion;
    public static final DanmakuPriorityType Count;
    public static final DanmakuPriorityType Normal;
    public static final DanmakuPriorityType Official;
    public static final DanmakuPriorityType Self;
    public final int value;

    public static EnumEntries<DanmakuPriorityType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public final boolean getDisableTouch() {
        return getUnShield();
    }

    public final boolean getNeedFailureLogo() {
        if (this == Official) {
            return true;
        }
        return false;
    }

    public final boolean getNeedMobImpress() {
        if (this != Count) {
            return true;
        }
        return false;
    }

    public final boolean getOfficialStyle() {
        return getUnShield();
    }

    public static DanmakuPriorityType[] values() {
        return (DanmakuPriorityType[]) $VALUES.clone();
    }

    public final boolean getUnShield() {
        if (this != Official && this != Commercial && this != Count) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0XA2] */
    static {
        DanmakuPriorityType danmakuPriorityType = new DanmakuPriorityType("Bottom", 0, -1);
        Bottom = danmakuPriorityType;
        DanmakuPriorityType danmakuPriorityType2 = new DanmakuPriorityType("Normal", 1, 0);
        Normal = danmakuPriorityType2;
        DanmakuPriorityType danmakuPriorityType3 = new DanmakuPriorityType("Self", 2, 1);
        Self = danmakuPriorityType3;
        DanmakuPriorityType danmakuPriorityType4 = new DanmakuPriorityType("Official", 3, 2);
        Official = danmakuPriorityType4;
        DanmakuPriorityType danmakuPriorityType5 = new DanmakuPriorityType("Comment", 4, 3);
        Comment = danmakuPriorityType5;
        DanmakuPriorityType danmakuPriorityType6 = new DanmakuPriorityType("Commercial", 5, 4);
        Commercial = danmakuPriorityType6;
        DanmakuPriorityType danmakuPriorityType7 = new DanmakuPriorityType("Count", 6, 5);
        Count = danmakuPriorityType7;
        DanmakuPriorityType danmakuPriorityType8 = new DanmakuPriorityType("Author", 7, 6);
        Author = danmakuPriorityType8;
        DanmakuPriorityType danmakuPriorityType9 = new DanmakuPriorityType("Ad", 8, 7);
        Ad = danmakuPriorityType9;
        DanmakuPriorityType[] danmakuPriorityTypeArr = {danmakuPriorityType, danmakuPriorityType2, danmakuPriorityType3, danmakuPriorityType4, danmakuPriorityType5, danmakuPriorityType6, danmakuPriorityType7, danmakuPriorityType8, danmakuPriorityType9};
        $VALUES = danmakuPriorityTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(danmakuPriorityTypeArr);
        Companion = new Object() { // from class: X.0XA2
        };
    }

    public static DanmakuPriorityType valueOf(String str) {
        return (DanmakuPriorityType) Enum.valueOf(DanmakuPriorityType.class, str);
    }

    public DanmakuPriorityType(String str, int i, int i2) {
        this.value = i2;
    }
}
