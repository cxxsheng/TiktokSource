package com.ss.android.ugc.aweme.port.in.publish;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes23.dex */
public final class IMetadataCacheManager$MediaType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IMetadataCacheManager$MediaType[] $VALUES;
    public static final IMetadataCacheManager$MediaType IMAGE;
    public static final IMetadataCacheManager$MediaType LIVEPHOTO;
    public static final IMetadataCacheManager$MediaType UNKNOWN;
    public static final IMetadataCacheManager$MediaType VIDEO;

    public static EnumEntries<IMetadataCacheManager$MediaType> getEntries() {
        return $ENTRIES;
    }

    public static IMetadataCacheManager$MediaType[] values() {
        return (IMetadataCacheManager$MediaType[]) $VALUES.clone();
    }

    static {
        IMetadataCacheManager$MediaType iMetadataCacheManager$MediaType = new IMetadataCacheManager$MediaType("VIDEO", 0);
        VIDEO = iMetadataCacheManager$MediaType;
        IMetadataCacheManager$MediaType iMetadataCacheManager$MediaType2 = new IMetadataCacheManager$MediaType("IMAGE", 1);
        IMAGE = iMetadataCacheManager$MediaType2;
        IMetadataCacheManager$MediaType iMetadataCacheManager$MediaType3 = new IMetadataCacheManager$MediaType("LIVEPHOTO", 2);
        LIVEPHOTO = iMetadataCacheManager$MediaType3;
        IMetadataCacheManager$MediaType iMetadataCacheManager$MediaType4 = new IMetadataCacheManager$MediaType("UNKNOWN", 3);
        UNKNOWN = iMetadataCacheManager$MediaType4;
        IMetadataCacheManager$MediaType[] iMetadataCacheManager$MediaTypeArr = {iMetadataCacheManager$MediaType, iMetadataCacheManager$MediaType2, iMetadataCacheManager$MediaType3, iMetadataCacheManager$MediaType4};
        $VALUES = iMetadataCacheManager$MediaTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iMetadataCacheManager$MediaTypeArr);
    }

    public static IMetadataCacheManager$MediaType valueOf(String str) {
        return (IMetadataCacheManager$MediaType) Enum.valueOf(IMetadataCacheManager$MediaType.class, str);
    }

    public IMetadataCacheManager$MediaType(String str, int i) {
    }
}
