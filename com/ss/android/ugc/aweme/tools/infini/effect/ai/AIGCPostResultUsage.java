package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class AIGCPostResultUsage {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AIGCPostResultUsage[] $VALUES;
    public static final AIGCPostResultUsage CLIENT_RENDER;
    public static final AIGCPostResultUsage COVER;
    public static final AIGCPostResultUsage FIRST_FRAME;
    public static final AIGCPostResultUsage ICON_COVER;
    public static final AIGCPostResultUsage SAVE_LOCAL;
    public final String value;

    public static EnumEntries<AIGCPostResultUsage> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static AIGCPostResultUsage[] values() {
        return (AIGCPostResultUsage[]) $VALUES.clone();
    }

    static {
        AIGCPostResultUsage aIGCPostResultUsage = new AIGCPostResultUsage("SAVE_LOCAL", 0, "save_local");
        SAVE_LOCAL = aIGCPostResultUsage;
        AIGCPostResultUsage aIGCPostResultUsage2 = new AIGCPostResultUsage("CLIENT_RENDER", 1, "client_render");
        CLIENT_RENDER = aIGCPostResultUsage2;
        AIGCPostResultUsage aIGCPostResultUsage3 = new AIGCPostResultUsage("FIRST_FRAME", 2, "first_frame");
        FIRST_FRAME = aIGCPostResultUsage3;
        AIGCPostResultUsage aIGCPostResultUsage4 = new AIGCPostResultUsage("COVER", 3, "cover");
        COVER = aIGCPostResultUsage4;
        AIGCPostResultUsage aIGCPostResultUsage5 = new AIGCPostResultUsage("ICON_COVER", 4, "icon_cover");
        ICON_COVER = aIGCPostResultUsage5;
        AIGCPostResultUsage[] aIGCPostResultUsageArr = {aIGCPostResultUsage, aIGCPostResultUsage2, aIGCPostResultUsage3, aIGCPostResultUsage4, aIGCPostResultUsage5};
        $VALUES = aIGCPostResultUsageArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aIGCPostResultUsageArr);
    }

    public static AIGCPostResultUsage valueOf(String str) {
        return (AIGCPostResultUsage) Enum.valueOf(AIGCPostResultUsage.class, str);
    }

    public AIGCPostResultUsage(String str, int i, String str2) {
        this.value = str2;
    }
}
