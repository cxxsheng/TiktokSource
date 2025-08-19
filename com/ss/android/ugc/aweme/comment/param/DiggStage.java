package com.ss.android.ugc.aweme.comment.param;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class DiggStage {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DiggStage[] $VALUES;
    public static final DiggStage Fail;
    public static final DiggStage Start;
    public static final DiggStage Success;
    public static final DiggStage Sync;

    public static EnumEntries<DiggStage> getEntries() {
        return $ENTRIES;
    }

    public static DiggStage[] values() {
        return (DiggStage[]) $VALUES.clone();
    }

    static {
        DiggStage diggStage = new DiggStage("Sync", 0);
        Sync = diggStage;
        DiggStage diggStage2 = new DiggStage("Start", 1);
        Start = diggStage2;
        DiggStage diggStage3 = new DiggStage("Success", 2);
        Success = diggStage3;
        DiggStage diggStage4 = new DiggStage("Fail", 3);
        Fail = diggStage4;
        DiggStage[] diggStageArr = {diggStage, diggStage2, diggStage3, diggStage4};
        $VALUES = diggStageArr;
        $ENTRIES = EnumEntriesKt.enumEntries(diggStageArr);
    }

    public static DiggStage valueOf(String str) {
        return (DiggStage) Enum.valueOf(DiggStage.class, str);
    }

    public DiggStage(String str, int i) {
    }
}
