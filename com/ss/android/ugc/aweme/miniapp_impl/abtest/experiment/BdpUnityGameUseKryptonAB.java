package com.ss.android.ugc.aweme.miniapp_impl.abtest.experiment;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.memoryx.StringBuilderCache;

@ABKey("bdp_unity_game_use_krypton")
/* loaded from: classes.dex */
public final class BdpUnityGameUseKryptonAB {
    public static final BdpUnityGameUseKryptonAB INSTANCE = new BdpUnityGameUseKryptonAB();

    public final boolean useKryptonInUnityGame() {
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "bdp_unity_game_use_krypton", 31744, false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AB ret = ");
        sb.append(booleanValue);
        BdpLogger.i("BdpUnityGameUseKryptonAB", StringBuilderCache.release(sb));
        return booleanValue;
    }
}
