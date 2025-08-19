package com.ss.android.ugc.playerkit.utils;

import X.C20059413Tx;
import X.ComponentCallbacksC20119413h7;
import android.content.Context;
import android.graphics.Point;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;

/* loaded from: classes36.dex */
public class ScreenUtils {
    public static boolean LIZ;
    public static int LIZIZ;
    public static int LIZJ;

    static {
        LIZIZ(null);
    }

    public static void LIZIZ(Context context) {
        if (LIZ) {
            return;
        }
        if (context != null || (context = C20059413Tx.LIZ) != null) {
            context.getApplicationContext().registerComponentCallbacks(new ComponentCallbacksC20119413h7());
            LIZ = true;
        }
    }

    public static int LIZ(Context context) {
        DisplayMetrics displayMetrics;
        Display defaultDisplay;
        LIZIZ(context);
        int i = LIZIZ;
        if (i != 0 || context == null) {
            return i;
        }
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
            Point point = new Point();
            defaultDisplay.getSize(point);
            LIZIZ = point.x;
            LIZJ = point.y;
        }
        if ((LIZIZ == 0 || LIZJ == 0) && (displayMetrics = context.getResources().getDisplayMetrics()) != null) {
            LIZIZ = displayMetrics.widthPixels;
            LIZJ = displayMetrics.heightPixels;
        }
        return LIZIZ;
    }

    public static int getScreenHeight(Context context) {
        DisplayMetrics displayMetrics;
        Display defaultDisplay;
        LIZIZ(context);
        int i = LIZJ;
        if (i != 0 || context == null) {
            return i;
        }
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
            Point point = new Point();
            defaultDisplay.getSize(point);
            LIZIZ = point.x;
            LIZJ = point.y;
        }
        if ((LIZIZ == 0 || LIZJ == 0) && (displayMetrics = context.getResources().getDisplayMetrics()) != null) {
            LIZIZ = displayMetrics.widthPixels;
            LIZJ = displayMetrics.heightPixels;
        }
        return LIZJ;
    }
}
