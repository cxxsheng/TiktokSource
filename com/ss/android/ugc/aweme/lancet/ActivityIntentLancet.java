package com.ss.android.ugc.aweme.lancet;

import X.C458330HrQ;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.PersistableBundle;
import com.ss.android.ugc.aweme.intent.RebuildLaunchActivity;
import com.ss.android.ugc.aweme.main.MainPageServiceImpl;
import me.ele.lancet.base.Origin;

/* loaded from: classes3.dex */
public class ActivityIntentLancet {
    public static void log(Object obj) {
    }

    public void callActivityOnDestroy(Activity activity) {
        Origin.callVoid();
        C458330HrQ.LIZIZ(activity);
    }

    public void callActivityOnResume(Activity activity) {
        Origin.callVoid();
        C458330HrQ.LIZJ(activity);
    }

    public void callActivityOnCreate(Activity activity, Bundle bundle) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        C458330HrQ.LIZ(activity, bundle);
        Origin.callVoid();
    }

    public void callActivityOnSaveInstanceState(Activity activity, Bundle bundle) throws NoSuchFieldException, SecurityException {
        Origin.callVoid();
        C458330HrQ.LIZLLL(activity, bundle);
    }

    public void callActivityOnNewIntent(Activity activity, Intent intent) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (C458330HrQ.LIZ) {
            C458330HrQ.LJFF(intent);
        }
        Origin.callVoid();
    }

    public void callActivityOnSaveInstanceState(Activity activity, Bundle bundle, PersistableBundle persistableBundle) throws NoSuchFieldException, SecurityException {
        Origin.callVoid();
        C458330HrQ.LIZLLL(activity, bundle);
    }

    public Intent wrapIntent(Object obj, Intent intent, int i) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Intent intent2 = (Intent) Origin.call();
        Intent intentLJ = C458330HrQ.LJ(intent2);
        if (intentLJ != null) {
            return intentLJ;
        }
        return intent2;
    }

    public Activity newActivity(ClassLoader classLoader, String str, Intent intent) {
        Class cls;
        if (C458330HrQ.LIZLLL == null) {
            C458330HrQ.LIZLLL = MainPageServiceImpl.LIZJ().getMainActivityClass();
        }
        if (str != null && (cls = C458330HrQ.LIZLLL) != null && !str.equals(cls.getName()) && C458330HrQ.LJIIIIZZ(intent)) {
            str = RebuildLaunchActivity.class.getName();
        }
        log(str);
        int i = Origin.LIZ;
        return (Activity) new Object();
    }
}
