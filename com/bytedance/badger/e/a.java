package com.bytedance.badger.e;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class a implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Function0 a;
    public final /* synthetic */ Function1 b;

    public a(Function0 function0, Function1 function1) {
        this.a = function0;
        this.b = function1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objCreateFailure;
        Function1 function1;
        try {
            objCreateFailure = this.a.invoke();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl == null || (function1 = this.b) == null) {
            return;
        }
        function1.invoke(thM1869exceptionOrNullimpl);
    }
}
