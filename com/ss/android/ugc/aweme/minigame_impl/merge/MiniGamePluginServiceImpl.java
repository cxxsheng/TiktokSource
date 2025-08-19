package com.ss.android.ugc.aweme.minigame_impl.merge;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGamePluginService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class MiniGamePluginServiceImpl implements IMergeMiniGamePluginService {
    public static volatile MiniGamePluginServiceImpl LIZ;

    public static MiniGamePluginServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (MiniGamePluginServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new MiniGamePluginServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGamePluginService
    public final void onMiniGameLitePluginBeforeLoad() {
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGamePluginService
    public final void onMiniGamePluginBeforeLoad() {
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGamePluginService
    public final void loadSoDepend(String libName) {
        Intrinsics.checkNotNullParameter(libName, "libName");
        if (Intrinsics.areEqual(libName, "effect")) {
            BdpLogger.i("MGLPluginServiceImpl", "load effect SoDepend");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("effect");
        }
    }
}
