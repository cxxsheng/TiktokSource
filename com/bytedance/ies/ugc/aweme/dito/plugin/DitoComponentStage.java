package com.bytedance.ies.ugc.aweme.dito.plugin;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes32.dex */
public final class DitoComponentStage {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DitoComponentStage[] $VALUES;
    public static final DitoComponentStage BIND_DATA;
    public static final DitoComponentStage COMPLETE_SHOW;
    public static final DitoComponentStage PARSE;
    public static final DitoComponentStage UNKNOWN;
    public static final DitoComponentStage WILL_SHOW;
    public final String stageStr;

    public static EnumEntries<DitoComponentStage> getEntries() {
        return $ENTRIES;
    }

    public final String getStageStr() {
        return this.stageStr;
    }

    public static DitoComponentStage[] values() {
        return (DitoComponentStage[]) $VALUES.clone();
    }

    static {
        DitoComponentStage ditoComponentStage = new DitoComponentStage("UNKNOWN", 0, "unknown");
        UNKNOWN = ditoComponentStage;
        DitoComponentStage ditoComponentStage2 = new DitoComponentStage("PARSE", 1, "parse");
        PARSE = ditoComponentStage2;
        DitoComponentStage ditoComponentStage3 = new DitoComponentStage("BIND_DATA", 2, "bindData");
        BIND_DATA = ditoComponentStage3;
        DitoComponentStage ditoComponentStage4 = new DitoComponentStage("WILL_SHOW", 3, "willShow");
        WILL_SHOW = ditoComponentStage4;
        DitoComponentStage ditoComponentStage5 = new DitoComponentStage("COMPLETE_SHOW", 4, "completeShow");
        COMPLETE_SHOW = ditoComponentStage5;
        DitoComponentStage[] ditoComponentStageArr = {ditoComponentStage, ditoComponentStage2, ditoComponentStage3, ditoComponentStage4, ditoComponentStage5};
        $VALUES = ditoComponentStageArr;
        $ENTRIES = EnumEntriesKt.enumEntries(ditoComponentStageArr);
    }

    public static DitoComponentStage valueOf(String str) {
        return (DitoComponentStage) Enum.valueOf(DitoComponentStage.class, str);
    }

    public DitoComponentStage(String str, int i, String str2) {
        this.stageStr = str2;
    }
}
