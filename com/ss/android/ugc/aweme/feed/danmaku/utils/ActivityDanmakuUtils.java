package com.ss.android.ugc.aweme.feed.danmaku.utils;

import X.C527850KgG;
import X.C527860KgH;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuActivityPlatformAB;
import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuPlatformConfig;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes54.dex */
public final class ActivityDanmakuUtils {
    public static final ActivityDanmakuUtils LIZ = new ActivityDanmakuUtils();
    public static final CoroutineScope LIZIZ = CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
    public static final Set<String> LIZJ = new LinkedHashSet();
    public static volatile DanmakuPlatformConfig LIZLLL;
    public static final Keva LJ;
    public static final Lazy LJFF;
    public static volatile Job LJI;
    public static long LJII;
    public static boolean LJIIIIZZ;

    public static void LIZIZ() {
        if (!DanmakuActivityPlatformAB.LIZ()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(LIZIZ, null, null, new ActivityDanmakuUtils$initPlatformConfig$1(null), 3, null);
    }

    static {
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("danmaku_activity", 0);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        LJ = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
        LJFF = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS304S0000000_8.get$arr$(145));
    }

    public static void LJFF() {
        if (!LJIIIIZZ || !DanmakuActivityPlatformAB.LIZ() || LJI != null || System.currentTimeMillis() - LJII < 86400000) {
            return;
        }
        LJI = BuildersKt__Builders_commonKt.launch$default(LIZIZ, null, null, new ActivityDanmakuUtils$tryRefreshPlatformConfig$1(null), 3, null);
    }

    public static void LJ() {
        Object objCreateFailure;
        Integer numValueOf;
        List<C527850KgG> listLJJLIIIJLJLI;
        List<C527860KgH> listLJJLIIJ;
        if (!DanmakuActivityPlatformAB.LIZ() || LJIIIIZZ || LIZLLL != null) {
            return;
        }
        try {
            objCreateFailure = (DanmakuPlatformConfig) GsonUtil.fromJson(LJ.getString("danmaku_platform_cache", "{}"), DanmakuPlatformConfig.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.dan.ut.act15", "reapla23dis3ca", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Integer numValueOf2 = null;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        LIZLLL = (DanmakuPlatformConfig) objCreateFailure;
        StringBuilder sb = new StringBuilder("read disk platform cache, pendant=");
        DanmakuPlatformConfig danmakuPlatformConfig = LIZLLL;
        if (danmakuPlatformConfig != null && (listLJJLIIJ = danmakuPlatformConfig.LJJLIIJ()) != null) {
            numValueOf = Integer.valueOf(listLJJLIIJ.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", egg=");
        DanmakuPlatformConfig danmakuPlatformConfig2 = LIZLLL;
        if (danmakuPlatformConfig2 != null && (listLJJLIIIJLJLI = danmakuPlatformConfig2.LJJLIIIJLJLI()) != null) {
            numValueOf2 = Integer.valueOf(listLJJLIIIJLJLI.size());
        }
        sb.append(numValueOf2);
        CrashlyticsWrapper.log(4, "ActivityDanmakuUtils", sb.toString());
    }

    public static void LIZLLL(DanmakuPlatformConfig danmakuPlatformConfig) throws JSONException {
        int i;
        Integer numValueOf;
        try {
            if (danmakuPlatformConfig.status_code == 0) {
                i = 0;
            } else {
                i = 1;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", i);
            Map<String, C527860KgH> mapLJJLJ = danmakuPlatformConfig.LJJLJ();
            Integer numValueOf2 = null;
            if (mapLJJLJ != null) {
                numValueOf = Integer.valueOf(mapLJJLJ.size());
            } else {
                numValueOf = null;
            }
            jSONObject.put("pendant_count", numValueOf);
            Map<String, C527850KgG> mapLJJLIIIJLLLLLLLZ = danmakuPlatformConfig.LJJLIIIJLLLLLLLZ();
            if (mapLJJLIIIJLLLLLLLZ != null) {
                numValueOf2 = Integer.valueOf(mapLJJLIIIJLLLLLLLZ.size());
            }
            jSONObject.put("egg_count", numValueOf2);
            jSONObject.put("error_code", danmakuPlatformConfig.status_code);
            jSONObject.put("error_msg", danmakuPlatformConfig.status_msg);
            TerminalMonitor.monitorStatusRate("danmaku_platform_config_load_result", 0, jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.ut.act15", "mofetpla1conres", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(kotlin.coroutines.Continuation<? super kotlin.Unit> r16) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.danmaku.utils.ActivityDanmakuUtils.LIZ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static void LIZJ(String msg, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Pair[] pairArr = new Pair[2];
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[0] = TuplesKt.to("show_success", str);
        pairArr[1] = TuplesKt.to("status_msg", msg);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("danmaku_egg_show", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.feed.danmaku.utils.ActivityDanmakuUtils", "com.ss.android.ugc.aweme.feed.danmaku.utils.ActivityDanmakuUtils", "logEggShow", "(ZLjava/lang/String;)V", "0");
    }
}
