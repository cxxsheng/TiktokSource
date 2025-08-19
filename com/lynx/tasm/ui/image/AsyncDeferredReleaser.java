package com.lynx.tasm.ui.image;

import com.facebook.drawee.components.DeferredReleaser;
import com.lynx.tasm.utils.UIThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes32.dex */
public class AsyncDeferredReleaser {
    public static AsyncDeferredReleaser sInstance;
    public final Runnable releaseRunnable = new Runnable() { // from class: com.lynx.tasm.ui.image.AsyncDeferredReleaser.1
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() {
            Iterator<DeferredReleaser.Releasable> it = AsyncDeferredReleaser.this.mPendingReleasable.iterator();
            while (it.hasNext()) {
                it.next().release();
            }
            AsyncDeferredReleaser.this.mPendingReleasable.clear();
        }
    };
    public final Set<DeferredReleaser.Releasable> mPendingReleasable = Collections.newSetFromMap(new ConcurrentHashMap());

    public static synchronized AsyncDeferredReleaser getInstance() {
        if (sInstance == null) {
            sInstance = new AsyncDeferredReleaser();
        }
        return sInstance;
    }

    public void cancelDeferredRelease(DeferredReleaser.Releasable releasable) {
        this.mPendingReleasable.remove(releasable);
    }

    public void scheduleDeferredRelease(DeferredReleaser.Releasable releasable) {
        if (this.mPendingReleasable.add(releasable) && this.mPendingReleasable.size() == 1) {
            UIThreadUtils.runOnUiThread(this.releaseRunnable);
        }
    }
}
