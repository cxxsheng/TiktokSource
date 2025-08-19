package com.ss.android.ugc.aweme.aigc.loading;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class AIGCRenderStrategy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AIGCRenderStrategy[] $VALUES;
    public static final AIGCRenderStrategy CLIENT_RENDER;
    public static final AIGCRenderStrategy EFFECT_RENDER;

    public static EnumEntries<AIGCRenderStrategy> getEntries() {
        return $ENTRIES;
    }

    public static AIGCRenderStrategy[] values() {
        return (AIGCRenderStrategy[]) $VALUES.clone();
    }

    static {
        AIGCRenderStrategy aIGCRenderStrategy = new AIGCRenderStrategy("CLIENT_RENDER", 0);
        CLIENT_RENDER = aIGCRenderStrategy;
        AIGCRenderStrategy aIGCRenderStrategy2 = new AIGCRenderStrategy("EFFECT_RENDER", 1);
        EFFECT_RENDER = aIGCRenderStrategy2;
        AIGCRenderStrategy[] aIGCRenderStrategyArr = {aIGCRenderStrategy, aIGCRenderStrategy2};
        $VALUES = aIGCRenderStrategyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aIGCRenderStrategyArr);
    }

    public static AIGCRenderStrategy valueOf(String str) {
        return (AIGCRenderStrategy) Enum.valueOf(AIGCRenderStrategy.class, str);
    }

    public AIGCRenderStrategy(String str, int i) {
    }
}
