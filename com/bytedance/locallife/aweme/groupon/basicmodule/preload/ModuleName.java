package com.bytedance.locallife.aweme.groupon.basicmodule.preload;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ModuleName {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ModuleName[] $VALUES;
    public static final ModuleName DIAMOND;
    public static final ModuleName FEEDS;

    public static EnumEntries<ModuleName> getEntries() {
        return $ENTRIES;
    }

    public static ModuleName[] values() {
        return (ModuleName[]) $VALUES.clone();
    }

    static {
        ModuleName moduleName = new ModuleName("DIAMOND", 0);
        DIAMOND = moduleName;
        ModuleName moduleName2 = new ModuleName("FEEDS", 1);
        FEEDS = moduleName2;
        ModuleName[] moduleNameArr = {moduleName, moduleName2};
        $VALUES = moduleNameArr;
        $ENTRIES = EnumEntriesKt.enumEntries(moduleNameArr);
    }

    public static ModuleName valueOf(String str) {
        return (ModuleName) Enum.valueOf(ModuleName.class, str);
    }

    public ModuleName(String str, int i) {
    }
}
