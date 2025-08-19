package com.ss.android.ugc.aweme.tools.biz.render;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class InfiniResourceMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InfiniResourceMode[] $VALUES;
    public static final InfiniResourceMode IMAGE;
    public static final InfiniResourceMode NONE;
    public static final InfiniResourceMode VIDEO;

    public static EnumEntries<InfiniResourceMode> getEntries() {
        return $ENTRIES;
    }

    public static InfiniResourceMode[] values() {
        return (InfiniResourceMode[]) $VALUES.clone();
    }

    static {
        InfiniResourceMode infiniResourceMode = new InfiniResourceMode("VIDEO", 0);
        VIDEO = infiniResourceMode;
        InfiniResourceMode infiniResourceMode2 = new InfiniResourceMode("IMAGE", 1);
        IMAGE = infiniResourceMode2;
        InfiniResourceMode infiniResourceMode3 = new InfiniResourceMode("NONE", 2);
        NONE = infiniResourceMode3;
        InfiniResourceMode[] infiniResourceModeArr = {infiniResourceMode, infiniResourceMode2, infiniResourceMode3};
        $VALUES = infiniResourceModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(infiniResourceModeArr);
    }

    public static InfiniResourceMode valueOf(String str) {
        return (InfiniResourceMode) Enum.valueOf(InfiniResourceMode.class, str);
    }

    public InfiniResourceMode(String str, int i) {
    }
}
