package com.ss.android.ugc.aweme.tools.draft.monitor.tracker;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class DBTrackNode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DBTrackNode[] $VALUES;
    public static final DBTrackNode CORRUPTED;
    public static final DBTrackNode CREATED;
    public static final DBTrackNode DOWNGRADED;
    public static final DBTrackNode UPGRADED;
    public final String tag;

    public static EnumEntries<DBTrackNode> getEntries() {
        return $ENTRIES;
    }

    public final String getTag() {
        return this.tag;
    }

    public static DBTrackNode[] values() {
        return (DBTrackNode[]) $VALUES.clone();
    }

    static {
        DBTrackNode dBTrackNode = new DBTrackNode("CREATED", 0, "created");
        CREATED = dBTrackNode;
        DBTrackNode dBTrackNode2 = new DBTrackNode("CORRUPTED", 1, "corrupted");
        CORRUPTED = dBTrackNode2;
        DBTrackNode dBTrackNode3 = new DBTrackNode("UPGRADED", 2, "upgraded");
        UPGRADED = dBTrackNode3;
        DBTrackNode dBTrackNode4 = new DBTrackNode("DOWNGRADED", 3, "downgraded");
        DOWNGRADED = dBTrackNode4;
        DBTrackNode[] dBTrackNodeArr = {dBTrackNode, dBTrackNode2, dBTrackNode3, dBTrackNode4};
        $VALUES = dBTrackNodeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dBTrackNodeArr);
    }

    public static DBTrackNode valueOf(String str) {
        return (DBTrackNode) Enum.valueOf(DBTrackNode.class, str);
    }

    public DBTrackNode(String str, int i, String str2) {
        this.tag = str2;
    }
}
