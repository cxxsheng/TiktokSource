package com.bytedance.bdp.appbase.network.request;

import X.C1C44;
import android.content.Context;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS211S1100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class BdpRequestModule {
    public static final ConcurrentHashMap<Integer, C1C44> LIZ = new ConcurrentHashMap<>();

    public static void LIZ(Context context, String cacheId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cacheId, "cacheId");
        if (cacheId.length() == 0) {
            return;
        }
        BdpPool.runOnAsyncIfMain(new ALambdaS211S1100000_35(context, cacheId, 8));
    }
}
