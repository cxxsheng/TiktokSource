package com.ss.android.ugc.aweme.aigc.loading;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class UnifyAIGCLoadingSceneType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UnifyAIGCLoadingSceneType[] $VALUES;
    public static final UnifyAIGCLoadingSceneType AIGC_EXPOSE;
    public static final UnifyAIGCLoadingSceneType AIGC_IMMERSIVE;
    public static final UnifyAIGCLoadingSceneType AIGC_RECORD;

    public static EnumEntries<UnifyAIGCLoadingSceneType> getEntries() {
        return $ENTRIES;
    }

    public static UnifyAIGCLoadingSceneType[] values() {
        return (UnifyAIGCLoadingSceneType[]) $VALUES.clone();
    }

    static {
        UnifyAIGCLoadingSceneType unifyAIGCLoadingSceneType = new UnifyAIGCLoadingSceneType("AIGC_IMMERSIVE", 0);
        AIGC_IMMERSIVE = unifyAIGCLoadingSceneType;
        UnifyAIGCLoadingSceneType unifyAIGCLoadingSceneType2 = new UnifyAIGCLoadingSceneType("AIGC_EXPOSE", 1);
        AIGC_EXPOSE = unifyAIGCLoadingSceneType2;
        UnifyAIGCLoadingSceneType unifyAIGCLoadingSceneType3 = new UnifyAIGCLoadingSceneType("AIGC_RECORD", 2);
        AIGC_RECORD = unifyAIGCLoadingSceneType3;
        UnifyAIGCLoadingSceneType[] unifyAIGCLoadingSceneTypeArr = {unifyAIGCLoadingSceneType, unifyAIGCLoadingSceneType2, unifyAIGCLoadingSceneType3};
        $VALUES = unifyAIGCLoadingSceneTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(unifyAIGCLoadingSceneTypeArr);
    }

    public static UnifyAIGCLoadingSceneType valueOf(String str) {
        return (UnifyAIGCLoadingSceneType) Enum.valueOf(UnifyAIGCLoadingSceneType.class, str);
    }

    public UnifyAIGCLoadingSceneType(String str, int i) {
    }
}
