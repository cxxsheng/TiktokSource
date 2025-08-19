package com.ss.android.ugc.aweme.aicreation.lora;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class AiPortraitReqSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AiPortraitReqSource[] $VALUES;
    public static final AiPortraitReqSource AiPortraitReqSourceCamera;
    public static final AiPortraitReqSource AiPortraitReqSourceIMExternalShare;
    public static final AiPortraitReqSource AiPortraitReqSourceIMGroup;
    public final int value;

    public static EnumEntries<AiPortraitReqSource> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AiPortraitReqSource[] values() {
        return (AiPortraitReqSource[]) $VALUES.clone();
    }

    static {
        AiPortraitReqSource aiPortraitReqSource = new AiPortraitReqSource("AiPortraitReqSourceCamera", 0, 0);
        AiPortraitReqSourceCamera = aiPortraitReqSource;
        AiPortraitReqSource aiPortraitReqSource2 = new AiPortraitReqSource("AiPortraitReqSourceIMGroup", 1, 1);
        AiPortraitReqSourceIMGroup = aiPortraitReqSource2;
        AiPortraitReqSource aiPortraitReqSource3 = new AiPortraitReqSource("AiPortraitReqSourceIMExternalShare", 2, 2);
        AiPortraitReqSourceIMExternalShare = aiPortraitReqSource3;
        AiPortraitReqSource[] aiPortraitReqSourceArr = {aiPortraitReqSource, aiPortraitReqSource2, aiPortraitReqSource3};
        $VALUES = aiPortraitReqSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aiPortraitReqSourceArr);
    }

    public static AiPortraitReqSource valueOf(String str) {
        return (AiPortraitReqSource) Enum.valueOf(AiPortraitReqSource.class, str);
    }

    public AiPortraitReqSource(String str, int i, int i2) {
        this.value = i2;
    }
}
