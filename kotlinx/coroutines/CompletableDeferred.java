package kotlinx.coroutines;

/* loaded from: classes54.dex */
public interface CompletableDeferred<T> extends Deferred<T> {
    boolean complete(T t2);

    boolean completeExceptionally(Throwable th);
}
