package com.bytedance.bdlocation.traceroute;

/* loaded from: classes41.dex */
public class BDTraceRouterAgent {
    public static boolean mInit;

    public static boolean isInit() {
        return mInit;
    }

    public static void init(BDTraceRouterConfig bDTraceRouterConfig) {
        BDTraceRouterHelper.getInstance().setConfig(bDTraceRouterConfig);
        mInit = true;
    }
}
