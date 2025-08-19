package com.ss.android.ugc.aweme.social;

import X.C0MDO;
import android.app.Activity;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.ComposerServiceImpl$startCameraWithCreation$1", f = "ComposerServiceImpl.kt", i = {}, l = {1337, 1338}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class ComposerServiceImpl$startCameraWithCreation$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Activity $activity;
    public final /* synthetic */ Creation $creation;
    public int label;
    public final /* synthetic */ ComposerServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposerServiceImpl$startCameraWithCreation$1(ComposerServiceImpl composerServiceImpl, Activity activity, Creation creation, Continuation<? super ComposerServiceImpl$startCameraWithCreation$1> continuation) {
        super(2, continuation);
        this.this$0 = composerServiceImpl;
        this.$activity = activity;
        this.$creation = creation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ComposerServiceImpl$startCameraWithCreation$1(this.this$0, this.$activity, this.$creation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.social.ComposerServiceImpl$startCameraWithCreation$1$1", f = "ComposerServiceImpl.kt", i = {}, l = {1339}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.social.ComposerServiceImpl$startCameraWithCreation$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Activity $activity;
        public final /* synthetic */ Creation $creation;
        public int label;
        public final /* synthetic */ ComposerServiceImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ComposerServiceImpl composerServiceImpl, Activity activity, Creation creation, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = composerServiceImpl;
            this.$activity = activity;
            this.$creation = creation;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$activity, this.$creation, continuation);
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
                ComposerServiceImpl composerServiceImpl = this.this$0;
                Activity activity = this.$activity;
                Creation creation = this.$creation;
                this.label = 1;
                if (composerServiceImpl.LJIIZILJ(activity, creation, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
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
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            ComposerServiceImpl composerServiceImpl = this.this$0;
            Activity activity = this.$activity;
            Creation creation = this.$creation;
            this.label = 1;
            ComposerServiceImpl composerServiceImpl2 = ComposerServiceImpl.LJI;
            if (composerServiceImpl.LJIILJJIL(activity, creation, true, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        HandlerDispatcher handlerDispatcher = C0MDO.LIZ;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$activity, this.$creation, null);
        this.label = 2;
        if (BuildersKt.withContext(handlerDispatcher, anonymousClass1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
