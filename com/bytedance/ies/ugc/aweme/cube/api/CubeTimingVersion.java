package com.bytedance.ies.ugc.aweme.cube.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class CubeTimingVersion {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CubeTimingVersion[] $VALUES;
    public static final CubeTimingVersion V1;
    public static final CubeTimingVersion V2;

    public static EnumEntries<CubeTimingVersion> getEntries() {
        return $ENTRIES;
    }

    public static CubeTimingVersion[] values() {
        return (CubeTimingVersion[]) $VALUES.clone();
    }

    static {
        CubeTimingVersion cubeTimingVersion = new CubeTimingVersion("V1", 0);
        V1 = cubeTimingVersion;
        CubeTimingVersion cubeTimingVersion2 = new CubeTimingVersion("V2", 1);
        V2 = cubeTimingVersion2;
        CubeTimingVersion[] cubeTimingVersionArr = {cubeTimingVersion, cubeTimingVersion2};
        $VALUES = cubeTimingVersionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cubeTimingVersionArr);
    }

    public static CubeTimingVersion valueOf(String str) {
        return (CubeTimingVersion) Enum.valueOf(CubeTimingVersion.class, str);
    }

    public CubeTimingVersion(String str, int i) {
    }
}
