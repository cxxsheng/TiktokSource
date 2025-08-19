package com.ss.android.ugc.aweme.feed.mask;

import X.C1390930mBs;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class VideoMaskConfigurator {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((VideoMaskConfigurator$config$2) new Function0<C1390930mBs>() { // from class: com.ss.android.ugc.aweme.feed.mask.VideoMaskConfigurator$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C1390930mBs invoke() {
            return new C1390930mBs(0.68f, 240.0f, 1.0f, 64.0f);
        }
    });

    public static void LIZ(final Aweme aweme, final String log) {
        Intrinsics.checkNotNullParameter(log, "log");
        final boolean z = true;
        LegoExecutor.INSTANCE.workExecutor(true).submit(new Runnable() { // from class: X.02NE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String aid = null;
                if (z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('[');
                    Aweme aweme2 = aweme;
                    if (aweme2 != null) {
                        aid = aweme2.getAid();
                    }
                    sb.append(aid);
                    sb.append("], ");
                    sb.append(log);
                    StringBuilderCache.release(sb);
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('[');
                Aweme aweme3 = aweme;
                if (aweme3 != null) {
                    aid = aweme3.getAid();
                }
                sb2.append(aid);
                sb2.append("], ");
                sb2.append(log);
                ALog.d("VideoMaskConfigurator", StringBuilderCache.release(sb2));
            }
        });
    }
}
