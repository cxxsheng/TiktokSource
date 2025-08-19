package com.bytedance.ies.ugc.aweme.cube.api.config;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes32.dex */
public final class CubeCreateThreadStrategy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CubeCreateThreadStrategy[] $VALUES;
    public static final CubeCreateThreadStrategy ON_CALLER_THREAD;
    public static final CubeCreateThreadStrategy ON_IO_THREAD;
    public static final CubeCreateThreadStrategy ON_UI_THREAD;

    public static EnumEntries<CubeCreateThreadStrategy> getEntries() {
        return $ENTRIES;
    }

    public static CubeCreateThreadStrategy[] values() {
        return (CubeCreateThreadStrategy[]) $VALUES.clone();
    }

    static {
        CubeCreateThreadStrategy cubeCreateThreadStrategy = new CubeCreateThreadStrategy("ON_UI_THREAD", 0);
        ON_UI_THREAD = cubeCreateThreadStrategy;
        CubeCreateThreadStrategy cubeCreateThreadStrategy2 = new CubeCreateThreadStrategy("ON_IO_THREAD", 1);
        ON_IO_THREAD = cubeCreateThreadStrategy2;
        CubeCreateThreadStrategy cubeCreateThreadStrategy3 = new CubeCreateThreadStrategy("ON_CALLER_THREAD", 2);
        ON_CALLER_THREAD = cubeCreateThreadStrategy3;
        CubeCreateThreadStrategy[] cubeCreateThreadStrategyArr = {cubeCreateThreadStrategy, cubeCreateThreadStrategy2, cubeCreateThreadStrategy3};
        $VALUES = cubeCreateThreadStrategyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cubeCreateThreadStrategyArr);
    }

    public static CubeCreateThreadStrategy valueOf(String str) {
        return (CubeCreateThreadStrategy) Enum.valueOf(CubeCreateThreadStrategy.class, str);
    }

    public CubeCreateThreadStrategy(String str, int i) {
    }
}
