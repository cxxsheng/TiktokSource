package com.ss.android.ugc.aweme.services.composer;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class FlowDirection {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FlowDirection[] $VALUES;
    public static final FlowDirection BACK = new FlowDirection("BACK", 0);
    public static final FlowDirection NEXT = new FlowDirection("NEXT", 1);

    public static final /* synthetic */ FlowDirection[] $values() {
        return new FlowDirection[]{BACK, NEXT};
    }

    public static EnumEntries<FlowDirection> getEntries() {
        return $ENTRIES;
    }

    public static FlowDirection[] values() {
        return (FlowDirection[]) $VALUES.clone();
    }

    static {
        FlowDirection[] flowDirectionArr$values = $values();
        $VALUES = flowDirectionArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(flowDirectionArr$values);
    }

    public static FlowDirection valueOf(String str) {
        return (FlowDirection) Enum.valueOf(FlowDirection.class, str);
    }

    public FlowDirection(String str, int i) {
    }
}
