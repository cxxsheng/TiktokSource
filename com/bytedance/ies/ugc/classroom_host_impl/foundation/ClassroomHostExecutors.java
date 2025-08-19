package com.bytedance.ies.ugc.classroom_host_impl.foundation;

import com.bytedance.classroom.hostapi.foundation.IHostExecutors;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolOptions;
import com.ss.android.ugc.aweme.thread.ThreadPoolType;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ClassroomHostExecutors implements IHostExecutors {
    @Override // com.bytedance.classroom.hostapi.foundation.base.IBaseHostExecutors
    public ExecutorService cpuExecutors() {
        ExecutorService defaultExecutor = ThreadPoolHelper.getDefaultExecutor();
        Intrinsics.checkNotNullExpressionValue(defaultExecutor, "getDefaultExecutor(...)");
        return defaultExecutor;
    }

    @Override // com.bytedance.classroom.hostapi.foundation.base.IBaseHostExecutors
    public ExecutorService ioExecutors() {
        ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
        Intrinsics.checkNotNullExpressionValue(iOExecutor, "getIOExecutor(...)");
        return iOExecutor;
    }

    @Override // com.bytedance.classroom.hostapi.foundation.base.IBaseHostExecutors
    public ExecutorService singleThreadExecutors() {
        ExecutorService executorServiceCreateExecutor = ThreadPoolHelper.createExecutor(ThreadPoolOptions.newBuilder(ThreadPoolType.SERIAL).build());
        Intrinsics.checkNotNullExpressionValue(executorServiceCreateExecutor, "createExecutor(...)");
        return executorServiceCreateExecutor;
    }
}
