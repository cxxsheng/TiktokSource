package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.feed.feature.logicfeature;

import X.AbstractC8302036b;
import X.AbstractC886003Rn;
import X.AnonymousClass0372;
import X.AnonymousClass0374;
import X.C01PH;
import X.C036R;
import X.C03B1;
import X.C03B6;
import X.C03I9;
import X.C03P2;
import X.C03PA;
import X.C03PB;
import X.C03PC;
import X.C03PI;
import X.C03PJ;
import X.C03PL;
import X.C03PO;
import X.C03PT;
import X.C879703Pc;
import android.text.TextUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.LiveItemInitOpt;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.feed.ab.FeedExtraInfoConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.feed.feature.logicfeature.FeedLogicFeatureCollector;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.search.SearchInfoConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.search.SearchInfoConfigData;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.SequenceWorkThread;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.util.ThreadSafeLinkedHashMap;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.utils.StringExt_androidKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class FeedLogicFeatureCollector implements C03I9 {
    public static Aweme LIZIZ;
    public static String LIZJ;
    public static final C036R LJ;
    public static long LJFF;
    public static long LJI;
    public static long LJII;
    public static boolean LJIIIIZZ;
    public static final Lazy LJIIIZ;
    public static final Lazy LJIIJ;
    public static final Lazy LJIIJJI;
    public static final Lazy LJIIL;
    public static final Lazy LJIILIIL;
    public static final C03PA LJIILJJIL;
    public static final C03PO LJIILL;
    public static final C03PT LJIILLIIL;
    public static final C879703Pc LJIIZILJ;
    public static final C03PJ LJIJ;
    public static final C03PB LJIJI;
    public static final C03PL LJIJJ;
    public static final C03PI LJIJJLI;
    public static final C03PC LJIL;
    public static final AnonymousClass0374 LJJ;
    public static final C03B1 LJJI;
    public static final FeedLogicFeatureCollector LIZ = new FeedLogicFeatureCollector();
    public static String LIZLLL = "";

    public final void LJII() {
        final Aweme aweme;
        final long j = LJI;
        final long j2 = LJII;
        final String str = LIZJ;
        if (str == null || (aweme = LIZIZ) == null) {
            return;
        }
        final String str2 = LIZLLL;
        if (str2 == null) {
            str2 = "";
        }
        SequenceWorkThread.LIZ(new Runnable() { // from class: X.03PD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                C19948612uf c19948612ufLJIIL;
                JSONObject extraInfoJson;
                Room roomLIZ;
                String str3;
                JSONObject jSONObjectOrNull;
                String strOptString;
                JSONObject jSONObjectOrNull2;
                Object objLJFF;
                Object obj;
                Object obj2;
                Object objLJFF2;
                String aid;
                FeedLogicFeatureCollector.LJIILJJIL.LJIIIZ(aweme, Long.valueOf(j), str);
                FeedLogicFeatureCollector.LJIILL.LJIIIZ(aweme, Long.valueOf(j2), str);
                List list = (List) FeedLogicFeatureCollector.LJIIJ.getValue();
                String str4 = str;
                Aweme aweme2 = aweme;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((C036S) it.next()).LJIIIZ(aweme2, str4);
                }
                List<C03B6> list2 = (List) FeedLogicFeatureCollector.LJIIJJI.getValue();
                String tab = str;
                Aweme aweme3 = aweme;
                for (C03B6 c03b6 : list2) {
                    c03b6.getClass();
                    Intrinsics.checkNotNullParameter(tab, "tab");
                    Intrinsics.checkNotNullParameter(aweme3, "aweme");
                    c03b6.b.LIZJ = aweme3.getAid();
                    c03b6.b.LIZIZ = tab;
                    String strLJIIIZ = c03b6.LJIIIZ();
                    String str5 = aweme3.extraInfo;
                    if (str5 != null && !StringsKt__StringsKt.isBlank(str5) && (aid = aweme3.getAid()) != null) {
                        ThreadSafeLinkedHashMap<String, JSONObject> threadSafeLinkedHashMap = C03B6.c;
                        JSONObject extraInfoJson2 = threadSafeLinkedHashMap.get(aid);
                        if (extraInfoJson2 == null) {
                            extraInfoJson2 = aweme3.getExtraInfoJson();
                            if (extraInfoJson2 != null) {
                                threadSafeLinkedHashMap.put(aid, extraInfoJson2);
                            }
                        }
                        String strOptString2 = extraInfoJson2.optString(strLJIIIZ);
                        if (strOptString2 != null) {
                            c03b6.a.LIZ(strOptString2);
                        }
                    }
                }
                List list3 = (List) FeedLogicFeatureCollector.LJIIL.getValue();
                String str6 = str;
                Aweme aweme4 = aweme;
                Iterator it2 = list3.iterator();
                while (it2.hasNext()) {
                    ((C036S) it2.next()).LJIIIZ(aweme4, str6);
                }
                List<AnonymousClass0372> list4 = (List) FeedLogicFeatureCollector.LJIILIIL.getValue();
                Aweme aweme5 = aweme;
                for (AnonymousClass0372 anonymousClass0372 : list4) {
                    anonymousClass0372.getClass();
                    Intrinsics.checkNotNullParameter(aweme5, "aweme");
                    String aid2 = aweme5.getAid();
                    if (aid2 != null) {
                        C19948612uf c19948612ufLJIIL2 = C595102Dq.LIZ().LJIIL("feed_aweme");
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.putOpt("awemeId", aid2);
                        jSONObject.putOpt("type", "cloud");
                        jSONObject.putOpt("awemeObj", aweme5);
                        if (c19948612ufLJIIL2 != null && (objLJFF2 = c19948612ufLJIIL2.LJFF(anonymousClass0372.LJIIIZ(), jSONObject)) != null) {
                            anonymousClass0372.a.LIZ(objLJFF2);
                        }
                    }
                }
                FeedLogicFeatureCollector.LJIIZILJ.LJIIIZ(aweme, j, str);
                C03PJ c03pj = FeedLogicFeatureCollector.LJIJ;
                String tab2 = str;
                Aweme aweme6 = aweme;
                c03pj.getClass();
                Intrinsics.checkNotNullParameter(tab2, "tab");
                Intrinsics.checkNotNullParameter(aweme6, "aweme");
                Lazy lazy = SearchInfoConfig.LIZIZ;
                Set<String> keywordTabs = ((SearchInfoConfigData) lazy.getValue()).getKeywordTabs();
                int i = 0;
                if (keywordTabs != null && keywordTabs.contains(tab2)) {
                    ConcurrentHashMap<String, C885903Rm<?>> concurrentHashMap = C886203Rp.LIZJ;
                    C03PE.b.getClass();
                    C885903Rm<?> c885903Rm = concurrentHashMap.get(C03PE.e);
                    if (c885903Rm != null && (obj2 = c885903Rm.LIZIZ) != null) {
                        c03pj.LJIIIZ(aweme6, obj2, tab2);
                    }
                }
                C03PB c03pb = FeedLogicFeatureCollector.LJIJI;
                String tab3 = str;
                Aweme aweme7 = aweme;
                c03pb.getClass();
                Intrinsics.checkNotNullParameter(tab3, "tab");
                Intrinsics.checkNotNullParameter(aweme7, "aweme");
                Set<String> keywordTabs2 = ((SearchInfoConfigData) lazy.getValue()).getKeywordTabs();
                if (keywordTabs2 != null && keywordTabs2.contains(tab3)) {
                    ConcurrentHashMap<String, C885903Rm<?>> concurrentHashMap2 = C886203Rp.LIZJ;
                    C036J.b.getClass();
                    C885903Rm<?> c885903Rm2 = concurrentHashMap2.get(C036J.e);
                    if (c885903Rm2 != null && (obj = c885903Rm2.LIZIZ) != null) {
                        c03pb.LJIIIZ(aweme7, obj, tab3);
                    }
                }
                FeedLogicFeatureCollector.LJIJJ.LJIIIZ(aweme, str2, str);
                C03PI c03pi = FeedLogicFeatureCollector.LJIJJLI;
                Aweme aweme8 = aweme;
                c03pi.getClass();
                Intrinsics.checkNotNullParameter(aweme8, "aweme");
                String aid3 = aweme8.getAid();
                if (aid3 != null && (!aweme8.isLive() || !((Boolean) LiveItemInitOpt.LIZ.getValue()).booleanValue())) {
                    if (C3180015b.LIZ()) {
                        objLJFF = C03PK.LIZ(aweme8);
                    } else {
                        C19948612uf c19948612ufLJIIL3 = C595102Dq.LIZ().LJIIL("feed_aweme");
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.putOpt("awemeId", aid3);
                        jSONObject2.putOpt("type", "cloud");
                        jSONObject2.putOpt("awemeObj", aweme8);
                        if (c19948612ufLJIIL3 != null) {
                            objLJFF = c19948612ufLJIIL3.LJFF("r_44", jSONObject2);
                        }
                    }
                    if (objLJFF != null) {
                        try {
                            c03pi.a.LIZ(String.valueOf(Float.parseFloat(objLJFF.toString())));
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.exp2.v2s.bu.f.fea.log45.col53", "seva", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                }
                if (!C804902yS.LIZ) {
                    C804902yS.LIZIZ = ABManager.getInstance().getBooleanValue(true, "fanta_commerce_feature_source_ab", 31744, false);
                    C804902yS.LIZ = true;
                }
                if (C804902yS.LIZIZ) {
                    C03B1 c03b1 = FeedLogicFeatureCollector.LJJI;
                    Aweme aweme9 = aweme;
                    c03b1.getClass();
                    Intrinsics.checkNotNullParameter(aweme9, "aweme");
                    if (aweme9.isAd() || (((extraInfoJson = aweme9.getExtraInfoJson()) != null && extraInfoJson.optInt("static_com_level") == 1) || ((roomLIZ = AwemeUtilsKt.LIZ(aweme9)) != null && (str3 = roomLIZ.itemExplicitInfo) != null && (jSONObjectOrNull = StringExt_androidKt.toJSONObjectOrNull(str3)) != null && (strOptString = jSONObjectOrNull.optString("client_targets_rec_info")) != null && (jSONObjectOrNull2 = StringExt_androidKt.toJSONObjectOrNull(strOptString)) != null && jSONObjectOrNull2.optInt("live_com_survey_is_com_flag") == 1))) {
                        i = 1;
                    }
                    c03b1.a.LIZ(Integer.valueOf(i));
                    C842903Ay.a.getClass();
                    C842903Ay.LIZLLL(i);
                }
                FeedLogicFeatureCollector.LJIILLIIL.LJIIIZ(aweme, 1, str);
                C03PC c03pc = FeedLogicFeatureCollector.LJIL;
                String tab4 = str;
                Aweme aweme10 = aweme;
                c03pc.getClass();
                Intrinsics.checkNotNullParameter(tab4, "tab");
                Intrinsics.checkNotNullParameter(aweme10, "aweme");
                String strOptString3 = aweme10.getExtraInfoJson().optString("search_query_all");
                Intrinsics.checkNotNull(strOptString3);
                if (!StringsKt__StringsKt.isBlank(strOptString3)) {
                    c03pc.LJIIIZ(aweme10, strOptString3, tab4);
                }
                AnonymousClass0374 anonymousClass0374 = FeedLogicFeatureCollector.LJJ;
                Aweme aweme11 = aweme;
                anonymousClass0374.getClass();
                Intrinsics.checkNotNullParameter(aweme11, "aweme");
                String aid4 = aweme11.getAid();
                if (aid4 != null && (c19948612ufLJIIL = C595102Dq.LIZ().LJIIL("feed_aweme")) != null) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.putOpt("awemeId", aid4);
                    jSONObject3.putOpt("type", "event");
                    jSONObject3.putOpt("awemeObj", aweme11);
                    Object objLJFF3 = c19948612ufLJIIL.LJFF("app_exit_v1_prob", jSONObject3);
                    if (objLJFF3 != null) {
                        anonymousClass0374.a.LIZ(Float.valueOf(((Number) objLJFF3).floatValue()));
                    }
                }
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v24, types: [X.03PJ] */
    /* JADX WARN: Type inference failed for: r0v25, types: [X.03PB] */
    /* JADX WARN: Type inference failed for: r0v27, types: [X.03PI] */
    /* JADX WARN: Type inference failed for: r0v28, types: [X.03PC] */
    /* JADX WARN: Type inference failed for: r0v29, types: [X.0374] */
    /* JADX WARN: Type inference failed for: r0v30, types: [X.03B1] */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.036R, X.03QH] */
    static {
        final ?? r1 = new AbstractC8302036b() { // from class: X.036R
        };
        LJ = r1;
        LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(473));
        LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(471));
        LJIIJJI = LazyKt__LazyJVMKt.lazy((FeedLogicFeatureCollector$extraInfoProvider$2) new Function0<List<C03B6>>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.feed.feature.logicfeature.FeedLogicFeatureCollector$extraInfoProvider$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ List<C03B6> invoke() {
                Map<String, String> map = FeedExtraInfoConfig.LIZ;
                Map map2 = (Map) FeedExtraInfoConfig.LIZJ.getValue();
                ArrayList arrayList = new ArrayList();
                Iterator it = map2.entrySet().iterator();
                while (it.hasNext()) {
                    arrayList.add(new C03B6((Map.Entry) it.next(), FeedLogicFeatureCollector.LJ) { // from class: X.01QO
                        public final String d;
                        public final String e;

                        @Override // X.InterfaceC886503Rs
                        public final String LJII() {
                            return this.e;
                        }

                        @Override // X.C03B6
                        public final String LJIIIZ() {
                            return this.d;
                        }

                        {
                            super(c036r);
                            this.d = entry.getKey();
                            this.e = entry.getValue();
                        }
                    });
                }
                return arrayList;
            }
        });
        LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(472));
        LJIILIIL = LazyKt__LazyJVMKt.lazy((FeedLogicFeatureCollector$estimateScoreProvider$2) new Function0<List<AnonymousClass0372>>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.feed.feature.logicfeature.FeedLogicFeatureCollector$estimateScoreProvider$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ List<AnonymousClass0372> invoke() {
                String value;
                ArrayList arrayList = new ArrayList();
                C01PH c01ph = EstimateScoreFeatureConfigAB.LIZ;
                Map<String, String> map = ((C01PH) EstimateScoreFeatureConfigAB.LIZIZ.getValue()).LIZ;
                if (map != null) {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        String key = entry.getKey();
                        if (key != null && (value = entry.getValue()) != null) {
                            arrayList.add(new AnonymousClass0372(value, key, FeedLogicFeatureCollector.LJ) { // from class: X.01PI
                                public final String c;
                                public final String d;

                                @Override // X.InterfaceC886503Rs
                                public final String LJII() {
                                    return this.d;
                                }

                                @Override // X.AnonymousClass0372
                                public final String LJIIIZ() {
                                    return this.c;
                                }

                                {
                                    super(c036r);
                                    this.c = value;
                                    this.d = key;
                                }
                            });
                        }
                    }
                }
                return arrayList;
            }
        });
        LJIILJJIL = new C03PA(r1);
        LJIILL = new C03PO(r1);
        LJIILLIIL = new C03PT(r1);
        LJIIZILJ = new C879703Pc(r1);
        LJIJ = new C03P2(r1) { // from class: X.03PJ
            public final String c;

            @Override // X.InterfaceC886503Rs
            public final String LJII() {
                return this.c;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(r1);
                Intrinsics.checkNotNullParameter(r1, "selector");
                this.c = "search_keyword";
            }
        };
        LJIJI = new C03P2(r1) { // from class: X.03PB
            public final String c;

            @Override // X.InterfaceC886503Rs
            public final String LJII() {
                return this.c;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(r1);
                Intrinsics.checkNotNullParameter(r1, "selector");
                this.c = "search_enter_method";
            }
        };
        LJIJJ = new C03PL(r1);
        LJIJJLI = new AbstractC886003Rn<Object>(r1) { // from class: X.03PI
            public final String b;
            public final C03QH c;

            @Override // X.InterfaceC886503Rs
            public final InterfaceC885603Rj LJI() {
                return this.c;
            }

            @Override // X.InterfaceC886503Rs
            public final String LJII() {
                return this.b;
            }

            {
                Intrinsics.checkNotNullParameter(r1, "selector");
                this.b = "vv_level";
                this.c = r1;
            }
        };
        LJIL = new C03P2(r1) { // from class: X.03PC
            public final String c;

            @Override // X.InterfaceC886503Rs
            public final String LJII() {
                return this.c;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(r1);
                Intrinsics.checkNotNullParameter(r1, "selector");
                this.c = "search_query_all";
            }
        };
        LJJ = new AbstractC886003Rn<Object>(r1) { // from class: X.0374
            public final String b;
            public final C03QH c;

            @Override // X.InterfaceC886503Rs
            public final InterfaceC885603Rj LJI() {
                return this.c;
            }

            @Override // X.InterfaceC886503Rs
            public final String LJII() {
                return this.b;
            }

            {
                Intrinsics.checkNotNullParameter(r1, "selector");
                this.b = "app_exit_prob";
                this.c = r1;
            }
        };
        LJJI = new AbstractC886003Rn<Object>(r1) { // from class: X.03B1
            public final C03QH b;
            public final String c;

            @Override // X.InterfaceC886503Rs
            public final InterfaceC885603Rj LJI() {
                return this.b;
            }

            @Override // X.InterfaceC886503Rs
            public final String LJII() {
                return this.c;
            }

            {
                Intrinsics.checkNotNullParameter(r1, "selector");
                this.b = r1;
                this.c = "is_commerce_consumed";
            }
        };
    }

    public final boolean LJFF(Aweme aweme) {
        String aid;
        Aweme aweme2 = LIZIZ;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        if (!TextUtils.equals(aid, aweme.getAid())) {
            if (LJFF > 0) {
                LJI += System.currentTimeMillis() - LJFF;
                LJFF = 0L;
            }
            LJII();
            return true;
        }
        return false;
    }

    @Override // X.C03I9
    public final void LIZ(Aweme aweme, String tab) {
        String aid;
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Aweme aweme2 = LIZIZ;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        if (TextUtils.equals(aid, aweme.getAid()) && LJFF > 0) {
            LJI += System.currentTimeMillis() - LJFF;
            LJFF = 0L;
        }
        LJIIIIZZ = false;
    }

    @Override // X.C03I9
    public final void LIZLLL(Aweme aweme, String str) {
        String aid;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!LJIIIIZZ && Intrinsics.areEqual(str, LIZJ)) {
            String aid2 = aweme.getAid();
            Aweme aweme2 = LIZIZ;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            if (TextUtils.equals(aid2, aid)) {
                if (LJFF > 0) {
                    LJI += System.currentTimeMillis() - LJFF;
                    LJFF = 0L;
                }
                LJII();
                LIZIZ = null;
                LIZJ = null;
            }
        }
    }

    @Override // X.C03I9
    public final void LIZIZ(Aweme aweme, String tab, String str) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        LJFF(aweme);
        LJI(aweme, tab, str);
        LJIIIIZZ = true;
    }

    @Override // X.C03I9
    public final void LIZJ(Aweme aweme, String tab, String str) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (LJFF(aweme)) {
            LJI(aweme, tab, str);
        } else {
            LJFF = System.currentTimeMillis();
        }
        LJIIIIZZ = true;
    }

    @Override // X.C03I9
    public final void LJ(final String tab, final Aweme aweme, String str) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        SequenceWorkThread.LIZ(new Runnable() { // from class: X.03PH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FeedLogicFeatureCollector.LJIILLIIL.LJIIIZ(aweme, 0, tab);
            }
        });
        LJFF(aweme);
        LJI(aweme, tab, str);
    }

    public final void LJI(Aweme aweme, String str, String str2) {
        LIZJ = str;
        LIZIZ = aweme;
        LIZLLL = str2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        LJFF = jCurrentTimeMillis;
        LJI = 0L;
        LJII = jCurrentTimeMillis;
    }
}
