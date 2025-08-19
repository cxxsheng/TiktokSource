package kotlinx.coroutines.flow;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlinx.coroutines.channels.BroadcastChannel;
import kotlinx.coroutines.channels.ReceiveChannel;

/* loaded from: classes6.dex */
public final /* synthetic */ class FlowKt__ChannelsKt {
    @Deprecated(level = DeprecationLevel.ERROR, message = "'BroadcastChannel' is obsolete and all corresponding operators are deprecated in the favour of StateFlow and SharedFlow")
    public static final <T> Flow<T> asFlow(final BroadcastChannel<T> broadcastChannel) {
        return new Flow<T>() { // from class: kotlinx.coroutines.flow.FlowKt__ChannelsKt$asFlow$$inlined$unsafeFlow$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super T> flowCollector, Continuation<? super Unit> continuation) {
                Object objEmitAll = FlowKt.emitAll(flowCollector, broadcastChannel.openSubscription(), continuation);
                if (objEmitAll == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objEmitAll;
                }
                return Unit.INSTANCE;
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> Flow<T> consumeAsFlow(ReceiveChannel<? extends T> receiveChannel) {
        return new ChannelAsFlow(receiveChannel, true, null, 0, 0 == true ? 1 : 0, 28, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> Flow<T> receiveAsFlow(ReceiveChannel<? extends T> receiveChannel) {
        return new ChannelAsFlow(receiveChannel, false, null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 28, 0 == true ? 1 : 0);
    }

    public static final <T> Object emitAll(FlowCollector<? super T> flowCollector, ReceiveChannel<? extends T> receiveChannel, Continuation<? super Unit> continuation) {
        Object objEmitAllImpl$FlowKt__ChannelsKt = emitAllImpl$FlowKt__ChannelsKt(flowCollector, receiveChannel, true, continuation);
        if (objEmitAllImpl$FlowKt__ChannelsKt == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objEmitAllImpl$FlowKt__ChannelsKt;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0078 A[Catch: all -> 0x0098, TryCatch #0 {all -> 0x0098, blocks: (B:13:0x0037, B:19:0x005c, B:23:0x0070, B:25:0x0078, B:22:0x006d, B:18:0x0058), top: B:40:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x008a -> B:19:0x005c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> java.lang.Object emitAllImpl$FlowKt__ChannelsKt(kotlinx.coroutines.flow.FlowCollector<? super T> r6, kotlinx.coroutines.channels.ReceiveChannel<? extends T> r7, boolean r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            boolean r0 = r9 instanceof kotlinx.coroutines.flow.FlowKt__ChannelsKt$emitAllImpl$1
            if (r0 == 0) goto L31
            r5 = r9
            kotlinx.coroutines.flow.FlowKt__ChannelsKt$emitAllImpl$1 r5 = (kotlinx.coroutines.flow.FlowKt__ChannelsKt$emitAllImpl$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L31
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r0 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r3 = 2
            r2 = 1
            if (r1 == 0) goto L52
            if (r1 == r2) goto L43
            if (r1 != r3) goto L3b
            boolean r8 = r5.Z$0
            java.lang.Object r1 = r5.L$2
            kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
            java.lang.Object r7 = r5.L$1
            kotlinx.coroutines.channels.ReceiveChannel r7 = (kotlinx.coroutines.channels.ReceiveChannel) r7
            java.lang.Object r6 = r5.L$0
            kotlinx.coroutines.flow.FlowCollector r6 = (kotlinx.coroutines.flow.FlowCollector) r6
            goto L37
        L31:
            kotlinx.coroutines.flow.FlowKt__ChannelsKt$emitAllImpl$1 r5 = new kotlinx.coroutines.flow.FlowKt__ChannelsKt$emitAllImpl$1
            r5.<init>(r9)
            goto L12
        L37:
            kotlin.ResultKt.throwOnFailure(r0)     // Catch: java.lang.Throwable -> L98
            goto L5c
        L3b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L43:
            boolean r8 = r5.Z$0
            java.lang.Object r1 = r5.L$2
            kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
            java.lang.Object r7 = r5.L$1
            kotlinx.coroutines.channels.ReceiveChannel r7 = (kotlinx.coroutines.channels.ReceiveChannel) r7
            java.lang.Object r6 = r5.L$0
            kotlinx.coroutines.flow.FlowCollector r6 = (kotlinx.coroutines.flow.FlowCollector) r6
            goto L6d
        L52:
            kotlin.ResultKt.throwOnFailure(r0)
            kotlinx.coroutines.flow.FlowKt.ensureActive(r6)
            kotlinx.coroutines.channels.ChannelIterator r1 = r7.iterator()     // Catch: java.lang.Throwable -> L98
        L5c:
            r5.L$0 = r6     // Catch: java.lang.Throwable -> L98
            r5.L$1 = r7     // Catch: java.lang.Throwable -> L98
            r5.L$2 = r1     // Catch: java.lang.Throwable -> L98
            r5.Z$0 = r8     // Catch: java.lang.Throwable -> L98
            r5.label = r2     // Catch: java.lang.Throwable -> L98
            java.lang.Object r0 = r1.hasNext(r5)     // Catch: java.lang.Throwable -> L98
            if (r0 != r4) goto L70
            goto L8d
        L6d:
            kotlin.ResultKt.throwOnFailure(r0)     // Catch: java.lang.Throwable -> L98
        L70:
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Throwable -> L98
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> L98
            if (r0 == 0) goto L8f
            java.lang.Object r0 = r1.next()     // Catch: java.lang.Throwable -> L98
            r5.L$0 = r6     // Catch: java.lang.Throwable -> L98
            r5.L$1 = r7     // Catch: java.lang.Throwable -> L98
            r5.L$2 = r1     // Catch: java.lang.Throwable -> L98
            r5.Z$0 = r8     // Catch: java.lang.Throwable -> L98
            r5.label = r3     // Catch: java.lang.Throwable -> L98
            java.lang.Object r0 = r6.emit(r0, r5)     // Catch: java.lang.Throwable -> L98
            if (r0 != r4) goto L5c
            goto L8e
        L8d:
            return r4
        L8e:
            return r4
        L8f:
            if (r8 == 0) goto L95
            r0 = 0
            kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r7, r0)
        L95:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L98:
            r1 = move-exception
            throw r1     // Catch: java.lang.Throwable -> L9a
        L9a:
            r0 = move-exception
            if (r8 == 0) goto La0
            kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r7, r1)
        La0:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__ChannelsKt.emitAllImpl$FlowKt__ChannelsKt(kotlinx.coroutines.flow.FlowCollector, kotlinx.coroutines.channels.ReceiveChannel, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
