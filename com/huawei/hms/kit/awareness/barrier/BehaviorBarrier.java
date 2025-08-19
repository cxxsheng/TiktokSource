package com.huawei.hms.kit.awareness.barrier;

import com.huawei.hms.kit.awareness.barrier.internal.a.b.a;
import com.huawei.hms.kit.awareness.barrier.internal.d.c;

/* loaded from: classes43.dex */
public final class BehaviorBarrier {
    public static AwarenessBarrier beginning(int... iArr) {
        if (c.a(iArr)) {
            return a.a(2, iArr);
        }
        throw new IllegalArgumentException();
    }

    public static AwarenessBarrier ending(int... iArr) {
        if (c.a(iArr)) {
            return a.a(3, iArr);
        }
        throw new IllegalArgumentException();
    }

    public static AwarenessBarrier keeping(int... iArr) {
        if (c.a(iArr)) {
            return a.a(4, iArr);
        }
        throw new IllegalArgumentException();
    }
}
