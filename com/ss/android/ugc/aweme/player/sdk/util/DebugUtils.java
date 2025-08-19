package com.ss.android.ugc.aweme.player.sdk.util;

import android.os.SystemClock;
import com.ss.android.ugc.aweme.player.sdk.PlayerLog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class DebugUtils {
    public static final DebugUtils INSTANCE = new DebugUtils();

    @JvmStatic
    public static final long time() {
        return SystemClock.elapsedRealtimeNanos();
    }

    public final <T> T exec(String tag, String msg, Function0<? extends T> block) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(block, "block");
        if (PlayerLog.LIZ) {
            time();
            T tInvoke = block.invoke();
            time();
            return tInvoke;
        }
        return block.invoke();
    }
}
