package com.ss.android.ugc.aweme.search.ai.commonbiz.component.operation;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class VoiceOperationType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VoiceOperationType[] $VALUES;
    public static final VoiceOperationType PLAY;
    public static final VoiceOperationType STOP;

    public static EnumEntries<VoiceOperationType> getEntries() {
        return $ENTRIES;
    }

    public static VoiceOperationType[] values() {
        return (VoiceOperationType[]) $VALUES.clone();
    }

    static {
        VoiceOperationType voiceOperationType = new VoiceOperationType("PLAY", 0);
        PLAY = voiceOperationType;
        VoiceOperationType voiceOperationType2 = new VoiceOperationType("STOP", 1);
        STOP = voiceOperationType2;
        VoiceOperationType[] voiceOperationTypeArr = {voiceOperationType, voiceOperationType2};
        $VALUES = voiceOperationTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(voiceOperationTypeArr);
    }

    public static VoiceOperationType valueOf(String str) {
        return (VoiceOperationType) Enum.valueOf(VoiceOperationType.class, str);
    }

    public VoiceOperationType(String str, int i) {
    }
}
