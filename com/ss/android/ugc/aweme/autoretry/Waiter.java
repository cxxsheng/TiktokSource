package com.ss.android.ugc.aweme.autoretry;

import X.C0TYH;
import X.C0TYK;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class Waiter {
    public final Function0<Boolean> LIZ;
    public volatile C0TYH LIZIZ;

    public final void LIZ(boolean z) {
        if (!this.LIZ.invoke().booleanValue() || z) {
            C0TYH c0tyh = this.LIZIZ;
            this.LIZIZ = null;
            if (c0tyh != null) {
                Lazy lazy = AutoRetryController.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("invoke action run isIgnoreLock:");
                sb.append(z);
                AutoRetryController.LJI(StringBuilderCache.release(sb));
                c0tyh.run();
            }
        }
    }

    public Waiter(List<? extends C0TYK> invokers, Function0<Boolean> isLock) {
        Intrinsics.checkNotNullParameter(invokers, "invokers");
        Intrinsics.checkNotNullParameter(isLock, "isLock");
        this.LIZ = isLock;
        Iterator<T> it = invokers.iterator();
        while (it.hasNext()) {
            ((C0TYK) it.next()).LIZ(new ALambdaS849S0100000_18(this, 7));
        }
    }
}
