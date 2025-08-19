package com.ss.android.ugc.aweme.servicimpl.aicreation.data;

import X.C421900GZl;
import com.ss.android.ugc.aweme.aigc.model.AigcLocalRefImageResource;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsRefImageProcessor$getLocalRefImageUploadInfo$resizeCoverServerPath512PAndGetVlmInfoJob$1", f = "AIGCUgcFusionToolsRefImageProcessor.kt", i = {}, l = {BuildConfig.VERSION_CODE}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AIGCUgcFusionToolsRefImageProcessor$getLocalRefImageUploadInfo$resizeCoverServerPath512PAndGetVlmInfoJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends String, ? extends String>>, Object> {
    public final /* synthetic */ AigcLocalRefImageResource $localRefImageResource;
    public int label;
    public final /* synthetic */ AIGCUgcFusionToolsRefImageProcessor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCUgcFusionToolsRefImageProcessor$getLocalRefImageUploadInfo$resizeCoverServerPath512PAndGetVlmInfoJob$1(AigcLocalRefImageResource aigcLocalRefImageResource, AIGCUgcFusionToolsRefImageProcessor aIGCUgcFusionToolsRefImageProcessor, Continuation<? super AIGCUgcFusionToolsRefImageProcessor$getLocalRefImageUploadInfo$resizeCoverServerPath512PAndGetVlmInfoJob$1> continuation) {
        super(2, continuation);
        this.$localRefImageResource = aigcLocalRefImageResource;
        this.this$0 = aIGCUgcFusionToolsRefImageProcessor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIGCUgcFusionToolsRefImageProcessor$getLocalRefImageUploadInfo$resizeCoverServerPath512PAndGetVlmInfoJob$1(this.$localRefImageResource, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends String, ? extends String>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Pair<String, String>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<String, String>> continuation) {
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
            C421900GZl c421900GZl = C421900GZl.LIZ;
            String path = this.$localRefImageResource.getPath();
            c421900GZl.getClass();
            String strLJIIIIZZ = C421900GZl.LJIIIIZZ(512, path, true);
            AIGCUgcFusionToolsImageUploader aIGCUgcFusionToolsImageUploader = this.this$0.LIZJ;
            if (strLJIIIIZZ == null) {
                strLJIIIIZZ = "";
            }
            this.label = 1;
            obj = aIGCUgcFusionToolsImageUploader.LIZ(strLJIIIIZZ, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return TuplesKt.to(CollectionsKt___CollectionsKt.firstOrNull((List) obj), "");
    }
}
