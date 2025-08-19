package com.bytedance.ies.ugc.aweme.dito.view;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes32.dex */
public final class ListEdge {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ListEdge[] $VALUES;
    public static final ListEdge Bottom;
    public static final ListEdge Top;
    public final String edge;

    public static EnumEntries<ListEdge> getEntries() {
        return $ENTRIES;
    }

    public final String getEdge() {
        return this.edge;
    }

    public static ListEdge[] values() {
        return (ListEdge[]) $VALUES.clone();
    }

    static {
        ListEdge listEdge = new ListEdge("Top", 0, "top");
        Top = listEdge;
        ListEdge listEdge2 = new ListEdge("Bottom", 1, "bottom");
        Bottom = listEdge2;
        ListEdge[] listEdgeArr = {listEdge, listEdge2};
        $VALUES = listEdgeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(listEdgeArr);
    }

    public static ListEdge valueOf(String str) {
        return (ListEdge) Enum.valueOf(ListEdge.class, str);
    }

    public ListEdge(String str, int i, String str2) {
        this.edge = str2;
    }
}
