package com.ss.android.ugc.aweme.shortvideo.util;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class PublishPageCurrentType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PublishPageCurrentType[] $VALUES;
    public static final PublishPageCurrentType FROM_CREATOR_WEEKLY;
    public static final PublishPageCurrentType FROM_DRAFT;
    public static final PublishPageCurrentType FROM_DRAFT_OTHER;
    public static final PublishPageCurrentType FROM_NORMAL;
    public static final PublishPageCurrentType FROM_SHARE_LINK;

    public static EnumEntries<PublishPageCurrentType> getEntries() {
        return $ENTRIES;
    }

    public static PublishPageCurrentType[] values() {
        return (PublishPageCurrentType[]) $VALUES.clone();
    }

    static {
        PublishPageCurrentType publishPageCurrentType = new PublishPageCurrentType("FROM_NORMAL", 0);
        FROM_NORMAL = publishPageCurrentType;
        PublishPageCurrentType publishPageCurrentType2 = new PublishPageCurrentType("FROM_DRAFT", 1);
        FROM_DRAFT = publishPageCurrentType2;
        PublishPageCurrentType publishPageCurrentType3 = new PublishPageCurrentType("FROM_DRAFT_OTHER", 2);
        FROM_DRAFT_OTHER = publishPageCurrentType3;
        PublishPageCurrentType publishPageCurrentType4 = new PublishPageCurrentType("FROM_CREATOR_WEEKLY", 3);
        FROM_CREATOR_WEEKLY = publishPageCurrentType4;
        PublishPageCurrentType publishPageCurrentType5 = new PublishPageCurrentType("FROM_SHARE_LINK", 4);
        FROM_SHARE_LINK = publishPageCurrentType5;
        PublishPageCurrentType[] publishPageCurrentTypeArr = {publishPageCurrentType, publishPageCurrentType2, publishPageCurrentType3, publishPageCurrentType4, publishPageCurrentType5};
        $VALUES = publishPageCurrentTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(publishPageCurrentTypeArr);
    }

    public static PublishPageCurrentType valueOf(String str) {
        return (PublishPageCurrentType) Enum.valueOf(PublishPageCurrentType.class, str);
    }

    public PublishPageCurrentType(String str, int i) {
    }
}
