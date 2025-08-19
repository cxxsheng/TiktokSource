package com.ss.android.ugc.aweme.lvideo.videotask.common;

import X.C832390WeI;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.VideoTaskReason;
import com.ss.android.ugc.aweme.lvideo.videotask.down.LVTVideoTaskActivityVM;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.videotask.common.LVTVideoTaskDelegate$activityChange$2", f = "LVTVideoTaskDelegate.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class LVTVideoTaskDelegate$activityChange$2 extends SuspendLambda implements Function2<Pair<? extends Boolean, ? extends VideoTaskReason>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ LVTVideoTaskActivityVM $vm;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ LVTVideoTaskDelegate this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LVTVideoTaskDelegate$activityChange$2(LVTVideoTaskDelegate lVTVideoTaskDelegate, LVTVideoTaskActivityVM lVTVideoTaskActivityVM, Continuation<? super LVTVideoTaskDelegate$activityChange$2> continuation) {
        super(2, continuation);
        this.this$0 = lVTVideoTaskDelegate;
        this.$vm = lVTVideoTaskActivityVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LVTVideoTaskDelegate$activityChange$2 lVTVideoTaskDelegate$activityChange$2 = new LVTVideoTaskDelegate$activityChange$2(this.this$0, this.$vm, continuation);
        lVTVideoTaskDelegate$activityChange$2.L$0 = obj;
        return lVTVideoTaskDelegate$activityChange$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Pair<? extends Boolean, ? extends VideoTaskReason> pair, Continuation<? super Unit> continuation) {
        return invoke2((Pair<Boolean, ? extends VideoTaskReason>) pair, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Pair<Boolean, ? extends VideoTaskReason> pair, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(pair, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.videotask.common.LVTVideoTaskDelegate$activityChange$2$1", f = "LVTVideoTaskDelegate.kt", i = {}, l = {179}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.lvideo.videotask.common.LVTVideoTaskDelegate$activityChange$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Pair<Boolean, VideoTaskReason> $it;
        public final /* synthetic */ LVTVideoTaskActivityVM $vm;
        public int label;
        public final /* synthetic */ LVTVideoTaskDelegate this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(LVTVideoTaskDelegate lVTVideoTaskDelegate, LVTVideoTaskActivityVM lVTVideoTaskActivityVM, Pair<Boolean, ? extends VideoTaskReason> pair, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = lVTVideoTaskDelegate;
            this.$vm = lVTVideoTaskActivityVM;
            this.$it = pair;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$vm, this.$it, continuation);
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
                LVTVideoTaskDelegate lVTVideoTaskDelegate = this.this$0;
                lVTVideoTaskDelegate.d = this.$vm.d;
                MutableStateFlow<Pair<Boolean, VideoTaskReason>> mutableStateFlow = lVTVideoTaskDelegate.i;
                Pair<Boolean, VideoTaskReason> pair = this.$it;
                this.label = 1;
                if (mutableStateFlow.emit(pair, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            C832390WeI c832390WeI = this.this$0.a.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("playing status change ");
            sb.append(this.$it);
            sb.append(" emitted");
            c832390WeI.log(StringBuilderCache.release(sb), null);
            return Unit.INSTANCE;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Pair pair = (Pair) this.L$0;
            C832390WeI c832390WeI = this.this$0.a.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("playing status change ");
            sb.append(pair);
            sb.append(", delegate=");
            sb.append(this.this$0);
            c832390WeI.log(StringBuilderCache.release(sb), null);
            LVTVideoTaskDelegate lVTVideoTaskDelegate = this.this$0;
            BuildersKt__Builders_commonKt.launch$default(lVTVideoTaskDelegate.c, null, null, new AnonymousClass1(lVTVideoTaskDelegate, this.$vm, pair, null), 3, null);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
