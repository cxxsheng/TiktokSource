package com.ss.android.ugc.aweme.feed.cache;

import Y.AConsumerS92S0100000_4;
import android.os.Handler;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.IRealSplashListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.cache.DLiteFeedCacheStateManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class DLiteFeedCacheStateManager implements IRealSplashListener {
    public static volatile int LIZIZ;
    public static String LIZJ;
    public static final DLiteFeedCacheStateManager LIZ = new DLiteFeedCacheStateManager();
    public static final Object LIZLLL = new Object();
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(336));

    static {
        AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS92S0100000_4((Function1) AFLambdaS356S0000000_4.get$arr$(282), 15));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Boolean] */
    public static boolean LIZ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    public static void LIZIZ(String str) {
        ALog.d("DLiteFeedCache", str);
    }

    public static void LIZJ(int i) {
        if (!LIZ()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("processStatus: ");
        sb.append(i);
        sb.append(' ');
        sb.append(false);
        LIZIZ(StringBuilderCache.release(sb));
    }

    public static void LIZLLL(FeedItemList feedItemList) {
        List<Aweme> items;
        Aweme aweme;
        String aid;
        if (LIZ() && feedItemList != null && (items = feedItemList.getItems()) != null && (aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(items, 0)) != null && (aid = aweme.getAid()) != null) {
            LIZJ = aid;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("waitRealSplash ");
            sb.append(LIZJ);
            sb.append(' ');
            sb.append(LIZIZ);
            LIZIZ(StringBuilderCache.release(sb));
            long jUptimeMillis = SystemClock.uptimeMillis();
            Object obj = LIZLLL;
            synchronized (obj) {
                if (LIZIZ == 0) {
                    try {
                        obj.wait(5000L);
                    } catch (InterruptedException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.dl", "warea1sp", "java/lang/InterruptedException", ProfileManager.VERSION);
                    }
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("waitRealSplash cost: ");
            sb2.append(SystemClock.uptimeMillis() - jUptimeMillis);
            LIZIZ(StringBuilderCache.release(sb2));
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.util.IRealSplashListener
    public final void onStatusChange(final int i) {
        if (!LIZ()) {
            return;
        }
        Object obj = LIZLLL;
        synchronized (obj) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setStatus: ");
            sb.append(i);
            LIZIZ(StringBuilderCache.release(sb));
            LIZIZ = i;
            obj.notifyAll();
        }
        if (!Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread())) {
            ((Handler) LJ.getValue()).post(new Runnable() { // from class: X.08EB
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DLiteFeedCacheStateManager dLiteFeedCacheStateManager = DLiteFeedCacheStateManager.LIZ;
                    DLiteFeedCacheStateManager.LIZJ(i);
                }
            });
        } else {
            LIZJ(i);
        }
    }
}
