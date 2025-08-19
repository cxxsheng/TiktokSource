package com.ss.android.ugc.aweme.playlet.cinema.preload;

import X.C1297240jkl;
import X.C1297660jlR;
import X.C1B0Z;
import X.C2202031B0c;
import X.C2202041B0d;
import X.C412260FzJ;
import Y.AConsumerS133S0100000_46;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.coroutines.ResultKt;
import com.bytedance.scene.Scene;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.playlet.api.PlayletTabSkyWindowApi;
import com.ss.android.ugc.aweme.playlet.cinema.common.PlayletCinemaRequestType;
import com.ss.android.ugc.aweme.playlet.cinema.repository.PlayletCinemaCardFeedRepository;
import com.ss.android.ugc.aweme.playlet.tab.PlayletTabDataPreloadKt;
import com.ss.android.ugc.aweme.playlet.tab.exp.PlayletTabColdStartFetchExp;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.ss.android.ugc.quota.IBDNetworkTagContextProvider;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS72S1300000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes42.dex */
public final class PlayletCinemaTabDataPreload {
    public static long LIZIZ;
    public static long LIZJ;
    public static boolean LIZ = true;
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(524));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(523));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(522));
    public static final PlayletCinemaCardFeedRepository LJI = new PlayletCinemaCardFeedRepository();

    public static void LIZLLL() {
        C2202041B0d c2202041B0d;
        Observable observableSubscribeOn;
        if (!LIZ) {
            return;
        }
        LIZ = false;
        if (PlayletTabColdStartFetchExp.LIZ().getEnableSkyLightColdStartPreload() && ((c2202041B0d = C2202031B0c.LIZ) == null || !c2202041B0d.LIZ())) {
            C1297660jlR c1297660jlRLIZ = C1297240jkl.LIZ("homepage_playlet_cinema");
            if (c1297660jlRLIZ.LJIIL == null) {
                c1297660jlRLIZ.LJIIL = Boolean.TRUE;
            }
            Observable observableLIZJ = LIZJ(PlayletCinemaRequestType.PRELOAD, "homepage_playlet_cinema", "");
            if (observableLIZJ != null && (observableSubscribeOn = observableLIZJ.subscribeOn(Schedulers.io())) != null) {
                observableSubscribeOn.subscribe(new AConsumerS133S0100000_46((Function1) AFLambdaS405S0000000_46.get$arr$(257), 114), new AConsumerS133S0100000_46((Function1) AFLambdaS383S0000000_25.get$arr$(472), 114));
            }
        }
        C1297660jlR c1297660jlRLIZ2 = C1297240jkl.LIZ("homepage_playlet_cinema");
        if (c1297660jlRLIZ2.LJIILIIL == null) {
            c1297660jlRLIZ2.LJIILIIL = Boolean.TRUE;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new PlayletCinemaTabDataPreload$preloadRequest$3("homepage_playlet_cinema", null), 3, null);
    }

    public static Map LIZIZ(PlayletCinemaRequestType playletCinemaRequestType, String str, String str2) {
        Boolean bool;
        String str3;
        if (TextUtils.equals(str, "homepage_playlet_cinema") && playletCinemaRequestType != PlayletCinemaRequestType.PRELOAD) {
            if (TextUtils.equals(str2, "/aweme/v1/series/card/feed/")) {
                bool = C1297240jkl.LIZIZ(str).LJIILIIL;
            } else {
                bool = C1297240jkl.LIZIZ(str).LJIIL;
            }
        } else {
            bool = Boolean.FALSE;
        }
        Pair[] pairArr = new Pair[2];
        if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        pairArr[0] = TuplesKt.to("is_preload", str3);
        pairArr[1] = TuplesKt.to("is_cache", "0");
        return MapsKt__MapsKt.mutableMapOf(pairArr);
    }

    public static Observable LIZJ(PlayletCinemaRequestType requestType, String requestFrom, String previousPage) {
        boolean z;
        String str;
        Observable<JsonObject> observableLIZ;
        Observable<JsonObject> observableObserveOn;
        Intrinsics.checkNotNullParameter(requestFrom, "requestFrom");
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        C2202041B0d c2202041B0d = C2202031B0c.LIZ;
        boolean z2 = true;
        if (c2202041B0d != null && c2202041B0d.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        Map mapLIZIZ = LIZIZ(requestType, requestFrom, "/aweme/v1/series/tab/window/");
        PlayletCinemaRequestType playletCinemaRequestType = PlayletCinemaRequestType.PRELOAD;
        if (requestType == playletCinemaRequestType) {
            str = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag((IBDNetworkTagContextProvider) LIZLLL.getValue()).second;
        } else {
            str = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag((IBDNetworkTagContextProvider) LJ.getValue()).second;
        }
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = System.currentTimeMillis();
        HashMap map = new HashMap();
        map.put(Scene.SCENE_SERVICE, previousPage);
        if (TextUtils.equals(requestFrom, "homepage_playlet_cinema") && (requestType == playletCinemaRequestType || requestType == PlayletCinemaRequestType.INIT)) {
            Object value = LJFF.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            Observable<JsonObject> playletSkyWindowData = ((PlayletTabSkyWindowApi) value).getPlayletSkyWindowData(map, str);
            if (requestType != playletCinemaRequestType) {
                z2 = false;
            }
            observableLIZ = PlayletTabDataPreloadKt.LIZ(playletSkyWindowData, z2);
        } else {
            new C412260FzJ();
            Observable observableLIZIZ = C412260FzJ.LIZIZ(str, map);
            if (requestType != playletCinemaRequestType) {
                z2 = false;
            }
            observableLIZ = PlayletTabDataPreloadKt.LIZ(observableLIZIZ, z2);
        }
        Observable<JsonObject> observableDoOnError = observableLIZ.doOnNext(new AConsumerS133S0100000_46((Function1) new ALambdaS72S1300000_46(requestFrom, (String) requestType, (PlayletCinemaRequestType) longRef, (Ref.LongRef) mapLIZIZ, (Map<String, String>) 5), 114)).doOnError(new AConsumerS133S0100000_46((Function1) new ALambdaS72S1300000_46(requestFrom, (String) requestType, (PlayletCinemaRequestType) longRef, (Ref.LongRef) mapLIZIZ, (Map<String, String>) 6), 114));
        if (observableDoOnError == null || (observableObserveOn = observableDoOnError.observeOn(AndroidSchedulers.mainThread())) == null) {
            return null;
        }
        return observableObserveOn.doOnSubscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS72S1300000_46(longRef, (Ref.LongRef) requestFrom, (String) requestType, (PlayletCinemaRequestType) mapLIZIZ, (Map<String, String>) 7), 114));
    }

    public static Flow LIZ(String requestFrom, PlayletCinemaRequestType requestType, String previousPage, String str, C1B0Z c1b0z) {
        Intrinsics.checkNotNullParameter(requestFrom, "requestFrom");
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        return ResultKt.LJFF(ResultKt.LJI(FlowKt.onStart(LJI.LIZIZ(requestFrom, previousPage, requestType, str, LIZIZ(requestType, requestFrom, "/aweme/v1/series/card/feed/")), new PlayletCinemaTabDataPreload$getCardFeedFlow$1(c1b0z, null)), new ALambdaS930S0100000_46(c1b0z, 726)), new ALambdaS930S0100000_46(c1b0z, 727));
    }
}
