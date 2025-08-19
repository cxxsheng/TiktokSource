package com.ss.android.ugc.aweme.videoquality.watch;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class MultiToOneReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MultiToOneReason[] $VALUES;
    public static final MultiToOneReason STICK_POINT;
    public static final MultiToOneReason TEMPLATE;

    public static EnumEntries<MultiToOneReason> getEntries() {
        return $ENTRIES;
    }

    public static MultiToOneReason[] values() {
        return (MultiToOneReason[]) $VALUES.clone();
    }

    static {
        MultiToOneReason multiToOneReason = new MultiToOneReason("TEMPLATE", 0);
        TEMPLATE = multiToOneReason;
        MultiToOneReason multiToOneReason2 = new MultiToOneReason("STICK_POINT", 1);
        STICK_POINT = multiToOneReason2;
        MultiToOneReason[] multiToOneReasonArr = {multiToOneReason, multiToOneReason2};
        $VALUES = multiToOneReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(multiToOneReasonArr);
    }

    public static MultiToOneReason valueOf(String str) {
        return (MultiToOneReason) Enum.valueOf(MultiToOneReason.class, str);
    }

    public MultiToOneReason(String str, int i) {
    }
}
