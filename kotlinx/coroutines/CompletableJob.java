package kotlinx.coroutines;

/* loaded from: classes45.dex */
public interface CompletableJob extends Job {
    boolean complete();

    boolean completeExceptionally(Throwable th);
}
