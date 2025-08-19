package com.ss.android.ugc.aweme.im.service.service;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class EnterMessageListActivityParams implements Serializable {
    public String enterFrom;
    public String exitMethod;

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getExitMethod() {
        return this.exitMethod;
    }

    public final String getMobEnterFrom() {
        if (Intrinsics.areEqual(this.enterFrom, "from_hubble_homepage_sidebar")) {
            return "personal_navigation";
        }
        if (Intrinsics.areEqual(this.enterFrom, "from_hubble_homepage")) {
            return "homepage_search_home";
        }
        return null;
    }

    public final String getEnterMethodForMob() {
        if (!Intrinsics.areEqual(this.enterFrom, "from_top_window_familiar") && !Intrinsics.areEqual(this.enterFrom, "from_top_window_feed")) {
            if (!Intrinsics.areEqual(this.enterFrom, "from_global_plane_profiler") && !Intrinsics.areEqual(this.enterFrom, "from_global_plane_familiar") && !Intrinsics.areEqual(this.enterFrom, "from_global_plane_feed")) {
                if (!Intrinsics.areEqual(this.enterFrom, "from_left_swipe_feed") && !Intrinsics.areEqual(this.enterFrom, "from_left_swipe_familiar")) {
                    if (!Intrinsics.areEqual(this.enterFrom, "from_hubble_homepage_sidebar") && !Intrinsics.areEqual(this.enterFrom, "from_hubble_homepage")) {
                        return null;
                    }
                    return "click";
                }
                return "air_message_slide";
            }
            return "air_message_click";
        }
        return "skylight_slide";
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setExitMethod(String str) {
        this.exitMethod = str;
    }
}
