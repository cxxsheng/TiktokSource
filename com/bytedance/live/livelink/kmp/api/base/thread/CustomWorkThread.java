package com.bytedance.live.livelink.kmp.api.base.thread;

import android.os.Handler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class CustomWorkThread {
    public final PthreadHandlerThreadV2 LIZ;
    public final Lazy LIZIZ;

    public CustomWorkThread(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = new PthreadHandlerThreadV2(name);
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));
    }

    public final boolean LIZ(final Function0<Unit> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        return ((Handler) this.LIZIZ.getValue()).post(new Runnable(task) { // from class: X.0P3L
            public CallbackRunnable _d_p;
            public final /* synthetic */ Function0 a;

            {
                Intrinsics.checkNotNullParameter(task, "function");
                this.a = task;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.a.invoke();
            }
        });
    }
}
