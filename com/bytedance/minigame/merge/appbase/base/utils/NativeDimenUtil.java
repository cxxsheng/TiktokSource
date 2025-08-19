package com.bytedance.minigame.merge.appbase.base.utils;

import android.app.Application;
import android.graphics.Point;
import android.view.WindowManager;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;

/* loaded from: classes3.dex */
public class NativeDimenUtil {
    public static float sDensity = -1.0f;
    public static int sDeviceHeight = -1;
    public static int sDeviceWidth = -1;
    public static float sHeightFocus;

    public static void init() {
        if (sDeviceWidth < 0) {
            Application hostApplication = HostAppInfoUtil.getHostApplication();
            WindowManager windowManager = (WindowManager) hostApplication.getSystemService("window");
            Point point = new Point();
            windowManager.getDefaultDisplay().getSize(point);
            int i = point.x;
            sDeviceWidth = i;
            int i2 = point.y;
            sDeviceHeight = i2;
            sHeightFocus = (i2 * 1.0f) / i;
            sDensity = hostApplication.getResources().getDisplayMetrics().density;
        }
    }

    public static int floatToInt(float f) {
        return Math.round(f);
    }

    public static int convertPxToRx(int i) {
        init();
        return floatToInt(i / sDensity);
    }

    public static int convertRxToPx(double d) {
        init();
        return floatToInt(((float) d) * sDensity);
    }

    public static int convertRxToPxVertical(int i) {
        init();
        return (int) (convertRxToPx(i) * sHeightFocus);
    }
}
