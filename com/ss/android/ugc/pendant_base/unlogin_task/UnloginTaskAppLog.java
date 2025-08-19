package com.ss.android.ugc.pendant_base.unlogin_task;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class UnloginTaskAppLog {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class BarType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ BarType[] $VALUES;
        public static final BarType LUCKY_BAG;
        public static final BarType PROGRESS_BAR;
        public final String type;

        public static EnumEntries<BarType> getEntries() {
            return $ENTRIES;
        }

        public final String getType() {
            return this.type;
        }

        public static BarType[] values() {
            return (BarType[]) $VALUES.clone();
        }

        static {
            BarType barType = new BarType("PROGRESS_BAR", 0, "progress_bar");
            PROGRESS_BAR = barType;
            BarType barType2 = new BarType("LUCKY_BAG", 1, "lucky_bag");
            LUCKY_BAG = barType2;
            BarType[] barTypeArr = {barType, barType2};
            $VALUES = barTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(barTypeArr);
        }

        public static BarType valueOf(String str) {
            return (BarType) Enum.valueOf(BarType.class, str);
        }

        public BarType(String str, int i, String str2) {
            this.type = str2;
        }
    }

    public static void LIZ(BarType barType, boolean z) {
        Intrinsics.checkNotNullParameter(barType, "barType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("type", barType.getType());
        eventMapBuilderNewBuilder.appendParam("is_done_watch_video_task", z ? 1 : 0);
        TrackerAttributionWrapper.LIZJ("not_login_bar_click", "com.ss.android.ugc.pendant_base.unlogin_task.UnloginTaskAppLog", "com.ss.android.ugc.pendant_base.unlogin_task.UnloginTaskAppLog", "mobBarClick", "(Lcom/ss/android/ugc/pendant_base/unlogin_task/UnloginTaskAppLog$BarType;Z)V", "0", eventMapBuilderNewBuilder.builder());
    }

    public static void LIZIZ(BarType barType, boolean z) {
        Intrinsics.checkNotNullParameter(barType, "barType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("type", barType.getType());
        eventMapBuilderNewBuilder.appendParam("is_done_watch_video_task", z ? 1 : 0);
        TrackerAttributionWrapper.LIZJ("not_login_bar_show", "com.ss.android.ugc.pendant_base.unlogin_task.UnloginTaskAppLog", "com.ss.android.ugc.pendant_base.unlogin_task.UnloginTaskAppLog", "mobBarShow", "(Lcom/ss/android/ugc/pendant_base/unlogin_task/UnloginTaskAppLog$BarType;Z)V", "0", eventMapBuilderNewBuilder.builder());
    }
}
