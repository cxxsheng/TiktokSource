package com.bytedance.locallife.pdp.container.view.lynx;

import X.C20825816Ur;

/* loaded from: classes38.dex */
public interface LynxLoadDispatcher {

    public enum LoadType {
        CACHE,
        NORMAL
    }

    void LIZ(C20825816Ur c20825816Ur);

    void release();

    void reset();
}
