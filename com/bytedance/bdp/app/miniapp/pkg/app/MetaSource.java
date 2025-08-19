package com.bytedance.bdp.app.miniapp.pkg.app;

import com.bytedance.bdp.appbase.meta.impl.meta.RequestResultInfo;

/* loaded from: classes4.dex */
public abstract class MetaSource {
    public final int LIZ;

    public static final class Local extends MetaSource {
        public static final Local INSTANCE = new Local();

        public Local() {
            super(RequestResultInfo.GET_FROM_CACHE);
        }
    }

    public static final class Net extends MetaSource {
        public static final Net INSTANCE = new Net();

        public Net() {
            super(RequestResultInfo.GET_FROM_NET);
        }
    }

    public MetaSource(int i) {
        this.LIZ = i;
    }
}
