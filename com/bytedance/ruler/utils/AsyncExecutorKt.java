package com.bytedance.ruler.utils;

import X.C0HJB;
import X.C721202kx;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class AsyncExecutorKt {
    public static final ThreadLocal<List<Function0<Unit>>> LIZ = new ThreadLocal<>();
    public static final ThreadLocal<Boolean> LIZIZ = new ThreadLocal<>();

    public static final void LIZIZ() {
        LIZIZ.set(Boolean.FALSE);
        ThreadLocal<List<Function0<Unit>>> threadLocal = LIZ;
        final List<Function0<Unit>> list = threadLocal.get();
        if (list != null && list.size() > 0) {
            threadLocal.set(new ArrayList());
            TransmitHandler transmitHandler = C0HJB.LIZ;
            C0HJB.LIZ(0L, new Function0<Unit>() { // from class: com.bytedance.ruler.utils.AsyncExecutorKt$dispatchBackgroundJobsAndStopCollecting$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        try {
                            ((Function0) it.next()).invoke();
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.rul3.ut.AsyncExecutorKt$dispatchBackgroundJobsAndStopCollecting$1$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                    list.clear();
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public static final void LIZ(Function0<Unit> function0) {
        if (C721202kx.LJIIL) {
            if (Intrinsics.areEqual(LIZIZ.get(), Boolean.TRUE)) {
                ThreadLocal<List<Function0<Unit>>> threadLocal = LIZ;
                if (threadLocal.get() == null) {
                    threadLocal.set(new ArrayList());
                }
                List<Function0<Unit>> list = threadLocal.get();
                if (list != null) {
                    list.add(function0);
                    return;
                }
                return;
            }
            return;
        }
        function0.invoke();
    }
}
