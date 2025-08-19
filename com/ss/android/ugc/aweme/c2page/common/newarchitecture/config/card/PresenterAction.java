package com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.card;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PresenterAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PresenterAction[] $VALUES;
    public static final PresenterAction ADD;
    public static final PresenterAction REPLACE;

    public static EnumEntries<PresenterAction> getEntries() {
        return $ENTRIES;
    }

    public static PresenterAction[] values() {
        return (PresenterAction[]) $VALUES.clone();
    }

    static {
        PresenterAction presenterAction = new PresenterAction("ADD", 0);
        ADD = presenterAction;
        PresenterAction presenterAction2 = new PresenterAction("REPLACE", 1);
        REPLACE = presenterAction2;
        PresenterAction[] presenterActionArr = {presenterAction, presenterAction2};
        $VALUES = presenterActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(presenterActionArr);
    }

    public static PresenterAction valueOf(String str) {
        return (PresenterAction) Enum.valueOf(PresenterAction.class, str);
    }

    public PresenterAction(String str, int i) {
    }
}
