package com.ss.android.ugc.aweme.comment.input;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class ContentModelTAG {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ContentModelTAG[] $VALUES;
    public static final ContentModelTAG DEFAULT;

    public static EnumEntries<ContentModelTAG> getEntries() {
        return $ENTRIES;
    }

    public static ContentModelTAG[] values() {
        return (ContentModelTAG[]) $VALUES.clone();
    }

    static {
        ContentModelTAG contentModelTAG = new ContentModelTAG();
        DEFAULT = contentModelTAG;
        ContentModelTAG[] contentModelTAGArr = {contentModelTAG};
        $VALUES = contentModelTAGArr;
        $ENTRIES = EnumEntriesKt.enumEntries(contentModelTAGArr);
    }

    public static ContentModelTAG valueOf(String str) {
        return (ContentModelTAG) Enum.valueOf(ContentModelTAG.class, str);
    }
}
