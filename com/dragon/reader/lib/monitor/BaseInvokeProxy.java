package com.dragon.reader.lib.monitor;

import com.dragon.reader.lib.monitor.TimeAccumulator;
import kotlin.jvm.functions.Function0;

/* loaded from: classes43.dex */
public class BaseInvokeProxy<T> {
    public boolean LIZ;
    public final TimeAccumulator.KEY LIZIZ;
    public final TimeAccumulator LIZJ;
    public final T target;

    public final T getTarget() {
        return this.target;
    }

    public final <T> T LIZ(Function0<? extends T> function0) {
        if (this.LIZ) {
            return function0.invoke();
        }
        this.LIZJ.getClass();
        long jNanoTime = System.nanoTime();
        this.LIZ = true;
        T tInvoke = function0.invoke();
        this.LIZ = false;
        this.LIZJ.LIZ(this.LIZIZ, jNanoTime);
        return tInvoke;
    }

    public BaseInvokeProxy(T t2, TimeAccumulator.KEY key, TimeAccumulator timeAccumulator) {
        this.target = t2;
        this.LIZIZ = key;
        this.LIZJ = timeAccumulator;
    }
}
