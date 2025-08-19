package com.bytedance.android.shopping.anchorv3.comment;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class PostSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PostSource[] $VALUES;
    public static final PostSource CLICK;
    public static final PostSource NOT_CLICK;

    public static EnumEntries<PostSource> getEntries() {
        return $ENTRIES;
    }

    public static PostSource[] values() {
        return (PostSource[]) $VALUES.clone();
    }

    static {
        PostSource postSource = new PostSource("CLICK", 0);
        CLICK = postSource;
        PostSource postSource2 = new PostSource("NOT_CLICK", 1);
        NOT_CLICK = postSource2;
        PostSource[] postSourceArr = {postSource, postSource2};
        $VALUES = postSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(postSourceArr);
    }

    public static PostSource valueOf(String str) {
        return (PostSource) Enum.valueOf(PostSource.class, str);
    }

    public PostSource(String str, int i) {
    }
}
