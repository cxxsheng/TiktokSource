package com.bytedance.ies.ugc.aweme.dito.view;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes32.dex */
public final class NestedJudgmentEdge {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NestedJudgmentEdge[] $VALUES;
    public static final NestedJudgmentEdge Both;
    public static final NestedJudgmentEdge Bottom;
    public static final NestedJudgmentEdge Top;
    public final String edge;

    public static EnumEntries<NestedJudgmentEdge> getEntries() {
        return $ENTRIES;
    }

    public final String getEdge() {
        return this.edge;
    }

    public static NestedJudgmentEdge[] values() {
        return (NestedJudgmentEdge[]) $VALUES.clone();
    }

    static {
        NestedJudgmentEdge nestedJudgmentEdge = new NestedJudgmentEdge("Top", 0, "top");
        Top = nestedJudgmentEdge;
        NestedJudgmentEdge nestedJudgmentEdge2 = new NestedJudgmentEdge("Bottom", 1, "bottom");
        Bottom = nestedJudgmentEdge2;
        NestedJudgmentEdge nestedJudgmentEdge3 = new NestedJudgmentEdge("Both", 2, "both");
        Both = nestedJudgmentEdge3;
        NestedJudgmentEdge[] nestedJudgmentEdgeArr = {nestedJudgmentEdge, nestedJudgmentEdge2, nestedJudgmentEdge3};
        $VALUES = nestedJudgmentEdgeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nestedJudgmentEdgeArr);
    }

    public static NestedJudgmentEdge valueOf(String str) {
        return (NestedJudgmentEdge) Enum.valueOf(NestedJudgmentEdge.class, str);
    }

    public NestedJudgmentEdge(String str, int i, String str2) {
        this.edge = str2;
    }
}
