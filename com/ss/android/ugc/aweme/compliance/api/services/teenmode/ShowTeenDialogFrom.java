package com.ss.android.ugc.aweme.compliance.api.services.teenmode;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes19.dex */
public final class ShowTeenDialogFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShowTeenDialogFrom[] $VALUES;
    public static final ShowTeenDialogFrom AppForegroundTrigger;
    public static final ShowTeenDialogFrom DetailFeedTrigger;
    public static final ShowTeenDialogFrom EnterHomeTrigger;
    public static final ShowTeenDialogFrom OTHERS;

    public static EnumEntries<ShowTeenDialogFrom> getEntries() {
        return $ENTRIES;
    }

    public static ShowTeenDialogFrom[] values() {
        return (ShowTeenDialogFrom[]) $VALUES.clone();
    }

    static {
        ShowTeenDialogFrom showTeenDialogFrom = new ShowTeenDialogFrom("EnterHomeTrigger", 0);
        EnterHomeTrigger = showTeenDialogFrom;
        ShowTeenDialogFrom showTeenDialogFrom2 = new ShowTeenDialogFrom("AppForegroundTrigger", 1);
        AppForegroundTrigger = showTeenDialogFrom2;
        ShowTeenDialogFrom showTeenDialogFrom3 = new ShowTeenDialogFrom("DetailFeedTrigger", 2);
        DetailFeedTrigger = showTeenDialogFrom3;
        ShowTeenDialogFrom showTeenDialogFrom4 = new ShowTeenDialogFrom("OTHERS", 3);
        OTHERS = showTeenDialogFrom4;
        ShowTeenDialogFrom[] showTeenDialogFromArr = {showTeenDialogFrom, showTeenDialogFrom2, showTeenDialogFrom3, showTeenDialogFrom4};
        $VALUES = showTeenDialogFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(showTeenDialogFromArr);
    }

    public static ShowTeenDialogFrom valueOf(String str) {
        return (ShowTeenDialogFrom) Enum.valueOf(ShowTeenDialogFrom.class, str);
    }

    public ShowTeenDialogFrom(String str, int i) {
    }
}
