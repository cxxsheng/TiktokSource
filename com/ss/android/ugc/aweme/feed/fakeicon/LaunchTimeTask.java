package com.ss.android.ugc.aweme.feed.fakeicon;

import java.util.concurrent.ScheduledFuture;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;

/* loaded from: classes3.dex */
public final class LaunchTimeTask {
    public ScheduledFuture<?> LIZ;
    public long LIZIZ;
    public volatile boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(210));

    public final synchronized void LIZ() {
        if (this.LIZLLL && !this.LJ) {
            this.LJ = true;
            ScheduledFuture<?> scheduledFuture = this.LIZ;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(true);
            }
            this.LIZ = null;
        }
    }
}
