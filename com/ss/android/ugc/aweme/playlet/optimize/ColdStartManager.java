package com.ss.android.ugc.aweme.playlet.optimize;

import X.C08E7;
import Y.AFunctionS465S0100000_33;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.hunter.utils.HunterUtilsKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.OpenResultCallback;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.playlet.api.PlayletDetailApi;
import com.ss.android.ugc.aweme.playlet.exp.PlayletColdStartExp;
import com.ss.android.ugc.aweme.playlet.service.PlayletTabService;
import com.ss.android.ugc.aweme.routemonitor.RouteMonitor;
import com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import io.reactivex.Observable;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS84S1000000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class ColdStartManager {
    public static C08E7 LJ;
    public static boolean LJI;
    public static long LJII;
    public static boolean LJIIIZ;
    public static boolean LJIIJ;
    public static boolean LJIIJJI;
    public static final ColdStartManager LIZ = new ColdStartManager();
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public static final MutableLiveData<Boolean> LIZJ = new MutableLiveData<>(Boolean.FALSE);
    public static final MutableLiveData<C08E7> LIZLLL = new MutableLiveData<>();
    public static String LJFF = "";
    public static String LJIIIIZZ = "";

    public static void LJII(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public static void LJ() {
        MutableLiveData<Boolean> mutableLiveData = LIZJ;
        Boolean value = mutableLiveData.getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value, bool)) {
            return;
        }
        mutableLiveData.postValue(bool);
    }

    public static String LIZJ() {
        if (PlayletTabService.LJJIJIIJI().LJIJJLI()) {
            return (String) PlayletColdStartExp.LJFF.getValue();
        }
        String str = (String) PlayletColdStartExp.LJIIIIZZ.getValue();
        if (str != null) {
            return str;
        }
        return (String) PlayletColdStartExp.LJFF.getValue();
    }

    public static void LJIIIIZZ() {
        LIZIZ.set(false);
        LJIIIZ = false;
        LJIIJ = false;
        LJ = null;
        LJFF = "";
        LIZJ.postValue(Boolean.FALSE);
        LIZLLL.postValue(null);
        LJI = false;
        LJII = 0L;
        LJIIIIZZ = "";
    }

    public static boolean LJFF(String str) {
        if (PlayletColdStartExp.LIZ() && Intrinsics.areEqual(str, "toufanglahuo")) {
            return true;
        }
        return false;
    }

    public static boolean LJI(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playletId:");
        sb.append(str);
        sb.append(" originId:");
        sb.append(LJIIIIZZ);
        sb.append(" originPlayletId:");
        sb.append(LJFF);
        LJII(StringBuilderCache.release(sb));
        if (!PlayletColdStartExp.LIZ() || !PlayletColdStartExp.LIZJ() || str == null || str.length() == 0 || Intrinsics.areEqual(str, LJFF) || !Intrinsics.areEqual(str, LJIIIIZZ)) {
            return false;
        }
        return true;
    }

    public static void LIZ(Uri uri, Function1 underTake) {
        String queryParameter;
        String queryParameter2;
        C08E7 c08e7;
        String str;
        Intrinsics.checkNotNullParameter(underTake, "underTake");
        if (!PlayletColdStartExp.LIZ()) {
            underTake.invoke(uri);
            return;
        }
        if (LJ != null && LJI) {
            String str2 = null;
            if (uri != null) {
                queryParameter = uri.getQueryParameter("from");
                if (queryParameter == null) {
                    queryParameter = uri.getQueryParameter("previous_page");
                }
            } else {
                queryParameter = null;
            }
            if (!Intrinsics.areEqual(queryParameter, "toufanglahuo")) {
                underTake.invoke(uri);
                return;
            }
            C08E7 c08e72 = LJ;
            if (c08e72 != null && c08e72.LIZ) {
                underTake.invoke(uri);
                return;
            }
            if (PlayletColdStartExp.LIZIZ()) {
                if (LJIIJ) {
                    return;
                }
                LJIIJ = true;
                SmartRouter.buildRoute(AppContextManager.INSTANCE.getApplicationContext(), (String) PlayletColdStartExp.LJFF.getValue()).open();
                return;
            }
            if (PlayletColdStartExp.LIZJ()) {
                if (LJIIIZ) {
                    return;
                }
                if (uri != null && PlayletColdStartExp.LIZ() && !LJIIIZ && (queryParameter2 = uri.getQueryParameter("playlet_id")) != null && queryParameter2.length() != 0 && (c08e7 = LJ) != null && (str = c08e7.LIZIZ) != null && str.length() != 0) {
                    LJIIIZ = true;
                    Uri.Builder builderBuildUpon = uri.buildUpon();
                    Intrinsics.checkNotNullExpressionValue(builderBuildUpon, "buildUpon(...)");
                    C08E7 c08e73 = LJ;
                    if (c08e73 != null) {
                        str2 = c08e73.LIZIZ;
                    }
                    HunterUtilsKt.addQueryParameter(builderBuildUpon, "playlet_id", str2);
                    uri = builderBuildUpon.build();
                }
                underTake.invoke(uri);
                return;
            }
            underTake.invoke(uri);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkBeforeJump return ");
        sb.append(LJ);
        sb.append(' ');
        sb.append(LJI);
        LJII(StringBuilderCache.release(sb));
        underTake.invoke(uri);
    }

    public static boolean LIZLLL(Context context, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(context, "context");
        LJIIIIZZ();
        if (!PlayletColdStartExp.LIZ() || !Intrinsics.areEqual(str, "toufanglahuo") || !((Boolean) PlayletColdStartExp.LJ.getValue()).booleanValue()) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("has tab：");
        sb.append(PlayletTabService.LJJIJIIJI().LJIJJLI());
        LJII(StringBuilderCache.release(sb));
        if (PlayletTabService.LJJIJIIJI().LJIJJLI() || (str2 = (String) PlayletColdStartExp.LJII.getValue()) == null) {
            str2 = (String) PlayletColdStartExp.LJI.getValue();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("backTo：");
        sb2.append(str2);
        LJII(StringBuilderCache.release(sb2));
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(AppContextManager.INSTANCE.getApplicationContext(), str2);
        smartRouteBuildRoute.withCallback(new OpenResultCallback() { // from class: X.0u9Y
            @Override // com.bytedance.router.OpenResultCallback
            public final void onActionResult(Object obj) {
            }

            @Override // com.bytedance.router.OpenResultCallback
            public final void onFail(String str3, String str4) {
            }

            @Override // com.bytedance.router.OpenResultCallback
            public final void onIntercept(String str3) {
            }

            @Override // com.bytedance.router.OpenResultCallback
            public final void onMatched(String str3) {
            }

            @Override // com.bytedance.router.OpenResultCallback
            public final void onMissed(String str3) {
            }

            @Override // com.bytedance.router.OpenResultCallback
            public final void onSuccess() {
            }
        });
        smartRouteBuildRoute.open();
        return true;
    }

    public static Observable LIZIZ(PlayletDetailApi api, String str, String str2) {
        Intrinsics.checkNotNullParameter(api, "api");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playlet app start: ");
        sb.append(str);
        LJII(StringBuilderCache.release(sb));
        LJIIJJI = false;
        LJIIIIZZ();
        LJI = true;
        LJII = System.currentTimeMillis();
        if (PlayletColdStartExp.LIZ()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("playletId", str);
            if (str2 == null) {
                str2 = "";
            }
            linkedHashMap.put("url", str2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("playlet_outer_start_begin", linkedHashMap, "com.ss.android.ugc.aweme.playlet.optimize.ColdStartManager", "com.ss.android.ugc.aweme.playlet.optimize.ColdStartManager", "mobStartColdStart", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
            Observable<R> observableFlatMap = api.checkPlayletAvailable(str, "toufanglahuo").flatMap(new AFunctionS465S0100000_33(new ALambdaS84S1000000_33(str, 5), 14));
            Intrinsics.checkNotNullExpressionValue(observableFlatMap, "flatMap(...)");
            return observableFlatMap;
        }
        Observable observableJust = Observable.just(str);
        Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
        return observableJust;
    }

    public final void LJIIIZ(String str, String str2, String str3, boolean z) {
        if (LJI || (LJIIJJI && Intrinsics.areEqual(str, "toufanglahuo"))) {
            LJII("reportColdStartSuccess " + z + " enterFrom:" + str2 + ", " + str3 + " fromOuterStart:" + LJI + " hasInnerShow:>" + LJIIJJI);
            Activity validTopActivity = ActivityStack.getValidTopActivity();
            if (validTopActivity != null) {
                IRouteMonitorApi iRouteMonitorApiLJJJJLL = RouteMonitor.LJJJJLL();
                iRouteMonitorApiLJJJJLL.LJIILL(iRouteMonitorApiLJJJJLL.LJJJJJ(validTopActivity), "is_under_take", String.valueOf(z));
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (str2 == null) {
                str2 = "";
            }
            linkedHashMap.put("enter_from", str2);
            if (str == null) {
                str = "";
            }
            linkedHashMap.put("previous_page", str);
            linkedHashMap.put("is_under_take", String.valueOf(z));
            linkedHashMap.put("cost", String.valueOf(System.currentTimeMillis() - LJII));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("playlet_outer_start", linkedHashMap, "com.ss.android.ugc.aweme.playlet.optimize.ColdStartManager", "com.ss.android.ugc.aweme.playlet.optimize.ColdStartManager", "reportColdStartSuccess", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
            if (z) {
                MapModeKtxKt.runOnUiThread(this, 0L, AFLambdaS331S0000000_33.get$arr$(741));
            }
            LJIIJJI = false;
            LJIIIIZZ();
        }
    }
}
