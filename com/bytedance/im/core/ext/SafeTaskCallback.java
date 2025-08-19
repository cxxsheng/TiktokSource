package com.bytedance.im.core.ext;

import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class SafeTaskCallback<T> extends SafeTask<ITaskCallback<T>> implements ITaskCallback<T> {
    @Override // com.bytedance.im.core.internal.task.ITaskCallback
    public final void LLIIJI(T t2) {
        if (this.a == getUid()) {
            g3();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[SafeTask] ignore ITaskCallback ");
        g3();
        sb.append((Object) null);
        logi(StringBuilderCache.release(sb));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SafeTaskCallback(long j, IMSdkContext imSdkContext) {
        super(j, imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }
}
