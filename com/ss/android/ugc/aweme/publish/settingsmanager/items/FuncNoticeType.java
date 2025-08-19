package com.ss.android.ugc.aweme.publish.settingsmanager.items;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class FuncNoticeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FuncNoticeType[] $VALUES;
    public static final FuncNoticeType PAYMENT;
    public final int priority = 0;

    public static EnumEntries<FuncNoticeType> getEntries() {
        return $ENTRIES;
    }

    public final int getPriority() {
        return this.priority;
    }

    public static FuncNoticeType[] values() {
        return (FuncNoticeType[]) $VALUES.clone();
    }

    static {
        FuncNoticeType funcNoticeType = new FuncNoticeType();
        PAYMENT = funcNoticeType;
        FuncNoticeType[] funcNoticeTypeArr = {funcNoticeType};
        $VALUES = funcNoticeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(funcNoticeTypeArr);
    }

    public static FuncNoticeType valueOf(String str) {
        return (FuncNoticeType) Enum.valueOf(FuncNoticeType.class, str);
    }
}
