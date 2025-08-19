package com.tt.miniapp.container;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.helper.BdpAppHelper;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class RouteIdCreator {
    public static final RouteIdCreator INSTANCE = new RouteIdCreator();

    @JvmStatic
    public static final String createRouteId() {
        String strCreateRouteId = BdpAppHelper.createRouteId();
        Intrinsics.checkNotNullExpressionValue(strCreateRouteId, "createRouteId()");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#createRouteId routeId=");
        sb.append(strCreateRouteId);
        BdpLogger.i("RouteIdCreator", StringBuilderCache.release(sb));
        return strCreateRouteId;
    }
}
