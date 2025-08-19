package com.ss.android.ugc.gamora.editor.effectsticker.fetcher;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class NLEImageCloudResType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NLEImageCloudResType[] $VALUES;
    public static final NLEImageCloudResType NLEImageCloudResFont;
    public static final NLEImageCloudResType NLEImageCloudResHeycan;
    public static final NLEImageCloudResType NLEImageCloudResImuse;
    public static final NLEImageCloudResType NLEImageCloudResLoki;
    public final int uniqueId;

    public static EnumEntries<NLEImageCloudResType> getEntries() {
        return $ENTRIES;
    }

    public final int getUniqueId() {
        return this.uniqueId;
    }

    public static NLEImageCloudResType[] values() {
        return (NLEImageCloudResType[]) $VALUES.clone();
    }

    static {
        NLEImageCloudResType nLEImageCloudResType = new NLEImageCloudResType("NLEImageCloudResLoki", 0, 1);
        NLEImageCloudResLoki = nLEImageCloudResType;
        NLEImageCloudResType nLEImageCloudResType2 = new NLEImageCloudResType("NLEImageCloudResHeycan", 1, 2);
        NLEImageCloudResHeycan = nLEImageCloudResType2;
        NLEImageCloudResType nLEImageCloudResType3 = new NLEImageCloudResType("NLEImageCloudResImuse", 2, 3);
        NLEImageCloudResImuse = nLEImageCloudResType3;
        NLEImageCloudResType nLEImageCloudResType4 = new NLEImageCloudResType("NLEImageCloudResFont", 3, 4);
        NLEImageCloudResFont = nLEImageCloudResType4;
        NLEImageCloudResType[] nLEImageCloudResTypeArr = {nLEImageCloudResType, nLEImageCloudResType2, nLEImageCloudResType3, nLEImageCloudResType4};
        $VALUES = nLEImageCloudResTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nLEImageCloudResTypeArr);
    }

    public static NLEImageCloudResType valueOf(String str) {
        return (NLEImageCloudResType) Enum.valueOf(NLEImageCloudResType.class, str);
    }

    public NLEImageCloudResType(String str, int i, int i2) {
        this.uniqueId = i2;
    }
}
