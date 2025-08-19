package com.ss.android.ugc.aweme.servicimpl.pixelplastic;

import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticModel;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.pixelplastic.PixelPlasticServiceImpl$singlePortraitSlotDirectToEditPage$2$coverDeferred$1", f = "PixelPlasticServiceImpl.kt", i = {}, l = {385}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PixelPlasticServiceImpl$singlePortraitSlotDirectToEditPage$2$coverDeferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends String, ? extends int[]>>, Object> {
    public final /* synthetic */ AiPortraitModelStruct $aiPortraitModel;
    public final /* synthetic */ PixelPlasticModel $model;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PixelPlasticServiceImpl$singlePortraitSlotDirectToEditPage$2$coverDeferred$1(AiPortraitModelStruct aiPortraitModelStruct, PixelPlasticModel pixelPlasticModel, Continuation<? super PixelPlasticServiceImpl$singlePortraitSlotDirectToEditPage$2$coverDeferred$1> continuation) {
        super(2, continuation);
        this.$aiPortraitModel = aiPortraitModelStruct;
        this.$model = pixelPlasticModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PixelPlasticServiceImpl$singlePortraitSlotDirectToEditPage$2$coverDeferred$1(this.$aiPortraitModel, this.$model, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends String, ? extends int[]>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Pair<String, int[]>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<String, int[]>> continuation) {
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
            PixelPlasticServiceImpl pixelPlasticServiceImpl = PixelPlasticServiceImpl.LIZ;
            AiPortraitModelStruct aiPortraitModelStruct = this.$aiPortraitModel;
            String creationId = this.$model.getContextModel().getCreationId();
            this.label = 1;
            obj = pixelPlasticServiceImpl.LJI(aiPortraitModelStruct, creationId, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
