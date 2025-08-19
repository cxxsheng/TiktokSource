package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide;

import O.O;
import X.C13K4;
import X.C905003Yv;
import X.C905303Yy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.api.FeedApi;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideStrategy;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.exp.FeedTabLandingExperiment;
import com.ss.android.ugc.aweme.feed.settings.ExitConfig;
import com.ss.android.ugc.aweme.feed.settings.TabLandGuideSettings;
import com.ss.android.ugc.aweme.feed.settings.TabLandItemConfig;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes36.dex */
public final class TabLandGuideStrategy {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(438));
    public static String LIZIZ;
    public static final HashMap<String, Integer> LIZJ;
    public static final HashMap<Integer, String> LIZLLL;
    public static final Lazy LJ;
    public static final Lazy LJFF;
    public static final Lazy LJI;
    public static final Lazy LJII;

    public static Keva LJIIIZ() {
        return (Keva) LIZ.getValue();
    }

    public static Map LJIILIIL() {
        return (Map) LJFF.getValue();
    }

    public static boolean LIZIZ() {
        boolean z;
        if (((Boolean) LIZ().getFirst()).booleanValue() && ((Boolean) LIZJ("homepage_mall").getFirst()).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        if (Intrinsics.areEqual("homepage_mall", "homepage_mall")) {
            C905003Yv.LIZIZ = z;
        }
        return z;
    }

    public static String LJIIL() {
        String string;
        try {
            string = LJIIIZ().getString("tab_land_guide_show_history_timestamp_list_key", "");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.mai1.tab4.tab8", "gtablan1shisstr2", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log(O.C("Try exception occur ", e.getMessage()));
        }
        if (string == null) {
            return "";
        }
        return string;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00bb, code lost:
    
        r0 = r9.size();
     */
    /* JADX WARN: Type inference failed for: r0v24, types: [T, kotlin.Unit] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair LIZ() {
        /*
            X.03Yy r0 = com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.exp.FeedTabLandingExperiment.LIZ
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            boolean r0 = r0.isLogin()
            if (r0 != 0) goto L16
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandNotShowReason r0 = com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandNotShowReason.NotLogin
            r2.<init>(r1, r0)
            return r2
        L16:
            boolean r0 = com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.exp.FeedTabLandingExperiment.LIZJ
            if (r0 == 0) goto L24
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandNotShowReason r0 = com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandNotShowReason.NotHitAb
            r2.<init>(r1, r0)
            return r2
        L24:
            com.ss.aweme.paas.CallScope r2 = new com.ss.aweme.paas.CallScope
            r2.<init>()
            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
            boolean r0 = r2.getHasMatched()
            if (r0 != 0) goto L3a
            com.ss.aweme.paas.CallResult r1 = r2.getCallResult()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            r1.value = r0
        L3a:
            r2.getCallResult()
            com.ss.android.ugc.aweme.feed.settings.TabLandGuideSettings r0 = com.ss.android.ugc.aweme.feed.settings.TabLandGuideSettings.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.feed.settings.TabLandSettingConfig r0 = com.ss.android.ugc.aweme.feed.settings.TabLandGuideSettings.LIZIZ()
            int r2 = r0.LIZJ()
            com.ss.android.ugc.aweme.feed.settings.TabLandSettingConfig r0 = com.ss.android.ugc.aweme.feed.settings.TabLandGuideSettings.LIZIZ()
            int r6 = r0.LIZIZ()
            java.lang.String r0 = LJIIL()
            java.util.List r9 = LJIIJJI(r0)
            boolean r1 = r9.isEmpty()
            r0 = 0
            if (r1 != 0) goto L91
            long r7 = java.lang.System.currentTimeMillis()
            int r0 = r2 * 60
            int r0 = r0 * 60
            int r0 = r0 * 1000
            long r0 = (long) r0
            long r7 = r7 - r0
            java.util.Iterator r5 = r9.iterator()
            r4 = 0
        L72:
            boolean r0 = r5.hasNext()
            r3 = -1
            if (r0 == 0) goto Lbb
            java.lang.Object r0 = r5.next()
            java.lang.Number r0 = (java.lang.Number) r0
            long r1 = r0.longValue()
            int r0 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r0 >= 0) goto Lb8
            if (r4 == r3) goto Lbb
            int r0 = r9.size()
            int r0 = kotlin.ranges.RangesKt.coerceAtMost(r4, r0)
        L91:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r1 = "hadShowCount = "
            r2.append(r1)
            r2.append(r0)
            java.lang.String r1 = ", showFrequencyPerHours = "
            r2.append(r1)
            r2.append(r6)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            LJIILLIIL(r1)
            if (r0 < r6) goto Lc0
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandNotShowReason r0 = com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandNotShowReason.BeyondFrequency
            r2.<init>(r1, r0)
            return r2
        Lb8:
            int r4 = r4 + 1
            goto L72
        Lbb:
            int r0 = r9.size()
            goto L91
        Lc0:
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandNotShowReason r0 = com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandNotShowReason.None
            r2.<init>(r1, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideStrategy.LIZ():kotlin.Pair");
    }

    public static void LJIJ() {
        String str = "";
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.mai1.tab4.tab8", "utabidlifolasint1hou1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Try exception occur ");
            sb.append(e.getMessage());
            CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        }
        if (FeedTabLandingExperiment.LIZJ) {
            return;
        }
        TabLandGuideSettings.LIZ.getClass();
        int iLIZJ = TabLandGuideSettings.LIZIZ().LIZJ();
        String[] strArrLIZIZ = FeedTabLandingExperiment.LIZIZ().LIZIZ();
        if (strArrLIZIZ != null) {
            String strRelease = "";
            for (String str2 : strArrLIZIZ) {
                double dLJII = LJII(str2);
                if (dLJII > 0.0d && dLJII <= iLIZJ / 24) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append(str2);
                    sb2.append(',');
                    strRelease = StringBuilderCache.release(sb2);
                }
            }
            str = strRelease;
        }
        String strRemoveSuffix = StringsKt__StringsKt.removeSuffix(str, (CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SP);
        LJIILLIIL("updateTabIdListForLastInternalHours ,feedapi param result = " + strRemoveSuffix);
        FeedApi.LJIIJ = strRemoveSuffix;
    }

    static {
        String strLIZ = null;
        try {
            String string = LJIIIZ().getString("tab_land_guide_land_from_hot_to_other_key", null);
            if (string != null) {
                strLIZ = C13K4.LIZ(string);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.mai1.tab4.tab8", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log(O.C("Try exception occur ", e.getMessage()));
        }
        LIZIZ = strLIZ;
        LIZJ = MapsKt__MapsKt.hashMapOf(TuplesKt.to("None", 0), TuplesKt.to("Digg", 0), TuplesKt.to("Collect", 0), TuplesKt.to("Comment", 0), TuplesKt.to("Share", 0), TuplesKt.to("PlayProgress", 0), TuplesKt.to("Mall", 0), TuplesKt.to("ShoppingInner", 0), TuplesKt.to("Life", 0), TuplesKt.to("PlayDuration", 0), TuplesKt.to("ClickPhotoText", 0), TuplesKt.to("Follow", 0), TuplesKt.to("ClickBottomBar", 0));
        LIZLLL = MapsKt__MapsKt.hashMapOf(TuplesKt.to(0, "None"), TuplesKt.to(1, "PlayProgress"), TuplesKt.to(2, "Digg"), TuplesKt.to(3, "Comment"), TuplesKt.to(4, "Collect"), TuplesKt.to(5, "Share"), TuplesKt.to(6, "Mall"), TuplesKt.to(7, "ShoppingInner"), TuplesKt.to(8, "Life"), TuplesKt.to(9, "PlayDuration"), TuplesKt.to(10, "ClickPhotoText"), TuplesKt.to(11, "Follow"), TuplesKt.to(12, "ClickBottomBar"));
        LJ = LazyKt__LazyJVMKt.lazy((TabLandGuideStrategy$tabLandBackHotHistroyShowMap$2) new Function0<HashMap<String, Boolean>>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideStrategy$tabLandBackHotHistroyShowMap$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ HashMap<String, Boolean> invoke() {
                return new HashMap<>();
            }
        });
        LJFF = LazyKt__LazyJVMKt.lazy((TabLandGuideStrategy$tabTriggerMap$2) new Function0<Map<String, Map<String, Integer>>>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideStrategy$tabTriggerMap$2
            /* JADX WARN: Removed duplicated region for block: B:15:0x0048  */
            @Override // kotlin.jvm.functions.Function0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ java.util.Map<java.lang.String, java.util.Map<java.lang.String, java.lang.Integer>> invoke() {
                /*
                    r12 = this;
                    kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideStrategy.LIZ
                    com.bytedance.keva.Keva r2 = com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideStrategy.LJIIIZ()
                    java.lang.String r0 = "access$getKevaRepo(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
                    java.lang.String r8 = "java/lang/Exception"
                    java.lang.String r7 = "1"
                    java.lang.String r6 = "get20dimma"
                    java.lang.String r5 = "c.s.a.u.aw.f.pla1.bu.mai1.tab4.sha17"
                    java.lang.String r1 = "tab_land_guide_trigger_key"
                    r4 = 0
                    java.lang.String r0 = ""
                    java.lang.String r1 = r2.getString(r1, r0)     // Catch: java.lang.Exception -> L37
                    if (r1 == 0) goto L48
                    int r0 = r1.length()     // Catch: java.lang.Exception -> L37
                    if (r0 <= 0) goto L27
                    r0 = 1
                    goto L28
                L27:
                    r0 = 0
                L28:
                    if (r0 != 0) goto L2b
                    r1 = r4
                L2b:
                    if (r1 == 0) goto L48
                    org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L37
                    r0.<init>(r1)     // Catch: java.lang.Exception -> L37
                    java.util.Map r0 = com.ss.android.ugc.effectmanager.common.utils.JsonExtKt.toMap(r0)     // Catch: java.lang.Exception -> L37
                    goto L49
                L37:
                    r0 = move-exception
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r6, r8, r7)
                    java.lang.String r1 = "Try exception occur "
                    java.lang.String r0 = r0.getMessage()
                    java.lang.String r0 = O.O.C(r1, r0)
                    com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r0)
                L48:
                    r0 = r4
                L49:
                    if (r0 == 0) goto Lce
                    java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
                    r4.<init>()
                    java.util.Set r0 = r0.entrySet()
                    java.util.Iterator r11 = r0.iterator()
                L58:
                    boolean r0 = r11.hasNext()
                    if (r0 == 0) goto Lce
                    java.lang.Object r0 = r11.next()
                    java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                    java.lang.Object r3 = r0.getKey()
                    java.lang.Object r1 = r0.getValue()
                    java.lang.String r0 = "null cannot be cast to non-null type kotlin.collections.Map<*, *>"
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                    java.util.Map r1 = (java.util.Map) r1
                    java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
                    r2.<init>()
                    java.util.Set r0 = r1.entrySet()
                    java.util.Iterator r10 = r0.iterator()
                L81:
                    boolean r0 = r10.hasNext()
                    if (r0 == 0) goto L58
                    java.lang.Object r1 = r10.next()
                    java.util.Map$Entry r1 = (java.util.Map.Entry) r1
                    java.lang.Object r9 = r1.getKey()     // Catch: java.lang.Exception -> Lbc
                    java.lang.String r0 = "null cannot be cast to non-null type kotlin.String"
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r9, r0)     // Catch: java.lang.Exception -> Lbc
                    java.lang.String r9 = (java.lang.String) r9     // Catch: java.lang.Exception -> Lbc
                    java.lang.Object r1 = r1.getValue()     // Catch: java.lang.NumberFormatException -> Laa java.lang.Exception -> Lbc
                    java.lang.String r0 = "null cannot be cast to non-null type kotlin.Int"
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)     // Catch: java.lang.NumberFormatException -> Laa java.lang.Exception -> Lbc
                    java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.NumberFormatException -> Laa java.lang.Exception -> Lbc
                    int r0 = r1.intValue()     // Catch: java.lang.NumberFormatException -> Laa java.lang.Exception -> Lbc
                    goto Lb1
                Laa:
                    r1 = move-exception
                    java.lang.String r0 = "java/lang/NumberFormatException"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r6, r0, r7)     // Catch: java.lang.Exception -> Lbc
                    r0 = 0
                Lb1:
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Exception -> Lbc
                    r2.put(r9, r0)     // Catch: java.lang.Exception -> Lbc
                    r4.put(r3, r2)     // Catch: java.lang.Exception -> Lbc
                    goto L81
                Lbc:
                    r0 = move-exception
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r6, r8, r7)
                    java.lang.String r1 = "get2DimensionMap for repoKeyName = tab_land_guide_trigger_key is exception occur, "
                    java.lang.String r0 = r0.getMessage()
                    java.lang.String r0 = O.O.C(r1, r0)
                    com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r0)
                    goto L81
                Lce:
                    if (r4 != 0) goto Ld5
                    java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
                    r4.<init>()
                Ld5:
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideStrategy$tabTriggerMap$2.invoke():java.lang.Object");
            }
        });
        LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(439));
        LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(492));
        ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.13K1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Lazy lazy = TabLandGuideStrategy.LIZ;
                TabLandGuideStrategy.LJIJ();
            }
        });
    }

    public static void LJIILLIIL(String str) {
        ALog.i("TabLandGuideStrategy", str);
    }

    public static TabLandItemConfig LJFF(String str) {
        TabLandGuideSettings.LIZ.getClass();
        return TabLandGuideSettings.LIZ(str);
    }

    public static void LJ(String str) {
        Keva kevaLJIIIZ = LJIIIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tab_land_guide_not_click_show_list_timestamp");
        sb.append(str);
        kevaLJIIIZ.storeString(StringBuilderCache.release(sb), "");
    }

    public static boolean LJIILJJIL(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return ((Map) LJI.getValue()).containsKey(str);
    }

    public static double LJII(String str) {
        Long l = (Long) ((Map) LJII.getValue()).get(str);
        if (l != null) {
            if (l.longValue() != 0) {
                return (System.currentTimeMillis() - r2) / 86400000;
            }
            return -1.0d;
        }
        return -1.0d;
    }

    public static String LJIIIIZZ(String str) {
        String string;
        try {
            string = LJIIIZ().getString(O.C("tab_land_guide_not_click_show_list_timestamp", str), "");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.mai1.tab4.tab8", "ggusnot1clhisstr2", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log(O.C("Try exception occur ", e.getMessage()));
        }
        if (string == null) {
            return "";
        }
        return string;
    }

    public static long LJIIJ(String str) {
        long j = 0;
        try {
            j = LJIIIZ().getLong(O.C("tab_land_guide_show_count_entire_life_cycle", str), 0L);
            return j;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.mai1.tab4.tab8", "gtablan1scou", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log(O.C("Try exception occur ", e.getMessage()));
            return j;
        }
    }

    public static void LJIJJ(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Keva kevaLJIIIZ = LJIIIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tab_land_guide_show_history_timestamp_of_special_tab_key");
        sb.append(tabId);
        kevaLJIIIZ.storeLong(StringBuilderCache.release(sb), System.currentTimeMillis());
    }

    public static String LJI(List list) {
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(list);
            while (!arrayList.isEmpty()) {
                String str = (String) CollectionsKt__MutableCollectionsKt.removeFirst(arrayList);
                if (FeedTabLandingExperiment.LIZ(str) && (!Intrinsics.areEqual("homepage_hot", "homepage_hot") || ((Boolean) LIZJ(str).getFirst()).booleanValue())) {
                    if (LJIILL(str)) {
                        return C13K4.LIZ(str);
                    }
                }
            }
            return C13K4.LIZ((String) list.get(0));
        }
        return null;
    }

    public static List LJIIJJI(String str) throws NumberFormatException {
        boolean z;
        boolean z2;
        boolean z3;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) StringsKt__StringsKt.removeSuffix(str, (CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SP), new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it = listSplit$default.iterator();
        while (true) {
            long j = -1;
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            try {
                if (str2.length() == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z3) {
                    j = Long.parseLong(str2);
                }
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.mai1.tab4.tab8", "gtablan1shisli", "java/lang/NumberFormatException", ProfileManager.VERSION);
            }
            arrayList.add(Long.valueOf(j));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (((Number) next).longValue() != -1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                arrayList2.add(next);
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJIILL(java.lang.String r15) {
        /*
            java.lang.String r0 = "targetTabId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            X.03Yy r0 = com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.exp.FeedTabLandingExperiment.LIZ
            com.ss.android.ugc.aweme.feed.settings.TabLandGuideSettings r0 = com.ss.android.ugc.aweme.feed.settings.TabLandGuideSettings.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.feed.settings.TabLandItemConfig r14 = com.ss.android.ugc.aweme.feed.settings.TabLandGuideSettings.LIZ(r15)
            r13 = 0
            if (r14 == 0) goto L94
            int r5 = r14.LJIIIIZZ()
        L17:
            r6 = 0
            if (r14 == 0) goto Lb8
            java.lang.Integer[] r8 = r14.LIZIZ()
            r7 = 1
            if (r8 == 0) goto Lb8
            java.util.ArrayList r4 = new java.util.ArrayList
            int r0 = r8.length
            r4.<init>(r0)
            int r3 = r8.length
            r2 = 0
        L29:
            if (r2 >= r3) goto L96
            r0 = r8[r2]
            int r12 = r0.intValue()
            java.util.HashMap<java.lang.Integer, java.lang.String> r11 = com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideStrategy.LIZLLL
            java.lang.Integer r0 = java.lang.Integer.valueOf(r12)
            java.lang.Object r1 = r11.get(r0)
            java.lang.String r10 = "None"
            if (r1 != 0) goto L40
            r1 = r10
        L40:
            java.util.Map r0 = LJIILIIL()
            java.lang.Object r0 = r0.get(r15)
            java.util.Map r0 = (java.util.Map) r0
            if (r0 == 0) goto L92
            java.lang.Object r0 = r0.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L92
            int r9 = r0.intValue()
        L58:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "print each event type histroy trigger times [targetTabId = "
            r1.append(r0)
            r1.append(r15)
            java.lang.String r0 = ", eventType = "
            r1.append(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r12)
            java.lang.Object r0 = r11.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L76
            r10 = r0
        L76:
            r1.append(r10)
            java.lang.String r0 = "], times = "
            r1.append(r0)
            r1.append(r9)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            LJIILLIIL(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r9)
            r4.add(r0)
            int r2 = r2 + 1
            goto L29
        L92:
            r9 = -1
            goto L58
        L94:
            r5 = 0
            goto L17
        L96:
            int[] r4 = kotlin.collections.CollectionsKt.toIntArray(r4)
            if (r4 == 0) goto Lb8
            int r0 = r4.length
            if (r0 != 0) goto La7
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Empty array can't be reduced."
            r1.<init>(r0)
            throw r1
        La7:
            r3 = r4[r13]
            int r2 = kotlin.collections.ArraysKt.getLastIndex(r4)
            if (r7 > r2) goto Lb9
            r1 = 1
        Lb0:
            r0 = r4[r1]
            int r3 = r3 + r0
            if (r1 == r2) goto Lb9
            int r1 = r1 + 1
            goto Lb0
        Lb8:
            r3 = 0
        Lb9:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "print sum trigger times for event type array,the setting is "
            r1.append(r0)
            if (r14 == 0) goto Lc8
            java.lang.String r6 = r14.toString()
        Lc8:
            r1.append(r6)
            java.lang.String r0 = " \nhistoryTriggerTimes = "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            LJIILLIIL(r0)
            if (r3 < r5) goto Ldf
            if (r3 <= 0) goto Ldf
            r13 = 1
        Ldf:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideStrategy.LJIILL(java.lang.String):boolean");
    }

    public static Pair LIZJ(String targetTabId) {
        Number numberValueOf;
        int iLJI;
        ExitConfig exitConfigLIZJ;
        Intrinsics.checkNotNullParameter(targetTabId, "targetTabId");
        C905303Yy c905303Yy = FeedTabLandingExperiment.LIZ;
        List listLJIIJJI = LJIIJJI(LJIIIIZZ(targetTabId));
        if (!listLJIIJJI.isEmpty()) {
            TabLandGuideSettings.LIZ.getClass();
            TabLandItemConfig tabLandItemConfigLIZ = TabLandGuideSettings.LIZ(targetTabId);
            if (tabLandItemConfigLIZ != null && (exitConfigLIZJ = tabLandItemConfigLIZ.LIZJ()) != null) {
                Triple<Integer, Integer, Integer> tripleLIZ = exitConfigLIZJ.LIZ();
                if (tripleLIZ != null) {
                    int iIntValue = tripleLIZ.getSecond().intValue();
                    int iIntValue2 = tripleLIZ.getThird().intValue();
                    if (listLJIIJJI.size() >= iIntValue) {
                        if (System.currentTimeMillis() - ((Number) listLJIIJJI.get(0)).longValue() > iIntValue2 * 24 * 60 * 60 * 1000) {
                            LJ(targetTabId);
                        } else {
                            return new Pair(Boolean.FALSE, TabLandNotShowReason.InExitDuration);
                        }
                    }
                }
                Triple<Integer, Integer, Integer> tripleLIZIZ = exitConfigLIZJ.LIZIZ();
                if (tripleLIZIZ != null) {
                    int iIntValue3 = tripleLIZIZ.getSecond().intValue();
                    int iIntValue4 = tripleLIZIZ.getThird().intValue();
                    if (listLJIIJJI.size() >= iIntValue3) {
                        if (System.currentTimeMillis() - ((Number) listLJIIJJI.get(0)).longValue() > iIntValue4 * 60 * 60 * 1000) {
                            LJ(targetTabId);
                        } else {
                            return new Pair(Boolean.FALSE, TabLandNotShowReason.InExitDuration);
                        }
                    }
                }
            }
        }
        TabLandGuideSettings.LIZ.getClass();
        TabLandItemConfig tabLandItemConfigLIZ2 = TabLandGuideSettings.LIZ(targetTabId);
        if (tabLandItemConfigLIZ2 != null) {
            numberValueOf = Float.valueOf(tabLandItemConfigLIZ2.LIZLLL());
        } else {
            numberValueOf = 3;
        }
        double dLJII = LJII(targetTabId);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("internalDaysForLastShow for ");
        sb.append(targetTabId);
        sb.append(" is ");
        sb.append(dLJII);
        sb.append(",and the internal days in hot to other tab setting is ");
        sb.append(numberValueOf);
        LJIILLIIL(StringBuilderCache.release(sb));
        if (0.0d <= dLJII && dLJII <= numberValueOf.floatValue()) {
            return new Pair(Boolean.FALSE, TabLandNotShowReason.BeyondFrequency);
        }
        TabLandItemConfig tabLandItemConfigLIZ3 = TabLandGuideSettings.LIZ(targetTabId);
        if (tabLandItemConfigLIZ3 != null) {
            iLJI = tabLandItemConfigLIZ3.LJI();
        } else {
            iLJI = 0;
        }
        long jLJIIJ = LJIIJ(targetTabId);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("showFrequencyEntireLifeCycle for ");
        sb2.append(targetTabId);
        sb2.append(" is ");
        sb2.append(jLJIIJ);
        sb2.append(",and the showFrequencyEntireLifeCycle in hot to other tab setting is ");
        sb2.append(iLJI);
        LJIILLIIL(StringBuilderCache.release(sb2));
        long j = iLJI;
        if (1 <= j && j <= jLJIIJ) {
            return new Pair(Boolean.FALSE, TabLandNotShowReason.BeyondFrequency);
        }
        return new Pair(Boolean.TRUE, TabLandNotShowReason.None);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x010e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIZILJ(java.lang.String r14) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 471
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideStrategy.LJIIZILJ(java.lang.String):void");
    }

    public static void LJIJI(String str) throws NumberFormatException {
        long jLongValue;
        String str2;
        TabLandGuideSettings.LIZ.getClass();
        int iLIZJ = TabLandGuideSettings.LIZIZ().LIZJ();
        List listLJIIJJI = LJIIJJI(LJIIL());
        if (listLJIIJJI != null && !listLJIIJJI.isEmpty()) {
            jLongValue = ((Number) listLJIIJJI.get(0)).longValue();
        } else {
            jLongValue = 0;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - (((iLIZJ * 60) * 60) * 1000);
        Iterator it = listLJIIJJI.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (((Number) it.next()).longValue() < jCurrentTimeMillis) {
                if (i != -1) {
                    listLJIIJJI = listLJIIJJI.subList(0, RangesKt___RangesKt.coerceAtMost(i, listLJIIJJI.size()));
                }
            } else {
                i++;
            }
        }
        if (!listLJIIJJI.isEmpty()) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIJJI, 10));
            Iterator it2 = listLJIIJJI.iterator();
            while (it2.hasNext()) {
                arrayList.add(String.valueOf(((Number) it2.next()).longValue()));
            }
            Iterator it3 = arrayList.iterator();
            if (it3.hasNext()) {
                Object next = it3.next();
                while (it3.hasNext()) {
                    String str3 = (String) it3.next();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append((String) next);
                    sb.append(',');
                    sb.append(str3);
                    next = StringBuilderCache.release(sb);
                }
                str2 = (String) next;
            } else {
                throw new UnsupportedOperationException("Empty collection can't be reduced.");
            }
        } else {
            str2 = "";
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (jCurrentTimeMillis2 > jLongValue) {
            LJIIIZ().storeString("tab_land_guide_show_history_timestamp_list_key", jCurrentTimeMillis2 + ',' + str2);
        }
        LJIJ();
        LJIIIZ().storeLong("tab_land_guide_show_count_entire_life_cycle" + str, LJIIJ(str) + 1);
    }

    public static boolean LIZLLL(String tabId, TabLandGuideTriggerEventType triggerEventType) {
        Integer num;
        Object next;
        String[] strArrLIZ;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(triggerEventType, "triggerEventType");
        TabLandGuideSettings.LIZ.getClass();
        TabLandItemConfig tabLandItemConfigLIZ = TabLandGuideSettings.LIZ(tabId);
        if (tabLandItemConfigLIZ != null) {
            if (triggerEventType != TabLandGuideTriggerEventType.ClickBottomBar || ((strArrLIZ = tabLandItemConfigLIZ.LIZ()) != null && ArraysKt___ArraysKt.contains(strArrLIZ, triggerEventType.getStrType()))) {
                Set<Map.Entry<Integer, String>> setEntrySet = LIZLLL.entrySet();
                Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                Iterator<T> it = setEntrySet.iterator();
                while (true) {
                    num = null;
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((Map.Entry) next).getValue(), triggerEventType.name())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                Map.Entry entry = (Map.Entry) next;
                if (entry != null) {
                    num = (Integer) entry.getKey();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("triggerEventType = ");
                sb.append(triggerEventType.name());
                sb.append(", transfer Int value = ");
                sb.append(num);
                LJIILLIIL(StringBuilderCache.release(sb));
                Integer[] numArrLIZIZ = tabLandItemConfigLIZ.LIZIZ();
                if (numArrLIZIZ != null) {
                    for (Integer num2 : numArrLIZIZ) {
                        int iIntValue = num2.intValue();
                        if (num != null && iIntValue == num.intValue()) {
                            num2.intValue();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("findTriggerType = ");
                            sb2.append(triggerEventType);
                            LJIILLIIL(StringBuilderCache.release(sb2));
                            return true;
                        }
                    }
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("triggerEventType = ");
                sb3.append(triggerEventType);
                sb3.append(", the setting config = ");
                sb3.append(Arrays.toString(tabLandItemConfigLIZ.LIZIZ()));
                sb3.append(" are not in settinng config event type array, don't trigger");
                LJIILLIIL(StringBuilderCache.release(sb3));
                return false;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("ClickBottomBar type = ");
            sb4.append(triggerEventType.getStrType());
            sb4.append(", the anchor types = ");
            sb4.append(Arrays.toString(tabLandItemConfigLIZ.LIZ()));
            sb4.append(", don't trigger");
            LJIILLIIL(StringBuilderCache.release(sb4));
            return false;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("tabId = ");
        sb5.append(tabId);
        sb5.append(", don't find in setting config, don't trigger");
        LJIILLIIL(StringBuilderCache.release(sb5));
        return false;
    }
}
