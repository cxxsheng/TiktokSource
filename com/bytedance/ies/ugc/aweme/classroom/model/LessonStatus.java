package com.bytedance.ies.ugc.aweme.classroom.model;

import com.bytedance.classroom.classroom_base.tools.constant.LessonType;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class LessonStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LessonStatus[] $VALUES;
    public static final LessonStatus AUDIO;
    public static final LessonStatus LIVE_FINISH;
    public static final LessonStatus LIVE_GEN_PLAYBACK;
    public static final LessonStatus LIVE_HAS_PLAYBACK;
    public static final LessonStatus LIVE_LIVING;
    public static final LessonStatus LIVE_NOT_STARTED;
    public static final LessonStatus VIDEO;
    public final CharSequence completeLayerTips;
    public final CharSequence desc;
    public final LessonType lessonType;
    public final LiveLessonStatus status;

    public static EnumEntries<LessonStatus> getEntries() {
        return $ENTRIES;
    }

    public final CharSequence getCompleteLayerTips() {
        return this.completeLayerTips;
    }

    public final CharSequence getDesc() {
        return this.desc;
    }

    public final LessonType getLessonType() {
        return this.lessonType;
    }

    public final LiveLessonStatus getStatus() {
        return this.status;
    }

    public static LessonStatus[] values() {
        return (LessonStatus[]) $VALUES.clone();
    }

    static {
        LessonType lessonType = LessonType.VideoLesson;
        LiveLessonStatus liveLessonStatus = LiveLessonStatus.UNKNOWN;
        LessonStatus lessonStatus = new LessonStatus("VIDEO", 0, lessonType, liveLessonStatus, "", "");
        VIDEO = lessonStatus;
        LessonStatus lessonStatus2 = new LessonStatus("AUDIO", 1, LessonType.AudioLesson, liveLessonStatus, "", "");
        AUDIO = lessonStatus2;
        LessonType lessonType2 = LessonType.LiveLesson;
        LessonStatus lessonStatus3 = new LessonStatus("LIVE_NOT_STARTED", 2, lessonType2, LiveLessonStatus.NOT_STARTED, "未开播", "直播未开始");
        LIVE_NOT_STARTED = lessonStatus3;
        LessonStatus lessonStatus4 = new LessonStatus("LIVE_LIVING", 3, lessonType2, LiveLessonStatus.LIVING, "直播中", "直播进行中");
        LIVE_LIVING = lessonStatus4;
        LessonStatus lessonStatus5 = new LessonStatus("LIVE_FINISH", 4, lessonType2, LiveLessonStatus.FINISH, "已结束", "直播已结束");
        LIVE_FINISH = lessonStatus5;
        LessonStatus lessonStatus6 = new LessonStatus("LIVE_GEN_PLAYBACK", 5, lessonType2, LiveLessonStatus.GEN_PLAYBACK, "已结束", "回放生成中");
        LIVE_GEN_PLAYBACK = lessonStatus6;
        LessonStatus lessonStatus7 = new LessonStatus("LIVE_HAS_PLAYBACK", 6, lessonType2, LiveLessonStatus.HAS_PLAYBACK, "有回放", "");
        LIVE_HAS_PLAYBACK = lessonStatus7;
        LessonStatus[] lessonStatusArr = {lessonStatus, lessonStatus2, lessonStatus3, lessonStatus4, lessonStatus5, lessonStatus6, lessonStatus7};
        $VALUES = lessonStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lessonStatusArr);
    }

    public static LessonStatus valueOf(String str) {
        return (LessonStatus) Enum.valueOf(LessonStatus.class, str);
    }

    public LessonStatus(String str, int i, LessonType lessonType, LiveLessonStatus liveLessonStatus, CharSequence charSequence, CharSequence charSequence2) {
        this.lessonType = lessonType;
        this.status = liveLessonStatus;
        this.desc = charSequence;
        this.completeLayerTips = charSequence2;
    }
}
