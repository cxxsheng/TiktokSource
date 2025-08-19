package com.ss.android.ugc.aweme.comment.ui.commentlist;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class CommentListStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CommentListStatus[] $VALUES;
    public static final CommentListStatus CLOSE_COMMENT;
    public static final CommentListStatus EMPTY;
    public static final CommentListStatus ERROR;
    public static final CommentListStatus FORBID_COMMENT;
    public static final CommentListStatus IDLE;
    public static final CommentListStatus LOADING;
    public static final CommentListStatus PUBLISH_GUIDE;
    public static final CommentListStatus RESET;

    public static EnumEntries<CommentListStatus> getEntries() {
        return $ENTRIES;
    }

    public static CommentListStatus[] values() {
        return (CommentListStatus[]) $VALUES.clone();
    }

    static {
        CommentListStatus commentListStatus = new CommentListStatus("IDLE", 0);
        IDLE = commentListStatus;
        CommentListStatus commentListStatus2 = new CommentListStatus("LOADING", 1);
        LOADING = commentListStatus2;
        CommentListStatus commentListStatus3 = new CommentListStatus("EMPTY", 2);
        EMPTY = commentListStatus3;
        CommentListStatus commentListStatus4 = new CommentListStatus("PUBLISH_GUIDE", 3);
        PUBLISH_GUIDE = commentListStatus4;
        CommentListStatus commentListStatus5 = new CommentListStatus("RESET", 4);
        RESET = commentListStatus5;
        CommentListStatus commentListStatus6 = new CommentListStatus("ERROR", 5);
        ERROR = commentListStatus6;
        CommentListStatus commentListStatus7 = new CommentListStatus("CLOSE_COMMENT", 6);
        CLOSE_COMMENT = commentListStatus7;
        CommentListStatus commentListStatus8 = new CommentListStatus("FORBID_COMMENT", 7);
        FORBID_COMMENT = commentListStatus8;
        CommentListStatus[] commentListStatusArr = {commentListStatus, commentListStatus2, commentListStatus3, commentListStatus4, commentListStatus5, commentListStatus6, commentListStatus7, commentListStatus8};
        $VALUES = commentListStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(commentListStatusArr);
    }

    public static CommentListStatus valueOf(String str) {
        return (CommentListStatus) Enum.valueOf(CommentListStatus.class, str);
    }

    public CommentListStatus(String str, int i) {
    }
}
