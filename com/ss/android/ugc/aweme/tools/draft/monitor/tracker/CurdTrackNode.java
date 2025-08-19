package com.ss.android.ugc.aweme.tools.draft.monitor.tracker;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class CurdTrackNode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CurdTrackNode[] $VALUES;
    public static final CurdTrackNode DELETE;
    public static final CurdTrackNode RESTORE;
    public static final CurdTrackNode SAVE;
    public static final CurdTrackNode UPDATE;
    public final String tag;

    public static EnumEntries<CurdTrackNode> getEntries() {
        return $ENTRIES;
    }

    public final String getTag() {
        return this.tag;
    }

    public static CurdTrackNode[] values() {
        return (CurdTrackNode[]) $VALUES.clone();
    }

    static {
        CurdTrackNode curdTrackNode = new CurdTrackNode("DELETE", 0, "delete");
        DELETE = curdTrackNode;
        CurdTrackNode curdTrackNode2 = new CurdTrackNode("SAVE", 1, "save");
        SAVE = curdTrackNode2;
        CurdTrackNode curdTrackNode3 = new CurdTrackNode("UPDATE", 2, "update");
        UPDATE = curdTrackNode3;
        CurdTrackNode curdTrackNode4 = new CurdTrackNode("RESTORE", 3, "restore");
        RESTORE = curdTrackNode4;
        CurdTrackNode[] curdTrackNodeArr = {curdTrackNode, curdTrackNode2, curdTrackNode3, curdTrackNode4};
        $VALUES = curdTrackNodeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(curdTrackNodeArr);
    }

    public static CurdTrackNode valueOf(String str) {
        return (CurdTrackNode) Enum.valueOf(CurdTrackNode.class, str);
    }

    public CurdTrackNode(String str, int i, String str2) {
        this.tag = str2;
    }
}
