package com.ss.android.ugc.aweme.tools.infini.recommend;

import X.C731250SfY;
import androidx.core.view.MotionEventCompat;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.recommend.RecommendFrameUploadManager$setLastRecommendFrameInfo$1", f = "RecommendFrameUploadManager.kt", i = {0, 0}, l = {MotionEventCompat.AXIS_TILT}, m = "invokeSuspend", n = {"destination$iv$iv", "filePath"}, s = {"L$0", "L$2"})
/* loaded from: classes5.dex */
public final class RecommendFrameUploadManager$setLastRecommendFrameInfo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $creationId;
    public final /* synthetic */ List<String> $filePathList;
    public final /* synthetic */ C731250SfY $uploadData;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendFrameUploadManager$setLastRecommendFrameInfo$1(List<String> list, C731250SfY c731250SfY, String str, Continuation<? super RecommendFrameUploadManager$setLastRecommendFrameInfo$1> continuation) {
        super(2, continuation);
        this.$filePathList = list;
        this.$uploadData = c731250SfY;
        this.$creationId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecommendFrameUploadManager$setLastRecommendFrameInfo$1(this.$filePathList, this.$uploadData, this.$creationId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0053 -> B:6:0x001e). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r9.label
            r7 = 1
            if (r0 == 0) goto L56
            if (r0 != r7) goto L7f
            java.lang.Object r6 = r9.L$3
            java.util.Collection r6 = (java.util.Collection) r6
            java.lang.Object r1 = r9.L$2
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r5 = r9.L$1
            java.util.Iterator r5 = (java.util.Iterator) r5
            java.lang.Object r4 = r9.L$0
            java.util.Collection r4 = (java.util.Collection) r4
            kotlin.ResultKt.throwOnFailure(r10)
        L1e:
            kotlin.Pair r10 = (kotlin.Pair) r10
            java.lang.Object r3 = r10.getFirst()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r2 = r10.getSecond()
            java.lang.String r2 = (java.lang.String) r2
            X.0KPc r0 = new X.0KPc
            r0.<init>(r1, r3, r2)
            r6.add(r0)
        L34:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L6b
            java.lang.Object r1 = r5.next()
            java.lang.String r1 = (java.lang.String) r1
            com.ss.android.ugc.aweme.tools.infini.recommend.RecommendFrameUploadManager r0 = com.ss.android.ugc.aweme.tools.infini.recommend.RecommendFrameUploadManager.LIZ
            r9.L$0 = r4
            r9.L$1 = r5
            r9.L$2 = r1
            r9.L$3 = r4
            r9.label = r7
            java.lang.Object r10 = r0.LIZ(r1, r9)
            if (r10 != r8) goto L53
            return r8
        L53:
            r6 = r4
            r4 = r6
            goto L1e
        L56:
            kotlin.ResultKt.throwOnFailure(r10)
            java.util.List<java.lang.String> r1 = r9.$filePathList
            java.util.ArrayList r4 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r4.<init>(r0)
            java.util.Iterator r5 = r1.iterator()
            goto L34
        L6b:
            java.util.List r4 = (java.util.List) r4
            X.0SfY r2 = r9.$uploadData
            if (r2 == 0) goto L7d
            java.lang.String r1 = r9.$creationId
            X.0KPd r0 = new X.0KPd
            r0.<init>(r1, r4, r2)
        L78:
            com.ss.android.ugc.aweme.tools.infini.recommend.RecommendFrameUploadManager.LIZIZ = r0
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L7d:
            r0 = 0
            goto L78
        L7f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.recommend.RecommendFrameUploadManager$setLastRecommendFrameInfo$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
