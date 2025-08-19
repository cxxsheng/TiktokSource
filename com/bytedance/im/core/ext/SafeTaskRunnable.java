package com.bytedance.im.core.ext;

import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class SafeTaskRunnable<T> extends SafeTask<ITaskRunnable<T>> implements ITaskRunnable<T> {
    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
    public final T LJLJLLL() {
        boolean z;
        if (this.a == getUid()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            g3();
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[SafeTask] ignore ITaskRunnable ");
        g3();
        sb.append((Object) null);
        logi(StringBuilderCache.release(sb));
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SafeTaskRunnable(long j, IMSdkContext imSdkContext) {
        super(j, imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }
}
