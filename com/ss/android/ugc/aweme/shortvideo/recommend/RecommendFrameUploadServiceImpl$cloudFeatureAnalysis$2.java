package com.ss.android.ugc.aweme.shortvideo.recommend;

import X.C428700Gkj;
import com.ss.android.ugc.aweme.shortvideo.recommend.contentunderstand.ContentUnderstandingUtils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.recommend.RecommendFrameUploadServiceImpl$cloudFeatureAnalysis$2", f = "RecommendFrameUploadServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class RecommendFrameUploadServiceImpl$cloudFeatureAnalysis$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C428700Gkj>, Object> {
    public final /* synthetic */ List<String> $resultFileList;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendFrameUploadServiceImpl$cloudFeatureAnalysis$2(List<String> list, Continuation<? super RecommendFrameUploadServiceImpl$cloudFeatureAnalysis$2> continuation) {
        super(2, continuation);
        this.$resultFileList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecommendFrameUploadServiceImpl$cloudFeatureAnalysis$2(this.$resultFileList, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C428700Gkj> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ContentUnderstandingUtils contentUnderstandingUtils = ContentUnderstandingUtils.LIZ;
            if (Intrinsics.areEqual(this.$resultFileList, ContentUnderstandingUtils.LJFF) && StringExtKt.isNotNullOrEmpty(ContentUnderstandingUtils.LIZJ) && StringExtKt.isNotNullOrEmpty(ContentUnderstandingUtils.LJ)) {
                return new C428700Gkj(ContentUnderstandingUtils.LJ, ContentUnderstandingUtils.LIZJ);
            }
            return null;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
