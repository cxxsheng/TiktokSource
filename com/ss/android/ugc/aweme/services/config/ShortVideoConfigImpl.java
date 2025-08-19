package com.ss.android.ugc.aweme.services.config;

import X.C2268221DjV;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class ShortVideoConfigImpl extends ShortVideoConfigBaseImpl {
    public static final Companion Companion = new Companion();
    public static ShortVideoConfigImpl sInstance;

    @JvmStatic
    public static final ShortVideoConfigImpl getInstance() {
        return Companion.getInstance();
    }

    @Override // com.ss.android.ugc.aweme.services.IShortVideoConfig
    public String cutsameFeatureBits() {
        return C2268221DjV.LIZ().LJLJJL().cutSameFeatureBits();
    }

    @Override // com.ss.android.ugc.aweme.services.IShortVideoConfig
    public String cutsameSdkVersion() {
        return C2268221DjV.LIZ().LJLJJL().LIZIZ();
    }

    public static final class Companion {
        @JvmStatic
        public final ShortVideoConfigImpl getInstance() {
            if (ShortVideoConfigImpl.sInstance == null) {
                synchronized (ShortVideoConfigBaseImpl.class) {
                    if (ShortVideoConfigImpl.sInstance == null) {
                        ShortVideoConfigImpl.sInstance = new ShortVideoConfigImpl();
                    }
                }
            }
            ShortVideoConfigImpl shortVideoConfigImpl = ShortVideoConfigImpl.sInstance;
            Intrinsics.checkNotNull(shortVideoConfigImpl);
            return shortVideoConfigImpl;
        }
    }
}
