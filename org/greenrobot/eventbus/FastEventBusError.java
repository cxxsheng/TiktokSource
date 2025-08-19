package org.greenrobot.eventbus;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes19.dex */
public class FastEventBusError {
    public static void callError(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FastEventBus call error, methodCode = ");
        sb.append(i);
        throw new EventBusException(StringBuilderCache.release(sb));
    }
}
