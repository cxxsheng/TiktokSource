package com.ss.android.ugc.aweme.dsp.common.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class TabShowMethod {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TabShowMethod[] $VALUES;
    public static final TabShowMethod CLICK_TAB;
    public static final TabShowMethod CLICK_TO_DISCOVERY;
    public static final TabShowMethod SLIDE;

    public static EnumEntries<TabShowMethod> getEntries() {
        return $ENTRIES;
    }

    public static TabShowMethod[] values() {
        return (TabShowMethod[]) $VALUES.clone();
    }

    static {
        TabShowMethod tabShowMethod = new TabShowMethod("CLICK_TAB", 0);
        CLICK_TAB = tabShowMethod;
        TabShowMethod tabShowMethod2 = new TabShowMethod("SLIDE", 1);
        SLIDE = tabShowMethod2;
        TabShowMethod tabShowMethod3 = new TabShowMethod("CLICK_TO_DISCOVERY", 2);
        CLICK_TO_DISCOVERY = tabShowMethod3;
        TabShowMethod[] tabShowMethodArr = {tabShowMethod, tabShowMethod2, tabShowMethod3};
        $VALUES = tabShowMethodArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tabShowMethodArr);
    }

    public static TabShowMethod valueOf(String str) {
        return (TabShowMethod) Enum.valueOf(TabShowMethod.class, str);
    }

    public TabShowMethod(String str, int i) {
    }
}
