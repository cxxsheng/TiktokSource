package com.bytedance.common.ultra.danmaku.monitor;

import com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class Debug {
    public static final int $stable = 0;
    public static final Debug INSTANCE = new Debug();

    public final <T> void debug(Function0<? extends T> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (DanmakuGlobalConfig.Companion.getInstance().isDebugMode()) {
            block.invoke();
        }
    }
}
