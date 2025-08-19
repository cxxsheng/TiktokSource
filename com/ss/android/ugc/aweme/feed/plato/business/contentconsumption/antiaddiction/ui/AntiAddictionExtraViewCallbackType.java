package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.antiaddiction.ui;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class AntiAddictionExtraViewCallbackType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AntiAddictionExtraViewCallbackType[] $VALUES;
    public static final AntiAddictionExtraViewCallbackType COUNTDOWN_FINISH;
    public static final AntiAddictionExtraViewCallbackType FEEDBACK;
    public static final AntiAddictionExtraViewCallbackType IGNORE;
    public static final AntiAddictionExtraViewCallbackType MANAGER;

    public static EnumEntries<AntiAddictionExtraViewCallbackType> getEntries() {
        return $ENTRIES;
    }

    public static AntiAddictionExtraViewCallbackType[] values() {
        return (AntiAddictionExtraViewCallbackType[]) $VALUES.clone();
    }

    static {
        AntiAddictionExtraViewCallbackType antiAddictionExtraViewCallbackType = new AntiAddictionExtraViewCallbackType("MANAGER", 0);
        MANAGER = antiAddictionExtraViewCallbackType;
        AntiAddictionExtraViewCallbackType antiAddictionExtraViewCallbackType2 = new AntiAddictionExtraViewCallbackType("IGNORE", 1);
        IGNORE = antiAddictionExtraViewCallbackType2;
        AntiAddictionExtraViewCallbackType antiAddictionExtraViewCallbackType3 = new AntiAddictionExtraViewCallbackType("FEEDBACK", 2);
        FEEDBACK = antiAddictionExtraViewCallbackType3;
        AntiAddictionExtraViewCallbackType antiAddictionExtraViewCallbackType4 = new AntiAddictionExtraViewCallbackType("COUNTDOWN_FINISH", 3);
        COUNTDOWN_FINISH = antiAddictionExtraViewCallbackType4;
        AntiAddictionExtraViewCallbackType[] antiAddictionExtraViewCallbackTypeArr = {antiAddictionExtraViewCallbackType, antiAddictionExtraViewCallbackType2, antiAddictionExtraViewCallbackType3, antiAddictionExtraViewCallbackType4};
        $VALUES = antiAddictionExtraViewCallbackTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(antiAddictionExtraViewCallbackTypeArr);
    }

    public static AntiAddictionExtraViewCallbackType valueOf(String str) {
        return (AntiAddictionExtraViewCallbackType) Enum.valueOf(AntiAddictionExtraViewCallbackType.class, str);
    }

    public AntiAddictionExtraViewCallbackType(String str, int i) {
    }
}
