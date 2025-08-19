package com.ss.android.ugc.aweme.homepage.touch;

import X.C1021510ca2;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler;
import com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler$showNextNotice$2;
import com.ss.android.ugc.aweme.homepage.touch.utils.ConflatedEventBus;
import com.ss.android.ugc.aweme.homepage.touch.utils.ConflatedEventBus$special$$inlined$mapNotNull$1;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler$process$2", f = "MsgReachHandler.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 3, 6, 7}, l = {224, 1316, 268, 290, 302, 314, 324, 345, 356}, m = "invokeSuspend", n = {"$this$coroutineScope", "sortedList", "newFirst", "newWaitList", "$this$coroutineScope", "sortedList", "newFirst", "newWaitList", "$this$withLock_u24default$iv", "triggerNextSignal", "triggerNextSignal", "triggerNextSignal", "triggerNextSignal"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$0", "L$0", "L$0"})
/* loaded from: classes17.dex */
public final class MsgReachHandler$process$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1021510ca2 $data;
    public final /* synthetic */ int $id;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public int label;
    public final /* synthetic */ MsgReachHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MsgReachHandler$process$2(C1021510ca2 c1021510ca2, MsgReachHandler msgReachHandler, int i, Continuation<? super MsgReachHandler$process$2> continuation) {
        super(2, continuation);
        this.$data = c1021510ca2;
        this.this$0 = msgReachHandler;
        this.$id = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MsgReachHandler$process$2 msgReachHandler$process$2 = new MsgReachHandler$process$2(this.$data, this.this$0, this.$id, continuation);
        msgReachHandler$process$2.L$0 = obj;
        return msgReachHandler$process$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler$process$2$2", f = "MsgReachHandler.kt", i = {}, l = {241}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler$process$2$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ int $id;
        public final /* synthetic */ ConflatedEventBus<MsgReachHandler.MsgReachNextSignal> $triggerNextSignal;
        public int label;
        public final /* synthetic */ MsgReachHandler this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(int i, ConflatedEventBus<MsgReachHandler.MsgReachNextSignal> conflatedEventBus, MsgReachHandler msgReachHandler, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$id = i;
            this.$triggerNextSignal = conflatedEventBus;
            this.this$0 = msgReachHandler;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$id, this.$triggerNextSignal, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                try {
                    if (i != 0) {
                        if (i == 1) {
                            ResultKt.throwOnFailure(obj);
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        ResultKt.throwOnFailure(obj);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append('[');
                        sb.append(this.$id);
                        sb.append("]Collect Next Trigger Started");
                        ALog.e("MsgReachHandler", StringBuilderCache.release(sb));
                        final ConflatedEventBus<MsgReachHandler.MsgReachNextSignal> conflatedEventBus = this.$triggerNextSignal;
                        ConflatedEventBus$special$$inlined$mapNotNull$1 conflatedEventBus$special$$inlined$mapNotNull$1 = conflatedEventBus.LIZIZ;
                        final MsgReachHandler msgReachHandler = this.this$0;
                        final int i2 = this.$id;
                        FlowCollector flowCollector = new FlowCollector() { // from class: X.0LSs
                            @Override // kotlinx.coroutines.flow.FlowCollector
                            public final Object emit(Object obj2, Continuation continuation) {
                                MsgReachHandler msgReachHandler2 = msgReachHandler;
                                int i3 = i2;
                                ConflatedEventBus<MsgReachHandler.MsgReachNextSignal> conflatedEventBus2 = conflatedEventBus;
                                msgReachHandler2.getClass();
                                Object objWithContext = BuildersKt.withContext(Dispatchers.getMain().getImmediate(), new MsgReachHandler$showNextNotice$2(i3, (MsgReachHandler.MsgReachNextSignal) obj2, msgReachHandler2, conflatedEventBus2, null), continuation);
                                if (objWithContext != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                    objWithContext = Unit.INSTANCE;
                                }
                                if (objWithContext != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                    return Unit.INSTANCE;
                                }
                                return objWithContext;
                            }
                        };
                        this.label = 1;
                        if (conflatedEventBus$special$$inlined$mapNotNull$1.collect(flowCollector, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } catch (CancellationException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.tou.MsgReachHandler$process$2$2", "invokeSuspend", "java/util/concurrent/CancellationException", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append('[');
                    sb2.append(this.$id);
                    sb2.append("]Collect Next Trigger Cancelled");
                    ALog.e("MsgReachHandler", StringBuilderCache.release(sb2));
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append('[');
                sb3.append(this.$id);
                sb3.append("]Collect Next Trigger Finished");
                ALog.e("MsgReachHandler", StringBuilderCache.release(sb3));
                return Unit.INSTANCE;
            } catch (Throwable th) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append('[');
                sb4.append(this.$id);
                sb4.append("]Collect Next Trigger Finished");
                ALog.e("MsgReachHandler", StringBuilderCache.release(sb4));
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0196 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02c1  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r29) {
        /*
            Method dump skipped, instructions count: 1574
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler$process$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
