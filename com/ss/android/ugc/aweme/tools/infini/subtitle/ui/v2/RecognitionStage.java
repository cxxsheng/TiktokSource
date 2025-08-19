package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class RecognitionStage {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RecognitionStage[] $VALUES;
    public static final RecognitionStage AUDIO_EXTRACT;
    public static final RecognitionStage AUDIO_UPLOAD;
    public static final RecognitionStage AUTH_KEY;
    public static final RecognitionStage INIT;
    public static final RecognitionStage SUBTITLE_HIGHLIGHT;
    public static final RecognitionStage SUBTITLE_INTELLIGENT_PACK;
    public static final RecognitionStage SUBTITLE_RECOGNITION;

    public static EnumEntries<RecognitionStage> getEntries() {
        return $ENTRIES;
    }

    public static RecognitionStage[] values() {
        return (RecognitionStage[]) $VALUES.clone();
    }

    static {
        RecognitionStage recognitionStage = new RecognitionStage("INIT", 0);
        INIT = recognitionStage;
        RecognitionStage recognitionStage2 = new RecognitionStage("AUTH_KEY", 1);
        AUTH_KEY = recognitionStage2;
        RecognitionStage recognitionStage3 = new RecognitionStage("AUDIO_EXTRACT", 2);
        AUDIO_EXTRACT = recognitionStage3;
        RecognitionStage recognitionStage4 = new RecognitionStage("AUDIO_UPLOAD", 3);
        AUDIO_UPLOAD = recognitionStage4;
        RecognitionStage recognitionStage5 = new RecognitionStage("SUBTITLE_RECOGNITION", 4);
        SUBTITLE_RECOGNITION = recognitionStage5;
        RecognitionStage recognitionStage6 = new RecognitionStage("SUBTITLE_HIGHLIGHT", 5);
        SUBTITLE_HIGHLIGHT = recognitionStage6;
        RecognitionStage recognitionStage7 = new RecognitionStage("SUBTITLE_INTELLIGENT_PACK", 6);
        SUBTITLE_INTELLIGENT_PACK = recognitionStage7;
        RecognitionStage[] recognitionStageArr = {recognitionStage, recognitionStage2, recognitionStage3, recognitionStage4, recognitionStage5, recognitionStage6, recognitionStage7};
        $VALUES = recognitionStageArr;
        $ENTRIES = EnumEntriesKt.enumEntries(recognitionStageArr);
    }

    public static RecognitionStage valueOf(String str) {
        return (RecognitionStage) Enum.valueOf(RecognitionStage.class, str);
    }

    public RecognitionStage(String str, int i) {
    }
}
