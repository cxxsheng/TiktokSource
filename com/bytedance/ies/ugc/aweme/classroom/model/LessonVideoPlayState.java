package com.bytedance.ies.ugc.aweme.classroom.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class LessonVideoPlayState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LessonVideoPlayState[] $VALUES;
    public static final LessonVideoPlayState NOT_PLAYED;
    public static final LessonVideoPlayState PAUSE;
    public static final LessonVideoPlayState PLAY;
    public final boolean isSelected;

    public static EnumEntries<LessonVideoPlayState> getEntries() {
        return $ENTRIES;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public static LessonVideoPlayState[] values() {
        return (LessonVideoPlayState[]) $VALUES.clone();
    }

    static {
        LessonVideoPlayState lessonVideoPlayState = new LessonVideoPlayState("NOT_PLAYED", 0, false);
        NOT_PLAYED = lessonVideoPlayState;
        LessonVideoPlayState lessonVideoPlayState2 = new LessonVideoPlayState("PAUSE", 1, true);
        PAUSE = lessonVideoPlayState2;
        LessonVideoPlayState lessonVideoPlayState3 = new LessonVideoPlayState("PLAY", 2, true);
        PLAY = lessonVideoPlayState3;
        LessonVideoPlayState[] lessonVideoPlayStateArr = {lessonVideoPlayState, lessonVideoPlayState2, lessonVideoPlayState3};
        $VALUES = lessonVideoPlayStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lessonVideoPlayStateArr);
    }

    public static LessonVideoPlayState valueOf(String str) {
        return (LessonVideoPlayState) Enum.valueOf(LessonVideoPlayState.class, str);
    }

    public LessonVideoPlayState(String str, int i, boolean z) {
        this.isSelected = z;
    }
}
