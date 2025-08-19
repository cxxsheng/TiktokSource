package com.ss.android.ugc.aweme.feed.cache.experiment;

import android.os.SystemClock;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.cache.experiment.UnconsumedUpdateAfterDeleteInterval;
import com.ss.android.ugc.aweme.feed.plato.business.experience.restore.IRecommendFeedRestoreService;
import com.ss.android.ugc.aweme.feed.plato.business.experience.restore.bean.RestoreScene;
import com.ss.android.ugc.aweme.feed.plato.business.experience.restore.impl.RecommendFeedRestoreService;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

@ABKey("unconsumed_data_delete_update_interval")
/* loaded from: classes21.dex */
public final class UnconsumedUpdateAfterDeleteInterval {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(825));
    public static volatile long LIZIZ;

    public static void LIZ(final Function0 task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (((Number) LIZ.getValue()).intValue() <= 0) {
            task.invoke();
            return;
        }
        LIZIZ = SystemClock.uptimeMillis() + ((Number) r5.getValue()).intValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unconsumed data delete request update: ");
        sb.append(LIZIZ);
        StringBuilderCache.release(sb);
        ThreadPoolHelper.getScheduledExecutor().schedule(new Runnable() { // from class: X.0iGw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RestoreScene restoreSceneLIZJ;
                boolean z = false;
                if (SystemClock.uptimeMillis() >= UnconsumedUpdateAfterDeleteInterval.LIZIZ) {
                    Lazy lazy = UnconsumedUpdateAfterDeleteInterval.LIZ;
                    IRecommendFeedRestoreService iRecommendFeedRestoreServiceLJII = RecommendFeedRestoreService.LJII();
                    if (!iRecommendFeedRestoreServiceLJII.LJFF() || (restoreSceneLIZJ = iRecommendFeedRestoreServiceLJII.LIZJ()) == null || restoreSceneLIZJ.getPriority() < 100) {
                        z = true;
                    }
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("unconsumed data delete update: ");
                sb2.append(z);
                StringBuilderCache.release(sb2);
                if (z) {
                    ExecutorService backgroundExecutor = ThreadPoolHelper.getBackgroundExecutor();
                    final Function0<Unit> function0 = task;
                    backgroundExecutor.execute(new Runnable() { // from class: X.0Jbt
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            function0.invoke();
                        }
                    });
                }
            }
        }, ((Number) r5.getValue()).intValue(), TimeUnit.MILLISECONDS);
    }
}
