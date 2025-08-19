package com.ss.android.ugc.aweme.im.sdk.chat;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes29.dex */
public final class VoipEntranceShowMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VoipEntranceShowMode[] $VALUES;
    public static final VoipEntranceShowMode AUDIO_AND_VIDEO;
    public static final VoipEntranceShowMode NO_ENTRANCE;
    public static final VoipEntranceShowMode ONLY_AUDIO;
    public static final VoipEntranceShowMode ONLY_VIDEO;
    public final boolean audioEntrance;
    public final boolean mergeEntrance;
    public final boolean videoEntrance;

    public static EnumEntries<VoipEntranceShowMode> getEntries() {
        return $ENTRIES;
    }

    public final boolean getAudioEntrance() {
        return this.audioEntrance;
    }

    public final boolean getMergeEntrance() {
        return this.mergeEntrance;
    }

    public final boolean getVideoEntrance() {
        return this.videoEntrance;
    }

    public static VoipEntranceShowMode[] values() {
        return (VoipEntranceShowMode[]) $VALUES.clone();
    }

    static {
        VoipEntranceShowMode voipEntranceShowMode = new VoipEntranceShowMode("NO_ENTRANCE", false, false, false, 0);
        NO_ENTRANCE = voipEntranceShowMode;
        VoipEntranceShowMode voipEntranceShowMode2 = new VoipEntranceShowMode("ONLY_AUDIO", true, false, false, 1);
        ONLY_AUDIO = voipEntranceShowMode2;
        VoipEntranceShowMode voipEntranceShowMode3 = new VoipEntranceShowMode("ONLY_VIDEO", false, true, false, 2);
        ONLY_VIDEO = voipEntranceShowMode3;
        VoipEntranceShowMode voipEntranceShowMode4 = new VoipEntranceShowMode("AUDIO_AND_VIDEO", false, false, true, 3);
        AUDIO_AND_VIDEO = voipEntranceShowMode4;
        VoipEntranceShowMode[] voipEntranceShowModeArr = {voipEntranceShowMode, voipEntranceShowMode2, voipEntranceShowMode3, voipEntranceShowMode4};
        $VALUES = voipEntranceShowModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(voipEntranceShowModeArr);
    }

    public static VoipEntranceShowMode valueOf(String str) {
        return (VoipEntranceShowMode) Enum.valueOf(VoipEntranceShowMode.class, str);
    }

    public VoipEntranceShowMode(String str, boolean z, boolean z2, boolean z3, int i) {
        this.audioEntrance = z;
        this.videoEntrance = z2;
        this.mergeEntrance = z3;
    }
}
