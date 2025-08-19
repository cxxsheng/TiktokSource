package com.ss.android.ugc.aweme.im.business.chat.msgcell.preload;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ActionMultiThreadMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ActionMultiThreadMode[] $VALUES;
    public static final ActionMultiThreadMode DISABLE;
    public static final ActionMultiThreadMode MULTI;

    public static EnumEntries<ActionMultiThreadMode> getEntries() {
        return $ENTRIES;
    }

    public static ActionMultiThreadMode[] values() {
        return (ActionMultiThreadMode[]) $VALUES.clone();
    }

    static {
        ActionMultiThreadMode actionMultiThreadMode = new ActionMultiThreadMode("MULTI", 0);
        MULTI = actionMultiThreadMode;
        ActionMultiThreadMode actionMultiThreadMode2 = new ActionMultiThreadMode("DISABLE", 1);
        DISABLE = actionMultiThreadMode2;
        ActionMultiThreadMode[] actionMultiThreadModeArr = {actionMultiThreadMode, actionMultiThreadMode2};
        $VALUES = actionMultiThreadModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(actionMultiThreadModeArr);
    }

    public static ActionMultiThreadMode valueOf(String str) {
        return (ActionMultiThreadMode) Enum.valueOf(ActionMultiThreadMode.class, str);
    }

    public ActionMultiThreadMode(String str, int i) {
    }
}
