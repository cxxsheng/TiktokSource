package com.ss.android.ugc.aweme.feed.visual_speech.repo;

import X.C532140KnB;
import androidx.core.view.MotionEventCompat;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.visual_speech.repo.VisualSpeechApi;
import com.ss.android.ugc.aweme.feed.visual_speech.repo.VisualSpeechApi$updatePermission$1$3$1;
import io.reactivex.functions.Consumer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.visual_speech.repo.VisualSpeechApi$updatePermission$1", f = "VisualSpeechApi.kt", i = {}, l = {54}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class VisualSpeechApi$updatePermission$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $aid;
    public final /* synthetic */ Consumer<C532140KnB> $consumer;
    public final /* synthetic */ int $status;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VisualSpeechApi$updatePermission$1(String str, int i, Consumer<C532140KnB> consumer, Continuation<? super VisualSpeechApi$updatePermission$1> continuation) {
        super(2, continuation);
        this.$aid = str;
        this.$status = i;
        this.$consumer = consumer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VisualSpeechApi$updatePermission$1 visualSpeechApi$updatePermission$1 = new VisualSpeechApi$updatePermission$1(this.$aid, this.$status, this.$consumer, continuation);
        visualSpeechApi$updatePermission$1.L$0 = obj;
        return visualSpeechApi$updatePermission$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.visual_speech.repo.VisualSpeechApi$updatePermission$1$2", f = "VisualSpeechApi.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.visual_speech.repo.VisualSpeechApi$updatePermission$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function3<FlowCollector<? super C532140KnB>, Throwable, Continuation<? super Unit>, Object> {
        public final /* synthetic */ CoroutineScope $$this$ioThread;
        public final /* synthetic */ Consumer<C532140KnB> $consumer;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(CoroutineScope coroutineScope, Consumer<C532140KnB> consumer, Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
            this.$$this$ioThread = coroutineScope;
            this.$consumer = consumer;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super C532140KnB> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$$this$ioThread, this.$consumer, continuation);
            anonymousClass2.L$0 = th;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.visual_speech.repo.VisualSpeechApi$updatePermission$1$2$1", f = "VisualSpeechApi.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.feed.visual_speech.repo.VisualSpeechApi$updatePermission$1$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ Consumer<C532140KnB> $consumer;
            public final /* synthetic */ Throwable $e;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(Consumer<C532140KnB> consumer, Throwable th, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$consumer = consumer;
                this.$e = th;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$consumer, this.$e, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    Consumer<C532140KnB> consumer = this.$consumer;
                    Throwable e = this.$e;
                    Intrinsics.checkNotNullParameter(e, "e");
                    C532140KnB c532140KnB = new C532140KnB();
                    c532140KnB.LIZLLL();
                    c532140KnB.LJ(e.getMessage());
                    c532140KnB.LIZLLL = e;
                    consumer.accept(c532140KnB);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Throwable e = (Throwable) this.L$0;
                VisualSpeechApi visualSpeechApi = VisualSpeechApi.b;
                CoroutineScope coroutineScope = this.$$this$ioThread;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$consumer, e, null);
                visualSpeechApi.getClass();
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, anonymousClass1, 2, null);
                Intrinsics.checkNotNullParameter(e, "e");
                ALog.e("VisualSpeechApi", e);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.visual_speech.repo.VisualSpeechApi$updatePermission$1$1", f = "VisualSpeechApi.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_16, MotionEventCompat.AXIS_GENERIC_16}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.visual_speech.repo.VisualSpeechApi$updatePermission$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super C532140KnB>, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $aid;
        public final /* synthetic */ int $status;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, int i, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$aid = str;
            this.$status = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$aid, this.$status, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super C532140KnB> flowCollector, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                flowCollector = (FlowCollector) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                flowCollector = (FlowCollector) this.L$0;
                VisualSpeechApi.b.getClass();
                Object value = VisualSpeechApi.c.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                String str = this.$aid;
                int i2 = this.$status;
                this.L$0 = flowCollector;
                this.label = 1;
                obj = ((VisualSpeechApi.API) value).updatePermission(str, i2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.L$0 = null;
            this.label = 2;
            if (flowCollector.emit(obj, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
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
            final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Flow flowM3542catch = FlowKt.m3542catch(FlowKt.flow(new AnonymousClass1(this.$aid, this.$status, null)), new AnonymousClass2(coroutineScope, this.$consumer, null));
            final Consumer<C532140KnB> consumer = this.$consumer;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.0KnA
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    VisualSpeechApi visualSpeechApi = VisualSpeechApi.b;
                    CoroutineScope coroutineScope2 = coroutineScope;
                    VisualSpeechApi$updatePermission$1$3$1 visualSpeechApi$updatePermission$1$3$1 = new VisualSpeechApi$updatePermission$1$3$1(consumer, (C532140KnB) obj2, null);
                    visualSpeechApi.getClass();
                    BuildersKt__Builders_commonKt.launch$default(coroutineScope2, Dispatchers.getMain(), null, visualSpeechApi$updatePermission$1$3$1, 2, null);
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (flowM3542catch.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
