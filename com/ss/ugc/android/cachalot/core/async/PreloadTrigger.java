package com.ss.ugc.android.cachalot.core.async;

import com.ss.ugc.android.cachalot.api.Trigger;
import java.util.Queue;

/* loaded from: classes20.dex */
public interface PreloadTrigger {
    void onTrigger(Trigger trigger, Queue<Integer> queue, boolean z);

    public static final class DefaultImpls {
        public static /* synthetic */ void onTrigger$default(PreloadTrigger preloadTrigger, Trigger trigger, Queue queue, boolean z, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    z = true;
                }
                preloadTrigger.onTrigger(trigger, queue, z);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onTrigger");
        }
    }
}
