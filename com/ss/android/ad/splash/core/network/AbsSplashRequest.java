package com.ss.android.ad.splash.core.network;

import X.C1147780frh;
import X.C1571770qtY;
import X.C18TP;
import X.C18W1;
import X.C18W6;
import X.C18W8;
import X.C18WB;
import X.C18WI;
import X.C18WR;
import X.C18WZ;
import X.C18XO;
import X.C21340918Wu;
import X.C565940M1l;
import Y.ARunnableS380S0100000_44;
import android.os.Parcel;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.api.IAdCommonApi;
import com.bytedance.android.ad.sdk.spi.BaseSdkServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.init.interceptor.SplashAdInterceptorManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.ss.android.ad.splash.core.event.SplashMonitorEventManager;
import com.ss.android.ad.splash.core.realtime.SplashAdRealtimeManager;
import com.ss.android.ad.splash.core.realtime.kv.SplashAdRealtimeRepertory;
import com.ss.android.ad.splash.core.realtime.model.SplashAdRealtimeInfo;
import com.ss.android.ad.splash.core.realtime.model.SplashAdRealtimeInfoWrapper;
import com.ss.android.ad.splash.utils.NetworkUtils;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public abstract class AbsSplashRequest {
    public boolean LIZ;
    public boolean LIZIZ;
    public List<String> LIZJ;
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(92));
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(93));

    public abstract boolean LIZIZ();

    public abstract void LJ(String str);

    /* JADX WARN: Removed duplicated region for block: B:111:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x04a1  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x04ae  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0512  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x05e0  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x05f1  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x066e  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x06c9  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0746  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0791  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x07c6  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x07d7  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0857  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0869  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x087f  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0228 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZJ(X.C18W6 r47, long r48, kotlin.jvm.functions.Function1<? super org.json.JSONObject, kotlin.Unit> r50, kotlin.jvm.functions.Function0<kotlin.Unit> r51) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2177
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ad.splash.core.network.AbsSplashRequest.LIZJ(X.18W6, long, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0):boolean");
    }

    public final void LIZ() {
        int i = 0;
        this.LIZIZ = false;
        if (!NetworkUtils.LIZIZ(C18WZ.LJII)) {
            SplashAdLogger.REQUEST.aLogI("AbsSplashRequest", "没有网络，不进行预加载", 0L);
            return;
        }
        if (LIZIZ()) {
            C18W1 c18w1LIZIZ = C18W1.LIZIZ();
            c18w1LIZIZ.getClass();
            StringBuilder sb = new StringBuilder();
            Iterator it = ((ArrayList) c18w1LIZIZ.LJIIJJI).iterator();
            while (it.hasNext()) {
                sb.append((String) it.next());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            if (sb.length() > 0) {
                sb.deleteCharAt(sb.length() - 1);
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "getInstance().splashAdStatusString");
            ((ArrayList) C18W1.LIZIZ().LJIIJJI).clear();
            C18XO c18xoLIZ = C18XO.LIZ();
            c18xoLIZ.getClass();
            HashMap<String, Object> map = new HashMap<>();
            HashMap<String, Object> map2 = new HashMap<>();
            map.put("start_time", Long.valueOf(System.currentTimeMillis()));
            if (C18WZ.LJIJ == 0) {
                i = 1;
            }
            map.put("is_hot_launch", Integer.valueOf(i));
            map2.put("log_extra", C18W1.LIZIZ().LIZJ());
            c18xoLIZ.LIZLLL(null, 84378473382L, "request", map2, map);
            C18WR.LJII().LIZ.LIZ(2, "key_splash_request_state");
            LJ(string);
            return;
        }
        SplashAdLogger.REQUEST.aLogI("AbsSplashRequest", "不满足请求频控，不进行预加载", 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public kotlin.Pair<org.json.JSONArray, java.util.List<X.C18YD>> LIZLLL(org.json.JSONObject r6) throws org.json.JSONException {
        /*
            r5 = this;
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "splash"
            org.json.JSONArray r4 = r6.optJSONArray(r0)
            if (r4 != 0) goto L12
            org.json.JSONArray r4 = new org.json.JSONArray
            r4.<init>()
        L12:
            long r1 = java.lang.System.currentTimeMillis()
            boolean r0 = r5.LIZIZ
            r3 = 0
            if (r0 == 0) goto L37
            X.18WP r0 = X.C18WP.LIZ()
            r0.getClass()
            boolean r0 = X.C18WP.LIZIZ()
            if (r0 == 0) goto L37
            r0 = 1
        L29:
            java.util.List r1 = X.C21342318Xi.LIZ(r4, r1, r3, r0)
            java.lang.String r0 = "abParseJsonToSplashAdLis…ashShowRealTime\n        )"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r4, r1)
            return r0
        L37:
            r0 = 0
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ad.splash.core.network.AbsSplashRequest.LIZLLL(org.json.JSONObject):kotlin.Pair");
    }

    public final C18W6 LJI(String str, HashMap<String, String> params) {
        boolean z;
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(params, "params");
        SplashAdLogger.REQUEST.aLogI("AbsSplashRequest", "发送预加载网络请求", 0L);
        this.LIZ = Intrinsics.areEqual(params.get("downgrade_mode"), ProfileManager.VERSION);
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            BaseSdkServiceManager.getService$default(C1571770qtY.a, C18WB.class, null, 2, null);
            Pair<IAdCommonApi, C18WB> pairLIZ = C18WI.LIZ();
            if (pairLIZ != null) {
                try {
                    C18TP c18tp = C18WZ.LJJIIJ;
                    if (c18tp != null) {
                        c18tp.LIZIZ();
                    }
                    Map<String, String> mapLIZLLL = ((C18WB) pairLIZ.second).LIZLLL();
                    if (mapLIZLLL != null) {
                        for (Map.Entry<String, String> entry : mapLIZLLL.entrySet()) {
                            params.put(entry.getKey(), entry.getValue());
                        }
                    }
                    IAdCommonApi apiService = (IAdCommonApi) pairLIZ.first;
                    List<Header> listLIZ = C1147780frh.LIZ(((C18WB) pairLIZ.second).LIZIZ());
                    Intrinsics.checkNotNullExpressionValue(apiService, "apiService");
                    SsResponse<String> ssResponseExecute = apiService.doPostForm(str, params, null, listLIZ, true).execute();
                    Intrinsics.checkNotNullExpressionValue(ssResponseExecute, "apiService.doPostForm(ac… null, headers).execute()");
                    String strBody = ssResponseExecute.body();
                    if (strBody != null && strBody.length() != 0) {
                        jSONObject = new JSONObject(strBody);
                    } else {
                        jSONObject = null;
                    }
                    C18W8 c18w8 = new C18W8();
                    c18w8.LIZIZ = ssResponseExecute.isSuccessful();
                    c18w8.LIZ = jSONObject;
                    return new C18W6(c18w8);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.n.AbsSplashRequest", "loadAdMessageNew", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
        return null;
    }

    public final void LJFF(final HashMap map, List list, final boolean z) {
        final List listEmptyList = list;
        if (!((Boolean) this.LJ.getValue()).booleanValue()) {
            return;
        }
        SplashAdLogger.REQUEST.aLogI("AbsSplashRequest", "准备缓存来自预加载队列的实时数据", 0L);
        long j = C18WZ.LIZLLL().LJIJJLI;
        final SplashAdRealtimeRepertory splashAdRealtimeRepertoryLJ = SplashAdRealtimeManager.LJ();
        final List<String> listEmptyList2 = this.LIZJ;
        splashAdRealtimeRepertoryLJ.getClass();
        if (Intrinsics.areEqual("1128", C18WZ.LIZ().LIZIZ())) {
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            if (listEmptyList2 == null) {
                listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("delayTime：");
            sb.append(j);
            C21340918Wu.LIZ(StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("资源检查前，size = ");
            sb2.append(listEmptyList.size());
            C21340918Wu.LIZ(StringBuilderCache.release(sb2));
            C565940M1l.LIZJ(j, new ARunnableS380S0100000_44(new Runnable() { // from class: X.18Te
                @Override // java.lang.Runnable
                public final void run() {
                    List listEmptyList3;
                    boolean z2;
                    int i;
                    int i2;
                    List<C18YD> splashAdList = listEmptyList;
                    SplashAdRealtimeRepertory this$0 = splashAdRealtimeRepertoryLJ;
                    List expireAIdList = listEmptyList2;
                    HashMap map2 = map;
                    boolean z3 = z;
                    Intrinsics.checkNotNullParameter(splashAdList, "$splashAdList");
                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                    Intrinsics.checkNotNullParameter(expireAIdList, "$expireAIdList");
                    StringBuilder sb3 = new StringBuilder("IDS：");
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(splashAdList, 10));
                    Iterator it = splashAdList.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Long.valueOf(((C18YD) it.next()).k));
                    }
                    sb3.append(arrayList);
                    C21340918Wu.LIZ(sb3.toString());
                    ArrayList arrayList2 = new ArrayList();
                    for (C18YD c18yd : splashAdList) {
                        if (c18yd.LJJJJI()) {
                            if (C18WZ.LJIILLIIL == null) {
                                C21340918Wu.LIZ("原生开屏originOperation接口未注入，取消merge");
                                arrayList2.add(new C21331718Tg(c18yd, false));
                            } else {
                                Map<String, C18T0> map3 = SplashAdInterceptorManager.LIZ;
                                boolean z4 = !SplashAdInterceptorManager.LIZIZ(ActivityStack.getMainActivity(), c18yd.M);
                                com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger splashAdLogger = com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger.COMMON;
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("isOriginSplashAdResourceReady:");
                                sb4.append(c18yd.M);
                                sb4.append(" ");
                                sb4.append(z4);
                                splashAdLogger.i("SplashSDKManager", StringBuilderCache.release(sb4));
                                if (z4) {
                                    arrayList2.add(new C21331718Tg(c18yd, true));
                                } else {
                                    C21340918Wu.LIZ("原生开屏资源不存在，取消merge");
                                    arrayList2.add(new C21331718Tg(c18yd, false));
                                }
                            }
                        } else if (C21342318Xi.LJJII(c18yd)) {
                            arrayList2.add(new C21331718Tg(c18yd, true));
                        } else {
                            C21340918Wu.LIZ("普通开屏资源不存在，取消merge");
                            arrayList2.add(new C21331718Tg(c18yd, false));
                        }
                    }
                    this$0.getClass();
                    ArrayList arrayList3 = new ArrayList();
                    if (z3) {
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            arrayList3.add(((C21331718Tg) it2.next()).LIZ);
                        }
                    } else {
                        Iterator it3 = arrayList2.iterator();
                        while (it3.hasNext()) {
                            C21331718Tg c21331718Tg = (C21331718Tg) it3.next();
                            if (c21331718Tg.LIZIZ) {
                                arrayList3.add(c21331718Tg.LIZ);
                            }
                        }
                    }
                    int size = arrayList2.size();
                    ArrayList arrayList4 = new ArrayList(size);
                    for (int i3 = 0; i3 < size; i3++) {
                        C18YD c18yd2 = ((C21331718Tg) arrayList2.get(i3)).LIZ;
                        boolean z5 = ((C21331718Tg) arrayList2.get(i3)).LIZIZ;
                        String strValueOf = String.valueOf(c18yd2.k);
                        String str = c18yd2.N;
                        Intrinsics.checkNotNullExpressionValue(str, "splashAd.normalSplashAdId");
                        SplashAdRealtimeInfo splashAdRealtimeInfo = new SplashAdRealtimeInfo(strValueOf, str, c18yd2.LJIIZILJ(), c18yd2.LJJIL(), z5, c18yd2.G2, c18yd2.F);
                        Long l = c18yd2.H2;
                        Intrinsics.checkNotNullExpressionValue(l, "splashAd.serverAdStartTime");
                        splashAdRealtimeInfo.h = this$0.LJII(l.longValue());
                        Long lValueOf = Long.valueOf(c18yd2.e);
                        if (lValueOf == null || lValueOf.longValue() != 0) {
                            Lazy<SplashMonitorEventManager> lazy = SplashMonitorEventManager.LJ;
                            SplashMonitorEventManager splashMonitorEventManagerLIZ = C21331618Tf.LIZ();
                            String cid = splashAdRealtimeInfo.a;
                            int i4 = splashAdRealtimeInfo.g;
                            long j2 = splashAdRealtimeInfo.c;
                            long j3 = splashAdRealtimeInfo.d;
                            long j4 = splashAdRealtimeInfo.h;
                            long jLJII = j2 - this$0.LJII(j2);
                            splashMonitorEventManagerLIZ.getClass();
                            Intrinsics.checkNotNullParameter(cid, "cid");
                            HashMap map4 = new HashMap();
                            map4.put("cid", cid);
                            map4.put("splash_load_type", Integer.valueOf(i4));
                            map4.put("start_time", Long.valueOf(j2));
                            map4.put("end_time", Long.valueOf(j3));
                            map4.put("server_start_time", Long.valueOf(j4));
                            map4.put("start_time_gap_v1", Long.valueOf(j2 - j4));
                            map4.put("start_time_gap_v2", Long.valueOf(jLJII));
                            SplashMonitorEventManager.LIZ("bdas_splash_realtime_save_info", map4);
                        }
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("新增实时信息: ");
                        sb5.append(splashAdRealtimeInfo.a);
                        sb5.append("，开始展示时间");
                        sb5.append(splashAdRealtimeInfo.c);
                        sb5.append("，结束展示时间");
                        sb5.append(splashAdRealtimeInfo.d);
                        C21340918Wu.LIZ(StringBuilderCache.release(sb5));
                        arrayList4.add(splashAdRealtimeInfo);
                    }
                    StringBuilder sb6 = new StringBuilder("准备merge，总共 = ");
                    ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, 10));
                    Iterator it4 = arrayList4.iterator();
                    while (it4.hasNext()) {
                        arrayList5.add(((SplashAdRealtimeInfo) it4.next()).a);
                    }
                    sb6.append(arrayList5);
                    sb6.append("， 资源可用size = ");
                    sb6.append(arrayList3.size());
                    C21340918Wu.LIZ(sb6.toString());
                    if (this$0.LJ.getValue() == null) {
                        C21340918Wu.LIZ("config为空，需要定位");
                        return;
                    }
                    String[] strArrLIZIZ = this$0.LIZIZ();
                    if (strArrLIZIZ == null || (listEmptyList3 = ArraysKt___ArraysKt.toList(strArrLIZIZ)) == null) {
                        listEmptyList3 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    ArrayList arrayList6 = new ArrayList();
                    String[] timeArray = this$0.LIZLLL().getStringArray("splash_spilt_day_save_map", new String[0]);
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("分天缓存，已缓存的时间表:");
                    sb7.append(Arrays.toString(timeArray));
                    C21340918Wu.LIZ(StringBuilderCache.release(sb7));
                    Intrinsics.checkNotNullExpressionValue(timeArray, "timeArray");
                    ArrayList arrayList7 = new ArrayList();
                    for (String str2 : timeArray) {
                        if (str2 != null) {
                            long jLJII2 = this$0.LJII(System.currentTimeMillis());
                            StringBuilder sb8 = StringBuilderCache.get();
                            sb8.append("splash_realtime_info");
                            sb8.append(str2);
                            String strRelease = StringBuilderCache.release(sb8);
                            if (Long.parseLong(str2) < jLJII2) {
                                Iterator it5 = ((ArrayList) this$0.LJI(strRelease)).iterator();
                                while (it5.hasNext()) {
                                    SplashAdRealtimeInfo splashAdRealtimeInfo2 = (SplashAdRealtimeInfo) it5.next();
                                    this$0.LJ().erase(splashAdRealtimeInfo2.a);
                                    this$0.LJIIIZ().LIZ(splashAdRealtimeInfo2.a);
                                }
                                Keva kevaLIZLLL = this$0.LIZLLL();
                                StringBuilder sb9 = StringBuilderCache.get();
                                sb9.append(strRelease);
                                sb9.append("-parcel");
                                kevaLIZLLL.erase(StringBuilderCache.release(sb9));
                            } else {
                                arrayList6.add(str2);
                                List<SplashAdRealtimeInfo> listLJI = this$0.LJI(strRelease);
                                Iterator it6 = ((ArrayList) listLJI).iterator();
                                while (it6.hasNext()) {
                                    ((SplashAdRealtimeInfo) it6.next()).h = Long.parseLong(str2);
                                }
                                arrayList7.add(listLJI);
                            }
                        }
                    }
                    ArrayList arrayList8 = new ArrayList();
                    Iterator it7 = arrayList7.iterator();
                    int i5 = 0;
                    while (it7.hasNext()) {
                        Object next = it7.next();
                        int i6 = i5 + 1;
                        if (i5 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        StringBuilder sb10 = StringBuilderCache.get();
                        sb10.append("分天缓存，第");
                        sb10.append(i5);
                        sb10.append((char) 20010);
                        C21340918Wu.LIZ(StringBuilderCache.release(sb10));
                        arrayList8.addAll((List) next);
                        i5 = i6;
                    }
                    ArrayList arrayList9 = new ArrayList();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (this$0.LJFF() == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    Iterator it8 = arrayList8.iterator();
                    while (it8.hasNext()) {
                        SplashAdRealtimeInfo splashAdRealtimeInfo3 = (SplashAdRealtimeInfo) it8.next();
                        if (splashAdRealtimeInfo3.LIZ() <= jCurrentTimeMillis) {
                            this$0.LJ().erase(splashAdRealtimeInfo3.a);
                            this$0.LJIIIZ().LIZ(splashAdRealtimeInfo3.a);
                            StringBuilder sb11 = StringBuilderCache.get();
                            sb11.append("准备merge，清理了过期的广告");
                            sb11.append(splashAdRealtimeInfo3.a);
                            C21340918Wu.LIZ(StringBuilderCache.release(sb11));
                        } else if (jCurrentTimeMillis >= splashAdRealtimeInfo3.c && !z2 && ((i2 = splashAdRealtimeInfo3.g) == 1 || i2 == 5)) {
                            this$0.LJ().erase(splashAdRealtimeInfo3.a);
                            this$0.LJIIIZ().LIZ(splashAdRealtimeInfo3.a);
                            StringBuilder sb12 = StringBuilderCache.get();
                            sb12.append("准备merge，清理了首刷广告");
                            sb12.append(splashAdRealtimeInfo3.a);
                            C21340918Wu.LIZ(StringBuilderCache.release(sb12));
                        } else if (expireAIdList.contains(splashAdRealtimeInfo3.b)) {
                            this$0.LJ().erase(splashAdRealtimeInfo3.a);
                            this$0.LJIIIZ().LIZ(splashAdRealtimeInfo3.a);
                            StringBuilder sb13 = StringBuilderCache.get();
                            sb13.append("准备merge，清理了投放指定的广告");
                            sb13.append(splashAdRealtimeInfo3.a);
                            C21340918Wu.LIZ(StringBuilderCache.release(sb13));
                        } else if (listEmptyList3.contains(splashAdRealtimeInfo3.b)) {
                            this$0.LJ().erase(splashAdRealtimeInfo3.a);
                            this$0.LJIIIZ().LIZ(splashAdRealtimeInfo3.a);
                            StringBuilder sb14 = StringBuilderCache.get();
                            sb14.append("准备merge，清理了上次展示过的广告");
                            sb14.append(splashAdRealtimeInfo3.a);
                            C21340918Wu.LIZ(StringBuilderCache.release(sb14));
                        } else {
                            arrayList9.add(splashAdRealtimeInfo3);
                        }
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Iterator it9 = arrayList9.iterator();
                    while (it9.hasNext()) {
                        SplashAdRealtimeInfo splashAdRealtimeInfo4 = (SplashAdRealtimeInfo) it9.next();
                        linkedHashMap.put(splashAdRealtimeInfo4.a, splashAdRealtimeInfo4);
                    }
                    Iterator it10 = arrayList4.iterator();
                    while (it10.hasNext()) {
                        SplashAdRealtimeInfo splashAdRealtimeInfo5 = (SplashAdRealtimeInfo) it10.next();
                        linkedHashMap.put(splashAdRealtimeInfo5.a, splashAdRealtimeInfo5);
                    }
                    ArrayList arrayList10 = new ArrayList();
                    Collection collectionValues = linkedHashMap.values();
                    Intrinsics.checkNotNullExpressionValue(collectionValues, "infoMap.values");
                    arrayList10.addAll(collectionValues);
                    HashMap map5 = new HashMap();
                    Iterator it11 = arrayList6.iterator();
                    while (it11.hasNext()) {
                        map5.put(it11.next(), new ArrayList());
                    }
                    Iterator it12 = arrayList10.iterator();
                    while (it12.hasNext()) {
                        SplashAdRealtimeInfo splashAdRealtimeInfo6 = (SplashAdRealtimeInfo) it12.next();
                        String strValueOf2 = String.valueOf(this$0.LJII(splashAdRealtimeInfo6.LIZIZ()));
                        if (strValueOf2.length() == 0) {
                            StringBuilder sb15 = StringBuilderCache.get();
                            sb15.append(splashAdRealtimeInfo6.a);
                            sb15.append("：获取0点时间戳出错");
                            C21340918Wu.LIZ(StringBuilderCache.release(sb15));
                        } else if (map5.containsKey(strValueOf2)) {
                            List list2 = (List) map5.get(strValueOf2);
                            if (list2 != null) {
                                list2.add(splashAdRealtimeInfo6);
                            }
                        } else {
                            ArrayList arrayList11 = new ArrayList();
                            arrayList11.add(splashAdRealtimeInfo6);
                            map5.put(strValueOf2, arrayList11);
                            arrayList6.add(strValueOf2);
                        }
                    }
                    Set<String> setKeySet = map5.keySet();
                    Intrinsics.checkNotNullExpressionValue(setKeySet, "dayMap.keys");
                    for (String str3 : setKeySet) {
                        StringBuilder sb16 = StringBuilderCache.get();
                        sb16.append("splash_realtime_info");
                        sb16.append(str3);
                        String strRelease2 = StringBuilderCache.release(sb16);
                        List list3 = (List) map5.get(str3);
                        if (list3 != null) {
                            StringBuilder sb17 = new StringBuilder("缓存");
                            sb17.append(strRelease2);
                            sb17.append("的广告：");
                            ArrayList arrayList12 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                            Iterator it13 = list3.iterator();
                            while (it13.hasNext()) {
                                arrayList12.add(((SplashAdRealtimeInfo) it13.next()).a);
                            }
                            String string = Arrays.toString(arrayList12.toArray(new String[0]));
                            Intrinsics.checkNotNullExpressionValue(string, "toString(this)");
                            sb17.append(string);
                            C21340918Wu.LIZ(sb17.toString());
                            SplashAdRealtimeInfoWrapper splashAdRealtimeInfoWrapper = new SplashAdRealtimeInfoWrapper(list3);
                            Parcel parcelObtain = Parcel.obtain();
                            parcelObtain.writeParcelable(splashAdRealtimeInfoWrapper, 0);
                            Keva kevaLIZLLL2 = this$0.LIZLLL();
                            StringBuilder sb18 = StringBuilderCache.get();
                            sb18.append(strRelease2);
                            sb18.append("-parcel");
                            kevaLIZLLL2.storeBytes(StringBuilderCache.release(sb18), parcelObtain.marshall());
                            parcelObtain.recycle();
                        }
                    }
                    this$0.LIZLLL().storeStringArray("splash_spilt_day_save_map", (String[]) arrayList6.toArray(new String[0]));
                    if (z3) {
                        SplashAdLogger.aLogI$default(SplashAdLogger.DEFAULT, "VersionControl", "versionControl save start", 0L, 4, null);
                        if (map2 == null) {
                            map2 = new HashMap();
                        }
                        Iterator it14 = arrayList3.iterator();
                        while (it14.hasNext()) {
                            C18YD c18yd3 = (C18YD) it14.next();
                            String str4 = (String) map2.get(Long.valueOf(c18yd3.k));
                            if (str4 == null) {
                                SplashAdLogger splashAdLogger2 = SplashAdLogger.DEFAULT;
                                StringBuilder sb19 = StringBuilderCache.get();
                                sb19.append("netVersion is null, cid is ");
                                sb19.append(c18yd3.k);
                                sb19.append(", id2VersionMap: ");
                                sb19.append(map2);
                                SplashAdLogger.aLogI$default(splashAdLogger2, "VersionControl", StringBuilderCache.release(sb19), 0L, 4, null);
                                Lazy<SplashMonitorEventManager> lazy2 = SplashMonitorEventManager.LJ;
                                SplashMonitorEventManager splashMonitorEventManagerLIZ2 = C21331618Tf.LIZ();
                                String cid2 = String.valueOf(c18yd3.k);
                                splashMonitorEventManagerLIZ2.getClass();
                                Intrinsics.checkNotNullParameter(cid2, "cid");
                                HashMap map6 = new HashMap();
                                map6.put("cid", cid2);
                                SplashMonitorEventManager.LIZ("bdas_splash_version_no_exist", map6);
                            } else {
                                this$0.LJ().storeStringJustDisk(String.valueOf(c18yd3.k), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c18yd3.a));
                                C1358780lM1 c1358780lM1LJIIIZ = this$0.LJIIIZ();
                                String id = String.valueOf(c18yd3.k);
                                long j5 = c18yd3.k;
                                String str5 = c18yd3.M;
                                Intrinsics.checkNotNullExpressionValue(str5, "splashAd.splashAdId");
                                C21331918Ti c21331918Ti = new C21331918Ti(j5, str4, str5, c18yd3.L);
                                c1358780lM1LJIIIZ.getClass();
                                Intrinsics.checkNotNullParameter(id, "id");
                                ((Keva) c1358780lM1LJIIIZ.LIZIZ.getValue()).storeString(id, c1358780lM1LJIIIZ.LIZ.LIZIZ(c21331918Ti));
                            }
                        }
                        SplashAdLogger splashAdLogger3 = SplashAdLogger.DEFAULT;
                        StringBuilder sb20 = new StringBuilder("versionControl save finish, ids: ");
                        ArrayList arrayList13 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
                        Iterator it15 = arrayList3.iterator();
                        while (it15.hasNext()) {
                            arrayList13.add(Long.valueOf(((C18YD) it15.next()).k));
                        }
                        sb20.append(arrayList13);
                        SplashAdLogger.aLogI$default(splashAdLogger3, "VersionControl", sb20.toString(), 0L, 4, null);
                        SplashAdLogger splashAdLogger4 = SplashAdLogger.DEFAULT;
                        StringBuilder sb21 = StringBuilderCache.get();
                        sb21.append("versionControl save finish, qNew ids: ");
                        sb21.append(((HashMap) this$0.LJIIIZ().LIZIZ()).keySet());
                        SplashAdLogger.aLogI$default(splashAdLogger4, "VersionControl", StringBuilderCache.release(sb21), 0L, 4, null);
                    } else {
                        if (!((HashMap) this$0.LJIIIZ().LIZIZ()).isEmpty()) {
                            SplashAdLogger.aLogI$default(SplashAdLogger.DEFAULT, "VersionControl", "versionControl clear version", 0L, 4, null);
                            ((Keva) this$0.LJIIIZ().LIZIZ.getValue()).clear();
                        }
                        Iterator it16 = arrayList3.iterator();
                        while (it16.hasNext()) {
                            C18YD c18yd4 = (C18YD) it16.next();
                            this$0.LJ().storeStringJustDisk(String.valueOf(c18yd4.k), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c18yd4.a));
                        }
                    }
                    this$0.LIZLLL().erase("last_request_show_ads");
                    SplashAdLogger.PICK.aLogI("SplashAdRealtimeRepertory", "clearLastRequestShowAds清理完成", 0L);
                    C21340918Wu.LIZ("目前总共缓存" + arrayList10.size() + (char) 20010);
                    Lazy<SplashMonitorEventManager> lazy3 = SplashMonitorEventManager.LJ;
                    SplashMonitorEventManager splashMonitorEventManagerLIZ3 = C21331618Tf.LIZ();
                    int size2 = arrayList10.size();
                    if (arrayList10.isEmpty()) {
                        i = 0;
                    } else {
                        Iterator it17 = arrayList10.iterator();
                        i = 0;
                        while (it17.hasNext()) {
                            if (((SplashAdRealtimeInfo) it17.next()).e && (i = i + 1) < 0) {
                                CollectionsKt__CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                    splashMonitorEventManagerLIZ3.getClass();
                    HashMap map7 = new HashMap();
                    map7.put("size", Integer.valueOf(size2));
                    map7.put("valid_size", Integer.valueOf(i));
                    SplashMonitorEventManager.LIZ("bdas_aweme_realtime_list_size", map7);
                }
            }, 13));
        }
    }
}
