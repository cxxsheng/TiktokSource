package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PageSwitchAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PageSwitchAction[] $VALUES;
    public static final PageSwitchAction BACK;
    public static final PageSwitchAction OPEN;

    public static EnumEntries<PageSwitchAction> getEntries() {
        return $ENTRIES;
    }

    public static PageSwitchAction[] values() {
        return (PageSwitchAction[]) $VALUES.clone();
    }

    static {
        PageSwitchAction pageSwitchAction = new PageSwitchAction("OPEN", 0);
        OPEN = pageSwitchAction;
        PageSwitchAction pageSwitchAction2 = new PageSwitchAction("BACK", 1);
        BACK = pageSwitchAction2;
        PageSwitchAction[] pageSwitchActionArr = {pageSwitchAction, pageSwitchAction2};
        $VALUES = pageSwitchActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pageSwitchActionArr);
    }

    public static PageSwitchAction valueOf(String str) {
        return (PageSwitchAction) Enum.valueOf(PageSwitchAction.class, str);
    }

    public PageSwitchAction(String str, int i) {
    }
}
