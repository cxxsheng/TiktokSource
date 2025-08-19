package com.ss.android.ugc.aweme.feed.plato.business.experience.filter;

import X.C02AY;
import X.C586102Ae;
import X.C586402Ah;
import X.C586602Aj;
import X.C587802Av;
import X.InterfaceC586202Af;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.FeedFilterItemInfoConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.FeedFilterSceneConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.filter.provider.IFeedInfoProvider;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class FeedFilterServiceImpl {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FeedFilterServiceImpl$formulaCalculator$2) new Function0<C586602Aj>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.filter.FeedFilterServiceImpl$formulaCalculator$2
        /* JADX WARN: Type inference failed for: r0v0, types: [X.02Aj] */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C586602Aj invoke() {
            return new InterfaceC586202Af() { // from class: X.02Aj
                public static void LIZJ(String str, List list) {
                    InterfaceC586702Ak interfaceC586702Ak = (InterfaceC586702Ak) ((LinkedHashMap) C587202Ap.LIZ).get(str);
                    if (interfaceC586702Ak != null) {
                        ArrayList arrayList = new ArrayList();
                        int iLIZIZ = interfaceC586702Ak.LIZIZ();
                        for (int i = 0; i < iLIZIZ; i++) {
                            arrayList.add(CollectionsKt__MutableCollectionsKt.removeLast(list));
                        }
                        ((ArrayList) list).add(Boolean.valueOf(interfaceC586702Ak.LIZLLL(CollectionsKt___CollectionsKt.reversed(arrayList))));
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unknown operator: ");
                    sb.append(str);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }

                @Override // X.InterfaceC586202Af
                public final boolean LIZIZ(C586402Ah parseResult, Map<String, ? extends Object> parameters) {
                    Intrinsics.checkNotNullParameter(parseResult, "parseResult");
                    Intrinsics.checkNotNullParameter(parameters, "parameters");
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for (String str : parseResult.LIZ) {
                        if (Intrinsics.areEqual(str, "(")) {
                            arrayList2.add(str);
                        } else if (!Intrinsics.areEqual(str, ")")) {
                            if (!C587202Ap.LIZ.containsKey(str)) {
                                Object objValueOf = ((LinkedHashMap) parameters).get(str);
                                if (objValueOf == null) {
                                    try {
                                        objValueOf = Double.valueOf(Double.parseDouble(str));
                                    } catch (NumberFormatException e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.exp2.fi.formula.FormulaCalculatorImpl", "cal2", "java/lang/NumberFormatException", ProfileManager.VERSION);
                                        throw new IllegalArgumentException("Parameter not found: " + str + " in parameters: " + parameters);
                                    }
                                }
                                arrayList.add(objValueOf);
                            } else {
                                while ((!arrayList2.isEmpty()) && !Intrinsics.areEqual(CollectionsKt___CollectionsKt.last((List) arrayList2), "(")) {
                                    LinkedHashMap linkedHashMap = (LinkedHashMap) C587202Ap.LIZ;
                                    Object obj = linkedHashMap.get(CollectionsKt___CollectionsKt.last((List) arrayList2));
                                    Intrinsics.checkNotNull(obj);
                                    int iLIZ = ((InterfaceC586702Ak) obj).LIZ();
                                    Object obj2 = linkedHashMap.get(str);
                                    Intrinsics.checkNotNull(obj2);
                                    if (iLIZ < ((InterfaceC586702Ak) obj2).LIZ()) {
                                        break;
                                    }
                                    LIZJ((String) CollectionsKt__MutableCollectionsKt.removeLast(arrayList2), arrayList);
                                }
                                arrayList2.add(str);
                            }
                        } else {
                            while ((!arrayList2.isEmpty()) && !Intrinsics.areEqual(CollectionsKt___CollectionsKt.last((List) arrayList2), "(")) {
                                LIZJ((String) CollectionsKt__MutableCollectionsKt.removeLast(arrayList2), arrayList);
                            }
                            CollectionsKt__MutableCollectionsKt.removeLast(arrayList2);
                        }
                    }
                    while (!arrayList2.isEmpty()) {
                        LIZJ((String) CollectionsKt__MutableCollectionsKt.removeLast(arrayList2), arrayList);
                    }
                    if (arrayList.size() == 1) {
                        Object objSingle = CollectionsKt___CollectionsKt.single((List<? extends Object>) arrayList);
                        Intrinsics.checkNotNull(objSingle, "null cannot be cast to non-null type kotlin.Boolean");
                        return ((Boolean) objSingle).booleanValue();
                    }
                    throw new IllegalArgumentException("Invalid expression: Stack should have exactly one element after calculation. Current stack: " + arrayList);
                }

                /* JADX WARN: Removed duplicated region for block: B:37:0x010c A[LOOP:2: B:23:0x00cc->B:37:0x010c, LOOP_END] */
                /* JADX WARN: Removed duplicated region for block: B:70:0x0137 A[EDGE_INSN: B:70:0x0137->B:43:0x0137 BREAK  A[LOOP:2: B:23:0x00cc->B:37:0x010c], SYNTHETIC] */
                @Override // X.InterfaceC586202Af
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final X.C586402Ah LIZ(java.lang.String r21, java.lang.String r22, java.lang.String r23) {
                    /*
                        Method dump skipped, instructions count: 383
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C586602Aj.LIZ(java.lang.String, java.lang.String, java.lang.String):X.02Ah");
                }
            };
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((FeedFilterServiceImpl$providers$2) new Function0<Map<String, IFeedInfoProvider>>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.filter.FeedFilterServiceImpl$providers$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, IFeedInfoProvider> invoke() {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C587802Av[] c587802AvArr = FeedFilterItemInfoConfig.LIZ;
            for (final C587802Av c587802Av : (C587802Av[]) FeedFilterItemInfoConfig.LIZIZ.getValue()) {
                linkedHashMap.put(c587802Av.LIZIZ(), new IFeedInfoProvider() { // from class: X.02At
                    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.filter.provider.IFeedInfoProvider
                    public final String name() {
                        return c587802Av.LIZIZ();
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.filter.provider.IFeedInfoProvider
                    public final Object LIZ(Aweme aweme, String scene) throws JSONException {
                        Number numberLJII;
                        Intrinsics.checkNotNullParameter(scene, "scene");
                        Intrinsics.checkNotNullParameter(aweme, "aweme");
                        C19948612uf c19948612ufLJIIL = C595102Dq.LIZ().LJIIL(c587802Av.LIZLLL());
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.putOpt("awemeId", aweme.getAid());
                        jSONObject.putOpt("type", c587802Av.LJ());
                        jSONObject.putOpt("awemeObj", aweme);
                        if (c19948612ufLJIIL == null || (numberLJII = c19948612ufLJIIL.LJII(c587802Av.LIZ(), 0, jSONObject)) == null) {
                            return Float.valueOf(0.0f);
                        }
                        return numberLJII;
                    }
                });
            }
            ServiceManager.get();
            Set setCom_ss_android_ugc_aweme_feed_plato_business_experience_filter_provider_IFeedInfoProvider = MonsterSingleTon.com_ss_android_ugc_aweme_feed_plato_business_experience_filter_provider_IFeedInfoProvider(true);
            Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_feed_plato_business_experience_filter_provider_IFeedInfoProvider, "getServices(...)");
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(setCom_ss_android_ugc_aweme_feed_plato_business_experience_filter_provider_IFeedInfoProvider, 10)), 16));
            for (Object obj : setCom_ss_android_ugc_aweme_feed_plato_business_experience_filter_provider_IFeedInfoProvider) {
                linkedHashMap2.put(((IFeedInfoProvider) obj).name(), obj);
            }
            linkedHashMap.putAll(linkedHashMap2);
            return linkedHashMap;
        }
    });
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((FeedFilterServiceImpl$sceneFormulas$2) new Function0<ConcurrentHashMap<String, C586402Ah>>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.filter.FeedFilterServiceImpl$sceneFormulas$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ConcurrentHashMap<String, C586402Ah> invoke() {
            return new ConcurrentHashMap<>();
        }
    });

    public static Boolean LIZ(Aweme aweme, String scene) {
        Object objCreateFailure;
        Object objCreateFailure2;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C02AY c02ay = ((C586102Ae) FeedFilterSceneConfig.LIZIZ.getValue()).LIZ().get(scene);
        Object obj = null;
        if (c02ay == null) {
            return null;
        }
        if (((ConcurrentHashMap) LIZJ.getValue()).get(scene) == null) {
            try {
                objCreateFailure = ((InterfaceC586202Af) LIZ.getValue()).LIZ(c02ay.LIZ(), c02ay.LIZJ(), c02ay.LIZLLL());
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla1.bu.exp2.fi.FeedFilterServiceImpl", "fil", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            if (objCreateFailure == null) {
                return null;
            }
            ((ConcurrentHashMap) LIZJ.getValue()).put(scene, objCreateFailure);
        }
        C586402Ah c586402Ah = (C586402Ah) ((ConcurrentHashMap) LIZJ.getValue()).get(scene);
        if (c586402Ah == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : c586402Ah.LIZIZ) {
            IFeedInfoProvider iFeedInfoProvider = (IFeedInfoProvider) ((Map) LIZIZ.getValue()).get(obj2);
            if (iFeedInfoProvider == null) {
                return null;
            }
            linkedHashMap.put(obj2, iFeedInfoProvider.LIZ(aweme, scene));
        }
        try {
            objCreateFailure2 = Boolean.valueOf(((InterfaceC586202Af) LIZ.getValue()).LIZIZ(c586402Ah, linkedHashMap));
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.f.pla1.bu.exp2.fi.FeedFilterServiceImpl", "fil", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure2)) {
            obj = objCreateFailure2;
        }
        return (Boolean) obj;
    }
}
