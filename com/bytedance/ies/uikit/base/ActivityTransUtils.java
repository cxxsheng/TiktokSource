package com.bytedance.ies.uikit.base;

import android.app.Activity;

/* loaded from: classes7.dex */
public class ActivityTransUtils {
    public static int SLIDE_IN_LEFT_NONE = 0;
    public static int SLIDE_IN_LEFT_NORMAL = 2130772674;
    public static int SLIDE_IN_LEFT_VIDEO = 2130772675;
    public static int SLIDE_IN_RIGHT_NONE = 0;
    public static int SLIDE_IN_RIGHT_NORMAL = 2130772672;
    public static int SLIDE_IN_RIGHT_VIDEO = 2130772678;
    public static int SLIDE_OUT_LEFT_NONE = 0;
    public static int SLIDE_OUT_LEFT_NORMAL = 2130772680;
    public static int SLIDE_OUT_LEFT_VIDEO = 2130772687;
    public static int SLIDE_OUT_RIGHT_NONE = 0;
    public static int SLIDE_OUT_RIGHT_NORMAL = 2130772683;
    public static int SLIDE_OUT_RIGHT_VIDEO = 2130772688;

    public static void finishActivityAnim(Activity activity, int i) {
        int i2;
        int i3;
        if (activity == null) {
            return;
        }
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        i2 = SLIDE_IN_LEFT_NORMAL;
                        i3 = SLIDE_OUT_RIGHT_NORMAL;
                    } else {
                        i2 = SLIDE_IN_RIGHT_NORMAL;
                        i3 = SLIDE_OUT_LEFT_NORMAL;
                    }
                } else {
                    i2 = SLIDE_IN_LEFT_VIDEO;
                    i3 = SLIDE_OUT_RIGHT_VIDEO;
                }
            } else {
                i2 = SLIDE_IN_LEFT_NONE;
                i3 = SLIDE_OUT_RIGHT_NONE;
            }
        } else {
            i2 = SLIDE_IN_LEFT_NORMAL;
            i3 = SLIDE_OUT_RIGHT_NORMAL;
        }
        if (activity instanceof SSActivity) {
            ((SSActivity) activity).superOverridePendingTransition(i2, i3);
        } else {
            activity.overridePendingTransition(i2, i3);
        }
    }

    public static void startActivityAnim(Activity activity, int i) {
        int i2;
        int i3;
        if (activity == null) {
            return;
        }
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        i2 = SLIDE_IN_RIGHT_NORMAL;
                        i3 = SLIDE_OUT_LEFT_NORMAL;
                    } else {
                        i2 = SLIDE_IN_LEFT_NORMAL;
                        i3 = SLIDE_OUT_RIGHT_NORMAL;
                    }
                } else {
                    i2 = SLIDE_IN_RIGHT_VIDEO;
                    i3 = SLIDE_OUT_LEFT_VIDEO;
                }
            } else {
                i2 = SLIDE_IN_RIGHT_NONE;
                i3 = SLIDE_OUT_LEFT_NONE;
            }
        } else {
            i2 = SLIDE_IN_RIGHT_NORMAL;
            i3 = SLIDE_OUT_LEFT_NORMAL;
        }
        if (activity instanceof SSActivity) {
            ((SSActivity) activity).superOverridePendingTransition(i2, i3);
        } else {
            activity.overridePendingTransition(i2, i3);
        }
    }
}
