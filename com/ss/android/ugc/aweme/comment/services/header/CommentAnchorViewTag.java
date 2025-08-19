package com.ss.android.ugc.aweme.comment.services.header;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class CommentAnchorViewTag {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CommentAnchorViewTag[] $VALUES;
    public static final CommentAnchorViewTag DESC;
    public static final CommentAnchorViewTag FUNC_DESC;
    public static final CommentAnchorViewTag ICON;
    public static final CommentAnchorViewTag ROOT_VIEW;
    public static final CommentAnchorViewTag SUB_DESC;
    public static final CommentAnchorViewTag SUFFIX;
    public static final CommentAnchorViewTag TITLE;
    public final int viewTag;

    public static EnumEntries<CommentAnchorViewTag> getEntries() {
        return $ENTRIES;
    }

    public final int getViewTag() {
        return this.viewTag;
    }

    public static CommentAnchorViewTag[] values() {
        return (CommentAnchorViewTag[]) $VALUES.clone();
    }

    static {
        CommentAnchorViewTag commentAnchorViewTag = new CommentAnchorViewTag("ROOT_VIEW", 0, 0);
        ROOT_VIEW = commentAnchorViewTag;
        CommentAnchorViewTag commentAnchorViewTag2 = new CommentAnchorViewTag("ICON", 1, 1);
        ICON = commentAnchorViewTag2;
        CommentAnchorViewTag commentAnchorViewTag3 = new CommentAnchorViewTag("TITLE", 2, 2);
        TITLE = commentAnchorViewTag3;
        CommentAnchorViewTag commentAnchorViewTag4 = new CommentAnchorViewTag("DESC", 3, 3);
        DESC = commentAnchorViewTag4;
        CommentAnchorViewTag commentAnchorViewTag5 = new CommentAnchorViewTag("SUFFIX", 4, 4);
        SUFFIX = commentAnchorViewTag5;
        CommentAnchorViewTag commentAnchorViewTag6 = new CommentAnchorViewTag("SUB_DESC", 5, 5);
        SUB_DESC = commentAnchorViewTag6;
        CommentAnchorViewTag commentAnchorViewTag7 = new CommentAnchorViewTag("FUNC_DESC", 6, 6);
        FUNC_DESC = commentAnchorViewTag7;
        CommentAnchorViewTag[] commentAnchorViewTagArr = {commentAnchorViewTag, commentAnchorViewTag2, commentAnchorViewTag3, commentAnchorViewTag4, commentAnchorViewTag5, commentAnchorViewTag6, commentAnchorViewTag7};
        $VALUES = commentAnchorViewTagArr;
        $ENTRIES = EnumEntriesKt.enumEntries(commentAnchorViewTagArr);
    }

    public static CommentAnchorViewTag valueOf(String str) {
        return (CommentAnchorViewTag) Enum.valueOf(CommentAnchorViewTag.class, str);
    }

    public CommentAnchorViewTag(String str, int i, int i2) {
        this.viewTag = i2;
    }
}
