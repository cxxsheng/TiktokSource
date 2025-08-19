package com.ss.android.ugc.aweme.miniapp_impl.abtest.experiment;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.memoryx.StringBuilderCache;

@ABKey("bdp_unity_game_use_engine_first_frame")
/* loaded from: classes.dex */
public final class BdpUnityGameFirstFrameConfig {
    public static final BdpUnityGameFirstFrameConfig INSTANCE = new BdpUnityGameFirstFrameConfig();

    public final boolean useEngineFirstFrameCallback() {
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "bdp_unity_game_use_engine_first_frame", 31744, false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AB ret = ");
        sb.append(booleanValue);
        BdpLogger.i("BdpUnityGameFirstFrameConfig", StringBuilderCache.release(sb));
        return booleanValue;
    }
}
