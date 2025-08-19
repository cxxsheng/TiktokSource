package com.ss.android.ad.splash.core.realtime;

import X.C1571770qtY;
import X.C1758130vk8;
import X.C18TP;
import X.C18U1;
import X.C18WA;
import X.C18WI;
import X.C18WR;
import X.C18WT;
import X.C18WW;
import X.C18WZ;
import X.C18YD;
import X.C21331618Tf;
import X.C21333018Tt;
import X.C21339218Wd;
import X.C21340018Wl;
import X.C21340718Ws;
import X.C21340918Wu;
import X.C21341018Wv;
import X.C565940M1l;
import X.C960520azf;
import X.InterfaceC21333718Ua;
import X.RunnableC21332518To;
import Y.ARunnableS380S0100000_44;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.api.IAppContextDepend;
import com.bytedance.android.ad.sdk.spi.BaseSdkServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.splash.core.SplashAdRealtimeKVWrapper;
import com.ss.android.ad.splash.core.event.SplashMonitorEventManager;
import com.ss.android.ad.splash.core.realtime.SplashAdRealtimeManager;
import com.ss.android.ad.splash.core.realtime.SplashRealtimeState;
import com.ss.android.ad.splash.core.realtime.kv.SplashAdRealtimeRepertory;
import com.ss.android.ad.splash.core.realtime.model.SplashAdRealtimeInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import kotlin.jvm.internal.ALambdaS981S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class SplashAdRealtimeManager {
    public static volatile InterfaceC21333718Ua LIZIZ;
    public static volatile List<C21333018Tt> LIZJ;
    public static AtomicInteger LJ;
    public static C18YD LJFF;
    public static boolean LJI;
    public static C1758130vk8 LJII;
    public static List<SplashAdRealtimeInfo> LJIIIIZZ;
    public static boolean LJIIIZ;
    public static C960520azf LJIIJJI;
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(96));
    public static volatile boolean LIZLLL = true;
    public static final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(97));
    public static int LJIIL = -1;

    public static SplashAdRealtimeRepertory LJ() {
        return (SplashAdRealtimeRepertory) LJIIJ.getValue();
    }

    public static void LIZJ() {
        LIZIZ = null;
        LJFF = null;
        LIZJ = null;
        LJI = false;
        LJII = null;
        LJIIIZ = true;
        LJIIIIZZ = null;
        LJ = null;
        LIZLLL = true;
        LJIIL = -1;
        LJIIJJI = null;
        C21340918Wu.LIZ("结束实时场景，reset状态");
    }

    public static long LIZLLL() {
        long j;
        C960520azf c960520azf = LJIIJJI;
        if (c960520azf != null) {
            j = c960520azf.LIZIZ;
        } else {
            j = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("超时时间");
        sb.append(j);
        C21340918Wu.LIZ(StringBuilderCache.release(sb));
        return j;
    }

    public static void LJII() {
        C18YD c18ydLIZIZ;
        C21340918Wu.LIZ("onTimeOutStart");
        AtomicInteger atomicInteger = LJ;
        if (LJI && atomicInteger != null) {
            long jLIZLLL = LIZLLL();
            int value = SplashRealtimeState.PENDING.getValue();
            SplashRealtimeState splashRealtimeState = SplashRealtimeState.ACTION;
            boolean z = false;
            if (atomicInteger.compareAndSet(value, splashRealtimeState.getValue())) {
                if (LIZLLL) {
                    c18ydLIZIZ = LIZIZ(LIZJ);
                    C21339218Wd c21339218WdLIZ = C21341018Wv.LIZ();
                    if (c21339218WdLIZ != null) {
                        c21339218WdLIZ.LJIIL = 5;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("实时结束场景五：在挑选后，N毫秒时，实时切换线程中，广告是否为空");
                    if (c18ydLIZIZ == null) {
                        z = true;
                    }
                    sb.append(z);
                    C21340918Wu.LIZ(StringBuilderCache.release(sb));
                } else {
                    c18ydLIZIZ = LJFF;
                }
                LJI(c18ydLIZIZ);
                return;
            }
            if (jLIZLLL == 0) {
                if (!atomicInteger.compareAndSet(SplashRealtimeState.PREPARE.getValue(), splashRealtimeState.getValue()) && !atomicInteger.compareAndSet(SplashRealtimeState.REQUEST.getValue(), splashRealtimeState.getValue())) {
                    return;
                }
                C21340918Wu.LIZ("onTimeOutStart：超时(handleNotPostTimeout&!notAcceptAsyncResponse)");
                C21339218Wd c21339218WdLIZ2 = C21341018Wv.LIZ();
                if (c21339218WdLIZ2 != null) {
                    c21339218WdLIZ2.LIZJ = true;
                }
                C21339218Wd c21339218WdLIZ3 = C21341018Wv.LIZ();
                if (c21339218WdLIZ3 != null) {
                    c21339218WdLIZ3.LJIJI = 0;
                }
                C21339218Wd c21339218WdLIZ4 = C21341018Wv.LIZ();
                if (c21339218WdLIZ4 != null) {
                    c21339218WdLIZ4.LJIIL = 8;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("实时结束场景二：超时，走预加载兜底，广告是否为空");
                if (LJFF == null) {
                    z = true;
                }
                sb2.append(z);
                C21340918Wu.LIZ(StringBuilderCache.release(sb2));
                LJI(LJFF);
                return;
            }
            C565940M1l.LIZJ(jLIZLLL, new ARunnableS380S0100000_44(atomicInteger, 11));
            return;
        }
        C21340918Wu.LIZ("onTimeOutStart：本次实时已经结束");
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.18U1] */
    public static C18U1 LJFF(final C18WW network) {
        Intrinsics.checkNotNullParameter(network, "network");
        LJI = true;
        LJIIIIZZ(0, LJIIIZ);
        final C1758130vk8 c1758130vk8 = LJII;
        final AtomicInteger atomicInteger = LJ;
        final List<SplashAdRealtimeInfo> list = LJIIIIZZ;
        if (list != null && c1758130vk8 != null && atomicInteger != null) {
            C21339218Wd c21339218WdLIZ = C21341018Wv.LIZ();
            if (c21339218WdLIZ != null) {
                c21339218WdLIZ.LJ = LJIIIZ;
            }
            C21339218Wd c21339218WdLIZ2 = C21341018Wv.LIZ();
            if (c21339218WdLIZ2 != null) {
                c21339218WdLIZ2.LJIILL = LIZLLL();
            }
            C21339218Wd c21339218WdLIZ3 = C21341018Wv.LIZ();
            if (c21339218WdLIZ3 != null) {
                c21339218WdLIZ3.LJIJ = ((ArrayList) list).size();
            }
            atomicInteger.set(SplashRealtimeState.PREPARE.getValue());
            final int i = LJIIL;
            final ALambdaS981S0100000_44 aLambdaS981S0100000_44 = new ALambdaS981S0100000_44(atomicInteger, 6);
            return new Runnable(network, atomicInteger, c1758130vk8, list, i, aLambdaS981S0100000_44) { // from class: X.18U1
                public CallbackRunnable _d_p;
                public final C18U2 a;
                public final AtomicInteger b;
                public final List<SplashAdRealtimeInfo> c;
                public final int d;
                public final Function2<Boolean, List<C21333018Tt>, Unit> e;

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v27, types: [int] */
                /* JADX WARN: Type inference failed for: r0v55 */
                /* JADX WARN: Type inference failed for: r0v68 */
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    Object objCreateFailure;
                    Map<String, int[][]> map;
                    ?? BooleanValue;
                    List<C21333018Tt> listLIZIZ;
                    Integer numValueOf;
                    C21340918Wu.LIZ("SplashAdRealtimeTask执行中");
                    if (!this.b.compareAndSet(SplashRealtimeState.PREPARE.getValue(), SplashRealtimeState.REQUEST.getValue())) {
                        C21340918Wu.LIZ("SplashAdRealtimeTask：状态错误");
                        return;
                    }
                    HashMap map2 = new HashMap();
                    StringBuilder sb = new StringBuilder("实时上报ID：");
                    List<SplashAdRealtimeInfo> list2 = this.c;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((SplashAdRealtimeInfo) it.next()).a);
                    }
                    sb.append(arrayList);
                    C21340918Wu.LIZ(sb.toString());
                    JSONArray jSONArray = new JSONArray();
                    for (SplashAdRealtimeInfo splashAdRealtimeInfo : this.c) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.putOpt("aid", splashAdRealtimeInfo.b);
                        jSONObject.putOpt("cid", splashAdRealtimeInfo.a);
                        jSONArray.put(jSONObject);
                    }
                    String string = jSONArray.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "JSONArray().apply {\n    …   }\n        }.toString()");
                    map2.put("splash_ads", string);
                    int iLJFF = this.d;
                    if (iLJFF < 0) {
                        iLJFF = SplashAdRealtimeManager.LJ().LJFF();
                    }
                    map2.put("splash_refresh_num", String.valueOf(iLJFF + 1));
                    SplashAdRealtimeRepertory splashAdRealtimeRepertoryLJ = SplashAdRealtimeManager.LJ();
                    splashAdRealtimeRepertoryLJ.getClass();
                    try {
                        objCreateFailure = C1251860iZZ.LIZ(splashAdRealtimeRepertoryLJ.LIZLLL().getString("splash_realtime_time_period_map", ""));
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.ad.spl.co.rea11.kv.SplashAdRealtimeRepertory", "getTimePeriodMap", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        C21340918Wu.LIZ("分时段首刷数据解析错误：" + thM1869exceptionOrNullimpl.getMessage());
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    C1251860iZZ c1251860iZZ = (C1251860iZZ) objCreateFailure;
                    if (c1251860iZZ != null) {
                        map = c1251860iZZ.LIZ;
                    } else {
                        map = null;
                    }
                    Pair pairLIZJ = C18WT.LIZJ(SplashAdRealtimeManager.LJ().LIZLLL().getLong("splash_realtime_time_period_last_time", 0L), map);
                    Intrinsics.checkNotNullExpressionValue(pairLIZJ, "isTimePeriodValid(timePe…dMap, lastPeriodShowTime)");
                    Boolean bool = (Boolean) pairLIZJ.first;
                    if (bool == null) {
                        BooleanValue = 0;
                    } else {
                        BooleanValue = bool.booleanValue();
                    }
                    map2.put("is_period_refresh", String.valueOf((int) BooleanValue));
                    C21339218Wd c21339218WdLIZ4 = C21341018Wv.LIZ();
                    if (c21339218WdLIZ4 != null) {
                        c21339218WdLIZ4.LJIILIIL = System.currentTimeMillis() - c21339218WdLIZ4.LJIIZILJ;
                    }
                    C21339218Wd c21339218WdLIZ5 = C21341018Wv.LIZ();
                    if (c21339218WdLIZ5 != null) {
                        c21339218WdLIZ5.LJIIIIZZ = C21340718Ws.LIZ();
                    }
                    C18W6 c18w6LIZ = this.a.LIZ(map2);
                    C21339218Wd c21339218WdLIZ6 = C21341018Wv.LIZ();
                    if (c21339218WdLIZ6 != null) {
                        c21339218WdLIZ6.LJIIIZ = C21340718Ws.LIZ();
                    }
                    if (this.b.compareAndSet(SplashRealtimeState.REQUEST.getValue(), SplashRealtimeState.ASYNC_RESPONSE.getValue())) {
                        if (c18w6LIZ != null && c18w6LIZ.LIZIZ) {
                            C21339218Wd c21339218WdLIZ7 = C21341018Wv.LIZ();
                            if (c21339218WdLIZ7 != null) {
                                c21339218WdLIZ7.LIZIZ = true;
                            }
                            C21340918Wu.LIZ("SplashAdRealtimeTask：实时返回成功");
                            JSONObject jSONObject2 = c18w6LIZ.LIZ;
                            if (jSONObject2 != null && (numValueOf = Integer.valueOf(jSONObject2.optInt("action_type", 0))) != null && numValueOf.intValue() == 1) {
                                C21340918Wu.LIZ("SplashAdRealtimeTask：实时返回成功，并且直接走预加载");
                                this.e.invoke(Boolean.FALSE, null);
                                return;
                            }
                            C21340918Wu.LIZ("SplashAdRealtimeTask：实时返回成功，并且走实时");
                            JSONObject jSONObject3 = c18w6LIZ.LIZ;
                            if (jSONObject3 == null) {
                                listLIZIZ = CollectionsKt__CollectionsKt.emptyList();
                            } else {
                                listLIZIZ = C1147780frh.LIZIZ(jSONObject3, "splash_ads", AFLambdaS403S0000000_44.get$arr$(25));
                            }
                            this.e.invoke(Boolean.TRUE, listLIZIZ);
                            return;
                        }
                        C21339218Wd c21339218WdLIZ8 = C21341018Wv.LIZ();
                        if (c21339218WdLIZ8 != null) {
                            c21339218WdLIZ8.LIZJ = true;
                        }
                        C21340918Wu.LIZ("SplashAdRealtimeTask：实时返回失败");
                        this.e.invoke(Boolean.FALSE, null);
                        return;
                    }
                    C21340918Wu.LIZ("SplashAdRealtimeTask：实时超时");
                }

                {
                    Intrinsics.checkNotNullParameter(network, "network");
                    Intrinsics.checkNotNullParameter(atomicInteger, "stateAtomicInteger");
                    Intrinsics.checkNotNullParameter(c1758130vk8, "splashAdRealtimeConfig");
                    Intrinsics.checkNotNullParameter(list, "splashAdInfoList");
                    Intrinsics.checkNotNullParameter(aLambdaS981S0100000_44, "callBack");
                    this.a = network;
                    this.b = atomicInteger;
                    this.c = list;
                    this.d = i;
                    this.e = aLambdaS981S0100000_44;
                }
            };
        }
        C21340918Wu.LIZ("先调用prepare");
        LIZJ();
        return null;
    }

    public static C18YD LIZIZ(List list) {
        boolean z;
        C21339218Wd c21339218WdLIZ;
        int iIntValue;
        int i = 0;
        int i2 = 1;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        C18YD c18yd = null;
        if (z) {
            C21340918Wu.LIZ("SplashAdRealtimeTask：实时返回数据为空");
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        int i3 = 0;
        while (true) {
            if (it.hasNext()) {
                C18YD c18ydLIZJ = LJ().LIZJ(((C21333018Tt) it.next()).LIZ);
                if (c18ydLIZJ != null) {
                    c18ydLIZJ.T1 = true;
                    Pair<Boolean, Integer> pairLIZIZ = C18WT.LIZIZ(c18ydLIZJ, false);
                    jSONObject.putOpt("default_code", pairLIZIZ.second);
                    Object obj = pairLIZIZ.first;
                    Intrinsics.checkNotNullExpressionValue(obj, "filterResult.first");
                    if (((Boolean) obj).booleanValue()) {
                        C21340918Wu.LIZ("SplashAdRealtimeTask：实时请求返回后匹配到广告");
                        i = 1;
                        c18yd = c18ydLIZJ;
                        break;
                    }
                    String strValueOf = String.valueOf(pairLIZIZ.second);
                    if (map.containsKey(strValueOf)) {
                        iIntValue = ((Number) MapsKt__MapsKt.getValue(map, strValueOf)).intValue();
                    } else {
                        iIntValue = 0;
                    }
                    map.put(strValueOf, Integer.valueOf(iIntValue + 1));
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("SplashAdRealtimeTask：实时请求返回后未匹配到广告, error code = ");
                    sb.append(pairLIZIZ.second);
                    C21340918Wu.LIZ(StringBuilderCache.release(sb));
                    i3 = 1;
                } else {
                    C21340918Wu.LIZ("SplashAdRealtimeTask：实时请求返回后未匹配到广告, 需要排查");
                }
            } else {
                i2 = i3;
                break;
            }
        }
        C21339218Wd c21339218WdLIZ2 = C21341018Wv.LIZ();
        if (c21339218WdLIZ2 != null) {
            c21339218WdLIZ2.LJIJJLI = i2;
        }
        if (i2 != 0 && (c21339218WdLIZ = C21341018Wv.LIZ()) != null) {
            c21339218WdLIZ.LJIL = i;
        }
        Set<Map.Entry> setEntrySet = map.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "errorCodeMap.entries");
        for (Map.Entry entry : setEntrySet) {
            jSONObject.putOpt((String) entry.getKey(), entry.getValue());
        }
        Lazy<SplashMonitorEventManager> lazy = SplashMonitorEventManager.LJ;
        SplashMonitorEventManager splashMonitorEventManagerLIZ = C21331618Tf.LIZ();
        boolean z2 = LJIIIZ;
        splashMonitorEventManagerLIZ.getClass();
        HashMap map2 = new HashMap();
        map2.put("error_code", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        map2.put("is_hot_launch", Integer.valueOf(z2 ? 1 : 0));
        SplashMonitorEventManager.LIZ("bdas_aweme_realtime_filter_splash", map2);
        return c18yd;
    }

    public static void LJI(C18YD c18yd) {
        C1758130vk8 c1758130vk8;
        final String launchModel;
        boolean z;
        if (c18yd != null) {
            c18yd.L0++;
            C18WZ.LIZIZ().execute(new RunnableC21332518To(c18yd));
        }
        C21339218Wd c21339218WdLIZ = C21341018Wv.LIZ();
        if (c21339218WdLIZ != null) {
            c21339218WdLIZ.LIZ = c18yd;
        }
        C21339218Wd c21339218WdLIZ2 = C21341018Wv.LIZ();
        if (c21339218WdLIZ2 != null) {
            if (c18yd != null) {
                z = true;
            } else {
                z = false;
            }
            c21339218WdLIZ2.LIZLLL = z;
        }
        C21339218Wd c21339218WdLIZ3 = C21341018Wv.LIZ();
        if (c21339218WdLIZ3 != null) {
            c21339218WdLIZ3.LJIIJ = C21340718Ws.LIZ();
        }
        C21340018Wl c21340018WlLIZIZ = C21340018Wl.LIZIZ();
        c21340018WlLIZIZ.LIZ = c18yd;
        c21340018WlLIZIZ.LIZIZ = System.currentTimeMillis();
        C18TP c18tp = C18WZ.LJJIIJ;
        if (c18tp != null) {
            c18tp.LIZ(c18yd, new HashMap<>());
        }
        if (c18yd != null) {
            C18WT.LIZ(c18yd);
        }
        InterfaceC21333718Ua interfaceC21333718Ua = LIZIZ;
        if (interfaceC21333718Ua != null) {
            interfaceC21333718Ua.LIZ(c18yd);
        }
        C21339218Wd c21339218WdLIZ4 = C21341018Wv.LIZ();
        if (c21339218WdLIZ4 != null && c21339218WdLIZ4.LIZIZ && (c1758130vk8 = LJII) != null) {
            final long j = c1758130vk8.LIZIZ;
            IAppContextDepend iAppContextDepend = (IAppContextDepend) BaseSdkServiceManager.getService$default(C1571770qtY.a, IAppContextDepend.class, null, 2, null);
            if (iAppContextDepend == null || (launchModel = iAppContextDepend.getLaunchModel()) == null) {
                launchModel = "";
            }
            C21340918Wu.LIZ("发送实时 stock 请求");
            Function0 function0 = new Function0() { // from class: X.18Wg
                public final /* synthetic */ int a = 0;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i = this.a;
                    String str = launchModel;
                    long j2 = j;
                    StringBuilder sb = new StringBuilder(5120);
                    try {
                        sb.append("/api/ad/splash/stock/realtime/v14/");
                        C21342318Xi.LIZIZ(sb, i, str);
                        sb.append("&timeout=");
                        sb.append(j2);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.ut.SplashAdUtils", "getStockUrlRealtime", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    return sb.toString();
                }
            };
            boolean z2 = C18WI.LIZ;
            long j2 = C18WZ.LJIJJLI;
            if (j2 <= 0) {
                j2 = 2000;
            }
            C565940M1l.LIZJ(j2, new C18WA(function0));
        }
        if (c18yd == null) {
            C21340918Wu.LIZ("onRealtimeResult：没有挑出广告");
            C21339218Wd c21339218Wd = C21341018Wv.LIZ;
            if (c21339218Wd != null) {
                C565940M1l.LIZJ(5000L, new ARunnableS380S0100000_44(c21339218Wd, 82));
            }
            C18WI.LIZJ();
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onRealtimeResult：挑出了广告");
            sb.append(c18yd.k);
            C21340918Wu.LIZ(StringBuilderCache.release(sb));
            C21339218Wd c21339218WdLIZ5 = C21341018Wv.LIZ();
            if (c21339218WdLIZ5 != null) {
                c21339218WdLIZ5.LJIILLIIL = System.currentTimeMillis();
            }
            Lazy lazy = SplashAdRealtimeKVWrapper.LIZ;
            String str = c18yd.N;
            if (SplashAdRealtimeKVWrapper.LIZ()) {
                ((SplashAdRealtimeRepertory) SplashAdRealtimeKVWrapper.LIZIZ.getValue()).LJIIJ(str);
            }
            Lazy lazy2 = SplashAdRealtimeKVWrapper.LIZJ;
            C18WR mSplashPreloadRepertory = (C18WR) lazy2.getValue();
            Intrinsics.checkNotNullExpressionValue(mSplashPreloadRepertory, "mSplashPreloadRepertory");
            mSplashPreloadRepertory.LJIILL(str);
            ((C18WR) lazy2.getValue()).LIZJ();
        }
        LIZJ();
    }

    public static void LJIIIIZZ(final int i, final boolean z) {
        C565940M1l.LIZJ(5000L, new Runnable() { // from class: X.18Tl
            @Override // java.lang.Runnable
            public final void run() {
                int i2 = i;
                boolean z2 = z;
                Lazy<SplashMonitorEventManager> lazy = SplashMonitorEventManager.LJ;
                C21331618Tf.LIZ().getClass();
                HashMap map = new HashMap();
                map.put("error_code", String.valueOf(i2));
                map.put("is_hot_launch", Integer.valueOf(z2 ? 1 : 0));
                SplashMonitorEventManager.LIZ("bdas_aweme_realtime_precheck", map);
            }
        });
    }

    public static void LIZ(Object value, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        C21339218Wd c21339218WdLIZ = C21341018Wv.LIZ();
        if (c21339218WdLIZ != null) {
            c21339218WdLIZ.LJJ.put(key, value);
        }
    }
}
