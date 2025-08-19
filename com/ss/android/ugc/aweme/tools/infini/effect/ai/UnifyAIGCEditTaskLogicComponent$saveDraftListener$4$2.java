package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import X.C0GIP;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftApi;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS16S1400000_9;
import kotlin.jvm.internal.ALambdaS179S1200000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent$saveDraftListener$4$2", f = "UnifyAIGCEditTaskLogicComponent.kt", i = {}, l = {613, 619, 623, 625}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class UnifyAIGCEditTaskLogicComponent$saveDraftListener$4$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Effect $effect;
    public final /* synthetic */ Function0<Unit> $onResult;
    public final /* synthetic */ String $taskId;
    public int label;
    public final /* synthetic */ UnifyAIGCEditTaskLogicComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnifyAIGCEditTaskLogicComponent$saveDraftListener$4$2(String str, UnifyAIGCEditTaskLogicComponent unifyAIGCEditTaskLogicComponent, Effect effect, Function0<Unit> function0, Continuation<? super UnifyAIGCEditTaskLogicComponent$saveDraftListener$4$2> continuation) {
        super(2, continuation);
        this.$taskId = str;
        this.this$0 = unifyAIGCEditTaskLogicComponent;
        this.$effect = effect;
        this.$onResult = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UnifyAIGCEditTaskLogicComponent$saveDraftListener$4$2(this.$taskId, this.this$0, this.$effect, this.$onResult, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent$saveDraftListener$4$2$1", f = "UnifyAIGCEditTaskLogicComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent$saveDraftListener$4$2$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function0<Unit> $onResult;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Function0<Unit> function0, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$onResult = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$onResult, continuation);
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
                this.$onResult.invoke();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent$saveDraftListener$4$2$3", f = "UnifyAIGCEditTaskLogicComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent$saveDraftListener$4$2$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C0GIP $draftAndNoticeCover;
        public final /* synthetic */ Effect $effect;
        public final /* synthetic */ Function0<Unit> $onResult;
        public final /* synthetic */ String $taskId;
        public int label;
        public final /* synthetic */ UnifyAIGCEditTaskLogicComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(UnifyAIGCEditTaskLogicComponent unifyAIGCEditTaskLogicComponent, Effect effect, Function0<Unit> function0, C0GIP c0gip, String str, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.this$0 = unifyAIGCEditTaskLogicComponent;
            this.$effect = effect;
            this.$onResult = function0;
            this.$draftAndNoticeCover = c0gip;
            this.$taskId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.this$0, this.$effect, this.$onResult, this.$draftAndNoticeCover, this.$taskId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                UnifyAIGCEditTaskLogicComponent unifyAIGCEditTaskLogicComponent = this.this$0;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("nle string: ");
                sb.append(this.this$0.B0().r5().getData().getNleString());
                unifyAIGCEditTaskLogicComponent.E0(StringBuilderCache.release(sb));
                String nleString = this.this$0.B0().r5().getData().getNleString();
                if (nleString != null && nleString.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    CreativeMonitorExperiment.LJII("ai_draft_crash", new ALambdaS893S0100000_9(this.this$0, 893));
                }
                this.this$0.B0().r5().LIZ(false);
                CreativeMonitorExperiment.LJII("ai_draft_crash", new ALambdaS893S0100000_9(this.this$0, 894));
                UnifyAIGCEditTaskLogicComponent unifyAIGCEditTaskLogicComponent2 = this.this$0;
                InfiniSaveDraftApi infiniSaveDraftApi = (InfiniSaveDraftApi) unifyAIGCEditTaskLogicComponent2.l.getValue(unifyAIGCEditTaskLogicComponent2, UnifyAIGCEditTaskLogicComponent.p[2]);
                if (infiniSaveDraftApi != null) {
                    infiniSaveDraftApi.OH(DraftSaveFrom.AI_CREATION_QUEUE, new ALambdaS16S1400000_9(this.this$0, (UnifyAIGCEditTaskLogicComponent) this.$effect, (Effect) this.$onResult, (Function0<Unit>) this.$draftAndNoticeCover, (C0GIP) this.$taskId, (String) 5), new ALambdaS179S1200000_9(this.this$0, (UnifyAIGCEditTaskLogicComponent) this.$onResult, (Function0<Unit>) this.$taskId, (String) 5), null);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00b4 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent$saveDraftListener$4$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
