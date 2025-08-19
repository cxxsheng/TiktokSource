package com.ss.android.ugc.aweme.interfaces;

import android.app.Activity;

/* loaded from: classes15.dex */
public interface IRoutePageReportHelper {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    void addContentShowStage(Activity activity);

    void addDataArrivedStage(Activity activity);

    void addDataFailedStage(Activity activity, int i, String str);
}
