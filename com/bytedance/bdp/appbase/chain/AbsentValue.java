package com.bytedance.bdp.appbase.chain;

import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.base.bdptask.TracePoint;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public class AbsentValue<V> {
    public AbsentValue<V>.Value<V> LIZIZ;
    public Throwable LIZJ;
    public TracePoint LJFF;
    public final Object LIZ = new Object();
    public final LinkedList<PuppetValue<V>> LIZLLL = new LinkedList<>();
    public final AtomicBoolean LJ = new AtomicBoolean(false);

    public final class Value<T> {
        public final T LIZ;

        public final T getV() {
            return this.LIZ;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Value(Object obj) {
            this.LIZ = obj;
        }
    }

    public final Throwable getError() {
        return this.LIZJ;
    }

    public final AbsentValue<V>.Value<V> getValue() {
        return this.LIZIZ;
    }

    public final void setError(Throwable err) {
        Intrinsics.checkNotNullParameter(err, "err");
        synchronized (this.LIZ) {
            if (this.LIZJ != null) {
                return;
            }
            this.LIZJ = err;
            Iterator<PuppetValue<V>> it = this.LIZLLL.iterator();
            while (it.hasNext()) {
                it.next().error(err);
            }
        }
    }

    public final V setValueIfAbsent(V v) {
        synchronized (this.LIZ) {
            AbsentValue<V>.Value<V> value = this.LIZIZ;
            if (value != null) {
                return value.getV();
            }
            this.LIZIZ = new Value<>(v);
            Iterator<PuppetValue<V>> it = this.LIZLLL.iterator();
            while (it.hasNext()) {
                it.next().resume(v);
            }
            return v;
        }
    }

    public final Value LIZ(Function1 puppetCreator, boolean z) {
        Intrinsics.checkNotNullParameter(puppetCreator, "puppetCreator");
        synchronized (this.LIZ) {
            Throwable error = getError();
            if (error == null) {
                AbsentValue<V>.Value<V> value = getValue();
                if (value != null) {
                    return value;
                }
                if (!z && this.LJ.compareAndSet(false, true)) {
                    if (BdpTrace.ENABLE) {
                        TracePoint tracePoint = new TracePoint("CN Absent IN", "", 2);
                        this.LJFF = tracePoint;
                        BdpTrace.appendTrace(tracePoint);
                    }
                    return null;
                }
                this.LIZLLL.add((PuppetValue) puppetCreator.invoke(this.LJFF));
                return null;
            }
            throw error;
        }
    }
}
