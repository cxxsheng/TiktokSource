package com.bytedance.locallife.aweme.groupon.guesslike.tempo;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class BuildViewTreeInThreadType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BuildViewTreeInThreadType[] $VALUES;
    public static final BuildViewTreeInThreadType V1;
    public static final BuildViewTreeInThreadType V2;

    public static EnumEntries<BuildViewTreeInThreadType> getEntries() {
        return $ENTRIES;
    }

    public static BuildViewTreeInThreadType[] values() {
        return (BuildViewTreeInThreadType[]) $VALUES.clone();
    }

    static {
        BuildViewTreeInThreadType buildViewTreeInThreadType = new BuildViewTreeInThreadType("V1", 0);
        V1 = buildViewTreeInThreadType;
        BuildViewTreeInThreadType buildViewTreeInThreadType2 = new BuildViewTreeInThreadType("V2", 1);
        V2 = buildViewTreeInThreadType2;
        BuildViewTreeInThreadType[] buildViewTreeInThreadTypeArr = {buildViewTreeInThreadType, buildViewTreeInThreadType2};
        $VALUES = buildViewTreeInThreadTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(buildViewTreeInThreadTypeArr);
    }

    public static BuildViewTreeInThreadType valueOf(String str) {
        return (BuildViewTreeInThreadType) Enum.valueOf(BuildViewTreeInThreadType.class, str);
    }

    public BuildViewTreeInThreadType(String str, int i) {
    }
}
