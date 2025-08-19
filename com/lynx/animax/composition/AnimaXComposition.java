package com.lynx.animax.composition;

import X.C2353731Gy8;
import com.lynx.animax.composition.AnimaXComposition;
import com.lynx.animax.util.AnimaXLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes48.dex */
public class AnimaXComposition {
    public final long LIZ;

    public static native void nativeDestroy(long j);

    private native long nativeGetEndFrame(long j);

    private native long nativeGetStartFrame(long j);

    public static AnimaXComposition create(long j) {
        return new AnimaXComposition(j);
    }

    public AnimaXComposition(final long j) {
        this.LIZ = j;
        new C2353731Gy8(this, new Runnable(j) { // from class: X.1Gqm
            public CallbackRunnable _d_p;
            public long a;

            @Override // java.lang.Runnable
            public final void run() {
                AnimaXLog.LIZIZ("AnimaXComposition", "nativeDestroy AnimaXComposition on CleanupReference.");
                long j2 = this.a;
                if (j2 != 0) {
                    AnimaXComposition.nativeDestroy(j2);
                    this.a = 0L;
                }
            }

            {
                this.a = j;
            }
        }, true);
    }
}
