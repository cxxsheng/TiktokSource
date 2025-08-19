package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.pad.managers;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PadUISizeChangeFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PadUISizeChangeFrom[] $VALUES;
    public static final PadUISizeChangeFrom ROOT_CREATED;
    public static final PadUISizeChangeFrom VIEW_CREATED;

    public static EnumEntries<PadUISizeChangeFrom> getEntries() {
        return $ENTRIES;
    }

    public static PadUISizeChangeFrom[] values() {
        return (PadUISizeChangeFrom[]) $VALUES.clone();
    }

    static {
        PadUISizeChangeFrom padUISizeChangeFrom = new PadUISizeChangeFrom("VIEW_CREATED", 0);
        VIEW_CREATED = padUISizeChangeFrom;
        PadUISizeChangeFrom padUISizeChangeFrom2 = new PadUISizeChangeFrom("ROOT_CREATED", 1);
        ROOT_CREATED = padUISizeChangeFrom2;
        PadUISizeChangeFrom[] padUISizeChangeFromArr = {padUISizeChangeFrom, padUISizeChangeFrom2};
        $VALUES = padUISizeChangeFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(padUISizeChangeFromArr);
    }

    public static PadUISizeChangeFrom valueOf(String str) {
        return (PadUISizeChangeFrom) Enum.valueOf(PadUISizeChangeFrom.class, str);
    }

    public PadUISizeChangeFrom(String str, int i) {
    }
}
