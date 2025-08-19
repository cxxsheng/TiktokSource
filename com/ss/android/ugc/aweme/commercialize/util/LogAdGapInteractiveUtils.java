package com.ss.android.ugc.aweme.commercialize.util;

import X.C01JJ;
import X.C01RN;
import X.C196Y;
import X.InterfaceC1293300jeP;
import Y.ACallableS406S0100000_19;
import android.os.Looper;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.feed.IAwemeActionDataRecorder;
import com.ss.android.ugc.aweme.commercialize.pitaya.service.RecentFeedRecorderService;
import com.ss.android.ugc.aweme.commercialize.util.LogAdGapInteractiveUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.experiment.ActionMaskRecordOptExperiment;
import com.ss.android.ugc.aweme.feed.experiment.PitayaRefactoringAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class LogAdGapInteractiveUtils implements InterfaceC1293300jeP {
    public static int c;
    public static long d;
    public static int f;
    public static Aweme j;
    public static boolean k;
    public static String l;

    /* renamed from: m, reason: collision with root package name */
    public static long f9209m;
    public static long n;
    public static long o;
    public static final LogAdGapInteractiveUtils a = new LogAdGapInteractiveUtils();
    public static final HashMap<String, Integer> b = new HashMap<>();
    public static String e = "no_ad";
    public static final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(243));
    public static final LogAdGapInteractiveUtils$interactiveMaskDetailMap$1 h = new LogAdGapInteractiveUtils$interactiveMaskDetailMap$1(C01JJ.LIZ());
    public static final LogAdGapInteractiveUtils$interactiveMaskInfoMap$1 i = new LogAdGapInteractiveUtils$interactiveMaskInfoMap$1(C01JJ.LIZ());
    public static final boolean p = C01RN.LIZIZ();

    @Override // X.InterfaceC1277160jEN
    public final void onMainActivityResumed() {
    }

    @Override // X.InterfaceC1293300jeP
    public final void c3() {
        e = "splash";
    }

    @Override // X.InterfaceC1293300jeP
    public final boolean isEnable() {
        return C01RN.LIZIZ();
    }

    @Override // X.InterfaceC1277160jEN
    public final void onAppEnterForeground() {
        if (!k) {
            d = System.currentTimeMillis();
        }
    }

    @Override // X.InterfaceC1293300jeP
    public final int O2() {
        if (((Boolean) ActionMaskRecordOptExperiment.LIZ.getValue()).booleanValue()) {
            return ((IAwemeActionDataRecorder) g.getValue()).LJJLIIIJ(e);
        }
        int i2 = f;
        String str = e;
        Integer numValueOf = Integer.valueOf(i2);
        numValueOf.intValue();
        if (C01RN.LIZIZ() && Intrinsics.areEqual(str, "feedad")) {
            return numValueOf.intValue();
        }
        return -1;
    }

    @Override // X.InterfaceC1293300jeP
    public final String LJJJLL() {
        if (((Boolean) ActionMaskRecordOptExperiment.LIZ.getValue()).booleanValue()) {
            return ((IAwemeActionDataRecorder) g.getValue()).LJJJLL();
        }
        if (C01JJ.LIZ() > 0) {
            int iLIZ = C01JJ.LIZ();
            while (true) {
                LogAdGapInteractiveUtils$interactiveMaskDetailMap$1 logAdGapInteractiveUtils$interactiveMaskDetailMap$1 = h;
                if (logAdGapInteractiveUtils$interactiveMaskDetailMap$1.size() > iLIZ) {
                    logAdGapInteractiveUtils$interactiveMaskDetailMap$1.remove((Object) logAdGapInteractiveUtils$interactiveMaskDetailMap$1.entrySet().iterator().next().getKey());
                } else {
                    Intrinsics.checkNotNull(logAdGapInteractiveUtils$interactiveMaskDetailMap$1, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(logAdGapInteractiveUtils$interactiveMaskDetailMap$1));
                }
            }
        } else {
            return null;
        }
    }

    @Override // X.InterfaceC1293300jeP
    public final String LLLILZLLLI() {
        LogAdGapInteractiveUtils$interactiveMaskInfoMap$1 logAdGapInteractiveUtils$interactiveMaskInfoMap$1;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        boolean z;
        int iLIZ = C01JJ.LIZ();
        while (true) {
            logAdGapInteractiveUtils$interactiveMaskInfoMap$1 = i;
            if (logAdGapInteractiveUtils$interactiveMaskInfoMap$1.size() <= iLIZ) {
                break;
            }
            logAdGapInteractiveUtils$interactiveMaskInfoMap$1.remove((Object) logAdGapInteractiveUtils$interactiveMaskInfoMap$1.entrySet().iterator().next().getKey());
        }
        try {
            Intrinsics.checkNotNull(logAdGapInteractiveUtils$interactiveMaskInfoMap$1, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(logAdGapInteractiveUtils$interactiveMaskInfoMap$1));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.uti.log56", "gactmasi", "java/lang/Throwable", ProfileManager.VERSION);
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString != null) {
            if (C01JJ.LIZ() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            }
        }
        return null;
    }

    @Override // X.InterfaceC1277160jEN
    public final void onAppEnterBackGround() {
        boolean zLIZIZ;
        boolean z;
        if (C196Y.LIZIZ.LJIJJLI()) {
            zLIZIZ = p;
        } else {
            zLIZIZ = C01RN.LIZIZ();
        }
        if (zLIZIZ && Intrinsics.areEqual("homepage_hot", l) && !k) {
            z = true;
        } else {
            z = false;
        }
        if (z && f9209m != 0) {
            n += System.currentTimeMillis() - f9209m;
        }
        LIZIZ(false);
        f9209m = 0L;
        b.clear();
    }

    @Override // X.InterfaceC1293300jeP
    public final void onResumePlay(String str) {
        if (LIZ(str)) {
            f9209m = System.currentTimeMillis();
        }
    }

    public static void LIZIZ(boolean z) {
        f = 0;
        d = 0L;
        if (z) {
            f9209m = 0L;
            n = 0L;
        }
        if (k) {
            c = 0;
            e = "feedad";
        } else {
            c = 1;
            e = "no_ad";
        }
    }

    @Override // X.InterfaceC1293300jeP
    public final void onPausePlay(String str) {
        if (LIZ(str) && f9209m != 0) {
            n += System.currentTimeMillis() - f9209m;
            f9209m = 0L;
        }
    }

    public static boolean LIZ(String str) {
        boolean zLIZIZ;
        if (C196Y.LIZIZ.LJIJJLI()) {
            zLIZIZ = p;
        } else {
            zLIZIZ = C01RN.LIZIZ();
        }
        if (zLIZIZ && Intrinsics.areEqual("homepage_hot", str) && !k) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1293300jeP
    public final void LJIILJJIL(Aweme aweme, String str) {
        l = str;
        if (LIZ(str)) {
            if (j == null) {
                j = aweme;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            f9209m = jCurrentTimeMillis;
            o = jCurrentTimeMillis;
        }
    }

    @Override // X.InterfaceC1293300jeP
    public final void u0(final String str, final JSONObject jSONObject) {
        if (((IAwemeActionDataRecorder) g.getValue()).LJJL(str)) {
            Runnable runnable = new Runnable() { // from class: X.13Fd
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    JSONObject jSONObjectOptJSONObject;
                    LogAdGapInteractiveUtils logAdGapInteractiveUtils = LogAdGapInteractiveUtils.a;
                    Lazy lazy = LogAdGapInteractiveUtils.g;
                    JSONObject jSONObject2 = null;
                    JSONObject jSONObjectLJJLI = ((IAwemeActionDataRecorder) lazy.getValue()).LJJLI(null, str, jSONObject);
                    if (jSONObjectLJJLI != null) {
                        String str2 = str;
                        JSONObject jSONObject3 = jSONObject;
                        if (!PitayaRefactoringAB.LIZ()) {
                            RecentFeedRecorderService recentFeedRecorderService = RecentFeedRecorderService.LIZ;
                            String awemeKey = ((IAwemeActionDataRecorder) lazy.getValue()).LJJLIIIIJ(str2, jSONObject3);
                            Intrinsics.checkNotNullParameter(awemeKey, "awemeKey");
                            try {
                                JSONObject jSONObject4 = (JSONObject) RecentFeedRecorderService.LJIILLIIL().get((Object) awemeKey);
                                if (jSONObject4 != null && (jSONObjectOptJSONObject = jSONObject4.optJSONObject("aweme_action_data")) != null) {
                                    Iterator<String> itKeys = jSONObjectLJJLI.keys();
                                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                                    while (itKeys.hasNext()) {
                                        String next = itKeys.next();
                                        if (!Intrinsics.areEqual(next, "show_time")) {
                                            jSONObjectOptJSONObject.put(next, jSONObjectLJJLI.get(next));
                                        }
                                    }
                                    jSONObject2 = jSONObjectOptJSONObject;
                                }
                                Result.m1866constructorimpl(jSONObject2);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.pit.se.rec9", "ufeactd", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                        }
                    }
                }
            };
            if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() && ((Boolean) AsyncActionMaskRecord.LIZ.getValue()).booleanValue()) {
                Task.callInBackground(new ACallableS406S0100000_19(runnable, 25));
            } else {
                runnable.run();
            }
        }
    }

    @Override // X.InterfaceC1293300jeP
    public final void LJJIII(Aweme aweme, String str) throws JSONException {
        boolean zIsHardAd;
        long jCurrentTimeMillis;
        String aid;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        String aid2 = null;
        if (Intrinsics.areEqual("homepage_hot", str) && C01RN.LIZIZ()) {
            if (!k) {
                Aweme aweme2 = j;
                if (aweme2 != null) {
                    aid2 = aweme2.getAid();
                }
                if (aid2 != null) {
                    if (o > 0) {
                        long jCurrentTimeMillis2 = n;
                        if (f9209m > 0) {
                            jCurrentTimeMillis2 += System.currentTimeMillis() - f9209m;
                        }
                        if (jCurrentTimeMillis2 > 0 && jCurrentTimeMillis2 < C01RN.LIZ() * 1000) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("s_ts", o);
                            jSONObject.put("p_t", jCurrentTimeMillis2);
                            i.put(aid2, jSONObject);
                        }
                    }
                    o = 0L;
                }
                Aweme aweme3 = j;
                if (aweme3 != null && (aid = aweme3.getAid()) != null) {
                    if (f9209m != 0) {
                        n += System.currentTimeMillis() - f9209m;
                    }
                    if (n >= C01RN.LIZ() * 1000) {
                        f |= 128;
                        LogAdGapInteractiveUtils$interactiveMaskDetailMap$1 logAdGapInteractiveUtils$interactiveMaskDetailMap$1 = h;
                        if (logAdGapInteractiveUtils$interactiveMaskDetailMap$1.get((Object) aid) == null) {
                            logAdGapInteractiveUtils$interactiveMaskDetailMap$1.put(aid, 128);
                        } else {
                            Object obj = logAdGapInteractiveUtils$interactiveMaskDetailMap$1.get((Object) aid);
                            Intrinsics.checkNotNull(obj);
                            logAdGapInteractiveUtils$interactiveMaskDetailMap$1.put(aid, Integer.valueOf(128 | ((Number) obj).intValue()));
                        }
                    }
                    f9209m = 0L;
                    n = 0L;
                }
            }
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null) {
                zIsHardAd = awemeRawAdLIZIZ.isHardAd();
            } else {
                zIsHardAd = false;
            }
            if (!zIsHardAd && !C196Y.LIZIZ.isAwesomeSplashAd(aweme)) {
                k = false;
                Long lValueOf = Long.valueOf(d);
                if (lValueOf.longValue() != 0) {
                    jCurrentTimeMillis = lValueOf.longValue();
                } else {
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
                d = jCurrentTimeMillis;
                c++;
            } else {
                k = true;
                if (C196Y.LIZIZ.isAwesomeSplashAd(aweme) && (c == 0 || (Intrinsics.areEqual(e, "no_ad") && c == 1))) {
                    c = 0;
                    e = "topview";
                } else if (c == 0) {
                    e = "feedad";
                } else {
                    String aid3 = aweme.getAid();
                    if (aid3 == null) {
                        aid3 = "";
                    }
                    HashMap<String, Integer> map = b;
                    Integer num = map.get(aid3);
                    if (num == null) {
                        num = 0;
                    }
                    int iIntValue = num.intValue() + 1;
                    map.put(aid3, Integer.valueOf(iIntValue));
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("group_id", aid3);
                    eventMapBuilderNewBuilder.appendParam("interactive_mask", f);
                    eventMapBuilderNewBuilder.appendParam("last_ad", e);
                    eventMapBuilderNewBuilder.appendParam("duration", String.valueOf((System.currentTimeMillis() - d) / 1000.0d));
                    eventMapBuilderNewBuilder.appendParam("gapnum", String.valueOf(c));
                    eventMapBuilderNewBuilder.appendParam("track_count", iIntValue);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("if_adgap_interactive", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commercialize.utils.AdAsyncLogHelper", "com.ss.android.ugc.aweme.commercialize.utils.AdAsyncLogHelper", "onEventV3", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
                    LIZIZ(true);
                }
            }
            j = aweme;
            return;
        }
        j = null;
    }
}
