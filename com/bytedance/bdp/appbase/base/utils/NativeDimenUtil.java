package com.bytedance.bdp.appbase.base.utils;

import android.content.Context;
import android.graphics.Point;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;

/* loaded from: classes3.dex */
public class NativeDimenUtil {
    public static int LIZ = -1;
    public static float LIZIZ = 0.0f;
    public static float LIZJ = -1.0f;

    public static void LIZ() {
        if (LIZ < 0) {
            WindowManager windowManager = (WindowManager) ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication().getSystemService("window");
            DisplayMetrics displayMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
            Point point = new Point();
            windowManager.getDefaultDisplay().getSize(point);
            int i = point.x;
            LIZ = i;
            LIZIZ = (point.y * 1.0f) / i;
            LIZJ = displayMetrics.density;
        }
    }

    public static int convertPxToRx(int i) {
        LIZ();
        return Math.round(i / LIZJ);
    }

    public static int convertRxToPx(double d) {
        LIZ();
        return Math.round(((float) d) * LIZJ);
    }

    public static int convertRxToPxVertical(int i) {
        LIZ();
        return (int) (convertRxToPx(i) * LIZIZ);
    }

    public static float convertRxToSp(Context context, float f) {
        LIZ();
        return (f * LIZJ) / context.getResources().getDisplayMetrics().density;
    }
}
