package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class MarkTaskStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MarkTaskStatus[] $VALUES;
    public static final MarkTaskStatus COMPLETE;
    public static final MarkTaskStatus DISCARD;
    public static final MarkTaskStatus ERROR;
    public static final MarkTaskStatus HAS_COMPLETED;
    public static final MarkTaskStatus PROGRESS;

    public static EnumEntries<MarkTaskStatus> getEntries() {
        return $ENTRIES;
    }

    public static MarkTaskStatus[] values() {
        return (MarkTaskStatus[]) $VALUES.clone();
    }

    static {
        MarkTaskStatus markTaskStatus = new MarkTaskStatus("PROGRESS", 0);
        PROGRESS = markTaskStatus;
        MarkTaskStatus markTaskStatus2 = new MarkTaskStatus("HAS_COMPLETED", 1);
        HAS_COMPLETED = markTaskStatus2;
        MarkTaskStatus markTaskStatus3 = new MarkTaskStatus("COMPLETE", 2);
        COMPLETE = markTaskStatus3;
        MarkTaskStatus markTaskStatus4 = new MarkTaskStatus("DISCARD", 3);
        DISCARD = markTaskStatus4;
        MarkTaskStatus markTaskStatus5 = new MarkTaskStatus("ERROR", 4);
        ERROR = markTaskStatus5;
        MarkTaskStatus[] markTaskStatusArr = {markTaskStatus, markTaskStatus2, markTaskStatus3, markTaskStatus4, markTaskStatus5};
        $VALUES = markTaskStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(markTaskStatusArr);
    }

    public static MarkTaskStatus valueOf(String str) {
        return (MarkTaskStatus) Enum.valueOf(MarkTaskStatus.class, str);
    }

    public MarkTaskStatus(String str, int i) {
    }
}
