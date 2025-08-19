package com.bytedance.android.xr.monitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class NodePriority {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NodePriority[] $VALUES;
    public static final NodePriority IMPORTANT;
    public static final NodePriority NECESSARY;
    public static final NodePriority REFERENCE;
    public final int value;

    public static EnumEntries<NodePriority> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static NodePriority[] values() {
        return (NodePriority[]) $VALUES.clone();
    }

    static {
        NodePriority nodePriority = new NodePriority("IMPORTANT", 0, 0);
        IMPORTANT = nodePriority;
        NodePriority nodePriority2 = new NodePriority("NECESSARY", 1, 1);
        NECESSARY = nodePriority2;
        NodePriority nodePriority3 = new NodePriority("REFERENCE", 2, 1);
        REFERENCE = nodePriority3;
        NodePriority[] nodePriorityArr = {nodePriority, nodePriority2, nodePriority3};
        $VALUES = nodePriorityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nodePriorityArr);
    }

    public static NodePriority valueOf(String str) {
        return (NodePriority) Enum.valueOf(NodePriority.class, str);
    }

    public NodePriority(String str, int i, int i2) {
        this.value = i2;
    }
}
