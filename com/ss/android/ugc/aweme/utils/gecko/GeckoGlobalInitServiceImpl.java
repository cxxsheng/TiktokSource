package com.ss.android.ugc.aweme.utils.gecko;

import com.bytedance.geckox.GeckoGlobalConfig;
import com.bytedance.geckox.IGeckoGlobalInit;
import com.ss.android.ugc.aweme.utils.GeckoUtils;

/* loaded from: classes26.dex */
public class GeckoGlobalInitServiceImpl implements IGeckoGlobalInit {
    public static volatile GeckoGlobalInitServiceImpl LIZ;

    public static GeckoGlobalInitServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (GeckoGlobalInitServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new GeckoGlobalInitServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.geckox.IGeckoGlobalInit
    public final GeckoGlobalConfig getGeckoGlobalConfig() {
        return GeckoUtils.getGlobalConfig();
    }
}
