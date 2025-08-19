package com.tt.miniapp.stoploss;

import com.bytedance.bdp.app.miniapp.cloudsync.MiniAppCloudSync;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class CommonConfigRepository {
    public static final CommonConfigRepository INSTANCE = new CommonConfigRepository();

    public final JSONObject fetch(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        JSONObject mpConfig = MiniAppCloudSync.getMpConfig(appId);
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(appId);
            sb.append(" queue config: ");
            sb.append(mpConfig);
            BdpLogger.d("StopLossService", StringBuilderCache.release(sb));
        }
        return mpConfig;
    }
}
