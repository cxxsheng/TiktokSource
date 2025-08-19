package kotlinx.coroutines.internal;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.Segment;

/* loaded from: classes6.dex */
public final class SegmentOrClosed<S extends Segment<S>> {
    /* renamed from: constructor-impl, reason: not valid java name */
    public static <S extends Segment<S>> Object m3553constructorimpl(Object obj) {
        return obj;
    }

    /* renamed from: isClosed-impl, reason: not valid java name */
    public static final boolean m3555isClosedimpl(Object obj) {
        if (obj == ConcurrentLinkedListKt.CLOSED) {
            return true;
        }
        return false;
    }

    /* renamed from: getSegment-impl, reason: not valid java name */
    public static final S m3554getSegmentimpl(Object obj) {
        if (obj != ConcurrentLinkedListKt.CLOSED) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type S of kotlinx.coroutines.internal.SegmentOrClosed");
            return (S) obj;
        }
        "Does not contain segment".toString();
        throw new IllegalStateException("Does not contain segment");
    }
}
