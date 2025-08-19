package com.ss.android.ugc.gamora.recorder.inspire;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class InspireAIArchivesBannerType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InspireAIArchivesBannerType[] $VALUES;
    public static final InspireAIArchivesBannerType AiPortraitFinished;
    public static final InspireAIArchivesBannerType AiPortraitRunning;
    public static final InspireAIArchivesBannerType NoAiPortraitHasHistory;
    public static final InspireAIArchivesBannerType NoAiPortraitNoHistory;
    public final int value;

    public static EnumEntries<InspireAIArchivesBannerType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static InspireAIArchivesBannerType[] values() {
        return (InspireAIArchivesBannerType[]) $VALUES.clone();
    }

    static {
        InspireAIArchivesBannerType inspireAIArchivesBannerType = new InspireAIArchivesBannerType("NoAiPortraitNoHistory", 0, 0);
        NoAiPortraitNoHistory = inspireAIArchivesBannerType;
        InspireAIArchivesBannerType inspireAIArchivesBannerType2 = new InspireAIArchivesBannerType("NoAiPortraitHasHistory", 1, 1);
        NoAiPortraitHasHistory = inspireAIArchivesBannerType2;
        InspireAIArchivesBannerType inspireAIArchivesBannerType3 = new InspireAIArchivesBannerType("AiPortraitRunning", 2, 2);
        AiPortraitRunning = inspireAIArchivesBannerType3;
        InspireAIArchivesBannerType inspireAIArchivesBannerType4 = new InspireAIArchivesBannerType("AiPortraitFinished", 3, 3);
        AiPortraitFinished = inspireAIArchivesBannerType4;
        InspireAIArchivesBannerType[] inspireAIArchivesBannerTypeArr = {inspireAIArchivesBannerType, inspireAIArchivesBannerType2, inspireAIArchivesBannerType3, inspireAIArchivesBannerType4};
        $VALUES = inspireAIArchivesBannerTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(inspireAIArchivesBannerTypeArr);
    }

    public static InspireAIArchivesBannerType valueOf(String str) {
        return (InspireAIArchivesBannerType) Enum.valueOf(InspireAIArchivesBannerType.class, str);
    }

    public InspireAIArchivesBannerType(String str, int i, int i2) {
        this.value = i2;
    }
}
