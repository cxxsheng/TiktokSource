package com.ss.android.ugc.aweme.tools.biz.render;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class InfiniPackFrameMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InfiniPackFrameMode[] $VALUES;
    public static final InfiniPackFrameMode FIT_HEIGHT;
    public static final InfiniPackFrameMode FIT_WIDTH;
    public static final InfiniPackFrameMode NONE;

    public static EnumEntries<InfiniPackFrameMode> getEntries() {
        return $ENTRIES;
    }

    public static InfiniPackFrameMode[] values() {
        return (InfiniPackFrameMode[]) $VALUES.clone();
    }

    static {
        InfiniPackFrameMode infiniPackFrameMode = new InfiniPackFrameMode("FIT_WIDTH", 0);
        FIT_WIDTH = infiniPackFrameMode;
        InfiniPackFrameMode infiniPackFrameMode2 = new InfiniPackFrameMode("FIT_HEIGHT", 1);
        FIT_HEIGHT = infiniPackFrameMode2;
        InfiniPackFrameMode infiniPackFrameMode3 = new InfiniPackFrameMode("NONE", 2);
        NONE = infiniPackFrameMode3;
        InfiniPackFrameMode[] infiniPackFrameModeArr = {infiniPackFrameMode, infiniPackFrameMode2, infiniPackFrameMode3};
        $VALUES = infiniPackFrameModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(infiniPackFrameModeArr);
    }

    public static InfiniPackFrameMode valueOf(String str) {
        return (InfiniPackFrameMode) Enum.valueOf(InfiniPackFrameMode.class, str);
    }

    public InfiniPackFrameMode(String str, int i) {
    }
}
