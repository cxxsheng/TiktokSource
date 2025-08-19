package com.bytedance.android.livesdk.vscore_impl.component.tabs.utils;

import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes34.dex */
public final class TabSlardarMonitor {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Event {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Event[] $VALUES;
        public static final Event HorizonTabDialogDuration;
        public static final Event HybridTabLynxViewLoad;
        public static final Event MultiTabChange;
        public static final Event MultiTabDataLoad;
        public final LiveTracingMonitor.EventModule eventModule;
        public final String eventName;
        public final boolean extraALog;
        public final boolean reportInLocalTest;

        public Event() {
            throw null;
        }

        public static EnumEntries<Event> getEntries() {
            return $ENTRIES;
        }

        public final LiveTracingMonitor.EventModule getEventModule() {
            return this.eventModule;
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
            LiveTracingMonitor.EventModule eventModule = LiveTracingMonitor.EventModule.MULTI_TAB;
            Event event = new Event("HybridTabLynxViewLoad", 0, "live_multitab_webtab_load", eventModule, false, false, 12, null);
            HybridTabLynxViewLoad = event;
            Event event2 = new Event("MultiTabChange", 1, "live_multitab_page_selected", eventModule, false, false, 12, null);
            MultiTabChange = event2;
            Event event3 = new Event("MultiTabDataLoad", 2, "live_multitab_data_error", eventModule, false, false, 12, null);
            MultiTabDataLoad = event3;
            Event event4 = new Event("HorizonTabDialogDuration", 3, "live_multitab_horizontal_duration", eventModule, false, false, 12, null);
            HorizonTabDialogDuration = event4;
            Event[] eventArr = {event, event2, event3, event4};
            $VALUES = eventArr;
            $ENTRIES = EnumEntriesKt.enumEntries(eventArr);
        }

        public static Event valueOf(String str) {
            return (Event) Enum.valueOf(Event.class, str);
        }

        public Event(String str, int i, String str2, LiveTracingMonitor.EventModule eventModule, boolean z, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            z = (i2 & 4) != 0 ? false : z;
            z2 = (i2 & 8) != 0 ? true : z2;
            this.eventName = str2;
            this.eventModule = eventModule;
            this.extraALog = z;
            this.reportInLocalTest = z2;
        }
    }
}
