package com.ss.android.ugc.gamora.recorder.aicreation.portrait;

import X.C0GE0;
import X.C1G59;
import com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader;
import com.ss.android.ugc.aweme.aigc.LoraPortraitCallback;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.aicreation.portrait.LoraPortraitFetcherKt$loadLoraPortrait$1", f = "LoraPortraitFetcher.kt", i = {0, 1, 4, 4}, l = {61, IMOptSubThreadExperiment.ALL_OPEN, 75, 81, 85}, m = "invokeSuspend", n = {"startTime", "startTime", "portraitModel", "startTime"}, s = {"J$0", "J$0", "L$0", "J$0"})
/* loaded from: classes2.dex */
public final class LoraPortraitFetcherKt$loadLoraPortrait$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ LoraPortraitCallback $callback;
    public long J$0;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoraPortraitFetcherKt$loadLoraPortrait$1(LoraPortraitCallback loraPortraitCallback, Continuation<? super LoraPortraitFetcherKt$loadLoraPortrait$1> continuation) {
        super(2, continuation);
        this.$callback = loraPortraitCallback;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoraPortraitFetcherKt$loadLoraPortrait$1(this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.aicreation.portrait.LoraPortraitFetcherKt$loadLoraPortrait$1$1", f = "LoraPortraitFetcher.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.gamora.recorder.aicreation.portrait.LoraPortraitFetcherKt$loadLoraPortrait$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ LoraPortraitCallback $callback;
        public final /* synthetic */ AiProfileModelResponse $portraitModel;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(LoraPortraitCallback loraPortraitCallback, AiProfileModelResponse aiProfileModelResponse, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$callback = loraPortraitCallback;
            this.$portraitModel = aiProfileModelResponse;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$callback, this.$portraitModel, continuation);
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
                C1G59.LJIILJJIL(C0GE0.LIZIZ, "lora_portrait", "loadLoraPortrait: generated portrait success");
                this.$callback.onGetLoraPortraitSuccess(this.$portraitModel);
                AICreationLoraPreDownloader aICreationLoraPreDownloader = AICreationLoraPreDownloader.LIZ;
                AiPortraitModelStruct model = this.$portraitModel.getModel();
                aICreationLoraPreDownloader.getClass();
                AICreationLoraPreDownloader.LJIILIIL(model);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0048  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 363
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.recorder.aicreation.portrait.LoraPortraitFetcherKt$loadLoraPortrait$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
