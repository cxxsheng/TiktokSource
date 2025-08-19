package com.ss.android.ugc.aweme.lancet;

import android.util.Log;
import com.bytedance.android.bytehook.ByteHook;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.PrintStream;
import me.ele.lancet.base.Origin;

/* loaded from: classes14.dex */
public class ByteHookLancet {
    public static synchronized int init(ByteHook.Config config) {
        PrintStream printStream = System.err;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ByteHookLancet init ");
        sb.append(Log.getStackTraceString(new Throwable()));
        printStream.println(StringBuilderCache.release(sb));
        if (config != null) {
            config.LIZLLL = true;
        }
        return ((Integer) Origin.call()).intValue();
    }
}
