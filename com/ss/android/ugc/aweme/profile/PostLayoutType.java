package com.ss.android.ugc.aweme.profile;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes44.dex */
public final class PostLayoutType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PostLayoutType[] $VALUES;
    public static final PostLayoutType single;
    public static final PostLayoutType triplex;
    public static final PostLayoutType waterfall;
    public final int value;

    public static EnumEntries<PostLayoutType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static PostLayoutType[] values() {
        return (PostLayoutType[]) $VALUES.clone();
    }

    static {
        PostLayoutType postLayoutType = new PostLayoutType("triplex", 0, 3);
        triplex = postLayoutType;
        PostLayoutType postLayoutType2 = new PostLayoutType("waterfall", 1, 2);
        waterfall = postLayoutType2;
        PostLayoutType postLayoutType3 = new PostLayoutType("single", 2, 1);
        single = postLayoutType3;
        PostLayoutType[] postLayoutTypeArr = {postLayoutType, postLayoutType2, postLayoutType3};
        $VALUES = postLayoutTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(postLayoutTypeArr);
    }

    public static PostLayoutType valueOf(String str) {
        return (PostLayoutType) Enum.valueOf(PostLayoutType.class, str);
    }

    public PostLayoutType(String str, int i, int i2) {
        this.value = i2;
    }
}
