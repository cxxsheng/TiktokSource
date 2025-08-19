package com.ss.bytertc.engine.video;

/* loaded from: classes49.dex */
public class EffectResourceFinderAdapter {
    public static IRtcResourceFinder sFinder;

    public static void ReleaseNativeResourceFinder(long j) {
        sFinder.release(j);
    }

    public static long CreateNativeResourceFinder(long j) {
        IRtcResourceFinder iRtcResourceFinder;
        if (j == 0 || (iRtcResourceFinder = sFinder) == null) {
            return 0L;
        }
        return iRtcResourceFinder.createNativeResourceFinder(j);
    }
}
