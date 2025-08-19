package com.ss.android.ugc.aweme.tools.biz.render;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class InfiniPackMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InfiniPackMode[] $VALUES;
    public static final InfiniPackMode MULTI;
    public static final InfiniPackMode NONE;
    public static final InfiniPackMode SINGLE_IMAGE;
    public static final InfiniPackMode SINGLE_VIDEO;

    public static EnumEntries<InfiniPackMode> getEntries() {
        return $ENTRIES;
    }

    public static InfiniPackMode[] values() {
        return (InfiniPackMode[]) $VALUES.clone();
    }

    static {
        InfiniPackMode infiniPackMode = new InfiniPackMode("SINGLE_VIDEO", 0);
        SINGLE_VIDEO = infiniPackMode;
        InfiniPackMode infiniPackMode2 = new InfiniPackMode("SINGLE_IMAGE", 1);
        SINGLE_IMAGE = infiniPackMode2;
        InfiniPackMode infiniPackMode3 = new InfiniPackMode("MULTI", 2);
        MULTI = infiniPackMode3;
        InfiniPackMode infiniPackMode4 = new InfiniPackMode("NONE", 3);
        NONE = infiniPackMode4;
        InfiniPackMode[] infiniPackModeArr = {infiniPackMode, infiniPackMode2, infiniPackMode3, infiniPackMode4};
        $VALUES = infiniPackModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(infiniPackModeArr);
    }

    public static InfiniPackMode valueOf(String str) {
        return (InfiniPackMode) Enum.valueOf(InfiniPackMode.class, str);
    }

    public InfiniPackMode(String str, int i) {
    }
}
