package kotlinx.coroutines.channels;

import kotlin.coroutines.Continuation;

/* loaded from: classes45.dex */
public interface ChannelIterator<E> {
    Object hasNext(Continuation<? super Boolean> continuation);

    E next();
}
