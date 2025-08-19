package com.ss.android.ugc.aweme.teen.commonfeed.quick.longdesc.utils;

import android.animation.ValueAnimator;
import android.util.LruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class TeenLongDescAnimator {
    public static final TeenLongDescAnimator LIZ = new TeenLongDescAnimator();
    public static final LruCache<Integer, ValueAnimator> LIZIZ = new LruCache<>(5);
    public static final LruCache<Integer, ValueAnimator> LIZJ = new LruCache<>(5);
    public static final Lazy LIZLLL;
    public static final Lazy LJ;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS297S0000000_1.get$arr$(876));
        LJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS297S0000000_1.get$arr$(875));
    }

    public static final void LIZ(LruCache<Integer, ValueAnimator> lruCache) {
        try {
            Map<Integer, ValueAnimator> mapSnapshot = lruCache.snapshot();
            Intrinsics.checkNotNullExpressionValue(mapSnapshot, "snapshot(...)");
            Iterator<Map.Entry<Integer, ValueAnimator>> it = mapSnapshot.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().cancel();
            }
            if (lruCache.size() > 0) {
                lruCache.evictAll();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.q.lon2.ut.tee68", "rel6saf1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
