package com.ss.android.ugc.aweme.helper.ambient;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class PreLoadViewChangeStateAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PreLoadViewChangeStateAction[] $VALUES;
    public static final PreLoadViewChangeStateAction BIND;
    public static final PreLoadViewChangeStateAction PRELOAD;
    public static final PreLoadViewChangeStateAction RESET;

    public static EnumEntries<PreLoadViewChangeStateAction> getEntries() {
        return $ENTRIES;
    }

    public static PreLoadViewChangeStateAction[] values() {
        return (PreLoadViewChangeStateAction[]) $VALUES.clone();
    }

    static {
        PreLoadViewChangeStateAction preLoadViewChangeStateAction = new PreLoadViewChangeStateAction("PRELOAD", 0);
        PRELOAD = preLoadViewChangeStateAction;
        PreLoadViewChangeStateAction preLoadViewChangeStateAction2 = new PreLoadViewChangeStateAction("BIND", 1);
        BIND = preLoadViewChangeStateAction2;
        PreLoadViewChangeStateAction preLoadViewChangeStateAction3 = new PreLoadViewChangeStateAction("RESET", 2);
        RESET = preLoadViewChangeStateAction3;
        PreLoadViewChangeStateAction[] preLoadViewChangeStateActionArr = {preLoadViewChangeStateAction, preLoadViewChangeStateAction2, preLoadViewChangeStateAction3};
        $VALUES = preLoadViewChangeStateActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(preLoadViewChangeStateActionArr);
    }

    public static PreLoadViewChangeStateAction valueOf(String str) {
        return (PreLoadViewChangeStateAction) Enum.valueOf(PreLoadViewChangeStateAction.class, str);
    }

    public PreLoadViewChangeStateAction(String str, int i) {
    }
}
