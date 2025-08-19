package com.ss.android.ugc.aweme.utils;

import X.InterfaceC1181330gjo;
import Y.AConsumerS113S0100000_26;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.discover.absettings.SearchResultActivityLimitExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAbPreloadExp;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS384S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchResultActivityStack {
    public static final LinkedList<WeakReference<Activity>> LIZ = new LinkedList<>();
    public static final int LIZIZ;
    public static int LIZJ;
    public static Disposable LIZLLL;
    public static Disposable LJ;

    static {
        int intValue;
        Lazy lazy = SearchResultActivityLimitExperiment.LIZ;
        if (SearchAbPreloadExp.LIZIZ) {
            intValue = ((Number) SearchResultActivityLimitExperiment.LIZ.getValue()).intValue();
        } else {
            intValue = ABManager.getInstance().getIntValue(true, "search_result_activity_limit", 31744, 10);
        }
        LIZIZ = intValue;
    }

    @Deprecated(message = "不要再调这个东西了")
    public static InterfaceC1181330gjo LIZ() {
        LinkedList<WeakReference<Activity>> linkedList = LIZ;
        if (linkedList.isEmpty()) {
            return null;
        }
        for (int size = linkedList.size() - 1; -1 < size; size--) {
            ComponentCallbacks2 componentCallbacks2 = (Activity) LIZ.get(size).get();
            if (componentCallbacks2 instanceof InterfaceC1181330gjo) {
                return (InterfaceC1181330gjo) componentCallbacks2;
            }
        }
        return null;
    }

    public static void LIZIZ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (LIZ.isEmpty()) {
            AppMonitor appMonitor = AppMonitor.INSTANCE;
            LIZLLL = appMonitor.getActivityCreatedObSync().subscribe(new AConsumerS113S0100000_26(AFLambdaS384S0000000_26.get$arr$(108), 56));
            LJ = appMonitor.getActivityDestroyedObSync().subscribe(new AConsumerS113S0100000_26(AFLambdaS384S0000000_26.get$arr$(109), 56));
        }
    }
}
