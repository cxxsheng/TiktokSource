package com.bytedance.minigame.merge.app.minigame.live.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import java.util.HashSet;
import kotlin.collections.SetsKt__SetsKt;

/* loaded from: classes4.dex */
public final class IBdpLiveConst {
    public static final IBdpLiveConst INSTANCE = new IBdpLiveConst();
    public static final HashSet<Integer> CODE_LIVE_CR_FOR_AUTH = SetsKt__SetsKt.hashSetOf(4003025, 4003033, 20054);

    public final HashSet<Integer> getCODE_LIVE_CR_FOR_AUTH() {
        return CODE_LIVE_CR_FOR_AUTH;
    }

    public final String getLOCAL_SOCKET_PORT() {
        String packageName = HostAppInfoUtil.getHostApplication().getPackageName();
        String appId = HostAppInfoUtil.getHostInfo().getAppId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(packageName);
        sb.append("_bdp.app.live_");
        sb.append(appId);
        return StringBuilderCache.release(sb);
    }
}
