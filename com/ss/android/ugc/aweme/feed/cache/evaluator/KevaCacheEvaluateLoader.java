package com.ss.android.ugc.aweme.feed.cache.evaluator;

import X.C02E3;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class KevaCacheEvaluateLoader implements C02E3 {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy((KevaCacheEvaluateLoader$keva$2) new Function0<Keva>() { // from class: com.ss.android.ugc.aweme.feed.cache.evaluator.KevaCacheEvaluateLoader$keva$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Keva invoke() {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("KEVA_REPO_CACHE_EVALUATOR", 1);
        }
    });
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new Function0<Set<String>>() { // from class: com.ss.android.ugc.aweme.feed.cache.evaluator.KevaCacheEvaluateLoader$allAids$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Set<String> invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = this.this$0.LJII().getStringSet("KEY_CACHE_EVALUATOR_ALL_AIDS", new HashSet());
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ca.eva1.KevaCacheEvaluateLoader$allAids$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            HashSet hashSet = new HashSet();
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = hashSet;
            }
            Set<String> set = (Set) objCreateFailure;
            if (set == null) {
                return new HashSet();
            }
            return set;
        }
    });

    @Override // X.C02E3
    public final List<String> LIZJ() {
        return CollectionsKt___CollectionsKt.toList(LJI());
    }

    public final Set<String> LJI() {
        return (Set) this.LIZIZ.getValue();
    }

    public final Keva LJII() {
        Object value = this.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    @Override // X.C02E3
    public final long LIZLLL(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        return LJII().getLong(LJIIIIZZ("EXPIRE_TIME", aid), 0L);
    }

    @Override // X.C02E3
    public final int LJFF(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        return LJII().getInt(LJIIIIZZ("SCORE", aid), 0);
    }

    @Override // X.C02E3
    public final void remove(String aid) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(aid, "aid");
        if (!LJI().contains(aid)) {
            return;
        }
        try {
            LJII().erase(LJIIIIZZ("SAVE_TIME", aid));
            LJII().erase(LJIIIIZZ("SCORE", aid));
            LJII().erase(LJIIIIZZ("EXPIRE_TIME", aid));
            LJII().erase(LJIIIIZZ("TIMELINESS", aid));
            LJII().erase(LJIIIIZZ("CREATE_TIME", aid));
            LJII().erase(LJIIIIZZ("SAVE_TIME", aid));
            LJII().erase(LJIIIIZZ("CONTENT_EVALUATOR_VERSION", aid));
            LJI().remove(aid);
            LJII().storeStringSet("KEY_CACHE_EVALUATOR_ALL_AIDS", CollectionsKt___CollectionsKt.toHashSet(LJI()));
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ca.eva1.kev3", "rem", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1873isSuccessimpl(objCreateFailure);
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            CrashlyticsWrapper.logException(thM1869exceptionOrNullimpl);
        }
    }

    public static String LJIIIIZZ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KEY_CACHE_EVALUATOR_");
        sb.append(str);
        sb.append('_');
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    @Override // X.C02E3
    public final boolean LIZ(Object obj, String key, String aid) {
        Object objCreateFailure;
        Throwable thM1869exceptionOrNullimpl;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(aid, "aid");
        if (!LJI().contains(aid)) {
            return false;
        }
        try {
            if (obj instanceof Integer) {
                LJII().storeInt(LJIIIIZZ(key, aid), ((Number) obj).intValue());
            } else if (obj instanceof Long) {
                LJII().storeLong(LJIIIIZZ(key, aid), ((Number) obj).longValue());
            } else if (obj instanceof Float) {
                LJII().storeFloat(LJIIIIZZ(key, aid), ((Number) obj).floatValue());
            } else if (obj instanceof Double) {
                LJII().storeDouble(LJIIIIZZ(key, aid), ((Number) obj).doubleValue());
            } else if (obj instanceof Boolean) {
                LJII().storeBoolean(LJIIIIZZ(key, aid), ((Boolean) obj).booleanValue());
            } else if (obj instanceof String) {
                LJII().storeString(LJIIIIZZ(key, aid), (String) obj);
            } else {
                LJII().storeString(LJIIIIZZ(key, aid), String.valueOf(obj));
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ca.eva1.kev3", "saval2", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1873isSuccessimpl(objCreateFailure) || (thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure)) == null) {
            return true;
        }
        CrashlyticsWrapper.logException(thM1869exceptionOrNullimpl);
        return false;
    }

    @Override // X.C02E3
    public final Object LIZIZ(Class c, String key, String aid) {
        Object objCreateFailure;
        Object string;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(c, "c");
        Object obj = null;
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ca.eva1.kev3", "gval2", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Intrinsics.areEqual(c, Integer.TYPE)) {
            string = Integer.valueOf(LJII().getInt(LJIIIIZZ(key, aid), 0));
        } else if (Intrinsics.areEqual(c, Long.TYPE)) {
            string = Long.valueOf(LJII().getLong(LJIIIIZZ(key, aid), 0L));
        } else if (Intrinsics.areEqual(c, Float.TYPE)) {
            string = Float.valueOf(LJII().getFloat(LJIIIIZZ(key, aid), 0.0f));
        } else if (Intrinsics.areEqual(c, Double.TYPE)) {
            string = Double.valueOf(LJII().getDouble(LJIIIIZZ(key, aid), 0.0d));
        } else if (Intrinsics.areEqual(c, Boolean.TYPE)) {
            string = Boolean.valueOf(LJII().getBoolean(LJIIIIZZ(key, aid), false));
        } else {
            if (Intrinsics.areEqual(c, String.class) && (string = LJII().getString(LJIIIIZZ(key, aid), "")) != null) {
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
            Result.m1873isSuccessimpl(objCreateFailure);
            Result.m1869exceptionOrNullimpl(objCreateFailure);
            return obj;
        }
        obj = string;
        objCreateFailure = Unit.INSTANCE;
        Result.m1866constructorimpl(objCreateFailure);
        Result.m1873isSuccessimpl(objCreateFailure);
        Result.m1869exceptionOrNullimpl(objCreateFailure);
        return obj;
    }

    @Override // X.C02E3
    public final boolean LJ(int i, long j, String aid) {
        Object objCreateFailure;
        Throwable thM1869exceptionOrNullimpl;
        Intrinsics.checkNotNullParameter(aid, "aid");
        try {
            LJII().storeLong(LJIIIIZZ("SAVE_TIME", aid), System.currentTimeMillis());
            long jCurrentTimeMillis = System.currentTimeMillis() + (j * 3600 * 1000);
            LJII().storeInt(LJIIIIZZ("SCORE", aid), i);
            LJII().storeLong(LJIIIIZZ("EXPIRE_TIME", aid), jCurrentTimeMillis);
            LJI().add(aid);
            LJII().storeStringSet("KEY_CACHE_EVALUATOR_ALL_AIDS", CollectionsKt___CollectionsKt.toHashSet(LJI()));
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ca.eva1.kev3", "sa", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1873isSuccessimpl(objCreateFailure) || (thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure)) == null) {
            return true;
        }
        CrashlyticsWrapper.logException(thM1869exceptionOrNullimpl);
        return false;
    }
}
