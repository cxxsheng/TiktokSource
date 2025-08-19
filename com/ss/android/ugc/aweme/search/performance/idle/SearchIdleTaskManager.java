package com.ss.android.ugc.aweme.search.performance.idle;

import X.AbstractRunnableC1494860otV;
import X.C1494890otY;
import android.os.Looper;
import android.os.MessageQueue;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.search.performance.idle.SearchIdleTaskManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Comparator;
import java.util.concurrent.PriorityBlockingQueue;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS444S0000000_31;
import kotlin.jvm.internal.ALambdaS82S1000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class SearchIdleTaskManager {
    public static final TransmitHandler LIZ;
    public static final C1494890otY LIZIZ;
    public static final PriorityBlockingQueue<AbstractRunnableC1494860otV> LIZJ;
    public static boolean LIZLLL;
    public static boolean LJ;

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0otY] */
    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SearchIdleTaskManager_<clinit>_mainHandler");
        LIZ = transmitHandler;
        LIZIZ = new MessageQueue.IdleHandler() { // from class: X.0otY
            @Override // android.os.MessageQueue.IdleHandler
            public final boolean queueIdle() {
                TransmitHandler transmitHandler2 = SearchIdleTaskManager.LIZ;
                if (SearchIdleTaskManager.LJ) {
                    return true;
                }
                AbstractRunnableC1494860otV abstractRunnableC1494860otVPoll = SearchIdleTaskManager.LIZJ.poll();
                if (abstractRunnableC1494860otVPoll == null) {
                    Looper.myQueue().removeIdleHandler(SearchIdleTaskManager.LIZIZ);
                    SearchIdleTaskManager.LIZLLL = false;
                    return true;
                }
                SystemClock.uptimeMillis();
                abstractRunnableC1494860otVPoll.run();
                return true;
            }
        };
        final AFLambdaS444S0000000_31 aFLambdaS444S0000000_31 = AFLambdaS444S0000000_31.get$arr$(4);
        LIZJ = new PriorityBlockingQueue<>(8, new Comparator(aFLambdaS444S0000000_31) { // from class: X.0ota
            public final /* synthetic */ Function2 a;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS444S0000000_31, "function");
                this.a = aFLambdaS444S0000000_31;
            }

            @Override // java.util.Comparator
            public final /* synthetic */ int compare(Object obj, Object obj2) {
                return ((Number) this.a.invoke(obj, obj2)).intValue();
            }
        });
    }

    public static void LIZ(String taskName) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        CollectionsKt__MutableCollectionsKt.removeAll(LIZJ, new ALambdaS82S1000000_31(taskName, 16));
    }
}
