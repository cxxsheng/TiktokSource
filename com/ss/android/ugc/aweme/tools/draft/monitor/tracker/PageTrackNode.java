package com.ss.android.ugc.aweme.tools.draft.monitor.tracker;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class PageTrackNode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PageTrackNode[] $VALUES;
    public static final PageTrackNode BOX;
    public static final PageTrackNode EDIT;
    public static final PageTrackNode PUBLISH;
    public static final PageTrackNode SHOOT;
    public final String tag;

    public static EnumEntries<PageTrackNode> getEntries() {
        return $ENTRIES;
    }

    public final String getTag() {
        return this.tag;
    }

    public static PageTrackNode[] values() {
        return (PageTrackNode[]) $VALUES.clone();
    }

    static {
        PageTrackNode pageTrackNode = new PageTrackNode("BOX", 0, "box");
        BOX = pageTrackNode;
        PageTrackNode pageTrackNode2 = new PageTrackNode("EDIT", 1, "edit");
        EDIT = pageTrackNode2;
        PageTrackNode pageTrackNode3 = new PageTrackNode("SHOOT", 2, "shoot");
        SHOOT = pageTrackNode3;
        PageTrackNode pageTrackNode4 = new PageTrackNode("PUBLISH", 3, "publish");
        PUBLISH = pageTrackNode4;
        PageTrackNode[] pageTrackNodeArr = {pageTrackNode, pageTrackNode2, pageTrackNode3, pageTrackNode4};
        $VALUES = pageTrackNodeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pageTrackNodeArr);
    }

    public static PageTrackNode valueOf(String str) {
        return (PageTrackNode) Enum.valueOf(PageTrackNode.class, str);
    }

    public PageTrackNode(String str, int i, String str2) {
        this.tag = str2;
    }
}
