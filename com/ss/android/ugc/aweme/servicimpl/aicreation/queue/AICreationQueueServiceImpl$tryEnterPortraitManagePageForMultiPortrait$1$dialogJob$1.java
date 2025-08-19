package com.ss.android.ugc.aweme.servicimpl.aicreation.queue;

import X.C1883160yzn;
import X.InterfaceC679930Qey;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$tryEnterPortraitManagePageForMultiPortrait$1$dialogJob$1", f = "AICreationQueueServiceImpl.kt", i = {}, l = {3007, 3008}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class AICreationQueueServiceImpl$tryEnterPortraitManagePageForMultiPortrait$1$dialogJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ Ref.ObjectRef<Job> $job;
    public final /* synthetic */ Ref.BooleanRef $jobCancelled;
    public final /* synthetic */ Ref.ObjectRef<InterfaceC679930Qey> $loadingDialog;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AICreationQueueServiceImpl$tryEnterPortraitManagePageForMultiPortrait$1$dialogJob$1(Ref.ObjectRef<InterfaceC679930Qey> objectRef, Context context, Ref.BooleanRef booleanRef, Ref.ObjectRef<Job> objectRef2, Continuation<? super AICreationQueueServiceImpl$tryEnterPortraitManagePageForMultiPortrait$1$dialogJob$1> continuation) {
        super(2, continuation);
        this.$loadingDialog = objectRef;
        this.$context = context;
        this.$jobCancelled = booleanRef;
        this.$job = objectRef2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AICreationQueueServiceImpl$tryEnterPortraitManagePageForMultiPortrait$1$dialogJob$1(this.$loadingDialog, this.$context, this.$jobCancelled, this.$job, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$tryEnterPortraitManagePageForMultiPortrait$1$dialogJob$1$1", f = "AICreationQueueServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$tryEnterPortraitManagePageForMultiPortrait$1$dialogJob$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Context $context;
        public final /* synthetic */ Ref.ObjectRef<Job> $job;
        public final /* synthetic */ Ref.BooleanRef $jobCancelled;
        public final /* synthetic */ Ref.ObjectRef<InterfaceC679930Qey> $loadingDialog;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Ref.ObjectRef<InterfaceC679930Qey> objectRef, Context context, Ref.BooleanRef booleanRef, Ref.ObjectRef<Job> objectRef2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$loadingDialog = objectRef;
            this.$context = context;
            this.$jobCancelled = booleanRef;
            this.$job = objectRef2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$loadingDialog, this.$context, this.$jobCancelled, this.$job, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r0v6, types: [T, X.0Qey] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Ref.ObjectRef<InterfaceC679930Qey> objectRef = this.$loadingDialog;
                Context context = this.$context;
                CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
                Ref.BooleanRef booleanRef = this.$jobCancelled;
                Ref.ObjectRef<Job> objectRef2 = this.$job;
                creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE);
                C1883160yzn c1883160yzn = creativeStyleProgressBuilder.LIZ;
                c1883160yzn.LIZJ = "加载中";
                c1883160yzn.LJII = new ACListenerS16S0200000_2(booleanRef, objectRef2, 996);
                objectRef.element = CreativeStyleProgressFactory.LIZ(context, 1804, creativeStyleProgressBuilder);
                InterfaceC679930Qey interfaceC679930Qey = this.$loadingDialog.element;
                if (interfaceC679930Qey != null) {
                    interfaceC679930Qey.show();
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
            this.label = 1;
            if (DelayKt.delay(500L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        MainCoroutineDispatcher main = Dispatchers.getMain();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$loadingDialog, this.$context, this.$jobCancelled, this.$job, null);
        this.label = 2;
        if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
