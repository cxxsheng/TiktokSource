package com.ss.android.ugc.aweme.homepage.smooth.preload;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class HomeTabPreloadMobHelper {
    static {
        new HomeTabPreloadMobHelper();
    }

    public static final class Event {
        public static final Event LIZ = new Event();
        public static final String LIZIZ = "home_tab_preload_status";

        public final String getHOME_TAB_PRELOAD_STATUS() {
            return LIZIZ;
        }
    }

    @JvmStatic
    public static final void mobGetCache(String tabId, boolean z) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        String home_tab_preload_status = Event.LIZ.getHOME_TAB_PRELOAD_STATUS();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("status", !z ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("tab_id", tabId);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(home_tab_preload_status, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.smooth.preload.HomeTabPreloadMobHelper", "com.ss.android.ugc.aweme.homepage.smooth.preload.HomeTabPreloadMobHelper", "mobGetCache", "(Ljava/lang/String;Z)V", ProfileManager.VERSION);
    }
}
