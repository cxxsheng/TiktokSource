package com.ss.android.ugc.aweme.im.sdk.core.task2;

import X.C1828430xZW;
import X.InterfaceC20457214uV;
import com.aweme.im.platform.host.basic.performance.log.IMTaskLog;
import com.bytedance.ies.im.core.api.exp.IMServiceInitOptAB;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMTaskTrigger {
    public static int LIZ;
    public static final ConcurrentLinkedQueue<InterfaceC20457214uV> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        ConcurrentLinkedQueue<InterfaceC20457214uV> concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
        LIZIZ = concurrentLinkedQueue;
        if (IMServiceInitOptAB.LIZIZ().LIZJ()) {
            IMTaskLog.LIZ = true;
            AFLambdaS394S0000000_36 proxy = AFLambdaS394S0000000_36.get$arr$(90);
            Intrinsics.checkNotNullParameter(proxy, "proxy");
            IMTaskLog.LIZIZ = proxy;
        }
        if (IMServiceInitOptAB.LJFF()) {
            concurrentLinkedQueue.add(DefaultTriggerHandler.LIZ);
        } else {
            if (!IMServiceInitOptAB.LJI()) {
                return;
            }
            concurrentLinkedQueue.add(PreloadTaskHelp.LIZJ.getValue());
        }
    }

    @JvmStatic
    public static final void LIZ(int i) {
        if (!IMServiceInitOptAB.LJFF() && !IMServiceInitOptAB.LJI()) {
            return;
        }
        if (IMTaskLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("trigger(): ");
            sb.append(C1828430xZW.LIZ(i));
            IMTaskLog.LIZ(StringBuilderCache.release(sb));
        }
        Iterator<InterfaceC20457214uV> it = LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(i);
        }
    }
}
