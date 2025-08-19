package com.bytedance.android.shopping.store.tabkit.bridge;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class TabKitLifecycle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TabKitLifecycle[] $VALUES;
    public static final TabKitLifecycle TTI_READY;
    public final String type = "tti_ready";

    public static EnumEntries<TabKitLifecycle> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static TabKitLifecycle[] values() {
        return (TabKitLifecycle[]) $VALUES.clone();
    }

    static {
        TabKitLifecycle tabKitLifecycle = new TabKitLifecycle();
        TTI_READY = tabKitLifecycle;
        TabKitLifecycle[] tabKitLifecycleArr = {tabKitLifecycle};
        $VALUES = tabKitLifecycleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tabKitLifecycleArr);
    }

    public static TabKitLifecycle valueOf(String str) {
        return (TabKitLifecycle) Enum.valueOf(TabKitLifecycle.class, str);
    }
}
