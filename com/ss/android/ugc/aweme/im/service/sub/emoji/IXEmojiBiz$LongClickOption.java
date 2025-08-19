package com.ss.android.ugc.aweme.im.service.sub.emoji;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class IXEmojiBiz$LongClickOption {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IXEmojiBiz$LongClickOption[] $VALUES;
    public static final IXEmojiBiz$LongClickOption COLLECT;
    public static final IXEmojiBiz$LongClickOption FORWAD;

    public static EnumEntries<IXEmojiBiz$LongClickOption> getEntries() {
        return $ENTRIES;
    }

    public static IXEmojiBiz$LongClickOption[] values() {
        return (IXEmojiBiz$LongClickOption[]) $VALUES.clone();
    }

    static {
        IXEmojiBiz$LongClickOption iXEmojiBiz$LongClickOption = new IXEmojiBiz$LongClickOption("COLLECT", 0);
        COLLECT = iXEmojiBiz$LongClickOption;
        IXEmojiBiz$LongClickOption iXEmojiBiz$LongClickOption2 = new IXEmojiBiz$LongClickOption("FORWAD", 1);
        FORWAD = iXEmojiBiz$LongClickOption2;
        IXEmojiBiz$LongClickOption[] iXEmojiBiz$LongClickOptionArr = {iXEmojiBiz$LongClickOption, iXEmojiBiz$LongClickOption2};
        $VALUES = iXEmojiBiz$LongClickOptionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iXEmojiBiz$LongClickOptionArr);
    }

    public static IXEmojiBiz$LongClickOption valueOf(String str) {
        return (IXEmojiBiz$LongClickOption) Enum.valueOf(IXEmojiBiz$LongClickOption.class, str);
    }

    public IXEmojiBiz$LongClickOption(String str, int i) {
    }
}
