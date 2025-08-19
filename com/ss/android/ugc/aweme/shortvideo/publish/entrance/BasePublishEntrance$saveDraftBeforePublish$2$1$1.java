package com.ss.android.ugc.aweme.shortvideo.publish.entrance;

import X.C0MDU;
import X.C749650TMa;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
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
import kotlinx.coroutines.android.HandlerDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.publish.entrance.BasePublishEntrance$saveDraftBeforePublish$2$1$1", f = "BasePublishEntrance.kt", i = {}, l = {61}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class BasePublishEntrance$saveDraftBeforePublish$2$1$1 extends SuspendLambda implements Function2<AwemeDraft, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ BasePublishEntrance this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasePublishEntrance$saveDraftBeforePublish$2$1$1(BasePublishEntrance basePublishEntrance, Continuation<? super BasePublishEntrance$saveDraftBeforePublish$2$1$1> continuation) {
        super(2, continuation);
        this.this$0 = basePublishEntrance;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BasePublishEntrance$saveDraftBeforePublish$2$1$1 basePublishEntrance$saveDraftBeforePublish$2$1$1 = new BasePublishEntrance$saveDraftBeforePublish$2$1$1(this.this$0, continuation);
        basePublishEntrance$saveDraftBeforePublish$2$1$1.L$0 = obj;
        return basePublishEntrance$saveDraftBeforePublish$2$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AwemeDraft awemeDraft, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(awemeDraft, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.publish.entrance.BasePublishEntrance$saveDraftBeforePublish$2$1$1$1", f = "BasePublishEntrance.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.publish.entrance.BasePublishEntrance$saveDraftBeforePublish$2$1$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ BasePublishEntrance this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(BasePublishEntrance basePublishEntrance, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = basePublishEntrance;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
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
                this.this$0.transformDraftIfNeed();
                C749650TMa c749650TMa = C749650TMa.LIZ;
                String strLJJIJIIJI = this.this$0.getDraft().LJJIJIIJI();
                c749650TMa.getClass();
                C749650TMa.LJIIJ(strLJJIJIIJI);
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
            this.this$0.setDraft((AwemeDraft) this.L$0);
            this.this$0.getDraftList().add(this.this$0.getDraft());
            HandlerDispatcher handlerDispatcher = C0MDU.LIZ;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
            this.label = 1;
            if (BuildersKt.withContext(handlerDispatcher, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
