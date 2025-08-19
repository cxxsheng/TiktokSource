package com.bytedance.ies.ugc.appcontext;

import X.C0I26;
import X.C464120I1v;
import android.app.Activity;
import android.app.Application;
import android.content.res.Resources;

/* loaded from: classes3.dex */
public class ApplicationHolder {
    public static C0I26 sApplicationProvider;

    public static Application getApplication() {
        return ((C464120I1v) sApplicationProvider).LIZ;
    }

    public static Activity getCurrentActivity() {
        sApplicationProvider.getClass();
        return AppMonitor.INSTANCE.getCurrentActivity();
    }

    public static Resources getResources() {
        return ((C464120I1v) sApplicationProvider).LIZ.getResources();
    }

    public static void init(C0I26 c0i26) {
        sApplicationProvider = c0i26;
    }
}
