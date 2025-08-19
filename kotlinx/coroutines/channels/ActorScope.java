package kotlinx.coroutines.channels;

import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes6.dex */
public interface ActorScope<E> extends CoroutineScope, ReceiveChannel<E> {
    Channel<E> getChannel();
}
