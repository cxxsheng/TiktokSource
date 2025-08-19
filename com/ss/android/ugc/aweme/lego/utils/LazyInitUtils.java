package com.ss.android.ugc.aweme.lego.utils;

import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes21.dex */
public class LazyInitUtils {
    public static void initValueSafe(AtomicInteger atomicInteger, Runnable runnable) {
        while (atomicInteger.get() < 2) {
            if (atomicInteger.compareAndSet(0, 1)) {
                runnable.run();
                atomicInteger.compareAndSet(1, 2);
                return;
            } else if (atomicInteger.get() > 1) {
                return;
            }
        }
    }
}
