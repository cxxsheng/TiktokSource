package com.bytedance.im.core.ext;

import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class SafeRunnable extends SafeTask<Runnable> implements Runnable {
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a == getUid()) {
            g3();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[SafeTask] ignore Runnable ");
        g3();
        sb.append((Object) null);
        logi(StringBuilderCache.release(sb));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SafeRunnable(long j, IMSdkContext imSdkContext) {
        super(j, imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }
}
