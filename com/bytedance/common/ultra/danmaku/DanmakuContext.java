package com.bytedance.common.ultra.danmaku;

import android.os.Looper;
import androidx.core.view.MotionEventCompat;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* loaded from: classes14.dex */
public final class DanmakuContext {
    public static final int $stable = 8;
    public final CoroutineContext batchCoroutineContext;
    public final KClass<?> canvasType;
    public DanmakuConfig config;
    public final MainCoroutineDispatcher driverCoroutineContext;
    public final CoroutineScope driverCoroutineScope;
    public final Looper driverLooper;
    public final CoroutineExceptionHandler exceptionHandler;

    public final CoroutineContext getBatchCoroutineContext() {
        return this.batchCoroutineContext;
    }

    public final KClass<?> getCanvasType() {
        return this.canvasType;
    }

    public final DanmakuConfig getConfig() {
        return this.config;
    }

    public final MainCoroutineDispatcher getDriverCoroutineContext() {
        return this.driverCoroutineContext;
    }

    public final CoroutineScope getDriverCoroutineScope() {
        return this.driverCoroutineScope;
    }

    public final Looper getDriverLooper() {
        return this.driverLooper;
    }

    public final CoroutineExceptionHandler getExceptionHandler() {
        return this.exceptionHandler;
    }

    @DebugMetadata(c = "com.bytedance.common.ultra.danmaku.DanmakuContext$runOnDriverThread$1", f = "DanmakuContext.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.common.ultra.danmaku.DanmakuContext$runOnDriverThread$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function0<T> $block;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Function0<? extends T> function0, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$block = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$block, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend$$forInline(Object obj) {
            this.$block.invoke();
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$block.invoke();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.bytedance.common.ultra.danmaku.DanmakuContext$suspendRunOnDriverThread$1", f = "DanmakuContext.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_8}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.common.ultra.danmaku.DanmakuContext$suspendRunOnDriverThread$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes45.dex */
    public static final class C2428461 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function1<Continuation<? super T>, Object> $block;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C2428461(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super C2428461> continuation) {
            super(2, continuation);
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2428461(this.$block, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend$$forInline(Object obj) {
            this.$block.invoke(this);
            return Unit.INSTANCE;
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
                Function1<Continuation<? super T>, Object> function1 = this.$block;
                this.label = 1;
                if (function1.invoke(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final void setConfig$feed_danmaku_sdk_release(DanmakuConfig danmakuConfig) {
        Intrinsics.checkNotNullParameter(danmakuConfig, "<set-?>");
        this.config = danmakuConfig;
    }

    @DebugMetadata(c = "com.bytedance.common.ultra.danmaku.DanmakuContext$runOnDriverThreadDelay$1", f = "DanmakuContext.kt", i = {}, l = {32}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.common.ultra.danmaku.DanmakuContext$runOnDriverThreadDelay$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes45.dex */
    public static final class C2428451 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function0<T> $block;
        public final /* synthetic */ long $delayTime;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C2428451(long j, Function0<? extends T> function0, Continuation<? super C2428451> continuation) {
            super(2, continuation);
            this.$delayTime = j;
            this.$block = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2428451(this.$delayTime, this.$block, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend$$forInline(Object obj) {
            long j = this.$delayTime;
            InlineMarker.mark(0);
            DelayKt.delay(j, this);
            InlineMarker.mark(1);
            this.$block.invoke();
            return Unit.INSTANCE;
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
                long j = this.$delayTime;
                this.label = 1;
                if (DelayKt.delay(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.$block.invoke();
            return Unit.INSTANCE;
        }
    }

    public final <T> void runOnDriverThread(Function0<? extends T> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        BuildersKt__Builders_commonKt.launch$default(getDriverCoroutineScope(), getDriverCoroutineContext().getImmediate(), null, new AnonymousClass1(block, null), 2, null);
    }

    public final <T> void suspendRunOnDriverThread(Function1<? super Continuation<? super T>, ? extends Object> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        BuildersKt__Builders_commonKt.launch$default(getDriverCoroutineScope(), getDriverCoroutineContext().getImmediate(), null, new C2428461(block, null), 2, null);
    }

    public final <T> void runOnDriverThreadDelay(Function0<? extends T> block, long j) {
        Intrinsics.checkNotNullParameter(block, "block");
        BuildersKt__Builders_commonKt.launch$default(getDriverCoroutineScope(), getDriverCoroutineContext().getImmediate(), null, new C2428451(j, block, null), 2, null);
    }

    public DanmakuContext(DanmakuConfig config, KClass<?> canvasType, Looper driverLooper, CoroutineScope driverCoroutineScope, MainCoroutineDispatcher driverCoroutineContext, CoroutineContext batchCoroutineContext, CoroutineExceptionHandler exceptionHandler) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(canvasType, "canvasType");
        Intrinsics.checkNotNullParameter(driverLooper, "driverLooper");
        Intrinsics.checkNotNullParameter(driverCoroutineScope, "driverCoroutineScope");
        Intrinsics.checkNotNullParameter(driverCoroutineContext, "driverCoroutineContext");
        Intrinsics.checkNotNullParameter(batchCoroutineContext, "batchCoroutineContext");
        Intrinsics.checkNotNullParameter(exceptionHandler, "exceptionHandler");
        this.canvasType = canvasType;
        this.driverLooper = driverLooper;
        this.driverCoroutineScope = driverCoroutineScope;
        this.driverCoroutineContext = driverCoroutineContext;
        this.batchCoroutineContext = batchCoroutineContext;
        this.exceptionHandler = exceptionHandler;
        this.config = config;
    }
}
