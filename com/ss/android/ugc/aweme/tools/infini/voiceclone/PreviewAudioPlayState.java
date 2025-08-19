package com.ss.android.ugc.aweme.tools.infini.voiceclone;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PreviewAudioPlayState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PreviewAudioPlayState[] $VALUES;
    public static final PreviewAudioPlayState PAUSE;
    public static final PreviewAudioPlayState PLAYING;
    public static final PreviewAudioPlayState STOP;
    public final int value;

    public static EnumEntries<PreviewAudioPlayState> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static PreviewAudioPlayState[] values() {
        return (PreviewAudioPlayState[]) $VALUES.clone();
    }

    static {
        PreviewAudioPlayState previewAudioPlayState = new PreviewAudioPlayState("STOP", 0, 0);
        STOP = previewAudioPlayState;
        PreviewAudioPlayState previewAudioPlayState2 = new PreviewAudioPlayState("PAUSE", 1, 1);
        PAUSE = previewAudioPlayState2;
        PreviewAudioPlayState previewAudioPlayState3 = new PreviewAudioPlayState("PLAYING", 2, 2);
        PLAYING = previewAudioPlayState3;
        PreviewAudioPlayState[] previewAudioPlayStateArr = {previewAudioPlayState, previewAudioPlayState2, previewAudioPlayState3};
        $VALUES = previewAudioPlayStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(previewAudioPlayStateArr);
    }

    public static PreviewAudioPlayState valueOf(String str) {
        return (PreviewAudioPlayState) Enum.valueOf(PreviewAudioPlayState.class, str);
    }

    public PreviewAudioPlayState(String str, int i, int i2) {
        this.value = i2;
    }
}
