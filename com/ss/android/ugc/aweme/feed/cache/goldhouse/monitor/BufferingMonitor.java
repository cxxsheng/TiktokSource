package com.ss.android.ugc.aweme.feed.cache.goldhouse.monitor;

import com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* loaded from: classes36.dex */
public final class BufferingMonitor {
    public static long LIZ;
    public static long LIZIZ;
    public static long LIZJ;
    public static int LIZLLL;
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0<Observable<Long>>() { // from class: com.ss.android.ugc.aweme.feed.cache.goldhouse.monitor.BufferingMonitor$mTimeOutTriggerIntervalOb$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Observable<Long> invoke() {
            ABConfig.LIZ.getClass();
            return Observable.interval(((Number) ABConfig.LJIIL.getValue()).longValue(), TimeUnit.SECONDS);
        }
    });
    public static Disposable LJFF;
    public static String LJI;
}
