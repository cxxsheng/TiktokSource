package com.ss.android.ugc.aweme.shortvideo.infini;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class CreationDataBusinessType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CreationDataBusinessType[] $VALUES;
    public static final CreationDataBusinessType IMAGE_GROUP;
    public static final CreationDataBusinessType SINGLE_VIDEO;
    public static final CreationDataBusinessType SLIDES;

    public static EnumEntries<CreationDataBusinessType> getEntries() {
        return $ENTRIES;
    }

    public static CreationDataBusinessType[] values() {
        return (CreationDataBusinessType[]) $VALUES.clone();
    }

    static {
        CreationDataBusinessType creationDataBusinessType = new CreationDataBusinessType("SLIDES", 0);
        SLIDES = creationDataBusinessType;
        CreationDataBusinessType creationDataBusinessType2 = new CreationDataBusinessType("IMAGE_GROUP", 1);
        IMAGE_GROUP = creationDataBusinessType2;
        CreationDataBusinessType creationDataBusinessType3 = new CreationDataBusinessType("SINGLE_VIDEO", 2);
        SINGLE_VIDEO = creationDataBusinessType3;
        CreationDataBusinessType[] creationDataBusinessTypeArr = {creationDataBusinessType, creationDataBusinessType2, creationDataBusinessType3};
        $VALUES = creationDataBusinessTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(creationDataBusinessTypeArr);
    }

    public static CreationDataBusinessType valueOf(String str) {
        return (CreationDataBusinessType) Enum.valueOf(CreationDataBusinessType.class, str);
    }

    public CreationDataBusinessType(String str, int i) {
    }
}
