package com.bytedance.ies.ugc.aweme.classroom.mob.monitor;

import X.AbstractC844760WyF;
import X.C844780WyH;
import com.bytedance.ies.ugc.aweme.classroom.bean.AwemeLessonNoteInfo;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonState;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class CreateNoteMonitorEvent extends AbstractC844760WyF {
    public final String LJIIL;
    public final LessonState LJIILIIL;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class NoteStep {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ NoteStep[] $VALUES;
        public static final NoteStep COMMIT_NOTE;
        public static final NoteStep GET_AUTHORIZE;
        public static final NoteStep UPLOAD_IMAGE;
        public final String value;

        public static EnumEntries<NoteStep> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static NoteStep[] values() {
            return (NoteStep[]) $VALUES.clone();
        }

        static {
            NoteStep noteStep = new NoteStep("GET_AUTHORIZE", 0, "authorize");
            GET_AUTHORIZE = noteStep;
            NoteStep noteStep2 = new NoteStep("UPLOAD_IMAGE", 1, "upload");
            UPLOAD_IMAGE = noteStep2;
            NoteStep noteStep3 = new NoteStep("COMMIT_NOTE", 2, "publish");
            COMMIT_NOTE = noteStep3;
            NoteStep[] noteStepArr = {noteStep, noteStep2, noteStep3};
            $VALUES = noteStepArr;
            $ENTRIES = EnumEntriesKt.enumEntries(noteStepArr);
        }

        public static NoteStep valueOf(String str) {
            return (NoteStep) Enum.valueOf(NoteStep.class, str);
        }

        public NoteStep(String str, int i, String str2) {
            this.value = str2;
        }
    }

    @Override // X.AbstractC844770WyG
    public final void LJ(HashMap<String, Object> exist) {
        AwemeLessonNoteInfo noteInfo;
        String videoGroupId;
        String uniqueId;
        Intrinsics.checkNotNullParameter(exist, "exist");
        String str = this.LJIIJJI;
        if (str != null) {
            exist.put("end_step", str);
        }
        for (Map.Entry entry : ((LinkedHashMap) this.LJIIIIZZ).entrySet()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append((String) entry.getKey());
            sb.append("_duration");
            exist.put(StringBuilderCache.release(sb), Long.valueOf(((C844780WyH) entry.getValue()).LIZIZ));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append((String) entry.getKey());
            sb2.append("_status");
            exist.put(StringBuilderCache.release(sb2), Integer.valueOf(((C844780WyH) entry.getValue()).LIZ));
        }
        exist.put("course_type", ClassroomMonitor$Value$CourseType.VIDEO);
        String str2 = this.LJIIL;
        if (str2 != null) {
            exist.put("course_id", str2);
        }
        LessonState lessonState = this.LJIILIIL;
        if (lessonState != null && (uniqueId = lessonState.getUniqueId()) != null) {
            exist.put("lesson_id", uniqueId);
        }
        LessonState lessonState2 = this.LJIILIIL;
        if (lessonState2 != null && (noteInfo = lessonState2.getNoteInfo()) != null && (videoGroupId = noteInfo.getVideoGroupId()) != null) {
            exist.put("video_group_id", videoGroupId);
        }
    }

    public CreateNoteMonitorEvent(String str, LessonState lessonState) {
        this.LJIIL = str;
        this.LJIILIIL = lessonState;
    }
}
