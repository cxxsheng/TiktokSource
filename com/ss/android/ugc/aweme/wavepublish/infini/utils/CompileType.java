package com.ss.android.ugc.aweme.wavepublish.infini.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CompileType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CompileType[] $VALUES;
    public static final CompileType IMAGE;
    public static final CompileType VIDEO;

    public static EnumEntries<CompileType> getEntries() {
        return $ENTRIES;
    }

    public static CompileType[] values() {
        return (CompileType[]) $VALUES.clone();
    }

    static {
        CompileType compileType = new CompileType("VIDEO", 0);
        VIDEO = compileType;
        CompileType compileType2 = new CompileType("IMAGE", 1);
        IMAGE = compileType2;
        CompileType[] compileTypeArr = {compileType, compileType2};
        $VALUES = compileTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(compileTypeArr);
    }

    public static CompileType valueOf(String str) {
        return (CompileType) Enum.valueOf(CompileType.class, str);
    }

    public CompileType(String str, int i) {
    }
}
