package com.ss.android.ugc.aweme.shortvideo.upload;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class PublishType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PublishType[] $VALUES;
    public static final PublishType DirectRecord;
    public static final PublishType Draft;

    public static EnumEntries<PublishType> getEntries() {
        return $ENTRIES;
    }

    public static PublishType[] values() {
        return (PublishType[]) $VALUES.clone();
    }

    static {
        PublishType publishType = new PublishType("DirectRecord", 0);
        DirectRecord = publishType;
        PublishType publishType2 = new PublishType("Draft", 1);
        Draft = publishType2;
        PublishType[] publishTypeArr = {publishType, publishType2};
        $VALUES = publishTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(publishTypeArr);
    }

    public static PublishType valueOf(String str) {
        return (PublishType) Enum.valueOf(PublishType.class, str);
    }

    public PublishType(String str, int i) {
    }
}
