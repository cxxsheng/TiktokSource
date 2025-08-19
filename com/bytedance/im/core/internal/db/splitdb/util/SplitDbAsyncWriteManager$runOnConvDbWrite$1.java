package com.bytedance.im.core.internal.db.splitdb.util;

import com.bytedance.im.core.internal.task.ITaskRunnable;
import kotlin.Unit;

/* loaded from: classes6.dex */
public final class SplitDbAsyncWriteManager$runOnConvDbWrite$1<T> implements ITaskRunnable {
    public final /* synthetic */ Runnable a;

    public SplitDbAsyncWriteManager$runOnConvDbWrite$1(Runnable runnable) {
        this.a = runnable;
    }

    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
    public final Object LJLJLLL() {
        this.a.run();
        return Unit.INSTANCE;
    }
}
