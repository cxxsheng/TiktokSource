package com.bytedance.common.ultra.danmaku.monitor;

import com.bytedance.common.ultra.danmaku.core.IDanmakuPlayer;
import com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class GlobalMonitor {
    public static IDanmakuPlayer currentPlayer;
    public static final GlobalMonitor INSTANCE = new GlobalMonitor();
    public static final int $stable = 8;

    public final void onStart(IDanmakuPlayer player) {
        Intrinsics.checkNotNullParameter(player, "player");
        currentPlayer = player;
    }

    public final void danmakuBlank(long j) {
        DanmakuGlobalConfig.Companion.getInstance().getScreenDanmakuBlankCallback().invoke(Long.valueOf(j));
    }

    public final void onStop(IDanmakuPlayer player) {
        Intrinsics.checkNotNullParameter(player, "player");
        if (Intrinsics.areEqual(player, currentPlayer)) {
            currentPlayer = null;
            DanmakuGlobalConfig.Companion companion = DanmakuGlobalConfig.Companion;
            companion.getInstance().getScreenDanmakusCountCallback().invoke(0);
            companion.getInstance().getScreenDanmakuBlankCallback().invoke(9223372036854775805L);
        }
    }

    public final void showCount(IDanmakuPlayer player, int i) {
        Intrinsics.checkNotNullParameter(player, "player");
        if (Intrinsics.areEqual(currentPlayer, player)) {
            DanmakuGlobalConfig.Companion.getInstance().getScreenDanmakusCountCallback().invoke(Integer.valueOf(i));
        }
    }

    public final void onPause(IDanmakuPlayer player, boolean z) {
        Intrinsics.checkNotNullParameter(player, "player");
        if (Intrinsics.areEqual(currentPlayer, player) && !z) {
            DanmakuGlobalConfig.Companion companion = DanmakuGlobalConfig.Companion;
            companion.getInstance().getScreenDanmakusCountCallback().invoke(0);
            companion.getInstance().getScreenDanmakuBlankCallback().invoke(9223372036854775805L);
        }
    }
}
