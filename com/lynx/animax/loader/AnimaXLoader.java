package com.lynx.animax.loader;

import X.InterfaceC2349091Gqe;

/* loaded from: classes48.dex */
public class AnimaXLoader {
    public final InterfaceC2349091Gqe LIZ;

    public AnimaXLoader(InterfaceC2349091Gqe interfaceC2349091Gqe) {
        this.LIZ = interfaceC2349091Gqe;
    }

    public static AnimaXLoader create(InterfaceC2349091Gqe interfaceC2349091Gqe) {
        return new AnimaXLoader(interfaceC2349091Gqe);
    }

    public void load(AnimaXLoaderRequest animaXLoaderRequest, AnimaXLoaderCompletionHandler animaXLoaderCompletionHandler) {
        this.LIZ.LIZ(animaXLoaderRequest, animaXLoaderCompletionHandler);
    }
}
