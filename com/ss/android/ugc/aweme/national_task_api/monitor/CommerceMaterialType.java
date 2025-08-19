package com.ss.android.ugc.aweme.national_task_api.monitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes40.dex */
public final class CommerceMaterialType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CommerceMaterialType[] $VALUES;
    public static final CommerceMaterialType ANCHOR;
    public static final CommerceMaterialType CHALLENGE_NAME;
    public static final CommerceMaterialType MENTION_USER;
    public static final CommerceMaterialType MUSIC;
    public static final CommerceMaterialType NONE;
    public static final CommerceMaterialType STICKER_ID;
    public static final CommerceMaterialType TASK_INFO;
    public final String value;

    public static EnumEntries<CommerceMaterialType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static CommerceMaterialType[] values() {
        return (CommerceMaterialType[]) $VALUES.clone();
    }

    static {
        CommerceMaterialType commerceMaterialType = new CommerceMaterialType("NONE", 0, "none");
        NONE = commerceMaterialType;
        CommerceMaterialType commerceMaterialType2 = new CommerceMaterialType("TASK_INFO", 1, "task_info");
        TASK_INFO = commerceMaterialType2;
        CommerceMaterialType commerceMaterialType3 = new CommerceMaterialType("ANCHOR", 2, "anchor_info");
        ANCHOR = commerceMaterialType3;
        CommerceMaterialType commerceMaterialType4 = new CommerceMaterialType("MUSIC", 3, "music_info");
        MUSIC = commerceMaterialType4;
        CommerceMaterialType commerceMaterialType5 = new CommerceMaterialType("STICKER_ID", 4, "sticker_info");
        STICKER_ID = commerceMaterialType5;
        CommerceMaterialType commerceMaterialType6 = new CommerceMaterialType("MENTION_USER", 5, "user_info");
        MENTION_USER = commerceMaterialType6;
        CommerceMaterialType commerceMaterialType7 = new CommerceMaterialType("CHALLENGE_NAME", 6, "tag_info");
        CHALLENGE_NAME = commerceMaterialType7;
        CommerceMaterialType[] commerceMaterialTypeArr = {commerceMaterialType, commerceMaterialType2, commerceMaterialType3, commerceMaterialType4, commerceMaterialType5, commerceMaterialType6, commerceMaterialType7};
        $VALUES = commerceMaterialTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(commerceMaterialTypeArr);
    }

    public static CommerceMaterialType valueOf(String str) {
        return (CommerceMaterialType) Enum.valueOf(CommerceMaterialType.class, str);
    }

    public CommerceMaterialType(String str, int i, String str2) {
        this.value = str2;
    }
}
