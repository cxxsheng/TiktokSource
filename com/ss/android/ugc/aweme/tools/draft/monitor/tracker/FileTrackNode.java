package com.ss.android.ugc.aweme.tools.draft.monitor.tracker;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class FileTrackNode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FileTrackNode[] $VALUES;
    public static final FileTrackNode CLEAN;
    public static final FileTrackNode SAVE_LOCAL;
    public final String tag;

    public static EnumEntries<FileTrackNode> getEntries() {
        return $ENTRIES;
    }

    public final String getTag() {
        return this.tag;
    }

    public static FileTrackNode[] values() {
        return (FileTrackNode[]) $VALUES.clone();
    }

    static {
        FileTrackNode fileTrackNode = new FileTrackNode("CLEAN", 0, "clean");
        CLEAN = fileTrackNode;
        FileTrackNode fileTrackNode2 = new FileTrackNode("SAVE_LOCAL", 1, "save_local");
        SAVE_LOCAL = fileTrackNode2;
        FileTrackNode[] fileTrackNodeArr = {fileTrackNode, fileTrackNode2};
        $VALUES = fileTrackNodeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(fileTrackNodeArr);
    }

    public static FileTrackNode valueOf(String str) {
        return (FileTrackNode) Enum.valueOf(FileTrackNode.class, str);
    }

    public FileTrackNode(String str, int i, String str2) {
        this.tag = str2;
    }
}
