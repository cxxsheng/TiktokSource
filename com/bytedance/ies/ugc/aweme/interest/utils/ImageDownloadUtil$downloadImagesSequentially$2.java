package com.bytedance.ies.ugc.aweme.interest.utils;

import android.content.Context;
import android.net.Uri;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.interest.utils.ImageDownloadUtil$downloadImagesSequentially$2", f = "ImageDownloadUtil.kt", i = {0, 0}, l = {64}, m = "invokeSuspend", n = {"destination$iv$iv", "imageUrl"}, s = {"L$1", "L$3"})
/* loaded from: classes45.dex */
public final class ImageDownloadUtil$downloadImagesSequentially$2 extends SuspendLambda implements Function1<Continuation<? super List<? extends Uri>>, Object> {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ List<String> $imageUrls;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageDownloadUtil$downloadImagesSequentially$2(List<String> list, Context context, Continuation<? super ImageDownloadUtil$downloadImagesSequentially$2> continuation) {
        super(1, continuation);
        this.$imageUrls = list;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new ImageDownloadUtil$downloadImagesSequentially$2(this.$imageUrls, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super List<? extends Uri>> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005e A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x004a -> B:6:0x0020). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r5 = 1
            if (r0 == 0) goto L4d
            if (r0 != r5) goto L5f
            java.lang.Object r4 = r7.L$2
            java.util.Iterator r4 = (java.util.Iterator) r4
            java.lang.Object r3 = r7.L$1
            java.util.Collection r3 = (java.util.Collection) r3
            java.lang.Object r2 = r7.L$0
            android.content.Context r2 = (android.content.Context) r2
            kotlin.ResultKt.throwOnFailure(r8)
            kotlin.Result r8 = (kotlin.Result) r8
            java.lang.Object r0 = r8.m1875unboximpl()
        L20:
            kotlin.Result.m1869exceptionOrNullimpl(r0)
            boolean r1 = kotlin.Result.m1872isFailureimpl(r0)
            if (r1 != 0) goto L2e
            if (r0 == 0) goto L2e
            r3.add(r0)
        L2e:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L5e
            java.lang.Object r1 = r4.next()
            java.lang.String r1 = (java.lang.String) r1
            com.bytedance.ies.ugc.aweme.interest.utils.ImageDownloadUtil r0 = com.bytedance.ies.ugc.aweme.interest.utils.ImageDownloadUtil.LIZ
            r7.L$0 = r2
            r7.L$1 = r3
            r7.L$2 = r4
            r7.L$3 = r1
            r7.label = r5
            java.lang.Object r0 = r0.LIZJ(r2, r1, r7)
            if (r0 != r6) goto L20
            return r6
        L4d:
            kotlin.ResultKt.throwOnFailure(r8)
            java.util.List<java.lang.String> r0 = r7.$imageUrls
            android.content.Context r2 = r7.$context
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r4 = r0.iterator()
            goto L2e
        L5e:
            return r3
        L5f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.interest.utils.ImageDownloadUtil$downloadImagesSequentially$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
