package com.ss.videoarch.strategy.log.strategyMonitor;

/* loaded from: classes3.dex */
public class BaseLogInfo {
    public static String REAL_SDK_APP_ID = "330361";
    public static volatile BaseLogInfo sInstance;
    public long mSDKStartCostTime = -1;

    public static BaseLogInfo inst() {
        if (sInstance == null) {
            synchronized (BaseLogInfo.class) {
                if (sInstance == null) {
                    sInstance = new BaseLogInfo();
                }
            }
        }
        return sInstance;
    }
}
