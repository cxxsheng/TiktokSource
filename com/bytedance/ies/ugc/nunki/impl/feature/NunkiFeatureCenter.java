package com.bytedance.ies.ugc.nunki.impl.feature;

import X.C800620VMb;
import X.C818850VxY;
import X.C969470bE6;
import X.InterfaceC20169513pC;
import X.InterfaceC20169813pF;
import X.InterfaceC20963083a;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.nunki.impl.monitor.NunkiLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class NunkiFeatureCenter implements InterfaceC20169813pF {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(77));

    @Override // X.InterfaceC20169813pF
    public final C969470bE6 getFeature(final String featureKey) {
        C969470bE6 c969470bE6;
        Intrinsics.checkNotNullParameter(featureKey, "featureKey");
        NunkiFeaturePool nunkiFeaturePool = (NunkiFeaturePool) this.LIZ.getValue();
        nunkiFeaturePool.getClass();
        final ArrayList arrayList = null;
        if (!C818850VxY.LIZ.LJII) {
            return null;
        }
        if ("nunki_default_feature".equals(featureKey)) {
            c969470bE6 = new C969470bE6("nunki_default_feature", "0", true);
        } else {
            c969470bE6 = null;
        }
        if (c969470bE6 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("find featureKey:");
            sb.append(featureKey);
            sb.append(" from default");
            NunkiLog.LIZ(StringBuilderCache.release(sb));
            return c969470bE6;
        }
        C969470bE6 c969470bE62 = nunkiFeaturePool.LIZ.get(featureKey);
        if (c969470bE62 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("find featureKey:");
            sb2.append(featureKey);
            sb2.append(" from cache");
            NunkiLog.LIZ(StringBuilderCache.release(sb2));
            return c969470bE62;
        }
        C969470bE6 feature = ((InterfaceC20169513pC) nunkiFeaturePool.LIZIZ.getValue()).getFeature(featureKey);
        if (feature != null) {
            nunkiFeaturePool.LIZ.put(featureKey, feature);
            if (!nunkiFeaturePool.LIZJ.isEmpty()) {
                nunkiFeaturePool.LIZLLL.readLock().lock();
                try {
                    Iterator<InterfaceC20963083a> it = nunkiFeaturePool.LIZJ.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        InterfaceC20963083a next = it.next();
                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                        InterfaceC20963083a interfaceC20963083a = next;
                        if (interfaceC20963083a.LIZ(featureKey)) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(interfaceC20963083a);
                        }
                    }
                    if (arrayList != null) {
                        if (C800620VMb.LIZ == null) {
                            C800620VMb.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor();
                        }
                        ScheduledExecutorService scheduledExecutorService = C800620VMb.LIZ;
                        if (scheduledExecutorService != null) {
                            scheduledExecutorService.execute(new Runnable() { // from class: X.083Z
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    Iterator<InterfaceC20963083a> it2 = arrayList.iterator();
                                    Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                                    while (it2.hasNext()) {
                                        InterfaceC20963083a next2 = it2.next();
                                        Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                                        next2.LIZIZ(featureKey);
                                    }
                                }
                            });
                        }
                    }
                } finally {
                    nunkiFeaturePool.LIZLLL.readLock().unlock();
                }
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("find featureKey:");
            sb3.append(featureKey);
            sb3.append(" from filler");
            NunkiLog.LIZ(StringBuilderCache.release(sb3));
            return feature;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("has not find featureKey:");
        sb4.append(featureKey);
        sb4.append(" !");
        NunkiLog.LIZ(StringBuilderCache.release(sb4));
        return null;
    }
}
