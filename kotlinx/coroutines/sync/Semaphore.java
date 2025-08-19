package kotlinx.coroutines.sync;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* loaded from: classes45.dex */
public interface Semaphore {
    Object acquire(Continuation<? super Unit> continuation);

    void release();
}
