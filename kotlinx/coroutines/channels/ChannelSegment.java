package kotlinx.coroutines.channels;

import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.Segment;

/* loaded from: classes6.dex */
public final class ChannelSegment<E> extends Segment<ChannelSegment<E>> {
    public final BufferedChannel<E> _channel;
    public final /* synthetic */ AtomicReferenceArray data;

    private final /* synthetic */ AtomicReferenceArray getData() {
        return this.data;
    }

    @Override // kotlinx.coroutines.internal.Segment
    public int getNumberOfSlots() {
        return BufferedChannelKt.SEGMENT_SIZE;
    }

    public final BufferedChannel<E> getChannel() {
        BufferedChannel<E> bufferedChannel = this._channel;
        Intrinsics.checkNotNull(bufferedChannel);
        return bufferedChannel;
    }

    public final void cleanElement$kotlinx_coroutines_core(int i) {
        setElementLazy(i, null);
    }

    public final E retrieveElement$kotlinx_coroutines_core(int i) {
        E element$kotlinx_coroutines_core = getElement$kotlinx_coroutines_core(i);
        cleanElement$kotlinx_coroutines_core(i);
        return element$kotlinx_coroutines_core;
    }

    public final E getElement$kotlinx_coroutines_core(int i) {
        return (E) getData().get(i * 2);
    }

    public final Object getState$kotlinx_coroutines_core(int i) {
        return getData().get((i * 2) + 1);
    }

    public final void storeElement$kotlinx_coroutines_core(int i, E e) {
        setElementLazy(i, e);
    }

    private final void setElementLazy(int i, Object obj) {
        getData().set(i * 2, obj);
    }

    public final Object getAndSetState$kotlinx_coroutines_core(int i, Object obj) {
        return getData().getAndSet((i * 2) + 1, obj);
    }

    public final void setState$kotlinx_coroutines_core(int i, Object obj) {
        getData().set((i * 2) + 1, obj);
    }

    public final void onCancelledRequest(int i, boolean z) {
        if (z) {
            getChannel().waitExpandBufferCompletion$kotlinx_coroutines_core((this.id * BufferedChannelKt.SEGMENT_SIZE) + i);
        }
        onSlotCleaned();
    }

    public final boolean casState$kotlinx_coroutines_core(int i, Object obj, Object obj2) {
        AtomicReferenceArray data = getData();
        int i2 = (i * 2) + 1;
        while (!data.compareAndSet(i2, obj, obj2)) {
            if (data.get(i2) != obj) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0074, code lost:
    
        cleanElement$kotlinx_coroutines_core(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0077, code lost:
    
        if (r2 == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0079, code lost:
    
        r0 = getChannel().onUndeliveredElement;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x007f, code lost:
    
        if (r0 == null) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0081, code lost:
    
        kotlinx.coroutines.internal.OnUndeliveredElementKt.callUndeliveredElement(r0, r1, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0084, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:?, code lost:
    
        return;
     */
    @Override // kotlinx.coroutines.internal.Segment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCancellation(int r5, java.lang.Throwable r6, kotlin.coroutines.CoroutineContext r7) {
        /*
            r4 = this;
            int r0 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            if (r5 < r0) goto L58
            r2 = 1
            int r5 = r5 - r0
        L6:
            java.lang.Object r1 = r4.getElement$kotlinx_coroutines_core(r5)
        La:
            java.lang.Object r3 = r4.getState$kotlinx_coroutines_core(r5)
            boolean r0 = r3 instanceof kotlinx.coroutines.Waiter
            if (r0 != 0) goto L35
            boolean r0 = r3 instanceof kotlinx.coroutines.channels.WaiterEB
            if (r0 != 0) goto L35
            kotlinx.coroutines.internal.Symbol r0 = kotlinx.coroutines.channels.BufferedChannelKt.INTERRUPTED_SEND
            if (r3 == r0) goto L74
            kotlinx.coroutines.internal.Symbol r0 = kotlinx.coroutines.channels.BufferedChannelKt.INTERRUPTED_RCV
            if (r3 == r0) goto L74
            kotlinx.coroutines.internal.Symbol r0 = kotlinx.coroutines.channels.BufferedChannelKt.RESUMING_BY_EB
            if (r3 == r0) goto La
            kotlinx.coroutines.internal.Symbol r0 = kotlinx.coroutines.channels.BufferedChannelKt.RESUMING_BY_RCV
            if (r3 == r0) goto La
            kotlinx.coroutines.internal.Symbol r0 = kotlinx.coroutines.channels.BufferedChannelKt.DONE_RCV
            if (r3 == r0) goto L73
            kotlinx.coroutines.internal.Symbol r0 = kotlinx.coroutines.channels.BufferedChannelKt.BUFFERED
            if (r3 == r0) goto L73
            kotlinx.coroutines.internal.Symbol r0 = kotlinx.coroutines.channels.BufferedChannelKt.getCHANNEL_CLOSED()
            if (r3 != r0) goto L5a
            return
        L35:
            if (r2 == 0) goto L55
            kotlinx.coroutines.internal.Symbol r0 = kotlinx.coroutines.channels.BufferedChannelKt.INTERRUPTED_SEND
        L39:
            boolean r0 = r4.casState$kotlinx_coroutines_core(r5, r3, r0)
            if (r0 == 0) goto La
            r4.cleanElement$kotlinx_coroutines_core(r5)
            r0 = r2 ^ 1
            r4.onCancelledRequest(r5, r0)
            if (r2 == 0) goto L54
            kotlinx.coroutines.channels.BufferedChannel r0 = r4.getChannel()
            kotlin.jvm.functions.Function1<E, kotlin.Unit> r0 = r0.onUndeliveredElement
            if (r0 == 0) goto L54
            kotlinx.coroutines.internal.OnUndeliveredElementKt.callUndeliveredElement(r0, r1, r7)
        L54:
            return
        L55:
            kotlinx.coroutines.internal.Symbol r0 = kotlinx.coroutines.channels.BufferedChannelKt.INTERRUPTED_RCV
            goto L39
        L58:
            r2 = 0
            goto L6
        L5a:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "unexpected state: "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0.toString()
            r2.<init>(r0)
            throw r2
        L73:
            return
        L74:
            r4.cleanElement$kotlinx_coroutines_core(r5)
            if (r2 == 0) goto L84
            kotlinx.coroutines.channels.BufferedChannel r0 = r4.getChannel()
            kotlin.jvm.functions.Function1<E, kotlin.Unit> r0 = r0.onUndeliveredElement
            if (r0 == 0) goto L84
            kotlinx.coroutines.internal.OnUndeliveredElementKt.callUndeliveredElement(r0, r1, r7)
        L84:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelSegment.onCancellation(int, java.lang.Throwable, kotlin.coroutines.CoroutineContext):void");
    }

    public ChannelSegment(long j, ChannelSegment<E> channelSegment, BufferedChannel<E> bufferedChannel, int i) {
        super(j, channelSegment, i);
        this._channel = bufferedChannel;
        this.data = new AtomicReferenceArray(BufferedChannelKt.SEGMENT_SIZE * 2);
    }
}
