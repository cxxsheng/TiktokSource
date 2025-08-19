package com.ss.android.ugc.aweme.lancet.ipc;

import android.content.Context;
import com.ss.android.ugc.aweme.ipc.IPCOpt;
import me.ele.lancet.base.Origin;

/* loaded from: classes9.dex */
public class ScreenInfoToolsLancet {
    public static int fullScreenHeight = -1;
    public static int navigationBarHeight = -1;
    public static int screenHeight = -1;
    public static int screenWidth = -1;

    public static int getFullScreenHeight(Context context) {
        if (fullScreenHeight != -1 && IPCOpt.optToolsScreen()) {
            if (IPCOpt.needCheck()) {
                IPCOpt.compareOpt("dm_screen_info_tools", String.valueOf(((Integer) Origin.call()).intValue()), String.valueOf(fullScreenHeight));
            }
            return fullScreenHeight;
        }
        int iIntValue = ((Integer) Origin.call()).intValue();
        fullScreenHeight = iIntValue;
        return iIntValue;
    }

    public static int getNavigationBarHeight(Context context) {
        if (navigationBarHeight != -1 && IPCOpt.optToolsScreen()) {
            if (IPCOpt.needCheck()) {
                IPCOpt.compareOpt("dm_screen_info_tools", String.valueOf(((Integer) Origin.call()).intValue()), String.valueOf(navigationBarHeight));
            }
            return navigationBarHeight;
        }
        int iIntValue = ((Integer) Origin.call()).intValue();
        navigationBarHeight = iIntValue;
        return iIntValue;
    }

    public static int getScreenHeight(Context context) {
        if (screenHeight != -1 && IPCOpt.optToolsScreen()) {
            if (IPCOpt.needCheck()) {
                IPCOpt.compareOpt("dm_screen_info_tools", String.valueOf(((Integer) Origin.call()).intValue()), String.valueOf(screenHeight));
            }
            return screenHeight;
        }
        int iIntValue = ((Integer) Origin.call()).intValue();
        screenHeight = iIntValue;
        return iIntValue;
    }

    public static int getScreenWidth(Context context) {
        if (screenWidth != -1 && IPCOpt.optToolsScreen()) {
            if (IPCOpt.needCheck()) {
                IPCOpt.compareOpt("dm_screen_info_tools", String.valueOf(((Integer) Origin.call()).intValue()), String.valueOf(screenWidth));
            }
            return screenWidth;
        }
        int iIntValue = ((Integer) Origin.call()).intValue();
        screenWidth = iIntValue;
        return iIntValue;
    }
}
