package com.bytedance.android.livesdk.model;

import X.C2284871EOs;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LIVE_OFF_WEBCAST_TAB_API;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class TabRequestOptHelper {
    public static boolean boostHasRequestedTabApi;
    public static boolean hasEnteredRoomForSession;
    public static boolean hasOpenedTabPageForSession;

    static {
        new TabRequestOptHelper();
    }

    @JvmStatic
    public static final boolean canRequestTabForDelayInit() {
        if (LIVE_OFF_WEBCAST_TAB_API.INSTANCE.getValue().booleanValue() && C2284871EOs.LIZ.getValue().LIZ() == 1) {
            return false;
        }
        LIZ("delay_init");
        return true;
    }

    @JvmStatic
    public static final boolean canRequestTabForEnterRoom() {
        if (!LIVE_OFF_WEBCAST_TAB_API.INSTANCE.getValue().booleanValue() || hasEnteredRoomForSession || boostHasRequestedTabApi || C2284871EOs.LIZ.getValue().LIZIZ() != 1) {
            return false;
        }
        LIZ("enter_room");
        return true;
    }

    @JvmStatic
    public static final boolean canRequestTabForEnterTabPage() {
        if (LIVE_OFF_WEBCAST_TAB_API.INSTANCE.getValue().booleanValue()) {
            C2284871EOs c2284871EOs = C2284871EOs.LIZ;
            if (c2284871EOs.getValue().LIZIZ() != 0) {
                if (!boostHasRequestedTabApi && !hasOpenedTabPageForSession && c2284871EOs.getValue().LIZIZ() == 2) {
                    LIZ("open drawer");
                    return true;
                }
                return false;
            }
        }
        LIZ("drawer default");
        return true;
    }

    @JvmStatic
    public static final boolean canRequestTabForInit() {
        if (LIVE_OFF_WEBCAST_TAB_API.INSTANCE.getValue().booleanValue() && C2284871EOs.LIZ.getValue().LIZ() == 2) {
            return false;
        }
        LIZ("init");
        return true;
    }

    @JvmStatic
    public static final void LIZ(String time) {
        Intrinsics.checkNotNullParameter(time, "time");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("trigger request tab api when ");
        sb.append(time);
        ALogger.i("TabRequestOptHelper", StringBuilderCache.release(sb));
    }
}
