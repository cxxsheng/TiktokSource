package com.bytedance.android.livesdk.vscore_impl.component.tabs.utils;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public final class TabTraceMonitor {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Event {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Event[] $VALUES;
        public static final Event HorizonTabDialogShow;
        public static final Event MultiTabChange;
        public static final Event MultitabLoad;
        public final String businessType;
        public final String eventType;
        public final boolean needRoomCommonParams;
        public final String productId;

        public static EnumEntries<Event> getEntries() {
            return $ENTRIES;
        }

        public final String getBusinessType() {
            return this.businessType;
        }

        public final String getEventType() {
            return this.eventType;
        }

        public final boolean getNeedRoomCommonParams() {
            return this.needRoomCommonParams;
        }

        public final String getProductId() {
            return this.productId;
        }

        public static Event[] values() {
            return (Event[]) $VALUES.clone();
        }

        static {
            Event event = new Event("MultiTabChange", 0, "live_multitab_page_selected", null, null, false, 14, null);
            MultiTabChange = event;
            Event event2 = new Event("HorizonTabDialogShow", 1, "live_multitab_horizontal_show", null, null, false, 14, null);
            HorizonTabDialogShow = event2;
            Event event3 = new Event("MultitabLoad", 2, "live_multitab_load", null, null, false, 14, null);
            MultitabLoad = event3;
            Event[] eventArr = {event, event2, event3};
            $VALUES = eventArr;
            $ENTRIES = EnumEntriesKt.enumEntries(eventArr);
        }

        public static Event valueOf(String str) {
            return (Event) Enum.valueOf(Event.class, str);
        }

        public Event(String str, int i, String str2, String str3, String str4, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            str3 = (i2 & 2) != 0 ? "live_multitab" : str3;
            str4 = (i2 & 4) != 0 ? "webcast_client_community" : str4;
            z = (i2 & 8) != 0 ? true : z;
            this.eventType = str2;
            this.businessType = str3;
            this.productId = str4;
            this.needRoomCommonParams = z;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class MultitabLinkEvent {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ MultitabLinkEvent[] $VALUES;
        public static final MultitabLinkEvent MultiTabLoadStart;
        public static final MultitabLinkEvent MultitabContainerAddHybrid;
        public static final MultitabLinkEvent MultitabContainerAddHybridAlreadyExist;
        public static final MultitabLinkEvent MultitabContainerAddHybridInwindow;
        public static final MultitabLinkEvent MultitabContainerInit;
        public static final MultitabLinkEvent MultitabHybridfragmentInit;
        public static final MultitabLinkEvent MultitabLoadDataInit;
        public static final MultitabLinkEvent MultitabLoadNeedSelectTabId;
        public static final MultitabLinkEvent MultitabNativeTabInit;
        public static final MultitabLinkEvent MultitabPerformance;
        public static final MultitabLinkEvent MultitabWebtabLoad;
        public static final MultitabLinkEvent MultitabWebtabNotify;
        public final String eventType;

        public static EnumEntries<MultitabLinkEvent> getEntries() {
            return $ENTRIES;
        }

        public final String getEventType() {
            return this.eventType;
        }

        public static MultitabLinkEvent[] values() {
            return (MultitabLinkEvent[]) $VALUES.clone();
        }

        static {
            MultitabLinkEvent multitabLinkEvent = new MultitabLinkEvent("MultiTabLoadStart", 0, "live_multitab_load_start");
            MultiTabLoadStart = multitabLinkEvent;
            MultitabLinkEvent multitabLinkEvent2 = new MultitabLinkEvent("MultitabLoadDataInit", 1, "live_multitab_load_data_init");
            MultitabLoadDataInit = multitabLinkEvent2;
            MultitabLinkEvent multitabLinkEvent3 = new MultitabLinkEvent("MultitabLoadNeedSelectTabId", 2, "live_multitab_load_needselect_tabId");
            MultitabLoadNeedSelectTabId = multitabLinkEvent3;
            MultitabLinkEvent multitabLinkEvent4 = new MultitabLinkEvent("MultitabPerformance", 3, "live_multitab_performance");
            MultitabPerformance = multitabLinkEvent4;
            MultitabLinkEvent multitabLinkEvent5 = new MultitabLinkEvent("MultitabContainerInit", 4, "live_multitab_container_init");
            MultitabContainerInit = multitabLinkEvent5;
            MultitabLinkEvent multitabLinkEvent6 = new MultitabLinkEvent("MultitabHybridfragmentInit", 5, "live_multitab_hybridfragment_init");
            MultitabHybridfragmentInit = multitabLinkEvent6;
            MultitabLinkEvent multitabLinkEvent7 = new MultitabLinkEvent("MultitabContainerAddHybrid", 6, "live_multitab_container_add_hybrid");
            MultitabContainerAddHybrid = multitabLinkEvent7;
            MultitabLinkEvent multitabLinkEvent8 = new MultitabLinkEvent("MultitabContainerAddHybridAlreadyExist", 7, "live_multitab_container_add_hybrid_alreadyexist");
            MultitabContainerAddHybridAlreadyExist = multitabLinkEvent8;
            MultitabLinkEvent multitabLinkEvent9 = new MultitabLinkEvent("MultitabContainerAddHybridInwindow", 8, "live_multitab_container_add_hybrid_inwindow");
            MultitabContainerAddHybridInwindow = multitabLinkEvent9;
            MultitabLinkEvent multitabLinkEvent10 = new MultitabLinkEvent("MultitabNativeTabInit", 9, "live_multitab_native_tab_init");
            MultitabNativeTabInit = multitabLinkEvent10;
            MultitabLinkEvent multitabLinkEvent11 = new MultitabLinkEvent("MultitabWebtabLoad", 10, "live_multitab_webtab_load");
            MultitabWebtabLoad = multitabLinkEvent11;
            MultitabLinkEvent multitabLinkEvent12 = new MultitabLinkEvent("MultitabWebtabNotify", 11, "live_multitab_webtab_notify_failed");
            MultitabWebtabNotify = multitabLinkEvent12;
            MultitabLinkEvent[] multitabLinkEventArr = {multitabLinkEvent, multitabLinkEvent2, multitabLinkEvent3, multitabLinkEvent4, multitabLinkEvent5, multitabLinkEvent6, multitabLinkEvent7, multitabLinkEvent8, multitabLinkEvent9, multitabLinkEvent10, multitabLinkEvent11, multitabLinkEvent12};
            $VALUES = multitabLinkEventArr;
            $ENTRIES = EnumEntriesKt.enumEntries(multitabLinkEventArr);
        }

        public static MultitabLinkEvent valueOf(String str) {
            return (MultitabLinkEvent) Enum.valueOf(MultitabLinkEvent.class, str);
        }

        public MultitabLinkEvent(String str, int i, String str2) {
            this.eventType = str2;
        }
    }

    public static void LIZ(JSONObject jSONObject, String key, String value) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            if (!jSONObject.has(key)) {
                jSONObject.put(key, value);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.vsc.com3.tab3.ut.tab56", "safpu", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("TabTraceMonitor", e);
        }
    }
}
