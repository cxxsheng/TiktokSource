package com.ss.android.ugc.aweme.familiar.sticker.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class PromotePublishType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PromotePublishType[] $VALUES;
    public static final PromotePublishType DEFAULT;
    public static final PromotePublishType MUSIC;
    public static final PromotePublishType PROPS;
    public static final PromotePublishType RECOMMEND_PROPS;
    public static final PromotePublishType VIDEO;
    public final int value;

    public static EnumEntries<PromotePublishType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static PromotePublishType[] values() {
        return (PromotePublishType[]) $VALUES.clone();
    }

    static {
        PromotePublishType promotePublishType = new PromotePublishType("DEFAULT", 0, -1);
        DEFAULT = promotePublishType;
        PromotePublishType promotePublishType2 = new PromotePublishType("PROPS", 1, 0);
        PROPS = promotePublishType2;
        PromotePublishType promotePublishType3 = new PromotePublishType("VIDEO", 2, 1);
        VIDEO = promotePublishType3;
        PromotePublishType promotePublishType4 = new PromotePublishType("MUSIC", 3, 2);
        MUSIC = promotePublishType4;
        PromotePublishType promotePublishType5 = new PromotePublishType("RECOMMEND_PROPS", 4, 3);
        RECOMMEND_PROPS = promotePublishType5;
        PromotePublishType[] promotePublishTypeArr = {promotePublishType, promotePublishType2, promotePublishType3, promotePublishType4, promotePublishType5};
        $VALUES = promotePublishTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(promotePublishTypeArr);
    }

    public static PromotePublishType valueOf(String str) {
        return (PromotePublishType) Enum.valueOf(PromotePublishType.class, str);
    }

    public PromotePublishType(String str, int i, int i2) {
        this.value = i2;
    }
}
