package com.ss.android.ugc.aweme.shortvideo.creation_jumper;

import X.C0GHA;
import X.C2268221DjV;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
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
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraCreatePortraitOnlyWithCheckJumper$jump$2$1", f = "AIGCLoraCreatePortraitOnlyWithCheckJumper.kt", i = {}, l = {68, 69}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AIGCLoraCreatePortraitOnlyWithCheckJumper$jump$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AIGCLoraCreatePortraitOnlyWithCheckJumper $this_run;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCLoraCreatePortraitOnlyWithCheckJumper$jump$2$1(AIGCLoraCreatePortraitOnlyWithCheckJumper aIGCLoraCreatePortraitOnlyWithCheckJumper, Continuation<? super AIGCLoraCreatePortraitOnlyWithCheckJumper$jump$2$1> continuation) {
        super(2, continuation);
        this.$this_run = aIGCLoraCreatePortraitOnlyWithCheckJumper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIGCLoraCreatePortraitOnlyWithCheckJumper$jump$2$1(this.$this_run, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraCreatePortraitOnlyWithCheckJumper$jump$2$1$1", f = "AIGCLoraCreatePortraitOnlyWithCheckJumper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraCreatePortraitOnlyWithCheckJumper$jump$2$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ AiPortraitModelListResponse $multiModelResp;
        public final /* synthetic */ AIGCLoraCreatePortraitOnlyWithCheckJumper $this_run;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AIGCLoraCreatePortraitOnlyWithCheckJumper aIGCLoraCreatePortraitOnlyWithCheckJumper, AiPortraitModelListResponse aiPortraitModelListResponse, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$this_run = aIGCLoraCreatePortraitOnlyWithCheckJumper;
            this.$multiModelResp = aiPortraitModelListResponse;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$this_run, this.$multiModelResp, continuation);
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
                this.$this_run.LIZJ(this.$multiModelResp);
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
            C0GHA c0ghaLIZIZ = C2268221DjV.LIZ().LJJJI().LIZIZ();
            this.label = 1;
            obj = c0ghaLIZIZ.getAiPortraitModelList(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        MainCoroutineDispatcher main = Dispatchers.getMain();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_run, (AiPortraitModelListResponse) obj, null);
        this.label = 2;
        if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
