package com.ss.android.ugc.bytex.pthread.base.convergence.dredge;

import android.os.Handler;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes21.dex */
public final class DredgeHandler implements IDredgeHandler {
    public static final Companion Companion = new Companion();
    public final IDredgeAbility mDredgeAbility;
    public final Handler mHandler;
    public volatile DredgeWorker mDredgeWorker = new DredgeWorker();
    public final AtomicInteger mDredgeState = new AtomicInteger();

    public static final class Companion {
    }

    public final class DredgeWorker implements Runnable {
        public DredgeWorker() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0030, code lost:
        
            if (r4.this$0.mDredgeAbility.dredge() != false) goto L6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0033, code lost:
        
            r4.this$0.mDredgeState.set(0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x003a, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x0016, code lost:
        
            if (r4.this$0.mDredgeAbility.prepare() != false) goto L6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:6:0x0018, code lost:
        
            com.ss.android.ugc.bytex.pthread.base.convergence.dredge.DredgeHandler.postDredgeWork$default(r4.this$0, false, 1, null);
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x001d, code lost:
        
            return;
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                r4 = this;
                com.ss.android.ugc.bytex.pthread.base.convergence.dredge.DredgeHandler r0 = com.ss.android.ugc.bytex.pthread.base.convergence.dredge.DredgeHandler.this
                java.util.concurrent.atomic.AtomicInteger r1 = r0.mDredgeState
                r0 = 2
                r3 = 1
                boolean r0 = r1.compareAndSet(r0, r3)
                r2 = 0
                r1 = 0
                if (r0 == 0) goto L1e
                com.ss.android.ugc.bytex.pthread.base.convergence.dredge.DredgeHandler r0 = com.ss.android.ugc.bytex.pthread.base.convergence.dredge.DredgeHandler.this
                com.ss.android.ugc.bytex.pthread.base.convergence.dredge.IDredgeAbility r0 = r0.mDredgeAbility
                boolean r0 = r0.prepare()
                if (r0 == 0) goto L33
            L18:
                com.ss.android.ugc.bytex.pthread.base.convergence.dredge.DredgeHandler r0 = com.ss.android.ugc.bytex.pthread.base.convergence.dredge.DredgeHandler.this
                com.ss.android.ugc.bytex.pthread.base.convergence.dredge.DredgeHandler.postDredgeWork$default(r0, r1, r3, r2)
                return
            L1e:
                com.ss.android.ugc.bytex.pthread.base.convergence.dredge.DredgeHandler r0 = com.ss.android.ugc.bytex.pthread.base.convergence.dredge.DredgeHandler.this
                java.util.concurrent.atomic.AtomicInteger r0 = r0.mDredgeState
                int r0 = r0.get()
                if (r0 != r3) goto L3b
                com.ss.android.ugc.bytex.pthread.base.convergence.dredge.DredgeHandler r0 = com.ss.android.ugc.bytex.pthread.base.convergence.dredge.DredgeHandler.this
                com.ss.android.ugc.bytex.pthread.base.convergence.dredge.IDredgeAbility r0 = r0.mDredgeAbility
                boolean r0 = r0.dredge()
                if (r0 == 0) goto L33
                goto L18
            L33:
                com.ss.android.ugc.bytex.pthread.base.convergence.dredge.DredgeHandler r0 = com.ss.android.ugc.bytex.pthread.base.convergence.dredge.DredgeHandler.this
                java.util.concurrent.atomic.AtomicInteger r0 = r0.mDredgeState
                r0.set(r1)
                return
            L3b:
                java.lang.RuntimeException r2 = new java.lang.RuntimeException
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "undesired state: "
                r1.append(r0)
                com.ss.android.ugc.bytex.pthread.base.convergence.dredge.DredgeHandler r0 = com.ss.android.ugc.bytex.pthread.base.convergence.dredge.DredgeHandler.this
                java.util.concurrent.atomic.AtomicInteger r0 = r0.mDredgeState
                r1.append(r0)
                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                r2.<init>(r0)
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.bytex.pthread.base.convergence.dredge.DredgeHandler.DredgeWorker.run():void");
        }
    }

    public DredgeHandler(Handler handler, IDredgeAbility iDredgeAbility) {
        this.mHandler = handler;
        this.mDredgeAbility = iDredgeAbility;
    }

    private final void postDredgeWork(boolean z) {
        this.mHandler.postDelayed(this.mDredgeWorker, this.mDredgeAbility.interval(z));
    }

    public static /* synthetic */ void postDredgeWork$default(DredgeHandler dredgeHandler, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        dredgeHandler.postDredgeWork(z);
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.IAdaptiveController
    public void prepareBuffer(final int i) {
        this.mHandler.post(new Runnable() { // from class: com.ss.android.ugc.bytex.pthread.base.convergence.dredge.DredgeHandler.prepareBuffer.1
            @Override // java.lang.Runnable
            public final void run() {
                DredgeHandler.this.mDredgeAbility.prepareBuffer(i);
            }
        });
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.dredge.IDredgeHandler
    public void requestDredge() {
        if (this.mDredgeState.compareAndSet(0, 2)) {
            postDredgeWork(true);
        }
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.IAdaptiveController
    public void updateAdaptiveInterval(final long j) {
        this.mHandler.post(new Runnable() { // from class: com.ss.android.ugc.bytex.pthread.base.convergence.dredge.DredgeHandler.updateAdaptiveInterval.1
            @Override // java.lang.Runnable
            public final void run() {
                DredgeHandler.this.mDredgeAbility.updateAdaptiveInterval(j);
            }
        });
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.IAdaptiveController
    public void updateAdaptiveRange(final int i, final int i2) {
        this.mHandler.post(new Runnable() { // from class: com.ss.android.ugc.bytex.pthread.base.convergence.dredge.DredgeHandler.updateAdaptiveRange.1
            @Override // java.lang.Runnable
            public final void run() {
                DredgeHandler.this.mDredgeAbility.updateAdaptiveRange(i, i2);
            }
        });
    }
}
