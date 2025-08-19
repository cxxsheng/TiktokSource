package com.bytedance.locallife.aweme.groupon.container.impl.components;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class ComponentPriority {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ComponentPriority[] $VALUES;
    public static final ComponentPriority PriorityActivityBg;
    public static final ComponentPriority PriorityAtomicTask;
    public static final ComponentPriority PriorityDiamond;
    public static final ComponentPriority PriorityFeed;
    public static final ComponentPriority PriorityHigh;
    public static final ComponentPriority PriorityLow;
    public static final ComponentPriority PriorityNormal;
    public static final ComponentPriority PrioritySearch;
    public static final ComponentPriority PriorityTopBarForLegou;
    public final int priority;

    public static EnumEntries<ComponentPriority> getEntries() {
        return $ENTRIES;
    }

    public final int getPriority() {
        return this.priority;
    }

    public static ComponentPriority[] values() {
        return (ComponentPriority[]) $VALUES.clone();
    }

    static {
        ComponentPriority componentPriority = new ComponentPriority("PriorityHigh", 0, 0);
        PriorityHigh = componentPriority;
        ComponentPriority componentPriority2 = new ComponentPriority("PriorityAtomicTask", 1, 1);
        PriorityAtomicTask = componentPriority2;
        ComponentPriority componentPriority3 = new ComponentPriority("PrioritySearch", 2, 2);
        PrioritySearch = componentPriority3;
        ComponentPriority componentPriority4 = new ComponentPriority("PriorityTopBarForLegou", 3, 2);
        PriorityTopBarForLegou = componentPriority4;
        ComponentPriority componentPriority5 = new ComponentPriority("PriorityActivityBg", 4, 3);
        PriorityActivityBg = componentPriority5;
        ComponentPriority componentPriority6 = new ComponentPriority("PriorityDiamond", 5, 4);
        PriorityDiamond = componentPriority6;
        ComponentPriority componentPriority7 = new ComponentPriority("PriorityFeed", 6, 5);
        PriorityFeed = componentPriority7;
        ComponentPriority componentPriority8 = new ComponentPriority("PriorityNormal", 7, 100);
        PriorityNormal = componentPriority8;
        ComponentPriority componentPriority9 = new ComponentPriority("PriorityLow", 8, CameraPositionSearchWaitTime.DEFAULT);
        PriorityLow = componentPriority9;
        ComponentPriority[] componentPriorityArr = {componentPriority, componentPriority2, componentPriority3, componentPriority4, componentPriority5, componentPriority6, componentPriority7, componentPriority8, componentPriority9};
        $VALUES = componentPriorityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(componentPriorityArr);
    }

    public static ComponentPriority valueOf(String str) {
        return (ComponentPriority) Enum.valueOf(ComponentPriority.class, str);
    }

    public ComponentPriority(String str, int i, int i2) {
        this.priority = i2;
    }
}
