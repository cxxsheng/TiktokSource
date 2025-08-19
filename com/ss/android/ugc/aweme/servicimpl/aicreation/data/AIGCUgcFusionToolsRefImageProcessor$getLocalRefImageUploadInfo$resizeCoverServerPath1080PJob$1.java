package com.ss.android.ugc.aweme.servicimpl.aicreation.data;

import X.C418440GMd;
import X.C421900GZl;
import com.ss.android.ugc.aweme.aigc.model.AigcLocalRefImageResource;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsRefImageProcessor$getLocalRefImageUploadInfo$resizeCoverServerPath1080PJob$1", f = "AIGCUgcFusionToolsRefImageProcessor.kt", i = {0}, l = {89}, m = "invokeSuspend", n = {"resizeCoverLocalPath1080P"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class AIGCUgcFusionToolsRefImageProcessor$getLocalRefImageUploadInfo$resizeCoverServerPath1080PJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends String, ? extends String>>, Object> {
    public final /* synthetic */ AigcLocalRefImageResource $localRefImageResource;
    public Object L$0;
    public int label;
    public final /* synthetic */ AIGCUgcFusionToolsRefImageProcessor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCUgcFusionToolsRefImageProcessor$getLocalRefImageUploadInfo$resizeCoverServerPath1080PJob$1(AigcLocalRefImageResource aigcLocalRefImageResource, AIGCUgcFusionToolsRefImageProcessor aIGCUgcFusionToolsRefImageProcessor, Continuation<? super AIGCUgcFusionToolsRefImageProcessor$getLocalRefImageUploadInfo$resizeCoverServerPath1080PJob$1> continuation) {
        super(2, continuation);
        this.$localRefImageResource = aigcLocalRefImageResource;
        this.this$0 = aIGCUgcFusionToolsRefImageProcessor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIGCUgcFusionToolsRefImageProcessor$getLocalRefImageUploadInfo$resizeCoverServerPath1080PJob$1(this.$localRefImageResource, this.this$0, continuation);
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
        String str;
        Object obj2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                Object obj3 = this.L$0;
                ResultKt.throwOnFailure(obj);
                obj2 = obj3;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            C421900GZl c421900GZl = C421900GZl.LIZ;
            String path = this.$localRefImageResource.getPath();
            c421900GZl.getClass();
            String strLJIIIIZZ = C421900GZl.LJIIIIZZ(1080, path, true);
            AIGCUgcFusionToolsImageUploader aIGCUgcFusionToolsImageUploader = this.this$0.LIZJ;
            if (strLJIIIIZZ == null) {
                str = "";
            } else {
                str = strLJIIIIZZ;
            }
            this.L$0 = strLJIIIIZZ;
            this.label = 1;
            obj = aIGCUgcFusionToolsImageUploader.LIZ(str, this);
            obj2 = strLJIIIIZZ;
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        String str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) obj);
        if (str2 != null) {
            this.this$0.LIZLLL.put(this.$localRefImageResource.getPath(), new C418440GMd(str2, (String) null, 6));
        }
        return TuplesKt.to(obj2, str2);
    }
}
