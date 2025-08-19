package com.bytedance.android.shopping.widget.rittag;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class RitTagPart {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RitTagPart[] $VALUES;
    public static final RitTagPart END;
    public static final RitTagPart NORMAL;
    public static final RitTagPart START;

    public static EnumEntries<RitTagPart> getEntries() {
        return $ENTRIES;
    }

    public static RitTagPart[] values() {
        return (RitTagPart[]) $VALUES.clone();
    }

    static {
        RitTagPart ritTagPart = new RitTagPart("START", 0);
        START = ritTagPart;
        RitTagPart ritTagPart2 = new RitTagPart("NORMAL", 1);
        NORMAL = ritTagPart2;
        RitTagPart ritTagPart3 = new RitTagPart("END", 2);
        END = ritTagPart3;
        RitTagPart[] ritTagPartArr = {ritTagPart, ritTagPart2, ritTagPart3};
        $VALUES = ritTagPartArr;
        $ENTRIES = EnumEntriesKt.enumEntries(ritTagPartArr);
    }

    public static RitTagPart valueOf(String str) {
        return (RitTagPart) Enum.valueOf(RitTagPart.class, str);
    }

    public RitTagPart(String str, int i) {
    }
}
