package com.ss.android.ugc.aweme.shortvideo;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class PostTextCheckType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PostTextCheckType[] $VALUES;
    public static final PostTextCheckType TEXT_TYPE_OTHER;
    public static final PostTextCheckType TEXT_TYPE_TITLE;
    public final int value;

    public static EnumEntries<PostTextCheckType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static PostTextCheckType[] values() {
        return (PostTextCheckType[]) $VALUES.clone();
    }

    static {
        PostTextCheckType postTextCheckType = new PostTextCheckType("TEXT_TYPE_TITLE", 0, 1);
        TEXT_TYPE_TITLE = postTextCheckType;
        PostTextCheckType postTextCheckType2 = new PostTextCheckType("TEXT_TYPE_OTHER", 1, 2);
        TEXT_TYPE_OTHER = postTextCheckType2;
        PostTextCheckType[] postTextCheckTypeArr = {postTextCheckType, postTextCheckType2};
        $VALUES = postTextCheckTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(postTextCheckTypeArr);
    }

    public static PostTextCheckType valueOf(String str) {
        return (PostTextCheckType) Enum.valueOf(PostTextCheckType.class, str);
    }

    public PostTextCheckType(String str, int i, int i2) {
        this.value = i2;
    }
}
