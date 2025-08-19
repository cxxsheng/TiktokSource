package com.ss.android.ugc.aweme.shortvideo.infini.aicommon;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class InfiniAIEditConflictType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InfiniAIEditConflictType[] $VALUES;
    public static final InfiniAIEditConflictType AI_ENHANCE;
    public static final InfiniAIEditConflictType AI_ERASE;
    public static final InfiniAIEditConflictType AI_EXPAND;
    public static final InfiniAIEditConflictType CROP;
    public static final InfiniAIEditConflictType DEFAULT;
    public static final InfiniAIEditConflictType TEMPLATE;

    public static EnumEntries<InfiniAIEditConflictType> getEntries() {
        return $ENTRIES;
    }

    public static InfiniAIEditConflictType[] values() {
        return (InfiniAIEditConflictType[]) $VALUES.clone();
    }

    static {
        InfiniAIEditConflictType infiniAIEditConflictType = new InfiniAIEditConflictType("DEFAULT", 0);
        DEFAULT = infiniAIEditConflictType;
        InfiniAIEditConflictType infiniAIEditConflictType2 = new InfiniAIEditConflictType("AI_ENHANCE", 1);
        AI_ENHANCE = infiniAIEditConflictType2;
        InfiniAIEditConflictType infiniAIEditConflictType3 = new InfiniAIEditConflictType("AI_EXPAND", 2);
        AI_EXPAND = infiniAIEditConflictType3;
        InfiniAIEditConflictType infiniAIEditConflictType4 = new InfiniAIEditConflictType("AI_ERASE", 3);
        AI_ERASE = infiniAIEditConflictType4;
        InfiniAIEditConflictType infiniAIEditConflictType5 = new InfiniAIEditConflictType("TEMPLATE", 4);
        TEMPLATE = infiniAIEditConflictType5;
        InfiniAIEditConflictType infiniAIEditConflictType6 = new InfiniAIEditConflictType("CROP", 5);
        CROP = infiniAIEditConflictType6;
        InfiniAIEditConflictType[] infiniAIEditConflictTypeArr = {infiniAIEditConflictType, infiniAIEditConflictType2, infiniAIEditConflictType3, infiniAIEditConflictType4, infiniAIEditConflictType5, infiniAIEditConflictType6};
        $VALUES = infiniAIEditConflictTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(infiniAIEditConflictTypeArr);
    }

    public static InfiniAIEditConflictType valueOf(String str) {
        return (InfiniAIEditConflictType) Enum.valueOf(InfiniAIEditConflictType.class, str);
    }

    public InfiniAIEditConflictType(String str, int i) {
    }
}
