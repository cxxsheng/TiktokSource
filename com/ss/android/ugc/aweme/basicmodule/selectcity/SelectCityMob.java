package com.ss.android.ugc.aweme.basicmodule.selectcity;

import X.C1002310c54;
import X.C972830bJW;
import X.C985020bdB;
import com.bytedance.locallife.aweme.groupon.basic.mob.NearbyMobCommonManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class SelectCityMob {
    public final String LIZ;
    public final NearbyPageType LIZIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes14.dex */
    public static final class ClickPosition {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ClickPosition[] $VALUES;
        public static final ClickPosition ALPHABETICAL_NAVIGATION;
        public static final ClickPosition BACK_TO_TOP;
        public static final ClickPosition CANDIDATE_CITY;
        public static final ClickPosition CITY_LIST;
        public static final ClickPosition ENTER_KEYWORDS;
        public static final ClickPosition HISTORY_VISIT_CITY;
        public static final ClickPosition HOT_CITY;
        public static final ClickPosition LOCATION_CITY;
        public static final ClickPosition PAGE_CLOSE;
        public static final ClickPosition QUICK_ACCESS_CITY;
        public static final ClickPosition SEARCH_BOX;
        public static final ClickPosition SEARCH_BOX_CANCEL;
        public final String value;

        public static EnumEntries<ClickPosition> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static ClickPosition[] values() {
            return (ClickPosition[]) $VALUES.clone();
        }

        static {
            ClickPosition clickPosition = new ClickPosition("SEARCH_BOX", 0, "search_box");
            SEARCH_BOX = clickPosition;
            ClickPosition clickPosition2 = new ClickPosition("SEARCH_BOX_CANCEL", 1, "search_box_cancel");
            SEARCH_BOX_CANCEL = clickPosition2;
            ClickPosition clickPosition3 = new ClickPosition("ENTER_KEYWORDS", 2, "enter_keywords");
            ENTER_KEYWORDS = clickPosition3;
            ClickPosition clickPosition4 = new ClickPosition("CANDIDATE_CITY", 3, "candidate _city");
            CANDIDATE_CITY = clickPosition4;
            ClickPosition clickPosition5 = new ClickPosition("LOCATION_CITY", 4, "location_city");
            LOCATION_CITY = clickPosition5;
            ClickPosition clickPosition6 = new ClickPosition("HISTORY_VISIT_CITY", 5, "history_visit_city");
            HISTORY_VISIT_CITY = clickPosition6;
            ClickPosition clickPosition7 = new ClickPosition("HOT_CITY", 6, "hot_city");
            HOT_CITY = clickPosition7;
            ClickPosition clickPosition8 = new ClickPosition("QUICK_ACCESS_CITY", 7, "quick_access_city");
            QUICK_ACCESS_CITY = clickPosition8;
            ClickPosition clickPosition9 = new ClickPosition("BACK_TO_TOP", 8, "back_to_top");
            BACK_TO_TOP = clickPosition9;
            ClickPosition clickPosition10 = new ClickPosition("ALPHABETICAL_NAVIGATION", 9, "alphabetical_navigation");
            ALPHABETICAL_NAVIGATION = clickPosition10;
            ClickPosition clickPosition11 = new ClickPosition("CITY_LIST", 10, "city_list");
            CITY_LIST = clickPosition11;
            ClickPosition clickPosition12 = new ClickPosition("PAGE_CLOSE", 11, "page_close");
            PAGE_CLOSE = clickPosition12;
            ClickPosition[] clickPositionArr = {clickPosition, clickPosition2, clickPosition3, clickPosition4, clickPosition5, clickPosition6, clickPosition7, clickPosition8, clickPosition9, clickPosition10, clickPosition11, clickPosition12};
            $VALUES = clickPositionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(clickPositionArr);
        }

        public static ClickPosition valueOf(String str) {
            return (ClickPosition) Enum.valueOf(ClickPosition.class, str);
        }

        public ClickPosition(String str, int i, String str2) {
            this.value = str2;
        }
    }

    public final void LIZ(ClickPosition clickPosition) {
        Intrinsics.checkNotNullParameter(clickPosition, "clickPosition");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.LIZ);
        eventMapBuilderNewBuilder.appendParam("click_position", clickPosition.getValue());
        if (Intrinsics.areEqual(this.LIZ, "homepage_fresh")) {
            C972830bJW<NearbyMobCommonManager> c972830bJW = NearbyMobCommonManager.LJI;
            NearbyMobCommonManager nearbyMobCommonManagerLIZ = C985020bdB.LIZ(this.LIZIZ);
            if (nearbyMobCommonManagerLIZ != null) {
                eventMapBuilderNewBuilder.appendParam(nearbyMobCommonManagerLIZ.LIZJ());
            }
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("enter_homepage_fresh_city_change_click", mapBuilder);
    }

    public SelectCityMob(NearbyPageType pageType, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = enterFrom;
        this.LIZIZ = pageType;
    }
}
