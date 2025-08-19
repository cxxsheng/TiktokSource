package com.ss.android.ugc.aweme.helper;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class MiddlePageStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MiddlePageStatus[] $VALUES;
    public static final MiddlePageStatus APPEAR;
    public static final MiddlePageStatus COMPONENT_LOADED;
    public static final MiddlePageStatus CREATED;
    public static final MiddlePageStatus DESTROY;
    public static final MiddlePageStatus DISAPPEAR;
    public static final MiddlePageStatus MULTIPAGE_DISAPPEAR;
    public static final MiddlePageStatus RESUME;
    public static final MiddlePageStatus UNKNOWN;

    public static EnumEntries<MiddlePageStatus> getEntries() {
        return $ENTRIES;
    }

    public static MiddlePageStatus[] values() {
        return (MiddlePageStatus[]) $VALUES.clone();
    }

    static {
        MiddlePageStatus middlePageStatus = new MiddlePageStatus("UNKNOWN", 0);
        UNKNOWN = middlePageStatus;
        MiddlePageStatus middlePageStatus2 = new MiddlePageStatus("CREATED", 1);
        CREATED = middlePageStatus2;
        MiddlePageStatus middlePageStatus3 = new MiddlePageStatus("COMPONENT_LOADED", 2);
        COMPONENT_LOADED = middlePageStatus3;
        MiddlePageStatus middlePageStatus4 = new MiddlePageStatus("APPEAR", 3);
        APPEAR = middlePageStatus4;
        MiddlePageStatus middlePageStatus5 = new MiddlePageStatus("DISAPPEAR", 4);
        DISAPPEAR = middlePageStatus5;
        MiddlePageStatus middlePageStatus6 = new MiddlePageStatus("DESTROY", 5);
        DESTROY = middlePageStatus6;
        MiddlePageStatus middlePageStatus7 = new MiddlePageStatus("RESUME", 6);
        RESUME = middlePageStatus7;
        MiddlePageStatus middlePageStatus8 = new MiddlePageStatus("MULTIPAGE_DISAPPEAR", 7);
        MULTIPAGE_DISAPPEAR = middlePageStatus8;
        MiddlePageStatus[] middlePageStatusArr = {middlePageStatus, middlePageStatus2, middlePageStatus3, middlePageStatus4, middlePageStatus5, middlePageStatus6, middlePageStatus7, middlePageStatus8};
        $VALUES = middlePageStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(middlePageStatusArr);
    }

    public static MiddlePageStatus valueOf(String str) {
        return (MiddlePageStatus) Enum.valueOf(MiddlePageStatus.class, str);
    }

    public MiddlePageStatus(String str, int i) {
    }
}
