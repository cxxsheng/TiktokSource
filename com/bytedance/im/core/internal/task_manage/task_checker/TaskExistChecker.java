package com.bytedance.im.core.internal.task_manage.task_checker;

import java.lang.Comparable;
import java.util.Set;
import java.util.concurrent.ConcurrentSkipListSet;

/* loaded from: classes37.dex */
public class TaskExistChecker<T extends Comparable<T>> {
    public final Set<T> LIZ = new ConcurrentSkipListSet();

    public final void LIZIZ() {
        ((ConcurrentSkipListSet) this.LIZ).clear();
    }

    public final boolean LIZ(T t2) {
        return ((ConcurrentSkipListSet) this.LIZ).add(t2);
    }

    public final boolean LIZJ(T t2) {
        return ((ConcurrentSkipListSet) this.LIZ).contains(t2);
    }

    public final boolean LIZLLL(T t2) {
        return ((ConcurrentSkipListSet) this.LIZ).remove(t2);
    }
}
