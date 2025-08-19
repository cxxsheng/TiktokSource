package com.bytedance.android.livesdk.room.state;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes23.dex */
public final class ContainerScrollLifecycle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ContainerScrollLifecycle[] $VALUES;
    public static final ContainerScrollLifecycle ON_PAGE_SCROLL_STATE_CHANGED;
    public static final ContainerScrollLifecycle ON_PAGE_SELECTED;

    public static EnumEntries<ContainerScrollLifecycle> getEntries() {
        return $ENTRIES;
    }

    public static ContainerScrollLifecycle[] values() {
        return (ContainerScrollLifecycle[]) $VALUES.clone();
    }

    static {
        ContainerScrollLifecycle containerScrollLifecycle = new ContainerScrollLifecycle("ON_PAGE_SCROLL_STATE_CHANGED", 0);
        ON_PAGE_SCROLL_STATE_CHANGED = containerScrollLifecycle;
        ContainerScrollLifecycle containerScrollLifecycle2 = new ContainerScrollLifecycle("ON_PAGE_SELECTED", 1);
        ON_PAGE_SELECTED = containerScrollLifecycle2;
        ContainerScrollLifecycle[] containerScrollLifecycleArr = {containerScrollLifecycle, containerScrollLifecycle2};
        $VALUES = containerScrollLifecycleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(containerScrollLifecycleArr);
    }

    public static ContainerScrollLifecycle valueOf(String str) {
        return (ContainerScrollLifecycle) Enum.valueOf(ContainerScrollLifecycle.class, str);
    }

    public ContainerScrollLifecycle(String str, int i) {
    }
}
