package com.ss.android.ecom.pigeon.base.thread;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes19.dex */
public final class PigeonDispatchers extends IPigeonDispatchers {
    public static final PigeonDispatchers INSTANCE = new PigeonDispatchers();
    public static final int LIZ;
    public static final int LIZIZ;
    public static final long LIZJ;
    public static final Lazy LIZLLL;
    public static final Lazy LJ;
    public static final Lazy LJFF;

    @Override // com.ss.android.ecom.pigeon.base.thread.IPigeonDispatchers
    public CoroutineDispatcher getMain() {
        return Dispatchers.getMain();
    }

    @Override // com.ss.android.ecom.pigeon.base.thread.IPigeonDispatchers
    public CoroutineDispatcher getDefault() {
        return (CoroutineDispatcher) LJ.getValue();
    }

    @Override // com.ss.android.ecom.pigeon.base.thread.IPigeonDispatchers
    public CoroutineDispatcher getIo() {
        return (CoroutineDispatcher) LJFF.getValue();
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        if (iAvailableProcessors <= 0) {
            iAvailableProcessors = 4;
        }
        int iMax = Math.max(2, Math.min(iAvailableProcessors - 1, 6)) * 2;
        LIZ = iMax;
        LIZIZ = (iMax * 2) + 1;
        LIZJ = 30L;
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(101));
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(99));
        LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(100));
    }
}
