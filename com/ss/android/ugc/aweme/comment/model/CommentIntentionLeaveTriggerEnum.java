package com.ss.android.ugc.aweme.comment.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class CommentIntentionLeaveTriggerEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CommentIntentionLeaveTriggerEnum[] $VALUES;
    public static final CommentIntentionLeaveTriggerEnum UserClose;
    public static final CommentIntentionLeaveTriggerEnum UserIgnore;
    public final int value;

    public static EnumEntries<CommentIntentionLeaveTriggerEnum> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static CommentIntentionLeaveTriggerEnum[] values() {
        return (CommentIntentionLeaveTriggerEnum[]) $VALUES.clone();
    }

    static {
        CommentIntentionLeaveTriggerEnum commentIntentionLeaveTriggerEnum = new CommentIntentionLeaveTriggerEnum("UserClose", 0, 1);
        UserClose = commentIntentionLeaveTriggerEnum;
        CommentIntentionLeaveTriggerEnum commentIntentionLeaveTriggerEnum2 = new CommentIntentionLeaveTriggerEnum("UserIgnore", 1, 2);
        UserIgnore = commentIntentionLeaveTriggerEnum2;
        CommentIntentionLeaveTriggerEnum[] commentIntentionLeaveTriggerEnumArr = {commentIntentionLeaveTriggerEnum, commentIntentionLeaveTriggerEnum2};
        $VALUES = commentIntentionLeaveTriggerEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(commentIntentionLeaveTriggerEnumArr);
    }

    public static CommentIntentionLeaveTriggerEnum valueOf(String str) {
        return (CommentIntentionLeaveTriggerEnum) Enum.valueOf(CommentIntentionLeaveTriggerEnum.class, str);
    }

    public CommentIntentionLeaveTriggerEnum(String str, int i, int i2) {
        this.value = i2;
    }
}
