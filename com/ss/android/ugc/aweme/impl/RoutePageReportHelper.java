package com.ss.android.ugc.aweme.impl;

import X.C1256340ign;
import X.C1256350igo;
import android.app.Activity;
import com.ss.android.ugc.aweme.interfaces.IRoutePageReportHelper;
import com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class RoutePageReportHelper implements IRoutePageReportHelper {
    public static final Lazy<IRouteMonitorApi> LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS324S0000000_26.get$arr$(420));
    public static C1256340ign LIZLLL;
    public int LIZ;
    public boolean LIZIZ = true;

    @Override // com.ss.android.ugc.aweme.interfaces.IRoutePageReportHelper
    public final void addDataArrivedStage(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (this.LIZIZ && this.LIZ <= 0) {
            C1256350igo.LIZ().LJIIL(activity, "dataArrived", null);
            this.LIZ++;
        }
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IRoutePageReportHelper
    public final void addContentShowStage(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (this.LIZIZ && this.LIZ <= 1) {
            C1256350igo.LIZ().LJIIL(activity, "contentShow", null);
            LIZ(0, activity, "", true);
            this.LIZ++;
        }
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IRoutePageReportHelper
    public final void addDataFailedStage(Activity activity, int i, String errorMsg) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        if (this.LIZIZ && this.LIZ <= 0) {
            LIZ(i, activity, errorMsg, false);
            this.LIZ++;
        }
    }

    public final void LIZ(int i, Activity activity, String str, boolean z) {
        if (!this.LIZIZ) {
            return;
        }
        if (z) {
            C1256350igo.LIZ().LJJIIZ(activity);
        } else {
            C1256350igo.LIZ().LJJJJ(activity, i, str);
        }
        LIZLLL = null;
        this.LIZIZ = false;
    }
}
