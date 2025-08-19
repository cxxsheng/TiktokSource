package com.ss.android.ugc.aweme.interfaces;

import android.app.Activity;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class RoutePageReportHelperDefault implements IRoutePageReportHelper {
    public static final Companion Companion = new Companion();
    public static final RoutePageReportHelperDefault instance = new RoutePageReportHelperDefault();

    @JvmStatic
    public static final RoutePageReportHelperDefault getInstance() {
        return Companion.getInstance();
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IRoutePageReportHelper
    public void addContentShowStage(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IRoutePageReportHelper
    public void addDataArrivedStage(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IRoutePageReportHelper
    public void addDataFailedStage(Activity activity, int i, String errorMsg) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
    }

    public static final class Companion {
        @JvmStatic
        public static /* synthetic */ void getInstance$annotations() {
        }

        @JvmStatic
        public final RoutePageReportHelperDefault getInstance() {
            return RoutePageReportHelperDefault.instance;
        }
    }
}
