package com.bytedance.locallife.aweme.groupon.guesslike.repository;

import X.AnonymousClass0145;
import X.C021S;
import X.C1000980c2v;
import X.C972520bJ1;
import X.C975350bNa;
import X.C975420bNh;
import X.C975830bOM;
import X.C976150bOs;
import X.C991430bnW;
import com.bytedance.locallife.aweme.groupon.guesslike.biz.behaviorquery.GlobalStorageMap;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.exp.LifeMallRecommendChannelListSetting;
import com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.GuessLikePageViewModel;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.basic.interceptor.NearbyConnectMonitorInterceptor;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GuessLikeRepository {
    public static final Companion LJI = new Companion();
    public final C991430bnW LIZ;
    public final NearbyConnectMonitorInterceptor LIZIZ;
    public final Lazy LIZJ;
    public GuessLikePageViewModel LIZLLL;
    public final C975420bNh LJ;
    public final C975350bNa LJFF;

    public static final class Companion {
        public static Map LIZIZ() {
            Map<String, Object> map = AnonymousClass0145.LIZ;
            if (map != null && (!map.isEmpty())) {
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("gateway_traffic_experiment_opt", C021S.LJIIIIZZ(map)));
            }
            return null;
        }

        public static Map LIZ(C991430bnW c991430bnW, String str) {
            C975830bOM c975830bOMLIZJ;
            CopyOnWriteArrayList<JsonObject> copyOnWriteArrayListLIZIZ;
            C972520bJ1 c972520bJ1;
            C975830bOM c975830bOMLIZLLL;
            CopyOnWriteArrayList<JsonObject> copyOnWriteArrayListLIZIZ2;
            C972520bJ1 c972520bJ12;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("location_permission", Integer.valueOf(SimpleLocationHelper.Companion.isLocationEnabled() ? 1 : 0));
            Map<String, Object> map = AnonymousClass0145.LIZ;
            if (map != null && (!map.isEmpty())) {
                linkedHashMap.put("gateway_traffic_experiment_opt", map);
            }
            Collection<String> collection = (List) LifeMallRecommendChannelListSetting.LIZIZ.getValue();
            if (collection == null) {
                collection = LifeMallRecommendChannelListSetting.LIZ;
            }
            if (!collection.isEmpty()) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (String str2 : collection) {
                    C1000980c2v.LIZ.getClass();
                    linkedHashMap2.put(str2, String.valueOf(C1000980c2v.LJ(str2)));
                }
                linkedHashMap.put("channel_gecko_id_list", C021S.LJIIIIZZ(linkedHashMap2));
            }
            String str3 = "";
            if (C976150bOs.LIZIZ(str) && (c975830bOMLIZLLL = C976150bOs.LIZLLL(str)) != null) {
                if (c975830bOMLIZLLL.LIZLLL()) {
                    if (c991430bnW != null && (c972520bJ12 = c991430bnW.k) != null) {
                        String strLIZIZ = c975830bOMLIZLLL.LIZIZ();
                        if (strLIZIZ == null) {
                            strLIZIZ = "";
                        }
                        copyOnWriteArrayListLIZIZ2 = c972520bJ12.LIZ.get(strLIZIZ);
                    }
                } else {
                    ConcurrentHashMap<String, CopyOnWriteArrayList<JsonObject>> concurrentHashMap = GlobalStorageMap.LIZ;
                    String strLIZ = c975830bOMLIZLLL.LIZ();
                    if (strLIZ == null) {
                        strLIZ = "";
                    }
                    String strLIZIZ2 = c975830bOMLIZLLL.LIZIZ();
                    if (strLIZIZ2 == null) {
                        strLIZIZ2 = "";
                    }
                    copyOnWriteArrayListLIZIZ2 = GlobalStorageMap.LIZIZ(strLIZ, strLIZIZ2);
                }
                if (copyOnWriteArrayListLIZIZ2 != null && !copyOnWriteArrayListLIZIZ2.isEmpty()) {
                    linkedHashMap.put("recent_recom_card_info", C021S.LJIIIIZZ(copyOnWriteArrayListLIZIZ2));
                }
            }
            if (C976150bOs.LIZ(str) && (c975830bOMLIZJ = C976150bOs.LIZJ(str)) != null) {
                if (c975830bOMLIZJ.LIZLLL()) {
                    if (c991430bnW != null && (c972520bJ1 = c991430bnW.k) != null) {
                        String strLIZIZ3 = c975830bOMLIZJ.LIZIZ();
                        if (strLIZIZ3 != null) {
                            str3 = strLIZIZ3;
                        }
                        copyOnWriteArrayListLIZIZ = c972520bJ1.LIZ.get(str3);
                    }
                } else {
                    ConcurrentHashMap<String, CopyOnWriteArrayList<JsonObject>> concurrentHashMap2 = GlobalStorageMap.LIZ;
                    String strLIZ2 = c975830bOMLIZJ.LIZ();
                    if (strLIZ2 == null) {
                        strLIZ2 = "";
                    }
                    String strLIZIZ4 = c975830bOMLIZJ.LIZIZ();
                    if (strLIZIZ4 != null) {
                        str3 = strLIZIZ4;
                    }
                    copyOnWriteArrayListLIZIZ = GlobalStorageMap.LIZIZ(strLIZ2, str3);
                }
                if (copyOnWriteArrayListLIZIZ != null && !copyOnWriteArrayListLIZIZ.isEmpty()) {
                    linkedHashMap.put("recent_click_card_info", C021S.LJIIIIZZ(copyOnWriteArrayListLIZIZ));
                }
            }
            return linkedHashMap;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:22:0x00e5  */
        /* JADX WARN: Type inference failed for: r1v7, types: [java.util.Map] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object LIZJ(java.util.Map<java.lang.String, ? extends java.lang.Object> r12, kotlin.jvm.functions.Function1<? super com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeDitoResponse, kotlin.Unit> r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
            /*
                Method dump skipped, instructions count: 244
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.guesslike.repository.GuessLikeRepository.Companion.LIZJ(java.util.Map, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public GuessLikeRepository(C991430bnW guessLikeContext) {
        Intrinsics.checkNotNullParameter(guessLikeContext, "guessLikeContext");
        this.LIZ = guessLikeContext;
        this.LIZIZ = new NearbyConnectMonitorInterceptor();
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 143));
        this.LJ = new C975420bNh(guessLikeContext);
        this.LJFF = new C975350bNa();
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.GuessLikePageViewModel LIZIZ(final com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.GuessLikePageViewModel r9, X.C975320bNX r10) {
        /*
            Method dump skipped, instructions count: 482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.guesslike.repository.GuessLikeRepository.LIZIZ(com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.GuessLikePageViewModel, X.0bNX):com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.GuessLikePageViewModel");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x012a  */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(X.C975760bOF r8, X.C976470bPO r9, kotlin.coroutines.Continuation<? super io.reactivex.Observable<com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.GuessLikePageViewModel>> r10) {
        /*
            Method dump skipped, instructions count: 313
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.guesslike.repository.GuessLikeRepository.LIZ(X.0bOF, X.0bPO, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
