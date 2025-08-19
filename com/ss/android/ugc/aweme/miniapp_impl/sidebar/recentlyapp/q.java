package com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp;

import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class q {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ() {
        String strCurrentShowTab;
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility == null || (strCurrentShowTab = bottomTabAbility.currentShowTab()) == null) {
            strCurrentShowTab = "homepage_home";
        }
        int iHashCode = strCurrentShowTab.hashCode();
        if (iHashCode != -376425896) {
            if (iHashCode != 910467728) {
                if (iHashCode == 1491203484 && strCurrentShowTab.equals("homepage_notification")) {
                    return "notice_function";
                }
                return "homepage";
            }
            strCurrentShowTab.equals("homepage_home");
            return "homepage";
        }
        if (strCurrentShowTab.equals("homepage_profile")) {
            return "sidebar_function";
        }
        return "homepage";
    }

    public static void LIZIZ(long j, String fromCache, String location) {
        Intrinsics.checkNotNullParameter(fromCache, "fromCache");
        Intrinsics.checkNotNullParameter(location, "location");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("duration", j);
        eventMapBuilderNewBuilder.appendParam("from_cache", fromCache);
        eventMapBuilderNewBuilder.appendParam("location", location);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_home_sidebar_fmp_monitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.SideBarEventReport", "com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.SideBarEventReport", "mpHomeSidebarFmpMonitor", "(JLjava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZJ(long j, String fromCache, String location) {
        Intrinsics.checkNotNullParameter(fromCache, "fromCache");
        Intrinsics.checkNotNullParameter(location, "location");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("duration", j);
        eventMapBuilderNewBuilder.appendParam("from_cache", fromCache);
        eventMapBuilderNewBuilder.appendParam("location", location);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_home_sidebar_update_monitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.SideBarEventReport", "com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.SideBarEventReport", "mpHomeSidebarUpdateMonitor", "(JLjava/lang/String;Ljava/lang/String;)V", "0");
    }
}
