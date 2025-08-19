package com.ss.android.ugc.aweme.minigame_impl.merge.abtest.experiment;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.memoryx.StringBuilderCache;

@ABKey("unity_game_preload")
/* loaded from: classes.dex */
public final class BdpUnityGamePreloadAb {
    public static final BdpUnityGamePreloadAb INSTANCE = new BdpUnityGamePreloadAb();

    public final boolean isUnityGamePackagePreload() {
        int intValue = ABManager.getInstance().getIntValue(true, "unity_game_preload", 31744, -1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preload: ");
        sb.append(intValue);
        sb.append(' ');
        BdpLogger.i("BdpUnityGamePreloadAb", StringBuilderCache.release(sb));
        if (intValue == 1) {
            return true;
        }
        return false;
    }
}
