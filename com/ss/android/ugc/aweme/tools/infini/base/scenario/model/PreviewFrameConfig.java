package com.ss.android.ugc.aweme.tools.infini.base.scenario.model;

import X.C766840Tvr;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PreviewFrameConfig {
    public static final /* synthetic */ int LJI = 0;
    public final float LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final Pair<Integer, Integer> LIZLLL;
    public final TaskFrom LJ;
    public final boolean LJFF;

    static {
        new C766840Tvr();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PreviewFrameConfig)) {
            return false;
        }
        PreviewFrameConfig previewFrameConfig = (PreviewFrameConfig) obj;
        return Float.compare(this.LIZ, previewFrameConfig.LIZ) == 0 && this.LIZIZ == previewFrameConfig.LIZIZ && this.LIZJ == previewFrameConfig.LIZJ && Intrinsics.areEqual(this.LIZLLL, previewFrameConfig.LIZLLL) && this.LJ == previewFrameConfig.LJ && this.LJFF == previewFrameConfig.LJFF;
    }

    public final int hashCode() {
        int iFloatToIntBits = ((((Float.floatToIntBits(this.LIZ) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        Pair<Integer, Integer> pair = this.LIZLLL;
        return ((((iFloatToIntBits + (pair == null ? 0 : pair.hashCode())) * 31) + this.LJ.hashCode()) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreviewFrameConfig(ratio=");
        sb.append(this.LIZ);
        sb.append(", frameType=");
        sb.append(this.LIZIZ);
        sb.append(", taskId=");
        sb.append(this.LIZJ);
        sb.append(", surfaceSize=");
        sb.append(this.LIZLLL);
        sb.append(", taskFrom=");
        sb.append(this.LJ);
        sb.append(", useNewApi=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class TaskFrom {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TaskFrom[] $VALUES;
        public static final TaskFrom AI_ENHANCE;
        public static final TaskFrom AI_ERASE;
        public static final TaskFrom CANVAS_BACKGROUND;
        public static final TaskFrom EXPORT_COVER_TASK;
        public static final TaskFrom IMAGE_ADJUST_COMPONENT;
        public static final TaskFrom IM_COVER_TASK;
        public static final TaskFrom INFINI_PRODUCT_SINGLE_COVER_TASK;
        public static final TaskFrom INFINI_WINDOW_DISPLAY;
        public static final TaskFrom INFINI_WINDOW_DISPLAY_QUICKLY;
        public static final TaskFrom NEW_LIVE_PHOTO;
        public static final TaskFrom ON_FIRST_FRAME_RENDER;
        public static final TaskFrom ON_PLAYER_START;
        public static final TaskFrom ORIGIN_RESOURCE_EXPORT_TASK;
        public static final TaskFrom PIXEL_MULTI_TEMPLATE;
        public static final TaskFrom PIXEL_TEMPLATE;
        public static final TaskFrom SMART_BEAUTY;

        public static EnumEntries<TaskFrom> getEntries() {
            return $ENTRIES;
        }

        public static TaskFrom[] values() {
            return (TaskFrom[]) $VALUES.clone();
        }

        static {
            TaskFrom taskFrom = new TaskFrom("PIXEL_TEMPLATE", 0);
            PIXEL_TEMPLATE = taskFrom;
            TaskFrom taskFrom2 = new TaskFrom("CANVAS_BACKGROUND", 1);
            CANVAS_BACKGROUND = taskFrom2;
            TaskFrom taskFrom3 = new TaskFrom("ON_PLAYER_START", 2);
            ON_PLAYER_START = taskFrom3;
            TaskFrom taskFrom4 = new TaskFrom("ON_FIRST_FRAME_RENDER", 3);
            ON_FIRST_FRAME_RENDER = taskFrom4;
            TaskFrom taskFrom5 = new TaskFrom("IMAGE_ADJUST_COMPONENT", 4);
            IMAGE_ADJUST_COMPONENT = taskFrom5;
            TaskFrom taskFrom6 = new TaskFrom("EXPORT_COVER_TASK", 5);
            EXPORT_COVER_TASK = taskFrom6;
            TaskFrom taskFrom7 = new TaskFrom("ORIGIN_RESOURCE_EXPORT_TASK", 6);
            ORIGIN_RESOURCE_EXPORT_TASK = taskFrom7;
            TaskFrom taskFrom8 = new TaskFrom("INFINI_WINDOW_DISPLAY", 7);
            INFINI_WINDOW_DISPLAY = taskFrom8;
            TaskFrom taskFrom9 = new TaskFrom("INFINI_WINDOW_DISPLAY_QUICKLY", 8);
            INFINI_WINDOW_DISPLAY_QUICKLY = taskFrom9;
            TaskFrom taskFrom10 = new TaskFrom("INFINI_PRODUCT_SINGLE_COVER_TASK", 9);
            INFINI_PRODUCT_SINGLE_COVER_TASK = taskFrom10;
            TaskFrom taskFrom11 = new TaskFrom("SMART_BEAUTY", 10);
            SMART_BEAUTY = taskFrom11;
            TaskFrom taskFrom12 = new TaskFrom("PIXEL_MULTI_TEMPLATE", 11);
            PIXEL_MULTI_TEMPLATE = taskFrom12;
            TaskFrom taskFrom13 = new TaskFrom("AI_ERASE", 12);
            AI_ERASE = taskFrom13;
            TaskFrom taskFrom14 = new TaskFrom("AI_ENHANCE", 13);
            AI_ENHANCE = taskFrom14;
            TaskFrom taskFrom15 = new TaskFrom("IM_COVER_TASK", 14);
            IM_COVER_TASK = taskFrom15;
            TaskFrom taskFrom16 = new TaskFrom("NEW_LIVE_PHOTO", 15);
            NEW_LIVE_PHOTO = taskFrom16;
            TaskFrom[] taskFromArr = {taskFrom, taskFrom2, taskFrom3, taskFrom4, taskFrom5, taskFrom6, taskFrom7, taskFrom8, taskFrom9, taskFrom10, taskFrom11, taskFrom12, taskFrom13, taskFrom14, taskFrom15, taskFrom16};
            $VALUES = taskFromArr;
            $ENTRIES = EnumEntriesKt.enumEntries(taskFromArr);
        }

        public static TaskFrom valueOf(String str) {
            return (TaskFrom) Enum.valueOf(TaskFrom.class, str);
        }

        public TaskFrom(String str, int i) {
        }
    }

    public PreviewFrameConfig(float f, int i, int i2, Pair pair, TaskFrom taskFrom, boolean z) {
        this.LIZ = f;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = pair;
        this.LJ = taskFrom;
        this.LJFF = z;
    }
}
