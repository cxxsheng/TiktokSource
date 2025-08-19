package com.ss.android.ugc.aweme.service;

import X.RunnableC1268940j17;
import android.content.res.Resources;
import android.os.Message;
import com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader;
import com.ss.android.ugc.aweme.legoImp.service.BootMessageScheduler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class PlayMessageSchedulerImpl implements PlayMessageScheduler {
    public static volatile PlayMessageSchedulerImpl LIZJ;
    public int LIZIZ = -1;

    public static PlayMessageSchedulerImpl LJFF() {
        if (LIZJ == null) {
            synchronized (PlayMessageSchedulerImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new PlayMessageSchedulerImpl();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.service.PlayMessageScheduler
    public final void LIZJ() {
        this.LIZIZ = 0;
    }

    @Override // com.ss.android.ugc.aweme.service.PlayMessageScheduler
    public final void LIZIZ() {
        if (this.LIZIZ == 0) {
            this.LIZIZ = -1;
        }
    }

    @Override // com.ss.android.ugc.aweme.service.PlayMessageScheduler
    public final boolean isPrepared() {
        if (this.LIZIZ == 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.service.PlayMessageScheduler
    public final boolean LIZ(String str) {
        if (str == null) {
            return false;
        }
        FeedCacheLoader.LIZ.getClass();
        if (!Intrinsics.areEqual(str, FeedCacheLoader.LJFF()) || this.LIZIZ != 2) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.service.PlayMessageScheduler
    public final boolean LIZLLL(String str) {
        if (str == null) {
            return false;
        }
        FeedCacheLoader.LIZ.getClass();
        if (!Intrinsics.areEqual(str, FeedCacheLoader.LJFF()) || this.LIZIZ != 3) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.service.PlayMessageScheduler
    public final void LJ(RunnableC1268940j17 runnable) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (this.LIZIZ != 0) {
            runnable.run();
            return;
        }
        try {
            this.LIZIZ = 2;
            Message messageLIZIZ = BootMessageScheduler.LIZIZ();
            if (messageLIZIZ != null && messageLIZIZ.getTarget() != null) {
                messageLIZIZ.getTarget().dispatchMessage(messageLIZIZ);
                this.LIZIZ = 3;
            } else {
                this.LIZIZ = -1;
            }
            runnable.run();
        } finally {
            this.LIZIZ = -1;
        }
    }
}
