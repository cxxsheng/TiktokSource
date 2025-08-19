package com.bytedance.android.livesdk.vscore_impl.component.tabs.utils;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class TabTeaMonitor {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes34.dex */
    public static final class Event {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Event[] $VALUES;
        public static final Event HorizonTabDialogDuration;
        public static final Event HybridTabLynxViewLoad;
        public static final Event MultiTabDataLoad;
        public final String eventName;
        public final boolean extraALog;
        public final boolean reportInLocalTest;

        public Event() {
            throw null;
        }

        public static EnumEntries<Event> getEntries() {
            return $ENTRIES;
        }

        public final String getEventName() {
            return this.eventName;
        }

        public final boolean getExtraALog() {
            return this.extraALog;
        }

        public final boolean getReportInLocalTest() {
            return this.reportInLocalTest;
        }

        public static Event[] values() {
            return (Event[]) $VALUES.clone();
        }

        static {
            Event event = new Event("HybridTabLynxViewLoad", 0, "live_multitab_webtab_load", false, false, 6, null);
            HybridTabLynxViewLoad = event;
            Event event2 = new Event("HorizonTabDialogDuration", 1, "live_multitab_horizontal_duration", false, false, 6, null);
            HorizonTabDialogDuration = event2;
            Event event3 = new Event("MultiTabDataLoad", 2, "live_multitab_data_error", false, false, 6, null);
            MultiTabDataLoad = event3;
            Event[] eventArr = {event, event2, event3};
            $VALUES = eventArr;
            $ENTRIES = EnumEntriesKt.enumEntries(eventArr);
        }

        public static Event valueOf(String str) {
            return (Event) Enum.valueOf(Event.class, str);
        }

        public Event(String str, int i, String str2, boolean z, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            z = (i2 & 2) != 0 ? false : z;
            z2 = (i2 & 4) != 0 ? true : z2;
            this.eventName = str2;
            this.extraALog = z;
            this.reportInLocalTest = z2;
        }
    }

    public static void LIZ(String key, String value, HashMap map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            if (!map.containsKey(key)) {
                map.put(key, value);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.vsc.com3.tab3.ut.tab55", "safpu", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("TabTeaMonitor", e);
        }
    }
}
