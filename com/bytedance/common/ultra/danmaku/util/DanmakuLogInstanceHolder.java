package com.bytedance.common.ultra.danmaku.util;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class DanmakuLogInstanceHolder {
    public static IDanmakuALog debugALog;
    public static IDanmakuALog errorALog;
    public static IDanmakuALog infoALog;
    public static IDanmakuALogRealProvider realProvider;
    public static IDanmakuALog verboseALog;
    public static IDanmakuALog warnALog;
    public static final DanmakuLogInstanceHolder INSTANCE = new DanmakuLogInstanceHolder();
    public static int level = 3;
    public static final int $stable = 8;

    public final IDanmakuALog getDebugALog() {
        return debugALog;
    }

    public final IDanmakuALog getErrorALog() {
        return errorALog;
    }

    public final IDanmakuALog getInfoALog() {
        return infoALog;
    }

    public final int getLevel() {
        return level;
    }

    public final IDanmakuALogRealProvider getRealProvider() {
        return realProvider;
    }

    public final IDanmakuALog getVerboseALog() {
        return verboseALog;
    }

    public final IDanmakuALog getWarnALog() {
        return warnALog;
    }

    public final void setDebugALog(IDanmakuALog iDanmakuALog) {
        debugALog = iDanmakuALog;
    }

    public final void setErrorALog(IDanmakuALog iDanmakuALog) {
        errorALog = iDanmakuALog;
    }

    public final void setInfoALog(IDanmakuALog iDanmakuALog) {
        infoALog = iDanmakuALog;
    }

    public final void setLevel(int i) {
        level = i;
    }

    public final void setRealProvider(IDanmakuALogRealProvider iDanmakuALogRealProvider) {
        realProvider = iDanmakuALogRealProvider;
    }

    public final void setVerboseALog(IDanmakuALog iDanmakuALog) {
        verboseALog = iDanmakuALog;
    }

    public final void setWarnALog(IDanmakuALog iDanmakuALog) {
        warnALog = iDanmakuALog;
    }

    public final void init(IDanmakuALogRealProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        if (Intrinsics.areEqual(realProvider, provider)) {
            return;
        }
        realProvider = provider;
        verboseALog = new DanmakuALogBridge(provider, 2);
        debugALog = new DanmakuALogBridge(provider, 3);
        infoALog = new DanmakuALogBridge(provider, 4);
        warnALog = new DanmakuALogBridge(provider, 5);
        errorALog = new DanmakuALogBridge(provider, 6);
    }
}
