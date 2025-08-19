package com.ss.android.ugc.aweme.utils;

import X.C5836029f;
import X.C5844029n;
import X.C5845029o;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.PlaytimeEvaluatorHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes.dex */
public final class PlaytimeEvaluatorHelper {
    public static volatile String LIZIZ;
    public static volatile String LIZJ;
    public static final AtomicBoolean LIZ = new AtomicBoolean(true);
    public static final AtomicBoolean LIZLLL = new AtomicBoolean(false);
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy((PlaytimeEvaluatorHelper$keva$2) new Function0<Keva>() { // from class: com.ss.android.ugc.aweme.utils.PlaytimeEvaluatorHelper$keva$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Keva invoke() {
            Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("cache_video_evaluator_playtime", 0);
            if (kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getInt("version", 0) != 2) {
                kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.clear();
                kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeInt("version", 2);
            }
            return kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
        }
    });
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(521));

    public static final Keva LIZJ() {
        return (Keva) LJ.getValue();
    }

    @JvmStatic
    public static final void LIZ(final String str) {
        if (C5836029f.LIZ() && str != null) {
            ((ExecutorService) LJFF.getValue()).submit(new Runnable() { // from class: X.029k
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (PlaytimeEvaluatorHelper.LIZJ().contains(str)) {
                        PlaytimeEvaluatorHelper.LIZJ().erase(str);
                    }
                }
            });
        }
    }

    @JvmStatic
    public static final C5844029n LIZIZ(String str) {
        try {
            String string = LIZJ().getString(str, null);
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            Intrinsics.checkNotNull(string);
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string, new char[]{','}, false, 0, 6, (Object) null);
            if (listSplit$default.size() != 3) {
                return null;
            }
            return new C5844029n((String) listSplit$default.get(1), Float.parseFloat((String) listSplit$default.get(2)));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.pla113", "gevares", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    @JvmStatic
    public static final long LIZLLL(int i, String id) {
        C5844029n c5844029nLIZIZ;
        Long l;
        Intrinsics.checkNotNullParameter(id, "id");
        if (!C5836029f.LIZ() || (c5844029nLIZIZ = LIZIZ(id)) == null) {
            return 0L;
        }
        if (i == 0) {
            String str = c5844029nLIZIZ.LIZ;
            Map<String, Long> mapLIZJ = C5836029f.LIZIZ.LIZJ();
            if (mapLIZJ == null || (l = mapLIZJ.get(str)) == null) {
                return 0L;
            }
            return l.longValue();
        }
        if (1 != i) {
            return 0L;
        }
        float f = c5844029nLIZIZ.LIZIZ;
        List<C5845029o> listLIZLLL = C5836029f.LIZIZ.LIZLLL();
        if (listLIZLLL == null) {
            return 0L;
        }
        for (C5845029o c5845029o : listLIZLLL) {
            if (f >= c5845029o.LIZJ() && (c5845029o.LIZIZ() < 0.0f || f < c5845029o.LIZIZ())) {
                return c5845029o.LIZ();
            }
        }
        return 0L;
    }
}
