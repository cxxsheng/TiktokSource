package com.lynx.animax.loader;

import X.InterfaceC2348971GqS;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes48.dex */
public class AnimaXLoaderCompletionHandler implements InterfaceC2348971GqS {
    public final long LIZ;
    public final AtomicBoolean LIZIZ = new AtomicBoolean(false);

    public native void nativeOnComplete(long j, AnimaXLoaderResponseNativeAdapter animaXLoaderResponseNativeAdapter);

    public static AnimaXLoaderCompletionHandler createCompletionHandler(long j) {
        return new AnimaXLoaderCompletionHandler(j);
    }

    public AnimaXLoaderCompletionHandler(long j) {
        this.LIZ = j;
    }

    public final void LIZ(AnimaXLoaderResponse<?> animaXLoaderResponse) {
        if (!this.LIZIZ.getAndSet(true)) {
            nativeOnComplete(this.LIZ, new AnimaXLoaderResponseNativeAdapter(animaXLoaderResponse));
        }
    }
}
