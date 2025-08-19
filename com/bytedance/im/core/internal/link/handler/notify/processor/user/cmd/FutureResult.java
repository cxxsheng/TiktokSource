package com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes37.dex */
public final class FutureResult<T> {
    public final Object LIZ = new Object();
    public T LIZIZ;
    public Function1<? super T, Unit> LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(CmdResult cmdResult) {
        Function1<? super T, Unit> function1;
        synchronized (this.LIZ) {
            function1 = this.LIZJ;
            if (function1 != null) {
                this.LIZJ = null;
            } else {
                this.LIZIZ = cmdResult;
            }
        }
        if (function1 != null) {
            function1.invoke(cmdResult);
        }
    }
}
