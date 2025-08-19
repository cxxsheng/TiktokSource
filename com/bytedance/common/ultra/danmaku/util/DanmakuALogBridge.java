package com.bytedance.common.ultra.danmaku.util;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class DanmakuALogBridge implements IDanmakuALog {
    public static final int $stable = 8;
    public final int level;
    public final IDanmakuALogRealProvider realProvider;

    public DanmakuALogBridge(IDanmakuALogRealProvider realProvider, int i) {
        Intrinsics.checkNotNullParameter(realProvider, "realProvider");
        this.realProvider = realProvider;
        this.level = i;
    }

    @Override // com.bytedance.common.ultra.danmaku.util.IDanmakuALog
    public void log(String tag, String msg, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.realProvider.log(this.level, tag, msg, th);
    }
}
