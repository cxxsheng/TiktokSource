package com.ss.android.ugc.aweme.playlet.tab;

import X.C1008830cFa;
import X.C1297240jkl;
import X.C1297660jlR;
import X.C21575419Oz;
import X.C2202031B0c;
import X.C2202041B0d;
import X.C412260FzJ;
import Y.AConsumerS99S0100000_12;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory;
import com.ss.android.ugc.aweme.playlet.api.PlayletTabSkyWindowApi;
import com.ss.android.ugc.aweme.playlet.model.PlayletTabLandingParam;
import com.ss.android.ugc.aweme.playlet.model.PlayletTabPopupResponse;
import com.ss.android.ugc.aweme.playlet.service.IPlayletTabService;
import com.ss.android.ugc.aweme.playlet.service.PlayletTabService;
import com.ss.android.ugc.aweme.playlet.tab.exp.PlayletTabColdStartFetchExp;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.ss.android.ugc.quota.IBDNetworkTagContextProvider;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS16S2200000_9;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS91S1200000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes42.dex */
public final class PlayletTabDataPreload {
    public static boolean LIZIZ;
    public static boolean LIZJ;
    public static long LIZLLL;
    public static final PlayletTabDataPreload LIZ = new PlayletTabDataPreload();
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(785));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(540));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(539));
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(538));
    public static final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(537));
    public static final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(535));
    public static final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(536));

    public static String LIZIZ(PlayletTabRequestType playletTabRequestType, Map map) throws NumberFormatException {
        int i;
        String forceInsertSource;
        String from;
        boolean zAreEqual;
        try {
            String str = (String) map.get("offset");
            if (str == null) {
                str = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            i = Integer.parseInt(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.tab.PlayletTabDataPreload", "getForceInsertSource", "java/lang/Exception", ProfileManager.VERSION);
            i = -1;
        }
        String from2 = null;
        if (playletTabRequestType != PlayletTabRequestType.INIT || i != 0) {
            return null;
        }
        PlayletTabLandingParam playletTabLandingParamLJJI = PlayletTabService.LJJIJIIJI().LJJI();
        if (playletTabLandingParamLJJI != null) {
            forceInsertSource = playletTabLandingParamLJJI.getForceInsertSource();
        } else {
            forceInsertSource = null;
        }
        if (!TextUtils.isEmpty(forceInsertSource)) {
            return forceInsertSource;
        }
        if (playletTabLandingParamLJJI != null) {
            from = playletTabLandingParamLJJI.getFrom();
        } else {
            from = null;
        }
        if (TextUtils.equals(from, "micro_end")) {
            return "micro_end";
        }
        if (playletTabLandingParamLJJI != null) {
            from2 = playletTabLandingParamLJJI.getFrom();
        }
        if (TextUtils.equals(from2, "ug_lahuo_chengjie")) {
            return "ug_lahuo_chengjie";
        }
        if (playletTabLandingParamLJJI != null) {
            zAreEqual = Intrinsics.areEqual(playletTabLandingParamLJJI.getFromTriggerLanding(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            return "trigger_landing";
        }
        return "other";
    }

    public static Observable LIZJ(String scene, String fromChannel) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(fromChannel, "fromChannel");
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = System.currentTimeMillis();
        Observable<PlayletTabPopupResponse> observableLIZ = new C412260FzJ().LIZ(scene, fromChannel);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("from_channel", fromChannel));
        return observableLIZ.doOnNext(new AConsumerS99S0100000_12((Function1) new ALambdaS91S1200000_9(scene, (String) longRef, (Ref.LongRef) mapMutableMapOf, (Map<String, String>) 8), 74)).doOnError(new AConsumerS99S0100000_12((Function1) new ALambdaS91S1200000_9(scene, (String) longRef, (Ref.LongRef) mapMutableMapOf, (Map<String, String>) 9), 74)).doOnSubscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS888S0100000_4(longRef, 631), 74));
    }

    public final void LJ(Bundle bundle, String initFrom) {
        Observable observableLIZLLL;
        Observable observableSubscribeOn;
        Bundle bundle2 = bundle;
        Intrinsics.checkNotNullParameter(initFrom, "initFrom");
        if (System.currentTimeMillis() > LIZLLL && !LIZIZ) {
            LIZIZ = true;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("offset", "0");
            if (bundle2 == null) {
                bundle2 = new Bundle();
            }
            C1008830cFa c1008830cFa = new C1008830cFa(1, 1, "", linkedHashMap, -1, bundle2);
            ((FullFeedExtensionsFactory) LJ.getValue()).LJIIL().LJJIII(c1008830cFa);
            PlayletTabRequestType playletTabRequestType = PlayletTabRequestType.PRELOAD;
            Observable observableLIZ = LIZ(true, c1008830cFa, initFrom, playletTabRequestType);
            if (observableLIZ == null) {
                LIZIZ = false;
            } else {
                Observable observableSubscribeOn2 = observableLIZ.subscribeOn(Schedulers.io());
                if (observableSubscribeOn2 != null) {
                    observableSubscribeOn2.subscribe(new AConsumerS99S0100000_12((Function1) AFLambdaS405S0000000_46.get$arr$(260), 74), new AConsumerS99S0100000_12((Function1) AFLambdaS405S0000000_46.get$arr$(261), 74));
                }
            }
            if (initFrom.equals("cold_start") && PlayletTabColdStartFetchExp.LIZ().getEnableSkyLightColdStartPreload() && (observableLIZLLL = LIZLLL(this, true, initFrom, true, playletTabRequestType, null, 16)) != null && (observableSubscribeOn = observableLIZLLL.subscribeOn(Schedulers.io())) != null) {
                observableSubscribeOn.subscribe(new AConsumerS99S0100000_12((Function1) AFLambdaS386S0000000_28.get$arr$(123), 74), new AConsumerS99S0100000_12((Function1) AFLambdaS383S0000000_25.get$arr$(477), 74));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v28, types: [T, com.ss.android.ugc.aweme.playlet.tab.CacheType] */
    /* JADX WARN: Type inference failed for: r0v38, types: [T, com.ss.android.ugc.aweme.playlet.tab.CacheType] */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, com.ss.android.ugc.aweme.playlet.tab.CacheType] */
    /* JADX WARN: Type inference failed for: r0v61, types: [T, com.ss.android.ugc.aweme.playlet.tab.CacheType] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static io.reactivex.Observable LIZ(final boolean r15, final X.C1008830cFa r16, java.lang.String r17, final com.ss.android.ugc.aweme.playlet.tab.PlayletTabRequestType r18) {
        /*
            Method dump skipped, instructions count: 473
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.tab.PlayletTabDataPreload.LIZ(boolean, X.0cFa, java.lang.String, com.ss.android.ugc.aweme.playlet.tab.PlayletTabRequestType):io.reactivex.Observable");
    }

    public static Observable LIZLLL(PlayletTabDataPreload playletTabDataPreload, final boolean z, final String requestFrom, boolean z2, PlayletTabRequestType playletTabRequestType, String str, int i) {
        String guideSeriesIds;
        String str2;
        Observable<JsonObject> observableLIZ;
        final String str3;
        String str4 = str;
        final PlayletTabRequestType requestType = playletTabRequestType;
        if ((i & 4) != 0) {
            z2 = false;
        }
        if ((i & 8) != 0) {
            requestType = PlayletTabRequestType.REFRESH;
        }
        String guideSeriesIds2 = null;
        if ((i & 16) != 0) {
            str4 = null;
        }
        playletTabDataPreload.getClass();
        Intrinsics.checkNotNullParameter(requestFrom, "requestFrom");
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        C2202041B0d c2202041B0d = C2202031B0c.LIZ;
        if (c2202041B0d != null && c2202041B0d.LIZ()) {
            return null;
        }
        final Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = System.currentTimeMillis();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str4 != null) {
            linkedHashMap.put(Scene.SCENE_SERVICE, str4);
        }
        PlayletTabLandingParam playletTabLandingParamLJJI = PlayletTabService.LJJIJIIJI().LJJI();
        if (playletTabLandingParamLJJI != null) {
            guideSeriesIds = playletTabLandingParamLJJI.getGuideSeriesIds();
        } else {
            guideSeriesIds = null;
        }
        if (!TextUtils.isEmpty(guideSeriesIds)) {
            IPlayletTabService.LIZ.getClass();
            if (playletTabLandingParamLJJI != null) {
                guideSeriesIds2 = playletTabLandingParamLJJI.getGuideSeriesIds();
            }
            linkedHashMap.put("guide_series_id_list", guideSeriesIds2);
        }
        if (requestType == PlayletTabRequestType.PRELOAD) {
            str2 = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag((IBDNetworkTagContextProvider) LJII.getValue()).second;
        } else {
            str2 = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag((IBDNetworkTagContextProvider) LJIIIIZZ.getValue()).second;
        }
        if (z) {
            Object value = LJIIJ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            observableLIZ = PlayletTabDataPreloadKt.LIZ(((PlayletTabSkyWindowApi) value).getPlayletSkyWindowData(linkedHashMap, str2), z2);
        } else {
            new C412260FzJ();
            observableLIZ = PlayletTabDataPreloadKt.LIZ(C412260FzJ.LIZIZ(str2, linkedHashMap), z2);
        }
        String str5 = "0";
        if (z) {
            str3 = "0";
        } else {
            str3 = "2";
        }
        Pair[] pairArr = new Pair[1];
        if (z) {
            str5 = ProfileManager.VERSION;
        }
        pairArr[0] = TuplesKt.to("is_preload", str5);
        final Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        return observableLIZ.doOnNext(new AConsumerS99S0100000_12((Function1) new Function1<JsonObject, Unit>() { // from class: com.ss.android.ugc.aweme.playlet.tab.PlayletTabDataPreload$getSkyLightObservable$finalObservable$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(JsonObject jsonObject) {
                if (z) {
                    C1297660jlR c1297660jlRLIZIZ = C1297240jkl.LIZIZ("homepage_playlet_stream");
                    if (c1297660jlRLIZIZ.LJIILJJIL == null) {
                        c1297660jlRLIZIZ.LJIILJJIL = Boolean.TRUE;
                    }
                }
                if (requestType != PlayletTabRequestType.PRELOAD) {
                    PlayletTabService.LJJIJIIJI().LJJIFFI();
                }
                C21575419Oz.LIZ("/aweme/v1/series/tab/window/", requestFrom, true, mapMutableMapOf, 0, str3, System.currentTimeMillis() - longRef.element, "", "");
                return Unit.INSTANCE;
            }
        }, 74)).doOnError(new AConsumerS99S0100000_12((Function1) new ALambdaS16S2200000_9(requestFrom, str3, (String) longRef, (Ref.LongRef) mapMutableMapOf, (Map<String, String>) 1), 74)).doOnSubscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS888S0100000_4(longRef, 632), 74));
    }
}
