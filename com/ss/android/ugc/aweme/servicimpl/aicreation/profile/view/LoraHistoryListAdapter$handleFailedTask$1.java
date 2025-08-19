package com.ss.android.ugc.aweme.servicimpl.aicreation.profile.view;

import X.C0GP7;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcGenerationStruct;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.profile.view.LoraHistoryListAdapter$handleFailedTask$1", f = "LoraHistoryListAdapter.kt", i = {0, 0}, l = {826, 863}, m = "invokeSuspend", n = {"draft", "resourceType"}, s = {"L$0", "L$1"})
/* loaded from: classes2.dex */
public final class LoraHistoryListAdapter$handleFailedTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ IAICreationQueueService $aiCreationQueueService;
    public final /* synthetic */ C0GP7<AigcGenerationStruct> $item;
    public final /* synthetic */ String $taskId;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ LoraHistoryListAdapter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoraHistoryListAdapter$handleFailedTask$1(IAICreationQueueService iAICreationQueueService, String str, C0GP7<AigcGenerationStruct> c0gp7, LoraHistoryListAdapter loraHistoryListAdapter, Continuation<? super LoraHistoryListAdapter$handleFailedTask$1> continuation) {
        super(2, continuation);
        this.$aiCreationQueueService = iAICreationQueueService;
        this.$taskId = str;
        this.$item = c0gp7;
        this.this$0 = loraHistoryListAdapter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoraHistoryListAdapter$handleFailedTask$1(this.$aiCreationQueueService, this.$taskId, this.$item, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.profile.view.LoraHistoryListAdapter$handleFailedTask$1$4", f = "LoraHistoryListAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.servicimpl.aicreation.profile.view.LoraHistoryListAdapter$handleFailedTask$1$4, reason: invalid class name */
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C0GP7<AigcGenerationStruct> $item;
        public int label;
        public final /* synthetic */ LoraHistoryListAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(LoraHistoryListAdapter loraHistoryListAdapter, C0GP7<AigcGenerationStruct> c0gp7, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.this$0 = loraHistoryListAdapter;
            this.$item = c0gp7;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.this$0, this.$item, continuation);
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
                this.this$0.LLLLLJLJLL(this.$item.LIZJ);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01a8  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instructions count: 586
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.profile.view.LoraHistoryListAdapter$handleFailedTask$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
