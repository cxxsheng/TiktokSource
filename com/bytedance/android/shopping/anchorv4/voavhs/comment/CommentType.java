package com.bytedance.android.shopping.anchorv4.voavhs.comment;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class CommentType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CommentType[] $VALUES;
    public static final CommentType TYPE_BUYERS_SHOW;
    public static final CommentType TYPE_COMMENT_REGION;
    public static final CommentType TYPE_PRODUCT;
    public static final CommentType TYPE_SHOP;

    public static EnumEntries<CommentType> getEntries() {
        return $ENTRIES;
    }

    public static CommentType[] values() {
        return (CommentType[]) $VALUES.clone();
    }

    static {
        CommentType commentType = new CommentType("TYPE_SHOP", 0);
        TYPE_SHOP = commentType;
        CommentType commentType2 = new CommentType("TYPE_PRODUCT", 1);
        TYPE_PRODUCT = commentType2;
        CommentType commentType3 = new CommentType("TYPE_BUYERS_SHOW", 2);
        TYPE_BUYERS_SHOW = commentType3;
        CommentType commentType4 = new CommentType("TYPE_COMMENT_REGION", 3);
        TYPE_COMMENT_REGION = commentType4;
        CommentType[] commentTypeArr = {commentType, commentType2, commentType3, commentType4};
        $VALUES = commentTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(commentTypeArr);
    }

    public static CommentType valueOf(String str) {
        return (CommentType) Enum.valueOf(CommentType.class, str);
    }

    public CommentType(String str, int i) {
    }
}
