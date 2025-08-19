package kotlin.coroutines;

/* loaded from: classes45.dex */
public interface Continuation<T> {
    CoroutineContext getContext();

    void resumeWith(Object obj);
}
