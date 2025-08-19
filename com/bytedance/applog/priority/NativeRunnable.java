package com.bytedance.applog.priority;

import X.C21668519kO;
import X.InterfaceC21668419kN;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public class NativeRunnable implements Runnable {
    public static final List<String> loggerTags = Collections.singletonList("PriorityNativeRunnable");
    public CallbackRunnable _d_p;
    public final long nativeTaskPtr;

    public native void nativeRun(long j);

    @Override // java.lang.Runnable
    public void run() {
        InterfaceC21668419kN interfaceC21668419kNLJIJJ = C21668519kO.LJIJJ();
        List<String> list = loggerTags;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("run with native ptr: ");
        sb.append(this.nativeTaskPtr);
        interfaceC21668419kNLJIJJ.LJIIIZ(list, StringBuilderCache.release(sb), new Object[0]);
        nativeRun(this.nativeTaskPtr);
    }

    public NativeRunnable(long j) {
        this.nativeTaskPtr = j;
    }
}
