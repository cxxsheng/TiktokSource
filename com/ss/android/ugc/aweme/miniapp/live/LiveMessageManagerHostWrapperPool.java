package com.ss.android.ugc.aweme.miniapp.live;

import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.miniapp.live.MiniAppLiveMessageManagerHostWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledFuture;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class LiveMessageManagerHostWrapperPool {
    public static final Companion LIZJ = new Companion(0);
    public final ConcurrentHashMap<Long, MiniAppLiveMessageManagerHostWrapper> LIZ = new ConcurrentHashMap<>();
    public ScheduledFuture<?> LIZIZ;

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    public final void LIZ(long j) {
        final MiniAppLiveMessageManagerHostWrapper miniAppLiveMessageManagerHostWrapperRemove = this.LIZ.remove(Long.valueOf(j));
        if (miniAppLiveMessageManagerHostWrapperRemove != null) {
            MiniAppLiveMessageManagerHostWrapper.Companion companion = MiniAppLiveMessageManagerHostWrapper.LJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Host release live message manager: targetPid=");
            sb.append(miniAppLiveMessageManagerHostWrapperRemove.LIZJ);
            String msg = StringBuilderCache.release(sb);
            companion.getClass();
            Intrinsics.checkNotNullParameter(msg, "msg");
            ((LinkedHashMap) miniAppLiveMessageManagerHostWrapperRemove.LIZLLL).clear();
            ExtensionsKt.runOnUiThread(new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp.live.MiniAppLiveMessageManagerHostWrapper$release$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    miniAppLiveMessageManagerHostWrapperRemove.LIZ.release();
                }
            });
        }
        if (this.LIZ.isEmpty() && this.LIZIZ != null) {
            LIZJ.getClass();
            ScheduledFuture<?> scheduledFuture = this.LIZIZ;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(true);
            }
            this.LIZIZ = null;
        }
    }
}
