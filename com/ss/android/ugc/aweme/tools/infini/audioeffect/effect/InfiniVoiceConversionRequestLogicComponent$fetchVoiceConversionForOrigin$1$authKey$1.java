package com.ss.android.ugc.aweme.tools.infini.audioeffect.effect;

import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.audioeffect.effect.InfiniVoiceConversionRequestLogicComponent$fetchVoiceConversionForOrigin$1$authKey$1", f = "InfiniVoiceConversionRequestLogicComponent.kt", i = {}, l = {139}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class InfiniVoiceConversionRequestLogicComponent$fetchVoiceConversionForOrigin$1$authKey$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super UploadAuthKeyConfig>, Object> {
    public final /* synthetic */ List<String> $speakIds;
    public int label;
    public final /* synthetic */ InfiniVoiceConversionRequestLogicComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniVoiceConversionRequestLogicComponent$fetchVoiceConversionForOrigin$1$authKey$1(InfiniVoiceConversionRequestLogicComponent infiniVoiceConversionRequestLogicComponent, List<String> list, Continuation<? super InfiniVoiceConversionRequestLogicComponent$fetchVoiceConversionForOrigin$1$authKey$1> continuation) {
        super(2, continuation);
        this.this$0 = infiniVoiceConversionRequestLogicComponent;
        this.$speakIds = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniVoiceConversionRequestLogicComponent$fetchVoiceConversionForOrigin$1$authKey$1(this.this$0, this.$speakIds, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super UploadAuthKeyConfig> continuation) {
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
            InfiniVoiceConversionRequestLogicComponent infiniVoiceConversionRequestLogicComponent = this.this$0;
            List<String> list = this.$speakIds;
            this.label = 1;
            obj = infiniVoiceConversionRequestLogicComponent.t0("origin", list, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
