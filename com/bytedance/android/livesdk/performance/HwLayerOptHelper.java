package com.bytedance.android.livesdk.performance;

import X.C1613760rzH;
import com.bytedance.android.livesdk.config.SSettingKey;

/* loaded from: classes27.dex */
public class HwLayerOptHelper {
    public static final C1613760rzH LIZ = new SSettingKey<C1613760rzH>() { // from class: X.0rzI
        {
            new C1613760rzH();
            new C1613760rzH();
        }
    }.getValue();

    public static boolean commentWidgetEnable() {
        C1613760rzH c1613760rzH = LIZ;
        if (c1613760rzH.LIZ && c1613760rzH.LIZIZ) {
            return true;
        }
        return false;
    }

    public static boolean liveRoomUserInfoWidgetEnable() {
        C1613760rzH c1613760rzH = LIZ;
        if (c1613760rzH.LIZ && c1613760rzH.LIZJ) {
            return true;
        }
        return false;
    }

    public static boolean liveRoomWatchUserWidgetEnable() {
        C1613760rzH c1613760rzH = LIZ;
        if (c1613760rzH.LIZ && c1613760rzH.LIZLLL) {
            return true;
        }
        return false;
    }

    public static boolean newLiveDrawerEntranceWidgetEnable() {
        C1613760rzH c1613760rzH = LIZ;
        if (c1613760rzH.LIZ && c1613760rzH.LJ) {
            return true;
        }
        return false;
    }
}
