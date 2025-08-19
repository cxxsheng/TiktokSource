package com.ss.android.ugc.aweme.commercialize.util;

import X.C13F5;
import X.C1544500qBZ;
import X.C19818112Zc;
import X.C938260aPl;
import X.InterfaceC1232480i4J;
import X.InterfaceC930380aD3;
import X.InterfaceC938200aPf;
import X.RunnableC789110Uqg;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.ad.feed.UnshowAdMobAB;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.rank.PitayaRearRefreshBugfixAB;
import com.ss.android.ugc.aweme.commercialize.util.UnShowAdMobHelper;
import com.ss.android.ugc.aweme.feed.experiment.FeedLoadLatestFixSettings;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS107S0101000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class UnShowAdMobHelper implements InterfaceC1232480i4J, InterfaceC930380aD3 {
    public static volatile boolean LIZJ;
    public static final TransmitHandler LJ;
    public static Aweme LJFF;
    public static final RunnableC789110Uqg LJI;
    public static final Lazy LJII;
    public static final Lazy LJIIIIZZ;
    public static List<? extends JSONObject> LJIIIZ;
    public static final UnShowAdMobHelper LIZ = new UnShowAdMobHelper();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(723));
    public static final HashMap<String, Aweme> LIZLLL = new HashMap<>();

    @Override // X.InterfaceC1232480i4J
    public final void LIZJ() {
    }

    @Override // X.InterfaceC1232480i4J
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC1232480i4J
    public final void LJFF(Map<String, String> map) {
    }

    @Override // X.InterfaceC1232480i4J
    public final void onCompletedPlay(String str) {
    }

    public static Keva LJIIJ() {
        Object value = LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    public static InterfaceC938200aPf LJIIJJI() {
        return (InterfaceC938200aPf) LJIIIIZZ.getValue();
    }

    public static String LJIIIZ() {
        String string = LJIIJ().getString("un_show_ad_array_key", ProfileManager.VERSION);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // X.InterfaceC930380aD3
    public final void LJ() {
        if (UnshowAdMobAB.LIZ().getEnableUnshowMob() && UnshowAdMobAB.LIZ().getEnableAutoUpdate()) {
            TransmitHandler transmitHandler = LJ;
            RunnableC789110Uqg runnableC789110Uqg = LJI;
            QmiHandler.removeCallbacks2(transmitHandler, runnableC789110Uqg);
            transmitHandler.postDelayed(runnableC789110Uqg, UnshowAdMobAB.LIZ().getAutoUpdateDelay());
        }
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "UnShowAdMobHelper_<clinit>_handler");
        LJ = transmitHandler;
        LJI = RunnableC789110Uqg.a;
        LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(250));
        LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(724));
        LJIIIZ = CollectionsKt__CollectionsKt.emptyList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIIL() {
        String string;
        JsonObject jsonObject;
        JsonObject jsonObject2;
        long jCurrentTimeMillis;
        Unit unit;
        String str = ProfileManager.VERSION;
        if (LIZJ) {
            return;
        }
        String strLJIIIZ = LJIIIZ();
        Set<String> stringSet = LJIIJ().getStringSet(strLJIIIZ, SetsKt__SetsKt.emptySet());
        Intrinsics.checkNotNull(stringSet);
        try {
            Iterator<T> it = stringSet.iterator();
            while (it.hasNext()) {
                try {
                    jsonObject = new JsonParser().parse((String) it.next()).getAsJsonObject();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.uti.uns1", "senadifstrse", "java/lang/Exception", ProfileManager.VERSION);
                    jsonObject = new JsonObject();
                }
                try {
                    jsonObject2 = new JsonParser().parse(jsonObject.getAsJsonPrimitive("ad_extra_data").getAsString()).getAsJsonObject();
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com1.uti.uns1", "senadifstrse", "java/lang/Exception", ProfileManager.VERSION);
                    jsonObject2 = new JsonObject();
                }
                try {
                    jCurrentTimeMillis = System.currentTimeMillis() - jsonObject2.getAsJsonPrimitive("local_create_time").getAsLong();
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com1.uti.uns1", "senadifstrse", "java/lang/Exception", ProfileManager.VERSION);
                    jCurrentTimeMillis = -1;
                }
                jsonObject2.addProperty("duration", Long.valueOf(jCurrentTimeMillis));
                jsonObject.addProperty("ad_extra_data", jsonObject2.toString());
                Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("unshow_reason", String.valueOf(3)));
                Set<Map.Entry<String, JsonElement>> setEntrySet = jsonObject.entrySet();
                Intrinsics.checkNotNullExpressionValue(setEntrySet, "entrySet(...)");
                Iterator<T> it2 = setEntrySet.iterator();
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    mapMutableMapOf.put(entry.getKey(), ((JsonElement) entry.getValue()).getAsString());
                }
                IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
                if (iAppLogDepend != 0) {
                    iAppLogDepend.onEventV3Map("unshow", mapMutableMapOf);
                }
                String str2 = (String) mapMutableMapOf.get("ad_extra_data");
                if (str2 != null) {
                    try {
                        JSONObject jSONObject = new JSONObject(str2);
                        jSONObject.put("unshow_reason", String.valueOf(3));
                        IAppLogDepend iAppLogDepend2 = C1544500qBZ.LIZIZ;
                        if (iAppLogDepend2 != null) {
                            iAppLogDepend2.onEventV3Json("unshow", jSONObject);
                            unit = Unit.INSTANCE;
                        } else {
                            unit = null;
                        }
                        Result.m1866constructorimpl(unit);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.uti.uns1", "senadifstrse", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com1.uti.uns1", "senadifstrse", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
        LJIIJ().storeStringSet(strLJIIIZ, SetsKt__SetsKt.emptySet());
        Keva kevaLJIIJ = LJIIJ();
        Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strLJIIIZ);
        if (intOrNull != null && (string = Integer.valueOf((intOrNull.intValue() + 1) % 2).toString()) != null) {
            str = string;
        }
        kevaLJIIJ.storeString("un_show_ad_array_key", str);
        LIZJ = true;
    }

    @Override // X.InterfaceC930380aD3
    public final void LIZIZ(final Aweme aweme) {
        String creativeIdStr;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!UnshowAdMobAB.LIZ().getEnableUnshowMob()) {
            return;
        }
        if (UnshowAdMobAB.LIZ().getEnableNewUnshowMob()) {
            InterfaceC938200aPf interfaceC938200aPfLJIIJJI = LJIIJJI();
            if (interfaceC938200aPfLJIIJJI != null) {
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ == null || (creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr()) == null) {
                    creativeIdStr = "";
                }
                interfaceC938200aPfLJIIJJI.LJ(creativeIdStr, AFLambdaS358S0000000_6.get$arr$(271));
                return;
            }
            return;
        }
        ((ExecutorService) LJII.getValue()).execute(new Runnable() { // from class: X.0Uqe
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!UnShowAdMobHelper.LIZJ) {
                    UnShowAdMobHelper unShowAdMobHelper = UnShowAdMobHelper.LIZ;
                    UnShowAdMobHelper.LJIIL();
                }
                UnShowAdMobHelper unShowAdMobHelper2 = UnShowAdMobHelper.LIZ;
                Aweme aweme2 = aweme;
                try {
                    HashMap<String, Aweme> map = UnShowAdMobHelper.LIZLLL;
                    String aid = aweme2.getAid();
                    if (aid == null) {
                        aid = "";
                    }
                    map.remove(aid);
                    HashSet hashSet = new HashSet();
                    Iterator<Map.Entry<String, Aweme>> it = map.entrySet().iterator();
                    while (true) {
                        boolean zHasNext = it.hasNext();
                        UnShowAdMobHelper unShowAdMobHelper3 = UnShowAdMobHelper.LIZ;
                        if (zHasNext) {
                            hashSet.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(UnShowAdMobHelper.LJIIIIZZ(it.next().getValue())));
                        } else {
                            UnShowAdMobHelper.LJIIJ().storeStringSet(UnShowAdMobHelper.LJIIIZ(), hashSet);
                            return;
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.uti.uns1", "remadi", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        });
    }

    public static JSONObject LJIIIIZZ(Aweme aweme) throws JSONException {
        long jLongValue;
        String creativeIdStr;
        Long lValueOf;
        Integer numValueOf;
        Integer numValueOf2;
        String logExtra;
        Long adId;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("aweme_id", aweme.getAid());
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null && (adId = awemeRawAdLIZIZ.getAdId()) != null) {
            jLongValue = adId.longValue();
        } else {
            jLongValue = 0;
        }
        jSONObject.put("ad_id", jLongValue);
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
        Long creativeId = null;
        if (awemeRawAdLIZIZ2 != null) {
            creativeIdStr = awemeRawAdLIZIZ2.getCreativeIdStr();
        } else {
            creativeIdStr = null;
        }
        jSONObject.put("cid", creativeIdStr);
        jSONObject.put("pull_type", aweme.getPullType());
        AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ3 != null) {
            lValueOf = Long.valueOf(awemeRawAdLIZIZ3.traceMask);
        } else {
            lValueOf = null;
        }
        jSONObject.put("trace_mask", lValueOf);
        AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ4 != null) {
            numValueOf = Integer.valueOf(awemeRawAdLIZIZ4.feedListType);
        } else {
            numValueOf = null;
        }
        jSONObject.put("feed_list_type", numValueOf);
        jSONObject.put("update_version_code", AppContextManager.INSTANCE.getUpdateVersionCode());
        jSONObject.put("aweme_type", aweme.getAwemeType());
        String requestId = aweme.getRequestId();
        if (requestId == null) {
            requestId = "";
        }
        jSONObject.put("request_id", requestId);
        jSONObject.put("local_create_time", aweme.getLocalCreateTime());
        AwemeRawAd awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ5 != null) {
            numValueOf2 = Integer.valueOf(awemeRawAdLIZIZ5.getRit());
        } else {
            numValueOf2 = null;
        }
        jSONObject.put("rit", numValueOf2);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("ad_extra_data", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        jSONObject2.put("is_ad_event", ProfileManager.VERSION);
        AwemeRawAd awemeRawAdLIZIZ6 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ6 != null) {
            logExtra = awemeRawAdLIZIZ6.getLogExtra();
        } else {
            logExtra = null;
        }
        jSONObject2.put("log_extra", logExtra);
        jSONObject2.put("tag", "draw_ad");
        jSONObject2.put("category", "umeng");
        AwemeRawAd awemeRawAdLIZIZ7 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ7 != null) {
            creativeId = awemeRawAdLIZIZ7.getCreativeId();
        }
        jSONObject2.put("value", creativeId);
        return jSONObject2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.ArrayList] */
    @Override // X.InterfaceC1232480i4J
    public final void LIZ(final Integer num, List list) {
        final ?? EmptyList;
        if (!UnshowAdMobAB.LIZ().getEnableUnshowMob()) {
            return;
        }
        if (list != null) {
            EmptyList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                EmptyList.add(it.next());
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (UnshowAdMobAB.LIZ().getEnableNewUnshowMob()) {
            InterfaceC938200aPf interfaceC938200aPfLJIIJJI = LJIIJJI();
            if (interfaceC938200aPfLJIIJJI != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : EmptyList) {
                    if (((Aweme) obj).isAd()) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(new C938260aPl((Aweme) it2.next()));
                }
                interfaceC938200aPfLJIIJJI.onFeedFetchData(arrayList2);
                return;
            }
            return;
        }
        ((ExecutorService) LJII.getValue()).execute(new Runnable() { // from class: X.0Uqd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int iIntValue;
                if (!UnShowAdMobHelper.LIZJ) {
                    UnShowAdMobHelper unShowAdMobHelper = UnShowAdMobHelper.LIZ;
                    UnShowAdMobHelper.LJIIL();
                }
                HashSet hashSet = new HashSet();
                List<Aweme> list2 = EmptyList;
                Integer num2 = num;
                for (Aweme aweme : list2) {
                    if (aweme.isAd()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("old,add ");
                        String aid = aweme.getAid();
                        String str = "";
                        if (aid == null) {
                            aid = "";
                        }
                        sb.append(aid);
                        sb.append(' ');
                        sb.append(num2);
                        Log.d("huanglong.redrock", StringBuilderCache.release(sb));
                        UnShowAdMobHelper unShowAdMobHelper2 = UnShowAdMobHelper.LIZ;
                        hashSet.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(UnShowAdMobHelper.LJIIIIZZ(aweme)));
                        String aid2 = aweme.getAid();
                        HashMap<String, Aweme> map = UnShowAdMobHelper.LIZLLL;
                        String aid3 = aweme.getAid();
                        if (aid3 == null) {
                            aid3 = "";
                        }
                        if (map.containsKey(aid3)) {
                            String aid4 = aweme.getAid();
                            if (aid4 == null) {
                                aid4 = "";
                            }
                            Aweme aweme2 = map.get(aid4);
                            if (aweme2 != null) {
                                UnShowAdMobHelper.LJIILIIL(4, aweme2);
                            }
                        }
                        if (aid2 != null) {
                            str = aid2;
                        }
                        map.put(str, aweme);
                    }
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    } else {
                        iIntValue = -1;
                    }
                    aweme.setPullType(iIntValue);
                }
                UnShowAdMobHelper unShowAdMobHelper3 = UnShowAdMobHelper.LIZ;
                Set<String> stringSet = UnShowAdMobHelper.LJIIJ().getStringSet(UnShowAdMobHelper.LJIIIZ(), new LinkedHashSet());
                stringSet.addAll(hashSet);
                UnShowAdMobHelper.LJIIJ().storeStringSet(UnShowAdMobHelper.LJIIIZ(), stringSet);
            }
        });
    }

    public static void LJIILIIL(int i, Aweme aweme) {
        long jLongValue;
        String creativeIdStr;
        Long lValueOf;
        Integer numValueOf;
        Long adId;
        Pair[] pairArr = new Pair[11];
        String aid = aweme.getAid();
        String str = "";
        if (aid == null) {
            aid = "";
        }
        pairArr[0] = TuplesKt.to("aweme_id", aid);
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null && (adId = awemeRawAdLIZIZ.getAdId()) != null) {
            jLongValue = adId.longValue();
        } else {
            jLongValue = 0;
        }
        pairArr[1] = TuplesKt.to("ad_id", String.valueOf(jLongValue));
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ2 == null || (creativeIdStr = awemeRawAdLIZIZ2.getCreativeIdStr()) == null) {
            creativeIdStr = "";
        }
        pairArr[2] = TuplesKt.to("cid", creativeIdStr);
        pairArr[3] = TuplesKt.to("unshow_reason", String.valueOf(i));
        pairArr[4] = TuplesKt.to("pull_type", String.valueOf(aweme.getPullType()));
        AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ3 != null) {
            lValueOf = Long.valueOf(awemeRawAdLIZIZ3.traceMask);
        } else {
            lValueOf = null;
        }
        pairArr[5] = TuplesKt.to("trace_mask", String.valueOf(lValueOf));
        AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ4 != null) {
            numValueOf = Integer.valueOf(awemeRawAdLIZIZ4.feedListType);
        } else {
            numValueOf = null;
        }
        pairArr[6] = TuplesKt.to("feed_list_type", String.valueOf(numValueOf));
        pairArr[7] = TuplesKt.to("update_version_code", String.valueOf(AppContextManager.INSTANCE.getUpdateVersionCode()));
        pairArr[8] = TuplesKt.to("aweme_type", String.valueOf(aweme.getAwemeType()));
        String requestId = aweme.getRequestId();
        if (requestId != null) {
            str = requestId;
        }
        pairArr[9] = TuplesKt.to("request_id", str);
        pairArr[10] = TuplesKt.to("duration", String.valueOf(System.currentTimeMillis() - aweme.getLocalCreateTime()));
        Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
        C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", AwemeRawAdExtensions.LIZIZ(aweme), "unshow", null);
        c19818112ZcLJ.LIZ(mapMapOf);
        c19818112ZcLJ.LJIIIZ();
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            iAppLogDepend.onEventV3Map("unshow", mapMapOf);
        }
    }

    @Override // X.InterfaceC1232480i4J
    public final void LJII(Aweme aweme, int i, C13F5 c13f5) {
        String creativeIdStr;
        AwemeRawAd awemeRawAdLIZIZ;
        if (UnshowAdMobAB.LIZ().getEnableUnshowMob() && !Intrinsics.areEqual(LJFF, aweme) && UnshowAdMobAB.LIZ().getEnableUnshowMob()) {
            InterfaceC938200aPf interfaceC938200aPfLJIIJJI = LJIIJJI();
            if (interfaceC938200aPfLJIIJJI != null) {
                Aweme aweme2 = LJFF;
                if (aweme2 == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2)) == null || (creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr()) == null) {
                    creativeIdStr = "";
                }
                interfaceC938200aPfLJIIJJI.LIZ(creativeIdStr);
            }
            LJFF = aweme;
        }
    }

    @Override // X.InterfaceC1232480i4J
    public final void LJI(final int i, final int i2, final int i3, final boolean z) {
        if (!UnshowAdMobAB.LIZ().getEnableUnshowMob()) {
            return;
        }
        if (UnshowAdMobAB.LIZ().getEnableNewUnshowMob()) {
            if (!z) {
                if (i2 == 1 || (i2 == 3 && FeedLoadLatestFixSettings.LIZ())) {
                    ArrayList arrayList = new ArrayList();
                    InterfaceC938200aPf interfaceC938200aPfLJIIJJI = LJIIJJI();
                    if (interfaceC938200aPfLJIIJJI != null) {
                        interfaceC938200aPfLJIIJJI.LIZLLL(new ALambdaS107S0101000_1(i3, (int) arrayList, (List<JSONObject>) 1));
                    }
                    LJIIIZ = arrayList;
                    return;
                }
                return;
            }
            return;
        }
        ((ExecutorService) LJII.getValue()).execute(new Runnable() { // from class: X.0Uqh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!UnShowAdMobHelper.LIZJ) {
                    UnShowAdMobHelper unShowAdMobHelper = UnShowAdMobHelper.LIZ;
                    UnShowAdMobHelper.LJIIL();
                }
                if (!z) {
                    int i4 = i2;
                    if (i4 == 1 || (i4 == 3 && FeedLoadLatestFixSettings.LIZ())) {
                        if (i != 8 || !PitayaRearRefreshBugfixAB.LIZ()) {
                            HashMap<String, Aweme> map = UnShowAdMobHelper.LIZLLL;
                            int i5 = i3;
                            for (Map.Entry<String, Aweme> entry : map.entrySet()) {
                                if (i5 != 1) {
                                    if (i5 == 2) {
                                        UnShowAdMobHelper unShowAdMobHelper2 = UnShowAdMobHelper.LIZ;
                                        UnShowAdMobHelper.LJIILIIL(1, entry.getValue());
                                    }
                                } else {
                                    UnShowAdMobHelper unShowAdMobHelper3 = UnShowAdMobHelper.LIZ;
                                    UnShowAdMobHelper.LJIILIIL(2, entry.getValue());
                                }
                            }
                            UnShowAdMobHelper.LIZLLL.clear();
                            UnShowAdMobHelper unShowAdMobHelper4 = UnShowAdMobHelper.LIZ;
                            UnShowAdMobHelper.LJIIJ().storeStringSet(UnShowAdMobHelper.LJIIIZ(), SetsKt__SetsKt.emptySet());
                        }
                    }
                }
            }
        });
    }
}
