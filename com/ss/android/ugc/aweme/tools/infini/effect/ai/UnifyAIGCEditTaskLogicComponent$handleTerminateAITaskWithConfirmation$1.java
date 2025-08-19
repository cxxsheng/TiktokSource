package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import X.C0GO5;
import X.C1DRD;
import X.C2274291DtI;
import X.C416630GFe;
import X.InterfaceC428000Gjb;
import Y.ACListenerS244S0200000_9;
import android.app.Activity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneDisplay;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessTaskInfoResponse;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS21S2000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent$handleTerminateAITaskWithConfirmation$1", f = "UnifyAIGCEditTaskLogicComponent.kt", i = {}, l = {379, 383, 391, 397}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class UnifyAIGCEditTaskLogicComponent$handleTerminateAITaskWithConfirmation$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function0<Unit> $onTerminateCancelled;
    public final /* synthetic */ Function0<Unit> $onTerminateConfirmed;
    public final /* synthetic */ Function0<Unit> $onTerminateInterrupted;
    public final /* synthetic */ String $taskId;
    public int label;
    public final /* synthetic */ UnifyAIGCEditTaskLogicComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnifyAIGCEditTaskLogicComponent$handleTerminateAITaskWithConfirmation$1(UnifyAIGCEditTaskLogicComponent unifyAIGCEditTaskLogicComponent, String str, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, Continuation<? super UnifyAIGCEditTaskLogicComponent$handleTerminateAITaskWithConfirmation$1> continuation) {
        super(2, continuation);
        this.this$0 = unifyAIGCEditTaskLogicComponent;
        this.$taskId = str;
        this.$onTerminateInterrupted = function0;
        this.$onTerminateCancelled = function02;
        this.$onTerminateConfirmed = function03;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UnifyAIGCEditTaskLogicComponent$handleTerminateAITaskWithConfirmation$1(this.this$0, this.$taskId, this.$onTerminateInterrupted, this.$onTerminateCancelled, this.$onTerminateConfirmed, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent$handleTerminateAITaskWithConfirmation$1$2", f = "UnifyAIGCEditTaskLogicComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent$handleTerminateAITaskWithConfirmation$1$2, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function0<Unit> $onTerminateConfirmed;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Function0<Unit> function0, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$onTerminateConfirmed = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$onTerminateConfirmed, continuation);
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
                this.$onTerminateConfirmed.invoke();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent$handleTerminateAITaskWithConfirmation$1$3", f = "UnifyAIGCEditTaskLogicComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent$handleTerminateAITaskWithConfirmation$1$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ UnifyAIGCEditTaskLogicComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(UnifyAIGCEditTaskLogicComponent unifyAIGCEditTaskLogicComponent, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.this$0 = unifyAIGCEditTaskLogicComponent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.this$0, continuation);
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
                C0GO5.LJI(C2274291DtI.LJ(this.this$0));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent$handleTerminateAITaskWithConfirmation$1$1", f = "UnifyAIGCEditTaskLogicComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent$handleTerminateAITaskWithConfirmation$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function0<Unit> $onTerminateCancelled;
        public final /* synthetic */ Function0<Unit> $onTerminateConfirmed;
        public final /* synthetic */ AICreationTaskInfo $taskInfo;
        public int label;
        public final /* synthetic */ UnifyAIGCEditTaskLogicComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(UnifyAIGCEditTaskLogicComponent unifyAIGCEditTaskLogicComponent, AICreationTaskInfo aICreationTaskInfo, Function0<Unit> function0, Function0<Unit> function02, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = unifyAIGCEditTaskLogicComponent;
            this.$taskInfo = aICreationTaskInfo;
            this.$onTerminateCancelled = function0;
            this.$onTerminateConfirmed = function02;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$taskInfo, this.$onTerminateCancelled, this.$onTerminateConfirmed, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String strLIZJ;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                UnifyAIGCEditTaskLogicComponent unifyAIGCEditTaskLogicComponent = this.this$0;
                AICreationTaskInfo aICreationTaskInfo = this.$taskInfo;
                Function0<Unit> function0 = this.$onTerminateCancelled;
                Function0<Unit> function02 = this.$onTerminateConfirmed;
                unifyAIGCEditTaskLogicComponent.getClass();
                long j = aICreationTaskInfo.LJIILIIL;
                if (j > 0) {
                    strLIZJ = C0GO5.LIZJ((int) j);
                } else {
                    strLIZJ = "10-20 秒";
                }
                Activity activityLJ = C2274291DtI.LJ(unifyAIGCEditTaskLogicComponent);
                C1DRD c1drd = new C1DRD();
                c1drd.LIZ.LIZ = C2274291DtI.LJ(unifyAIGCEditTaskLogicComponent).getString(R.string.__res_0x7f11b4e3, strLIZJ);
                c1drd.LIZ(C2274291DtI.LJ(unifyAIGCEditTaskLogicComponent).getString(R.string.__res_0x7f114e38), new ACListenerS244S0200000_9(unifyAIGCEditTaskLogicComponent, function0, 10));
                c1drd.LIZIZ(C2274291DtI.LJ(unifyAIGCEditTaskLogicComponent).getString(R.string.__res_0x7f1103ae), new ACListenerS244S0200000_9(unifyAIGCEditTaskLogicComponent, function02, 11));
                c1drd.LIZ.LJFF = 2;
                InterfaceC428000Gjb interfaceC428000GjbLIZ = CreativeStyleDialogFactory.LIZ(activityLJ, 1450, c1drd);
                interfaceC428000GjbLIZ.show();
                String cancelType = unifyAIGCEditTaskLogicComponent.n;
                String enterFrom = unifyAIGCEditTaskLogicComponent.getCreationData().getEditReportModel().getEnterFrom();
                Intrinsics.checkNotNullParameter(cancelType, "cancelType");
                CreativeMonitorExperiment.LJII("stay_ai_create_window_show", new ALambdaS21S2000000_9(cancelType, enterFrom, 15));
                unifyAIGCEditTaskLogicComponent.i = interfaceC428000GjbLIZ;
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i != 2 && i != 3 && i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            UnifyAIGCEditTaskLogicComponent unifyAIGCEditTaskLogicComponent = this.this$0;
            String str = this.$taskId;
            UnifyAIGCLoadingSceneDisplay unifyAIGCLoadingSceneDisplayJd1 = unifyAIGCEditTaskLogicComponent.jd1();
            this.label = 1;
            obj = unifyAIGCEditTaskLogicComponent.N0(str, unifyAIGCLoadingSceneDisplayJd1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C416630GFe c416630GFe = (C416630GFe) obj;
        if (c416630GFe.LIZ) {
            AICreationTaskInfo aICreationTaskInfo = c416630GFe.LIZJ;
            if (aICreationTaskInfo != null && aICreationTaskInfo.getTaskStatus() == 1 && (aICreationTaskInfo.LJIJI == 1 || ((aigcProcessTaskInfoResponse = c416630GFe.LJ) != null && aigcProcessTaskInfoResponse.getInProgressImpl()))) {
                MainCoroutineDispatcher main = Dispatchers.getMain();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, aICreationTaskInfo, this.$onTerminateCancelled, this.$onTerminateConfirmed, null);
                this.label = 2;
                if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                MainCoroutineDispatcher main2 = Dispatchers.getMain();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$onTerminateConfirmed, null);
                this.label = 3;
                if (BuildersKt.withContext(main2, anonymousClass2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            Function0<Unit> function0 = this.$onTerminateInterrupted;
            if (function0 != null) {
                function0.invoke();
            }
            MainCoroutineDispatcher main3 = Dispatchers.getMain();
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.this$0, null);
            this.label = 4;
            if (BuildersKt.withContext(main3, anonymousClass3, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
