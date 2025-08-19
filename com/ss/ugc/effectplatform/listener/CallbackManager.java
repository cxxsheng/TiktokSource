package com.ss.ugc.effectplatform.listener;

import X.C2316701FfV;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class CallbackManager {
    public final C2316701FfV<String, IEffectPlatformBaseListener<?>> LIZ = new C2316701FfV<>(true);

    public final void destroy() {
        this.LIZ.clear();
    }

    public final void LIZJ(String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        this.LIZ.remove(taskId);
    }

    public final <T> IEffectPlatformBaseListener<T> LIZ(String taskId) {
        IEffectPlatformBaseListener<T> iEffectPlatformBaseListener;
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Object obj = this.LIZ.get(taskId);
        if (!(obj instanceof IEffectPlatformBaseListener) || (iEffectPlatformBaseListener = (IEffectPlatformBaseListener) obj) == null) {
            return null;
        }
        return iEffectPlatformBaseListener;
    }

    public final <T> void LIZIZ(String taskId, IEffectPlatformBaseListener<T> listener) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.put(taskId, listener);
    }
}
