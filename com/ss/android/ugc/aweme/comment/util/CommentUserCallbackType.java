package com.ss.android.ugc.aweme.comment.util;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class CommentUserCallbackType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CommentUserCallbackType[] $VALUES;
    public static final CommentUserCallbackType AVATAR_SELF;
    public static final CommentUserCallbackType FOLLOWER_STATUS;
    public static final CommentUserCallbackType FOLLOW_STATUS;
    public static final CommentUserCallbackType NICK_NAME_SELF;
    public static final CommentUserCallbackType REMARK_NAME;
    public static final CommentUserCallbackType USER_BLOCK;

    public static EnumEntries<CommentUserCallbackType> getEntries() {
        return $ENTRIES;
    }

    public static CommentUserCallbackType[] values() {
        return (CommentUserCallbackType[]) $VALUES.clone();
    }

    static {
        CommentUserCallbackType commentUserCallbackType = new CommentUserCallbackType("FOLLOW_STATUS", 0);
        FOLLOW_STATUS = commentUserCallbackType;
        CommentUserCallbackType commentUserCallbackType2 = new CommentUserCallbackType("FOLLOWER_STATUS", 1);
        FOLLOWER_STATUS = commentUserCallbackType2;
        CommentUserCallbackType commentUserCallbackType3 = new CommentUserCallbackType("REMARK_NAME", 2);
        REMARK_NAME = commentUserCallbackType3;
        CommentUserCallbackType commentUserCallbackType4 = new CommentUserCallbackType("USER_BLOCK", 3);
        USER_BLOCK = commentUserCallbackType4;
        CommentUserCallbackType commentUserCallbackType5 = new CommentUserCallbackType("AVATAR_SELF", 4);
        AVATAR_SELF = commentUserCallbackType5;
        CommentUserCallbackType commentUserCallbackType6 = new CommentUserCallbackType("NICK_NAME_SELF", 5);
        NICK_NAME_SELF = commentUserCallbackType6;
        CommentUserCallbackType[] commentUserCallbackTypeArr = {commentUserCallbackType, commentUserCallbackType2, commentUserCallbackType3, commentUserCallbackType4, commentUserCallbackType5, commentUserCallbackType6};
        $VALUES = commentUserCallbackTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(commentUserCallbackTypeArr);
    }

    public static CommentUserCallbackType valueOf(String str) {
        return (CommentUserCallbackType) Enum.valueOf(CommentUserCallbackType.class, str);
    }

    public CommentUserCallbackType(String str, int i) {
    }
}
