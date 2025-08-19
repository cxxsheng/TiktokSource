package com.bytedance.android.xrtc.host.threadpool;

import com.bytedance.android.xrsdk.api.host.threadpool.IXQThreadPool;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XQThreadPoolImp implements IXQThreadPool {
    public static volatile XQThreadPoolImp LIZ;

    public static XQThreadPoolImp LIZIZ() {
        if (LIZ == null) {
            synchronized (XQThreadPoolImp.class) {
                if (LIZ == null) {
                    LIZ = new XQThreadPoolImp();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.android.xrsdk.api.host.threadpool.IXQThreadPool
    public final ExecutorService LIZ() {
        ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
        Intrinsics.checkNotNullExpressionValue(iOExecutor, "getIOExecutor(...)");
        return iOExecutor;
    }

    @Override // com.bytedance.android.xrsdk.api.host.threadpool.IXQThreadPool
    public final ExecutorService getCPUExecutor() {
        ExecutorService defaultExecutor = ThreadPoolHelper.getDefaultExecutor();
        Intrinsics.checkNotNullExpressionValue(defaultExecutor, "getDefaultExecutor(...)");
        return defaultExecutor;
    }
}
