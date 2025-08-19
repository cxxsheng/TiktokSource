package com.bytedance.android.livesdk.vscore_impl.component.tabs;

import X.AnonymousClass0701;
import X.C1886207Kf;
import X.C1888207Kz;
import X.C274780Aj3;
import X.InterfaceC1886907Km;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.vscore_api.tab.MultiTabType;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.popup.MultiTabBubbleManager;
import com.bytedance.android.livesdkapi.depend.model.live.vs.MultiTab;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class TabLogHelper {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LoadStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LoadStatus[] $VALUES;
        public static final LoadStatus CANCEL;
        public static final LoadStatus FAILED;
        public static final LoadStatus START;
        public static final LoadStatus SUCCESS;

        public static EnumEntries<LoadStatus> getEntries() {
            return $ENTRIES;
        }

        public static LoadStatus[] values() {
            return (LoadStatus[]) $VALUES.clone();
        }

        static {
            LoadStatus loadStatus = new LoadStatus("START", 0);
            START = loadStatus;
            LoadStatus loadStatus2 = new LoadStatus("SUCCESS", 1);
            SUCCESS = loadStatus2;
            LoadStatus loadStatus3 = new LoadStatus("FAILED", 2);
            FAILED = loadStatus3;
            LoadStatus loadStatus4 = new LoadStatus("CANCEL", 3);
            CANCEL = loadStatus4;
            LoadStatus[] loadStatusArr = {loadStatus, loadStatus2, loadStatus3, loadStatus4};
            $VALUES = loadStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(loadStatusArr);
        }

        public static LoadStatus valueOf(String str) {
            return (LoadStatus) Enum.valueOf(LoadStatus.class, str);
        }

        public LoadStatus(String str, int i) {
        }
    }

    public static void LIZIZ(String eventName, Map logMap) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(logMap);
        AnonymousClass0701.LJIIJJI().sendLog(eventName, linkedHashMap, Integer.TYPE, C274780Aj3.class);
    }

    public static void LIZJ(List list, InterfaceC1886907Km tabLogger) {
        String str;
        Intrinsics.checkNotNullParameter(tabLogger, "tabLogger");
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C1886207Kf c1886207Kf = (C1886207Kf) it.next();
                Pair[] pairArr = new Pair[3];
                String str2 = c1886207Kf.LIZJ;
                if (str2 == null) {
                    str2 = "";
                }
                pairArr[0] = TuplesKt.to("tab_title", str2);
                C1888207Kz c1888207Kz = MultiTabType.Companion;
                long j = c1886207Kf.LIZIZ;
                c1888207Kz.getClass();
                pairArr[1] = TuplesKt.to("tab_type", C1888207Kz.LIZ(j).getLogParam());
                LinkedList<MultiTab.Bubble> linkedList = MultiTabBubbleManager.LIZ;
                if (MultiTabBubbleManager.LIZ(c1886207Kf.LIZIZ)) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                pairArr[2] = TuplesKt.to("is_bubble", str);
                tabLogger.LIZIZ(MapsKt__MapsKt.mutableMapOf(pairArr));
            }
        }
    }

    public static void LIZ(LoadStatus loadStatus, DataCenter dataCenter, Map map) {
        String str;
        Intrinsics.checkNotNullParameter(loadStatus, "loadStatus");
        if (dataCenter != null && DataCenterExtensionsKt.LIZJ(dataCenter)) {
            if (DataCenterExtensionsKt.LJ(dataCenter).isMergeFirstShow()) {
                str = "vs_first_show_merge";
            } else {
                str = "vs_live_merge";
            }
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("stream_type", str), TuplesKt.to("load_status", String.valueOf(loadStatus.ordinal())));
            if (map != null) {
                mapMutableMapOf.putAll(map);
            }
            LIZIZ("livesdk_live_tab_load_status", mapMutableMapOf);
        }
    }
}
