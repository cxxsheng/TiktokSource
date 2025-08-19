package com.bytedance.squirtle.security.inlet.entry;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.bytedance.squirtle.security.inlet.monitor.InstrumentationHelper;

/* loaded from: classes50.dex */
public class InstrumentationEntry {
    public static void callActivityOnDestroy(Activity activity) {
        InstrumentationHelper.LIZIZ.LJ(activity);
    }

    public static void callActivityOnPause(Activity activity) {
        InstrumentationHelper.LIZIZ.callActivityOnPause(activity);
    }

    public static void callActivityOnResume(Activity activity) {
        InstrumentationHelper.LIZIZ.callActivityOnResume(activity);
    }

    public static void callActivityOnStart(Activity activity) {
        InstrumentationHelper.LIZIZ.LIZ(activity);
    }

    public static void callActivityOnStop(Activity activity) {
        InstrumentationHelper.LIZIZ.callActivityOnStop(activity);
    }

    public static void callActivityOnCreate(Activity activity, Bundle bundle) {
        InstrumentationHelper.LIZIZ.LJI(activity, bundle);
    }

    public static void callActivityOnNewIntent(Activity activity, Intent intent) {
        InstrumentationHelper.LIZIZ.LIZLLL(activity, intent);
    }

    public static void execStartActivity(Context context, Intent intent) {
        InstrumentationHelper.LIZIZ.LJII(context, intent);
    }

    public static void execStartActivity(Context context, Intent intent, int i) {
        InstrumentationHelper.LIZIZ.LJFF(context, intent, i);
    }

    public static void execStartActivity(Context context, Intent intent, Bundle bundle) {
        InstrumentationHelper.LIZIZ.LIZJ(context, intent, bundle);
    }

    public static void execStartActivity(Context context, Intent intent, int i, Bundle bundle) {
        InstrumentationHelper.LIZIZ.LIZIZ(context, intent, i, bundle);
    }
}
