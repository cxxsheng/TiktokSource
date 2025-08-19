package com.ss.android.ugc.aweme.shortvideo.edit.draft;

import X.C0MDO;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.android.HandlerDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.draft.DraftBizKtKt$saveDraft$1$1$3$1", f = "DraftBizKt.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_10}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class DraftBizKtKt$saveDraft$1$1$3$1 extends SuspendLambda implements Function2<AwemeDraft, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<AwemeDraft, Unit> $onBeforeSave;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DraftBizKtKt$saveDraft$1$1$3$1(Function1<? super AwemeDraft, Unit> function1, Continuation<? super DraftBizKtKt$saveDraft$1$1$3$1> continuation) {
        super(2, continuation);
        this.$onBeforeSave = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DraftBizKtKt$saveDraft$1$1$3$1 draftBizKtKt$saveDraft$1$1$3$1 = new DraftBizKtKt$saveDraft$1$1$3$1(this.$onBeforeSave, continuation);
        draftBizKtKt$saveDraft$1$1$3$1.L$0 = obj;
        return draftBizKtKt$saveDraft$1$1$3$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AwemeDraft awemeDraft, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(awemeDraft, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.draft.DraftBizKtKt$saveDraft$1$1$3$1$1", f = "DraftBizKt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.edit.draft.DraftBizKtKt$saveDraft$1$1$3$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ AwemeDraft $$this$pre;
        public final /* synthetic */ Function1<AwemeDraft, Unit> $onBeforeSave;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Function1<? super AwemeDraft, Unit> function1, AwemeDraft awemeDraft, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$onBeforeSave = function1;
            this.$$this$pre = awemeDraft;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$onBeforeSave, this.$$this$pre, continuation);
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
                Function1<AwemeDraft, Unit> function1 = this.$onBeforeSave;
                if (function1 != null) {
                    function1.invoke(this.$$this$pre);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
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
            AwemeDraft awemeDraft = (AwemeDraft) this.L$0;
            HandlerDispatcher handlerDispatcher = C0MDO.LIZ;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$onBeforeSave, awemeDraft, null);
            this.label = 1;
            if (BuildersKt.withContext(handlerDispatcher, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
