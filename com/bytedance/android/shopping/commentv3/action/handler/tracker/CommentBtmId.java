package com.bytedance.android.shopping.commentv3.action.handler.tracker;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes38.dex */
public final class CommentBtmId {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CommentBtmId[] $VALUES;
    public static final CommentBtmId FLOAT_MULTI_SWITCH;
    public static final CommentBtmId FLOAT_TO_TOP;
    public static final CommentBtmId SKU_PANEL;
    public static final CommentBtmId SKU_PANEL_CLOSE;
    public static final CommentBtmId SKU_PANEL_CONFIRM;
    public static final CommentBtmId SKU_PANEL_RESET;
    public final String id;

    public static EnumEntries<CommentBtmId> getEntries() {
        return $ENTRIES;
    }

    public final String getId() {
        return this.id;
    }

    public static CommentBtmId[] values() {
        return (CommentBtmId[]) $VALUES.clone();
    }

    static {
        CommentBtmId commentBtmId = new CommentBtmId("SKU_PANEL", 0, "c67220.d0");
        SKU_PANEL = commentBtmId;
        CommentBtmId commentBtmId2 = new CommentBtmId("SKU_PANEL_RESET", 1, "c67220.d95115");
        SKU_PANEL_RESET = commentBtmId2;
        CommentBtmId commentBtmId3 = new CommentBtmId("SKU_PANEL_CONFIRM", 2, "c67220.d10589");
        SKU_PANEL_CONFIRM = commentBtmId3;
        CommentBtmId commentBtmId4 = new CommentBtmId("SKU_PANEL_CLOSE", 3, "c67220.d88817");
        SKU_PANEL_CLOSE = commentBtmId4;
        CommentBtmId commentBtmId5 = new CommentBtmId("FLOAT_TO_TOP", 4, "c49811.d0");
        FLOAT_TO_TOP = commentBtmId5;
        CommentBtmId commentBtmId6 = new CommentBtmId("FLOAT_MULTI_SWITCH", 5, "c20822.d0");
        FLOAT_MULTI_SWITCH = commentBtmId6;
        CommentBtmId[] commentBtmIdArr = {commentBtmId, commentBtmId2, commentBtmId3, commentBtmId4, commentBtmId5, commentBtmId6};
        $VALUES = commentBtmIdArr;
        $ENTRIES = EnumEntriesKt.enumEntries(commentBtmIdArr);
    }

    public static CommentBtmId valueOf(String str) {
        return (CommentBtmId) Enum.valueOf(CommentBtmId.class, str);
    }

    public CommentBtmId(String str, int i, String str2) {
        this.id = str2;
    }
}
