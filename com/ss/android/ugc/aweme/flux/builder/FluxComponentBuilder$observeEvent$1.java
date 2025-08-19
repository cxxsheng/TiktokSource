package com.ss.android.ugc.aweme.flux.builder;

import X.C1240920iHv;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.flux.core.data.FluxComponentDataAction;
import com.ss.android.ugc.aweme.flux.utils.CoroutineTaskChannel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.reflect.KClass;
import kotlinx.coroutines.channels.ChannelResult;

@DebugMetadata(c = "com.ss.android.ugc.aweme.flux.builder.FluxComponentBuilder$observeEvent$1", f = "FluxComponentBuilder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class FluxComponentBuilder$observeEvent$1 extends SuspendLambda implements Function3<FluxComponentDataAction, FluxComponentDataAction, Continuation<? super Unit>, Object> {
    public final /* synthetic */ KClass<? extends FluxComponentDataAction> $eventName;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ FluxComponentBuilder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FluxComponentBuilder$observeEvent$1(FluxComponentBuilder fluxComponentBuilder, KClass<? extends FluxComponentDataAction> kClass, Continuation<? super FluxComponentBuilder$observeEvent$1> continuation) {
        super(3, continuation);
        this.this$0 = fluxComponentBuilder;
        this.$eventName = kClass;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FluxComponentDataAction fluxComponentDataAction, FluxComponentDataAction fluxComponentDataAction2, Continuation<? super Unit> continuation) {
        FluxComponentBuilder$observeEvent$1 fluxComponentBuilder$observeEvent$1 = new FluxComponentBuilder$observeEvent$1(this.this$0, this.$eventName, continuation);
        fluxComponentBuilder$observeEvent$1.L$0 = fluxComponentDataAction2;
        return fluxComponentBuilder$observeEvent$1.invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.flux.builder.FluxComponentBuilder$observeEvent$1$1", f = "FluxComponentBuilder.kt", i = {}, l = {72}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.flux.builder.FluxComponentBuilder$observeEvent$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        public final /* synthetic */ FluxComponentDataAction $current;
        public int label;
        public final /* synthetic */ FluxComponentBuilder this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FluxComponentBuilder fluxComponentBuilder, FluxComponentDataAction fluxComponentDataAction, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.this$0 = fluxComponentBuilder;
            this.$current = fluxComponentDataAction;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$current, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                FluxComponentBuilder fluxComponentBuilder = this.this$0;
                FluxComponentDataAction fluxComponentDataAction = this.$current;
                this.label = 1;
                if (fluxComponentBuilder.LIZIZ(fluxComponentDataAction, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            FluxComponentDataAction fluxComponentDataAction = (FluxComponentDataAction) this.L$0;
            FluxComponentBuilder fluxComponentBuilder = this.this$0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("queueChannel add task for ");
            sb.append(this.$eventName.getSimpleName());
            C1240920iHv.LIZ(fluxComponentBuilder.LIZLLL(StringBuilderCache.release(sb)));
            FluxComponentBuilder fluxComponentBuilder2 = this.this$0;
            CoroutineTaskChannel coroutineTaskChannel = fluxComponentBuilder2.LJFF;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(fluxComponentBuilder2, fluxComponentDataAction, null);
            coroutineTaskChannel.getClass();
            if (ChannelResult.m3533isFailureimpl(coroutineTaskChannel.LIZ.mo3514trySendJP2dKIU(anonymousClass1))) {
                C1240920iHv.LIZJ("CoroutineTaskChannel, add task error", null);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
