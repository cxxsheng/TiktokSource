package com.ss.android.ugc.pendant_base.ad_coins_task;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class AdCoinsTaskApplog {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class BarType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ BarType[] $VALUES;
        public static final BarType CAPSULE;
        public static final BarType EXPAND;
        public static final BarType SPEED;
        public final String tyep;

        public static EnumEntries<BarType> getEntries() {
            return $ENTRIES;
        }

        public final String getTyep() {
            return this.tyep;
        }

        public static BarType[] values() {
            return (BarType[]) $VALUES.clone();
        }

        static {
            BarType barType = new BarType("CAPSULE", 0, "capsule");
            CAPSULE = barType;
            BarType barType2 = new BarType("EXPAND", 1, "expand");
            EXPAND = barType2;
            BarType barType3 = new BarType("SPEED", 2, "capsule");
            SPEED = barType3;
            BarType[] barTypeArr = {barType, barType2, barType3};
            $VALUES = barTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(barTypeArr);
        }

        public static BarType valueOf(String str) {
            return (BarType) Enum.valueOf(BarType.class, str);
        }

        public BarType(String str, int i, String str2) {
            this.tyep = str2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ClickPosition {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ClickPosition[] $VALUES;
        public static final ClickPosition ICON;
        public static final ClickPosition NOTICE;
        public final String position;

        public static EnumEntries<ClickPosition> getEntries() {
            return $ENTRIES;
        }

        public final String getPosition() {
            return this.position;
        }

        public static ClickPosition[] values() {
            return (ClickPosition[]) $VALUES.clone();
        }

        static {
            ClickPosition clickPosition = new ClickPosition("NOTICE", 0, "notice");
            NOTICE = clickPosition;
            ClickPosition clickPosition2 = new ClickPosition("ICON", 1, "pendant");
            ICON = clickPosition2;
            ClickPosition[] clickPositionArr = {clickPosition, clickPosition2};
            $VALUES = clickPositionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(clickPositionArr);
        }

        public static ClickPosition valueOf(String str) {
            return (ClickPosition) Enum.valueOf(ClickPosition.class, str);
        }

        public ClickPosition(String str, int i, String str2) {
            this.position = str2;
        }
    }

    public static void LIZ(BarType barType) {
        Intrinsics.checkNotNullParameter(barType, "barType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("bar_type", barType.getTyep());
        eventMapBuilderNewBuilder.appendParam("task_id", "1007");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("gold_read_progress_bar_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.pendant_base.ad_coins_task.AdCoinsTaskApplog", "com.ss.android.ugc.pendant_base.ad_coins_task.AdCoinsTaskApplog", "mobPendantShow", "(Lcom/ss/android/ugc/pendant_base/ad_coins_task/AdCoinsTaskApplog$BarType;)V", "0");
    }
}
