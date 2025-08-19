package com.bytedance.ies.ugc.aweme.learning.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class FlowType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FlowType[] $VALUES;
    public static final FlowType EXTERNAL;
    public static final FlowType INTERNAL;
    public final int type;

    public static EnumEntries<FlowType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static FlowType[] values() {
        return (FlowType[]) $VALUES.clone();
    }

    static {
        FlowType flowType = new FlowType("INTERNAL", 0, 0);
        INTERNAL = flowType;
        FlowType flowType2 = new FlowType("EXTERNAL", 1, 1);
        EXTERNAL = flowType2;
        FlowType[] flowTypeArr = {flowType, flowType2};
        $VALUES = flowTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(flowTypeArr);
    }

    public static FlowType valueOf(String str) {
        return (FlowType) Enum.valueOf(FlowType.class, str);
    }

    public FlowType(String str, int i, int i2) {
        this.type = i2;
    }
}
