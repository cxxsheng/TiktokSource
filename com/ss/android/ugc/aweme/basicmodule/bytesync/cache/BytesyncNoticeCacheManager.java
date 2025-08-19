package com.ss.android.ugc.aweme.basicmodule.bytesync.cache;

import X.C1005590cAM;
import X.InterfaceC1005820cAj;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.feed.struct.LifeNoticeStruct;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes17.dex */
public final class BytesyncNoticeCacheManager {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 181));
    public final HashMap<Integer, Map<String, C1005590cAM>> LIZIZ = new HashMap<>();

    public final synchronized void LIZ(int i, final InterfaceC1005820cAj listener) {
        final C1005590cAM c1005590cAM;
        Intrinsics.checkNotNullParameter(listener, "listener");
        Set<Integer> setKeySet = this.LIZIZ.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        for (Integer num : setKeySet) {
            if (num != null && i == num.intValue()) {
                Map<String, C1005590cAM> map = this.LIZIZ.get(num);
                if (map != null) {
                    c1005590cAM = (C1005590cAM) TypeIntrinsics.asMutableMap(map).remove(listener.getTag());
                } else {
                    c1005590cAM = null;
                }
                MainThreadExecutor.INSTANCE.execute(new Runnable() { // from class: X.0cAL
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1005590cAM c1005590cAM2 = c1005590cAM;
                        String rawData = null;
                        if (c1005590cAM2 != null && c1005590cAM2.LIZIZ() != null && c1005590cAM.LIZ() != null) {
                            InterfaceC1005820cAj interfaceC1005820cAj = listener;
                            if (interfaceC1005820cAj != null) {
                                LifeNoticeStruct lifeNoticeStructLIZ = c1005590cAM.LIZ();
                                if (lifeNoticeStructLIZ != null) {
                                    rawData = lifeNoticeStructLIZ.getRawData();
                                }
                                interfaceC1005820cAj.LIZ(rawData, c1005590cAM.LIZIZ(), c1005590cAM.LIZ());
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("consume notice listener: ");
                            sb.append(listener);
                            CrashlyticsWrapper.log("BytesyncNoticeCache", StringBuilderCache.release(sb));
                        }
                    }
                });
            }
        }
    }
}
