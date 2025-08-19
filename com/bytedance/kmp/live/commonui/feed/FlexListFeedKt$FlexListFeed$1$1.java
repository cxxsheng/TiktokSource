package com.bytedance.kmp.live.commonui.feed;

import X.C0EV9;
import X.C385460ExB;
import X.C385640ExT;
import X.C388910F6o;
import com.bytedance.kmp.live.commonui.feed.DuxListFooterStatusEnum;
import com.bytedance.kmp.live.ug.livetab.skylight.util.OperationPageALogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.bytedance.kmp.live.commonui.feed.FlexListFeedKt$FlexListFeed$1$1", f = "FlexListFeed.kt", i = {}, l = {85}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class FlexListFeedKt$FlexListFeed$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C385460ExB<P, R> $config;
    public final /* synthetic */ C0EV9<C385640ExT<P, R>> $uiState;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlexListFeedKt$FlexListFeed$1$1(C385460ExB<P, R> c385460ExB, C0EV9<C385640ExT<P, R>> c0ev9, Continuation<? super FlexListFeedKt$FlexListFeed$1$1> continuation) {
        super(2, continuation);
        this.$config = c385460ExB;
        this.$uiState = c0ev9;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FlexListFeedKt$FlexListFeed$1$1(this.$config, this.$uiState, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            Flow flowLJIIL = C388910F6o.LJIIL(new ALambdaS839S0100000_8(this.$config, 87));
            final C0EV9<C385640ExT<P, R>> c0ev9 = this.$uiState;
            final C385460ExB<P, R> c385460ExB = this.$config;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.0ExL
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    int i2;
                    C385570ExM c385570ExM = (C385570ExM) obj2;
                    if ((((C385640ExT) c0ev9.getValue()).LIZJ == DuxListFooterStatusEnum.HAS_MORE || ((C385640ExT) c0ev9.getValue()).LIZJ == DuxListFooterStatusEnum.ERROR) && (i2 = c385570ExM.LIZ) > 0 && c385570ExM.LIZLLL >= i2 - c385460ExB.LJI) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("trigger loadMore: ");
                        sb.append(c385570ExM);
                        sb.append(", footerStatus: ");
                        sb.append(((C385640ExT) c0ev9.getValue()).LIZJ);
                        OperationPageALogger.LIZIZ(StringBuilderCache.release(sb));
                        c385460ExB.LJFF.LIZ();
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (flowLJIIL.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
