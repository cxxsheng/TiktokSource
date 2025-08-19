package kotlinx.coroutines;

import kotlinx.coroutines.internal.Segment;

/* loaded from: classes6.dex */
public interface Waiter {
    void invokeOnCancellation(Segment<?> segment, int i);
}
