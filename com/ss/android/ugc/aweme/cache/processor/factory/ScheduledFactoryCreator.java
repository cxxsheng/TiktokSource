package com.ss.android.ugc.aweme.cache.processor.factory;

import X.C2333011GDw;
import X.InterfaceC2333021GDx;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS881S0100000_50;

/* loaded from: classes47.dex */
public final class ScheduledFactoryCreator {
    public final TransmitThreadPoolExecutor LIZ = new TransmitThreadPoolExecutor(0, 1, 1, TimeUnit.SECONDS, new LinkedBlockingQueue());

    public final List<InterfaceC2333021GDx> LIZ() {
        C2333011GDw c2333011GDw = new C2333011GDw("disaster:update", new ALambdaS881S0100000_50(this, 134));
        C2333011GDw.LIZIZ(c2333011GDw, "background:update");
        C2333011GDw c2333011GDw2 = new C2333011GDw("disaster:clearById", new ALambdaS881S0100000_50(this, 135));
        C2333011GDw.LIZIZ(c2333011GDw2, "videoPlay:removeDup");
        C2333011GDw c2333011GDw3 = new C2333011GDw("disaster:clearAll", new ALambdaS881S0100000_50(this, 136));
        C2333011GDw.LIZIZ(c2333011GDw3, "background:clearAll");
        return CollectionsKt__CollectionsKt.listOf((Object[]) new C2333011GDw[]{c2333011GDw, c2333011GDw2, c2333011GDw3});
    }
}
